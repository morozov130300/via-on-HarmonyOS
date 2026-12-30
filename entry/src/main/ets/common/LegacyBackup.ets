import { BackupCrypto } from './BackupCrypto'
import { ParsedBookmarkTree, ParsedBookmarkFolder, ParsedBookmarkItem } from './BookmarkHtml'

function rows(text: string): Record<string, Object>[] {
  if (text === '') {
    return []
  }
  const values = text.startsWith('[') ? JSON.parse(text) as Object[] :
    text.split('\n').filter((line: string): boolean => line.trim() !== '')
      .map((line: string): Object => JSON.parse(line) as Object)
  return values.map((value: Object): Record<string, Object> => {
    if (typeof value !== 'object' || value === null || Array.isArray(value)) {
      throw new Error('Invalid backup row')
    }
    return value as Record<string, Object>
  })
}

function parseFolders(text: string): ParsedBookmarkTree {
  const tree = new ParsedBookmarkTree()
  const folders = new Map<string, string>()
  for (const row of rows(text)) {
    if (typeof row['title'] !== 'string' || typeof row['url'] !== 'string' || row['url'] === '') {
      throw new Error('Invalid bookmark')
    }
    const created = Number(row['created_at']) || Math.floor(Date.now() / 1000)
    const updated = Number(row['updated_at']) || created
    const ordering = Number(row['order']) || 0
    let parent = ''
    const path = typeof row['folder'] === 'string' ? row['folder'] as string : ''
    for (const title of path.replace(/\\\//g, '\u0000').split('/')) {
      if (title === '') {
        continue
      }
      const identity = parent + '/' + title
      let id = folders.get(identity)
      if (id === undefined) {
        id = 'f' + (folders.size + 1)
        const folder = new ParsedBookmarkFolder(id, parent, folders.size, created, updated)
        folder.title = title.replace(/\u0000/g, '/')
        folders.set(identity, id)
        tree.folders.push(folder)
      }
      parent = id
    }
    const item = new ParsedBookmarkItem('b' + tree.bookmarks.length, parent, ordering, created, updated)
    item.title = row['title'] as string
    item.url = row['url'] as string
    tree.bookmarks.push(item)
  }
  return tree
}

// 将七个独立的兼容字段转换为与 ZIP 相同的逻辑记录。
export class LegacyBackup {
  tree: ParsedBookmarkTree = new ParsedBookmarkTree()
  favorites: string = ''
  settings: string = ''
  files: Record<string, string> = {}

  private append(kind: string, row: Record<string, Object>): void {
    if (Object.keys(row).length === 0) {
      return
    }
    const record: Record<string, Object> = {}
    record[kind] = row
    this.settings += JSON.stringify(record) + '\n'
  }

  static decode(source: Record<string, Object>): LegacyBackup {
    const result = new LegacyBackup()
    let next = 0
    const scriptFile = (code: string): string => {
      const path = 'script-' + next++ + '.txt'
      result.files[path] = code
      return path
    }
    for (const key of ['bookmark', 'favorite', 'settings', 'adrules', 'other', 'kvdata', 'conf']) {
      const encoded = source[key]
      if (typeof encoded !== 'string' || encoded.trim() === '' || encoded === 'null') {
        continue
      }
      const text = BackupCrypto.utf8Decode(BackupCrypto.base64Decode(encoded)).trim()
      if (text === '') {
        continue
      }
      if (key === 'bookmark') {
        result.tree = parseFolders(text)
      } else if (key === 'favorite') {
        result.favorites = rows(text).map((row: Record<string, Object>): string => JSON.stringify(row)).join('\n')
      } else if (key === 'adrules') {
        const rules = JSON.parse(text) as Record<string, Object>
        if (typeof rules['custom'] === 'string' && rules['custom'] !== '') {
          result.files['filters-custom.txt'] = rules['custom'] as string
        }
        const subscriptions = rules['subscribed']
        if (subscriptions !== undefined) {
          for (const row of rows(typeof subscriptions === 'string' ? subscriptions.trim() : JSON.stringify(subscriptions))) {
            row['enabled'] = row['enabled'] ?? true
            result.append('filters', row)
          }
        }
      } else if (key === 'other') {
        for (const script of rows(text)) {
          const code = script['codeV2'] ?? script['code']
          if (typeof code === 'string' && code !== '') {
            const copy: Record<string, Object> = {}
            for (const key of ['scriptId', 'url', 'enabled', 'name']) {
              copy[key] = script[key]
            }
            copy['path'] = scriptFile(code)
            result.append('script', copy)
          } else if (typeof script['url'] === 'string') {
            result.append('script', script)
          } else {
            for (const url of Object.keys(script)) {
              if (typeof script[url] === 'string') {
                const rec: Record<string, Object> = {}
                rec['url'] = url
                rec['path'] = scriptFile(script[url] as string)
                result.append('script', rec)
              }
            }
          }
        }
      } else {
        for (const row of rows(text)) {
          result.append(key === 'kvdata' ? 'settingsData' : key === 'conf' ? 'siteConf' : 'settings', row)
        }
      }
    }
    return result
  }
}
