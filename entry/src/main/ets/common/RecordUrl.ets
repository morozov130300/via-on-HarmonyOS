export function hostOf(url: string): string {
  const withoutScheme = url.replace(/^https?:\/\//, '')
  const slash = withoutScheme.indexOf('/')
  return slash < 0 ? withoutScheme : withoutScheme.substring(0, slash)
}

export function faviconUrl(url: string): string {
  const host = hostOf(url)
  if (host === '') {
    return ''
  }
  return `https://${host}/favicon.ico`
}
