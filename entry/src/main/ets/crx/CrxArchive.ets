import { cryptoFramework } from '@kit.CryptoArchitectureKit'
import { fileIo } from '@kit.CoreFileKit'
import { zlib } from '@kit.BasicServicesKit'
import { BackupCrypto } from '../common/BackupCrypto'

const MAX_PACKAGE = 24 * 1024 * 1024
const MAX_CONTENT = 48 * 1024 * 1024

export function requireCrx(ok: boolean, reason: string = 'invalid'): void {
  if (!ok) {
    throw new Error(reason)
  }
}

export async function readCrxFile(uri: string): Promise<ArrayBuffer> {
  const file = await fileIo.open(uri, fileIo.OpenMode.READ_ONLY)
  try {
    const size = (await fileIo.stat(file.fd)).size
    requireCrx(size <= MAX_PACKAGE, 'size')
    requireCrx(size > 34)
    const data = new ArrayBuffer(size)
    requireCrx(await fileIo.read(file.fd, data) === size)
    return data
  } finally {
    fileIo.closeSync(file)
  }
}

// CRX3 的头部只读取长度定界的 protobuf 字段。签名覆盖未经重新编码的 signed_header_data。
class CrxFields {
  private cursor: number = 0
  private bytes: Uint8Array
  private fields: Map<number, Uint8Array[]> = new Map<number, Uint8Array[]>()

  constructor(bytes: Uint8Array) {
    this.bytes = bytes
    let count = 0
    while (this.cursor < bytes.length) {
      const tag = this.varint()
      requireCrx(tag > 0 && tag % 8 === 2 && ++count <= 32)
      const size = this.varint()
      const end = this.cursor + size
      requireCrx(end <= bytes.length)
      const key = Math.floor(tag / 8)
      const list = this.all(key)
      list.push(bytes.slice(this.cursor, end))
      this.fields.set(key, list)
      this.cursor = end
    }
  }

  private varint(): number {
    let n = 0
    for (let scale = 1; scale <= 268435456; scale *= 128) {
      requireCrx(this.cursor < this.bytes.length)
      const b = this.bytes[this.cursor++]
      n += scale * (b & 127)
      if (b < 128) {
        return n
      }
    }
    throw new Error('invalid')
  }

  all(key: number): Uint8Array[] {
    return this.fields.get(key) ?? []
  }

  one(key: number): Uint8Array {
    const list = this.all(key)
    requireCrx(list.length === 1 && list[0].length > 0)
    return list[0]
  }
}

function extensionId(bytes: Uint8Array): string {
  let id = ''
  for (let i = 0; i < 16; i++) {
    id += String.fromCharCode(97 + (bytes[i] >> 4), 97 + (bytes[i] & 15))
  }
  return id
}

async function verifyCrx(header: CrxFields, zip: Uint8Array): Promise<string> {
  const signed = header.one(10000)
  const id = new CrxFields(signed).one(1)
  requireCrx(id.length === 16)
  const prefix = BackupCrypto.utf8Encode('CRX3 SignedData\0')
  const input = new Uint8Array(prefix.length + 4 + signed.length)
  input.set(prefix)
  new DataView(input.buffer as ArrayBuffer).setUint32(prefix.length, signed.length, true)
  input.set(signed, prefix.length + 4)
  let developer = false
  requireCrx(header.all(2).length + header.all(3).length <= 8)
  for (const kind of [2, 3]) {
    for (const proof of header.all(kind)) {
      const pair = new CrxFields(proof)
      const key = pair.one(1)
      const signature = pair.one(2)
      const digest = cryptoFramework.createMd('SHA256')
      await digest.update({ data: key })
      if (extensionId((await digest.digest()).data) === extensionId(id)) {
        developer = true
      }
      const alg = kind === 3 ? 'ECC256' : 'RSA' + (signature.length * 8).toString()
      const keys = await cryptoFramework.createAsyKeyGenerator(alg).convertKey({ data: key }, null)
      const verifier = cryptoFramework.createVerify(alg + (kind === 3 ? '|SHA256' : '|PKCS1|SHA256'))
      await verifier.init(keys.pubKey)
      await verifier.update({ data: input })
      for (let i = 0; i < zip.length; i += 65536) {
        await verifier.update({ data: zip.slice(i, i + 65536) })
      }
      requireCrx(await verifier.verify(null, { data: signature }), 'signature')
    }
  }
  requireCrx(developer, 'signature')
  return extensionId(id)
}

async function inflateEntry(data: Uint8Array, size: number): Promise<Uint8Array> {
  const output = new ArrayBuffer(size + 1)
  const stream: zlib.ZStream = {
    nextIn: data.buffer as ArrayBuffer, availableIn: data.length, nextOut: output, availableOut: size + 1
  }
  const engine = await zlib.createZip()
  await engine.inflateInit2(stream, -15)
  try {
    requireCrx(await engine.inflate(stream, zlib.CompressFlushMode.FINISH) === zlib.ReturnStatus.STREAM_END)
    requireCrx((await engine.getZStream()).totalOut === size)
    return new Uint8Array(output, 0, size)
  } finally {
    await engine.inflateEnd(stream)
  }
}

export class CrxArchive {
  id: string = ''
  size: number = 0
  files: Map<string, Uint8Array> = new Map<string, Uint8Array>()

  static async open(data: ArrayBuffer): Promise<CrxArchive> {
    const view = new DataView(data)
    requireCrx(view.getUint32(0, true) === 0x34327243 && view.getUint32(4, true) === 3, 'format')
    const start = 12 + view.getUint32(8, true)
    requireCrx(start <= 4 * 1024 * 1024 && data.byteLength >= start + 22)
    const archive = new CrxArchive()
    const bytes = new Uint8Array(data, start)
    try {
      archive.id = await verifyCrx(new CrxFields(new Uint8Array(data, 12, start - 12)), bytes)
    } catch (_) {
      throw new Error('signature')
    }
    await archive.unpack(bytes)
    return archive
  }

  text(path: string): string {
    const bytes = this.files.get(path)
    if (bytes === undefined) {
      throw new Error('invalid')
    }
    return BackupCrypto.utf8Decode(bytes).replace(/^\uFEFF/, '')
  }

  // 从已验签的 ZIP 中按目录读取，限制实际输出长度，不把包内路径用于文件系统操作。
  private async unpack(bytes: Uint8Array): Promise<void> {
    const view = new DataView(bytes.buffer as ArrayBuffer, bytes.byteOffset, bytes.length)
    const u32 = (at: number): number => view.getUint32(at, true)
    const u16 = (at: number): number => view.getUint16(at, true)
    let end = bytes.length - 22
    while (end >= 0 && end >= bytes.length - 65557 &&
      (u32(end) !== 0x06054b50 || end + 22 + u16(end + 20) !== bytes.length)) {
      end--
    }
    requireCrx(end >= 0 && u32(end) === 0x06054b50 && u32(end + 4) === 0 && u16(end + 8) === u16(end + 10))
    const count = u16(end + 10)
    requireCrx(count > 0 && count <= 4096, 'size')
    const directory = u32(end + 16)
    requireCrx(directory + u32(end + 12) === end)
    let pos = directory
    const checksum = await zlib.createChecksum()
    for (let i = 0; i < count; i++) {
      requireCrx(pos + 46 <= end && u32(pos) === 0x02014b50 && (u16(pos + 8) & 1) === 0)
      const method = u16(pos + 10)
      const compressed = u32(pos + 20)
      const size = u32(pos + 24)
      const nameLen = u16(pos + 28)
      const local = u32(pos + 42)
      requireCrx(nameLen > 0 && nameLen <= 1024 && local + 30 <= directory && u32(local) === 0x04034b50)
      const name = BackupCrypto.utf8Decode(bytes.subarray(pos + 46, pos + 46 + nameLen))
      requireCrx(!/^(\/)|[\\\x00-\x1f]|(^|\/)\.{1,2}(\/|$)|\/\//.test(name) && !this.files.has(name))
      requireCrx(u16(local + 8) === method && (method === 0 || method === 8) && u16(local + 26) === nameLen)
      requireCrx(BackupCrypto.utf8Decode(bytes.subarray(local + 30, local + 30 + nameLen)) === name)
      const offset = local + 30 + nameLen + u16(local + 28)
      requireCrx(offset + compressed <= directory)
      this.size += size
      requireCrx(size <= 12 * 1024 * 1024 && this.size <= MAX_CONTENT, 'size')
      if (!name.endsWith('/')) {
        const raw = bytes.slice(offset, offset + compressed)
        const content = method === 0 ? raw : await inflateEntry(raw, size)
        requireCrx(content.length === size)
        const crc = size === 0 ? 0 : await checksum.crc32(0, content.slice().buffer as ArrayBuffer)
        requireCrx((crc >>> 0) === u32(pos + 16))
        this.files.set(name, content)
      }
      pos += 46 + nameLen + u16(pos + 30) + u16(pos + 32)
    }
    requireCrx(pos === end && this.files.has('manifest.json'))
  }
}
