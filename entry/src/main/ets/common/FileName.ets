export function pdfBaseName(path: string): string {
  const index = path.lastIndexOf('/')
  if (index >= 0 && index < path.length - 1) {
    return path.substring(index + 1)
  }
  return path
}

function decodeSegment(name: string): string {
  try {
    return decodeURIComponent(name)
  } catch (error) {
    return name
  }
}

// 已保存路径没有斜杠时，整个字符串就是文件名。
export function decodedName(path: string): string {
  return decodeSegment(path.substring(path.lastIndexOf('/') + 1))
}

// URL 仅取查询串之前、最后一个斜杠之后的部分。没有斜杠时返回空串。
function urlFileSegment(url: string): string {
  const queryStart = url.indexOf('?')
  const base = queryStart >= 0 ? url.substring(0, queryStart) : url
  const slash = base.lastIndexOf('/')
  return slash >= 0 ? base.substring(slash + 1) : ''
}

function safeFileName(segment: string, limit: number): string {
  const name = segment.replace(/[\\/:*?"<>|]/g, '_')
  return name.length > limit ? name.substring(name.length - limit) : name
}

export function downloadNameFromUrl(url: string): string {
  const name = safeFileName(decodeSegment(urlFileSegment(url)), 100)
  return name === '' ? `download_${Date.now()}` : name
}

export function imageNameFromUrl(url: string): string {
  const name = safeFileName(urlFileSegment(url), 60)
  return name === '' ? `img_${Date.now()}` : name
}
