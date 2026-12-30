import { relationalStore } from '@kit.ArkData'
import { fileIo as fs, fileUri } from '@kit.CoreFileKit'

function validName(name: string): boolean {
  return name !== '' && name !== '.' && name !== '..' && !/[\\/\x00]/.test(name)
}

function asset(path: string): relationalStore.Asset {
  const stat = fs.statSync(path)
  if (!stat.isFile() || stat.size === 0) {
    throw new Error('Invalid cloud attachment')
  }
  return {
    name: path.substring(path.lastIndexOf('/') + 1),
    uri: fileUri.getUriFromPath(path), path: path, size: String(stat.size),
    createTime: String(stat.ctime * 1000), modifyTime: String(stat.mtime * 1000)
  }
}

export function favoriteAsset(root: string, icon: string): relationalStore.Asset | null {
  const path = icon.replace(/^file:\/\//, '')
  if (!path.startsWith(root + '/icon/') && !path.startsWith(root + '/favicons/')) {
    return null
  }
  if (!validName(path.substring(root.length + 1).split('/').slice(1).join('/')) || !fs.accessSync(path)) {
    return null
  }
  return asset(path)
}

export function settingAssets(root: string, key: string, value: Object): relationalStore.Assets {
  if (typeof value !== 'string' || !value) {
    return []
  }
  if (key === 'homeBgImage' || key === 'homeLogoImage') {
    if (!value.startsWith(root + '/home/') || !validName(value.substring(root.length + 6))) {
      throw new Error('Invalid home attachment')
    }
    return [asset(value)]
  }
  if (key === 'uifont' && validName(value)) {
    return [asset(root + '/fonts/' + value)]
  }
  if (key === 'skin' && validName(value)) {
    const dir = root + '/skins/' + value
    const names = fs.listFileSync(dir).filter((name: string): boolean => validName(name) && /\.png$/i.test(name))
    if (names.length === 0) {
      throw new Error('Missing skin files')
    }
    return names.sort().map((name: string): relationalStore.Asset => asset(dir + '/' + name))
  }
  if (key === 'ruleSubscriptions') {
    const files: relationalStore.Assets = []
    const subs = JSON.parse(value) as Record<string, Object>[]
    for (const sub of subs) {
      const id = sub['key']
      if (typeof id !== 'string' || !validName(id)) {
        throw new Error('Invalid rule subscription')
      }
      for (const suffix of ['.txt', '.block', '.allow']) {
        const path = root + '/rulesubs/' + id + suffix
        if (fs.accessSync(path) && fs.statSync(path).size > 0) {
          files.push(asset(path))
          if (suffix === '.txt') {
            break
          }
        }
      }
    }
    return files
  }
  return []
}

export function localSetting(root: string, key: string, value: Object,
  files: relationalStore.Assets, expected: number): Object {
  if (files.length !== expected) {
    throw new Error('Cloud attachments incomplete')
  }
  let result = value
  for (const item of files) {
    if (!validName(item.name) || !item.path.startsWith(root + '/') || item.path.includes('/../') ||
      item.status === relationalStore.AssetStatus.ASSET_ABNORMAL || !fs.accessSync(item.path) ||
      String(fs.statSync(item.path).size) !== item.size) {
      throw new Error('Cloud attachment unavailable')
    }
    let dir = ''
    if (key === 'homeLogoImage' || key === 'homeBgImage') {
      dir = root + '/home'
      result = dir + '/' + item.name
    } else if (key === 'uifont' && value === item.name) {
      dir = root + '/fonts'
    } else if (key === 'skin' && typeof value === 'string' && validName(value) && /\.png$/i.test(item.name)) {
      dir = root + '/skins/' + value
    } else if (key === 'ruleSubscriptions' && /\.(txt|block|allow)$/.test(item.name)) {
      dir = root + '/rulesubs'
    } else {
      throw new Error('Unexpected attachment')
    }
    const dest = dir + '/' + item.name
    if (dest !== item.path) {
      if (!fs.accessSync(dir)) {
        fs.mkdirSync(dir, true)
      }
      fs.copyFileSync(item.path, dest)
    }
  }
  return result
}
