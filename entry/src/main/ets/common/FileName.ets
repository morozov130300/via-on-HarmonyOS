// 路径以斜杠结尾时保留完整路径。
export function baseNameOrPath(path: string): string {
  const index = path.lastIndexOf('/')
  if (index >= 0 && index < path.length - 1) {
    return path.substring(index + 1)
  }
  return path
}

// 不替换加号，遇到无效编码时保留原文。
export function decodeUriPart(text: string): string {
  try {
    return decodeURIComponent(text)
  } catch (error) {
    return text
  }
}

export function fileUriPath(uri: string): string {
  return decodeUriPart(uri.substring('file://'.length))
}

// 已保存路径没有斜杠时，整个字符串就是文件名。
export function decodedName(path: string): string {
  return decodeUriPart(path.substring(path.lastIndexOf('/') + 1))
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
  const name = safeFileName(decodeUriPart(urlFileSegment(url)), 100)
  return name === '' ? `download_${Date.now()}` : name
}

export function imageNameFromUrl(url: string): string {
  const name = safeFileName(urlFileSegment(url), 60)
  return name === '' ? `img_${Date.now()}` : name
}
