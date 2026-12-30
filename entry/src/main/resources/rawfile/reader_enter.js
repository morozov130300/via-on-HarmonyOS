(function () {
  if (!document.body || !document.head || document.readyState === 'loading' || typeof Readability !== 'function') {
    return false
  }
  if (document.querySelector('.uia-reader-body')) {
    return true
  }

  try {
    localStorage.removeItem('__uia_reader_enabled__')
  } catch (error) {
    // Storage can be unavailable for the current document.
  }

  const article = new Readability(document.cloneNode(true), {
    classesToPreserve: ['caption', 'emoji', 'hidden', 'invisible', 'sr-only', 'visually-hidden',
      'visuallyhidden', 'wp-caption', 'wp-caption-text', 'wp-smiley'],
    keepIds: false
  }).parse()
  if (!article || !article.content) {
    return false
  }

  const links = Array.from(document.links)
  const chapterLinks = Array.from(document.querySelectorAll('a[href], a[data-url]'))
  function findLink(candidates, matches, allowDataUrl) {
    return candidates.find(link => {
      const url = link.getAttribute('href') || (allowDataUrl && link.dataset.url)
      return url && url !== '#' && !/^javascript:/i.test(url) && matches(link)
    })
  }
  const previous = findLink(chapterLinks, link => /上一章|上一篇|上一页|navigation-prev/.test(link.outerHTML), true)
  const next = findLink(chapterLinks, link => /下一章|下一篇|下一页|navigation-next/.test(link.outerHTML), true)
  const contents = findLink(links, link => {
    const label = link.innerText.trim()
    return label.length <= 10 && label.includes('目录')
  }, false)

  function addLink(container, label, link, continueReading) {
    if (!link) {
      return
    }
    if (container.childNodes.length > 0) {
      container.append(' | ')
    }
    const action = document.createElement('a')
    action.href = link.getAttribute('href') || link.dataset.url
    action.textContent = label
    if (continueReading) {
      action.addEventListener('click', () => {
        try {
          localStorage.setItem('__uia_reader_enabled__', '2')
        } catch (error) {
          // Navigation still works when storage is unavailable.
        }
      })
    }
    container.append(action)
  }

  const overlay = document.createElement('div')
  overlay.className = 'uia-reader-body via-reader-body'
  const page = document.createElement('div')
  const header = document.createElement('div')
  header.className = 'uia-reader-header via-reader-header'
  const title = document.createElement('h1')
  title.textContent = article.title || ''
  const metadata = document.createElement('div')
  metadata.textContent = location.host
  header.append(title, metadata)

  const content = document.createElement('div')
  content.className = 'uia-reader-content via-reader-content'
  content.innerHTML = article.content
  for (const container of [metadata, document.createElement('p')]) {
    addLink(container, '目录', contents, false)
    addLink(container, '上一页', previous, true)
    addLink(container, '下一页', next, true)
    if (container !== metadata && container.childNodes.length > 0) {
      container.style.textAlign = 'center'
      content.append(container)
    }
  }
  content.append(document.createElement('br'))
  page.append(header, content)
  overlay.append(page)
  overlay.addEventListener('touchmove', event => event.stopPropagation())
  document.body.prepend(overlay)

  const saved = 'uia-reader-data'
  document.body.setAttribute(saved, document.body.style.overflow)
  document.body.style.overflow = 'hidden'
  const viewport = document.querySelector('meta[name="viewport"]')
  if (viewport) {
    if (viewport.hasAttribute('content')) {
      viewport.setAttribute(saved, viewport.getAttribute('content'))
    } else {
      viewport.setAttribute('data-uia-reader-viewport', '')
    }
    viewport.setAttribute('content', 'width=device-width')
  }
  return true
})()
