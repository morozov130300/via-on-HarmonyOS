import { zlib } from '@kit.BasicServicesKit'
import { util } from '@kit.ArkTS'
import { BackupCrypto } from './BackupCrypto'

export async function encodeSyncScript(text: string): Promise<string> {
  const bytes = BackupCrypto.utf8Encode(text)
  const zip = await zlib.createZip()
  const output = new ArrayBuffer(await zip.compressBound(bytes.length) + 32)
  const stream: zlib.ZStream = {
    nextIn: bytes.length === 0 ? new ArrayBuffer(1) : bytes.buffer as ArrayBuffer, availableIn: bytes.length,
    nextOut: output, availableOut: output.byteLength
  }
  await zip.deflateInit2(stream, zlib.CompressLevel.COMPRESS_LEVEL_DEFAULT_COMPRESSION,
    zlib.CompressMethod.DEFLATED, 31, zlib.MemLevel.MEM_LEVEL_DEFAULT,
    zlib.CompressStrategy.COMPRESS_STRATEGY_DEFAULT_STRATEGY)
  try {
    if (await zip.deflate(stream, zlib.CompressFlushMode.FINISH) !== zlib.ReturnStatus.STREAM_END) {
      throw new Error('Cannot encode script')
    }
    const written = (await zip.getZStream()).totalOut ?? 0
    if (written < 18 || written > output.byteLength) {
      throw new Error('Invalid compressed script size')
    }
    return new util.Base64Helper().encodeToStringSync(new Uint8Array(output, 0, written))
  } finally {
    await zip.deflateEnd(stream)
  }
}

export async function decodeSyncScript(text: string): Promise<string> {
  const bytes = new util.Base64Helper().decodeSync(text.replace(/\s/g, ''))
  if (bytes.length < 18 || bytes[0] !== 31 || bytes[1] !== 139) {
    throw new Error('Invalid script encoding')
  }
  const size = new DataView(bytes.buffer as ArrayBuffer, bytes.byteOffset, bytes.byteLength).getUint32(bytes.length - 4, true)
  if (size > 64 * 1024 * 1024) {
    throw new Error('Script exceeds the download size limit')
  }
  const output = new ArrayBuffer(size + 1)
  const stream: zlib.ZStream = {
    nextIn: bytes.slice().buffer as ArrayBuffer, availableIn: bytes.length,
    nextOut: output, availableOut: output.byteLength
  }
  const zip = await zlib.createZip()
  await zip.inflateInit2(stream, 31)
  try {
    if (await zip.inflate(stream, zlib.CompressFlushMode.FINISH) !== zlib.ReturnStatus.STREAM_END ||
      (await zip.getZStream()).totalOut !== size) {
      throw new Error('Invalid compressed script')
    }
    return BackupCrypto.utf8Decode(new Uint8Array(output, 0, size))
  } finally {
    await zip.inflateEnd(stream)
  }
}
