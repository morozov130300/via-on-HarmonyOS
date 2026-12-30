import { fileIo } from '@kit.CoreFileKit'
import { util } from '@kit.ArkTS'

// STORE 模式保持平铺目录和条目顺序。每个条目带 CRC32。
export const BACKUP_SIZE_LIMIT: number = 64 * 1024 * 1024

class ZipEntry {
  name: string
  data: Uint8Array
  crc: number
  offset: number

  constructor(name: string, data: Uint8Array, crc: number, offset: number) {
    this.name = name
    this.data = data
    this.crc = crc
    this.offset = offset
  }
}

export class ZipStoreWriter {
  private entries: ZipEntry[] = []
  private length: number = 22
  private written: Uint8Array | null = null

  private static crcTable(): number[] {
    const table: number[] = []
    for (let n = 0; n < 256; n++) {
      let c = n
      for (let k = 0; k < 8; k++) {
        c = (c & 1) !== 0 ? (0xEDB88320 ^ (c >>> 1)) : (c >>> 1)
      }
      table.push(c >>> 0)
    }
    return table
  }

  private static crc32(data: Uint8Array): number {
    const table = ZipStoreWriter.crcTable()
    let crc = 0xFFFFFFFF
    for (let i = 0; i < data.length; i++) {
      crc = table[(crc ^ data[i]) & 0xFF] ^ (crc >>> 8)
    }
    return (crc ^ 0xFFFFFFFF) >>> 0
  }

  private static dosDateTime(now: Date): number[] {
    const year = Math.max(now.getFullYear(), 1980)
    const date = ((year - 1980) << 9) | ((now.getMonth() + 1) << 5) | now.getDate()
    const time = (now.getHours() << 11) | (now.getMinutes() << 5) | Math.floor(now.getSeconds() / 2)
    return [time & 0xFF, (time >> 8) & 0xFF, date & 0xFF, (date >> 8) & 0xFF]
  }

  private static u16(value: number): Uint8Array {
    return new Uint8Array([value & 0xFF, (value >> 8) & 0xFF])
  }

  private static u32(value: number): Uint8Array {
    return new Uint8Array([value & 0xFF, (value >> 8) & 0xFF, (value >> 16) & 0xFF, (value >>> 24) & 0xFF])
  }

  private static concat(parts: Uint8Array[]): Uint8Array {
    let size = 0
    for (let i = 0; i < parts.length; i++) {
      size += parts[i].length
    }
    const out = new Uint8Array(size)
    let offset = 0
    for (let i = 0; i < parts.length; i++) {
      out.set(parts[i], offset)
      offset += parts[i].length
    }
    return out
  }

  addText(name: string, text: string): void {
    this.addBytes(name, text === '' ? new Uint8Array(0) : new util.TextEncoder().encodeInto(text))
  }

  addBytes(name: string, data: Uint8Array): void {
    this.length += 76 + 2 * new util.TextEncoder().encodeInto(name).length + data.length
    if (this.length > BACKUP_SIZE_LIMIT || this.entries.length >= 65535) {
      throw new Error('Backup exceeds import limit')
    }
    this.entries.push(new ZipEntry(name, data, ZipStoreWriter.crc32(data), -1))
  }

  // 文件写入和嵌套打包共用完整 ZIP 字节序列。
  private serialize(): Uint8Array {
    this.ensureNotEmpty()
    const now = new Date()
    const localParts: Uint8Array[] = []
    const centralParts: Uint8Array[] = []
    let offset = 0
    for (let i = 0; i < this.entries.length; i++) {
      const entry = this.entries[i]
      entry.offset = offset
      const nameBytes = new util.TextEncoder().encodeInto(entry.name)
      const header = ZipStoreWriter.concat([
          ZipStoreWriter.u32(0x04034B50),
          ZipStoreWriter.u16(20),
          ZipStoreWriter.u16(0x0800),
          ZipStoreWriter.u16(0),
          new Uint8Array(ZipStoreWriter.dosDateTime(now)),
          ZipStoreWriter.u32(entry.crc),
          ZipStoreWriter.u32(entry.data.length),
          ZipStoreWriter.u32(entry.data.length),
          ZipStoreWriter.u16(nameBytes.length),
          ZipStoreWriter.u16(0),
          nameBytes
        ])
      localParts.push(header)
      localParts.push(entry.data)
      offset += header.length + entry.data.length
      centralParts.push(ZipStoreWriter.concat([
          ZipStoreWriter.u32(0x02014B50),
          ZipStoreWriter.u16(20),
          ZipStoreWriter.u16(20),
          ZipStoreWriter.u16(0x0800),
          ZipStoreWriter.u16(0),
          new Uint8Array(ZipStoreWriter.dosDateTime(now)),
          ZipStoreWriter.u32(entry.crc),
          ZipStoreWriter.u32(entry.data.length),
          ZipStoreWriter.u32(entry.data.length),
          ZipStoreWriter.u16(nameBytes.length),
          ZipStoreWriter.u16(0),
          ZipStoreWriter.u16(0),
          ZipStoreWriter.u16(0),
          ZipStoreWriter.u16(0),
          ZipStoreWriter.u32(0),
          ZipStoreWriter.u32(entry.offset),
          nameBytes
        ]))
      }
      let centralSize = 0
      for (let i = 0; i < centralParts.length; i++) {
        centralSize += centralParts[i].length
      }
      const eocd = ZipStoreWriter.concat([
        ZipStoreWriter.u32(0x06054B50),
        ZipStoreWriter.u16(0),
        ZipStoreWriter.u16(0),
        ZipStoreWriter.u16(this.entries.length),
        ZipStoreWriter.u16(this.entries.length),
        ZipStoreWriter.u32(centralSize),
        ZipStoreWriter.u32(offset),
        ZipStoreWriter.u16(0)
      ])
      const all: Uint8Array[] = []
      for (let i = 0; i < localParts.length; i++) {
        all.push(localParts[i])
      }
      for (let i = 0; i < centralParts.length; i++) {
        all.push(centralParts[i])
      }
      all.push(eocd)
      return ZipStoreWriter.concat(all)
  }

  toBytes(): Uint8Array {
    return this.serialize()
  }

  verifyFile(uri: string): void {
    const expected = this.written
    this.written = null
    if (expected === null) {
      throw new Error('No written archive')
    }
    const file = fileIo.openSync(uri, fileIo.OpenMode.READ_ONLY)
    try {
      if (fileIo.statSync(file.fd).size !== expected.length) {
        throw new Error('Incomplete backup')
      }
      const buffer = new Uint8Array(64 * 1024)
      let offset = 0
      while (offset < expected.length) {
        const n = fileIo.readSync(file.fd, buffer.buffer)
        if (n <= 0) {
          throw new Error('Short backup read')
        }
        for (let i = 0; i < n; i++) {
          if (buffer[i] !== expected[offset++]) {
            throw new Error('Backup content mismatch')
          }
        }
      }
    } finally {
      fileIo.closeSync(file)
    }
  }

  ensureNotEmpty(): void {
    if (!this.entries.some((entry: ZipEntry): boolean => entry.data.length > 0 && entry.name !== 'info.enc')) {
      throw new Error('No data to export')
    }
  }

  writeToFd(fd: number): number {
    const bytes = this.serialize()
    let writtenTotal = 0
    while (writtenTotal < bytes.length) {
      const part = writtenTotal === 0 ? bytes : bytes.slice(writtenTotal)
      const written = fileIo.writeSync(fd, part.buffer)
      if (written <= 0) {
        throw new Error('failed to write backup zip')
      }
      writtenTotal += written
    }
    this.written = bytes
    return writtenTotal
  }
}
