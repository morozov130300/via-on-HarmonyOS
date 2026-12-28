(function () {
  if (document.querySelector('.uia-reader-body')) {
    return 3
  }
  if (typeof isProbablyReaderable !== 'function') {
    return 0
  }
  const title = (document.title || '').slice(0, 50)
  const minContentLength = /[\u4e01-\u9fa4]/.test(title) ? 50 : 140
  const readable = isProbablyReaderable(document, { minScore: 20, minContentLength })
  try {
    const continuation = localStorage.getItem('__uia_reader_enabled__')
    if (continuation && continuation !== 'null') {
      if (readable) {
        return 5
      }
      if (continuation === '2') {
        localStorage.setItem('__uia_reader_enabled__', '1')
      } else {
        localStorage.removeItem('__uia_reader_enabled__')
      }
    }
  } catch (error) {
    // Readability checks also work without storage.
  }
  return readable ? 1 : 0
})()
