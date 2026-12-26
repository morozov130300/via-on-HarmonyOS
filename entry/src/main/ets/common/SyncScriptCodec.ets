import { zlib } from '@kit.BasicServicesKit'
import { util } from '@kit.ArkTS'

export async function encodeSyncScript(text: string): Promise<string> {
  const bytes = new util.TextEncoder().encodeInto(text)
  const zip = await zlib.createZip()
  const output = new ArrayBuffer(await zip.compressBound(bytes.length) + 32)
  const stream: zlib.ZStream = {
    nextIn: bytes.buffer as ArrayBuffer, availableIn: bytes.length,
    nextOut: output, availableOut: output.byteLength
  }
  await zip.deflateInit2(stream, zlib.CompressLevel.COMPRESS_LEVEL_DEFAULT_COMPRESSION,
    zlib.CompressMethod.DEFLATED, 31, zlib.MemLevel.MEM_LEVEL_DEFAULT,
    zlib.CompressStrategy.COMPRESS_STRATEGY_DEFAULT_STRATEGY)
  try {
    if (await zip.deflate(stream, zlib.CompressFlushMode.FINISH) !== zlib.ReturnStatus.STREAM_END) {
      throw new Error('Cannot encode script')
    }
    return new util.Base64Helper().encodeToStringSync(new Uint8Array(output, 0, stream.totalOut ?? 0))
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
      stream.totalOut !== size) {
      throw new Error('Invalid compressed script')
    }
    return new util.TextDecoder('utf-8').decodeToString(new Uint8Array(output, 0, size)).trim()
  } finally {
    await zip.inflateEnd(stream)
  }
}
