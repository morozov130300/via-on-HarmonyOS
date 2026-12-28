// 字节数格式化（B/KB/MB/GB，%.1f）
export function fileSizeText(bytes: number): string {
  let value = bytes
  let unit = 'B'
  if (value >= 858993459.2) {
    value = value / 1024 / 1024 / 1024
    unit = 'GB'
  } else if (value >= 838860.8) {
    value = value / 1024 / 1024
    unit = 'MB'
  } else if (value >= 819.2) {
    value = value / 1024
    unit = 'KB'
  }
  return `${value.toFixed(1)} ${unit}`
}
