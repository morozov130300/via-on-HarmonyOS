import { relationalStore } from '@kit.ArkData'
import { fileIo as fs, fileUri, hash } from '@kit.CoreFileKit'

function validName(name: string): boolean {
  return name !== '' && name !== '.' && name !== '..' && !/[\\/\x00]/.test(name)
}

// 分布式目录只存放同步副本。复制成功后才替换目标，读取方始终使用完整的本地文件。
function copyVerified(source: string, target: string, size: number): void {
  if (source === target) {
    return
  }
  const dir = target.substring(0, target.lastIndexOf('/'))
  if (!fs.accessSync(dir)) {
    fs.mkdirSync(dir, true)
  }
  const temp = target + '.next'
  try {
    fs.copyFileSync(source, temp)
    if (fs.statSync(temp).size !== size) {
      throw new Error('Incomplete attachment copy')
    }
    fs.renameSync(temp, target)
  } finally {
    if (fs.accessSync(temp)) {
      fs.unlinkSync(temp)
    }
  }
}

function asset(root: string, source: string): relationalStore.Asset {
  const local = fs.statSync(source)
  if (!local.isFile() || local.size === 0 || !source.startsWith(root + '/')) {
    throw new Error('Invalid cloud attachment')
  }
  return {
    name: source.substring(source.lastIndexOf('/') + 1), uri: fileUri.getUriFromPath(source), path: source,
    size: String(local.size), createTime: String(local.ctime * 1000), modifyTime: String(local.mtime * 1000)
  }
}

// 文件按内容分目录。准备上传不会覆盖尚待恢复的同名云端文件。
export async function uploadFile(context: Context, file: relationalStore.Asset, digest: string): Promise<relationalStore.Asset> {
  const dir = context.distributedFilesDir
  if (!dir || !file.path.startsWith(context.filesDir + '/') || !validName(file.name)) {
    throw new Error('Invalid local attachment')
  }
  const path = dir + '/uia/' + digest + file.path.substring(context.filesDir.length)
  if (!fs.accessSync(path) || await hash.hash(path, 'sha256') !== digest) {
    copyVerified(file.path, path, Number(file.size))
    if (await hash.hash(path, 'sha256') !== digest) {
      throw new Error('Attachment changed')
    }
  }
  return asset(dir, path)
}

export class FileRestore {
  private previous: Map<string, string> = new Map<string, string>()

  protect(path: string, dir: string): void {
    if (this.previous.has(path)) {
      return
    }
    let copy = ''
    if (fs.accessSync(path)) {
      copy = dir + '/restore_previous_' + this.previous.size
      fs.copyFileSync(path, copy)
    }
    this.previous.set(path, copy)
  }

  rollback(): void {
    this.previous.forEach((copy: string, path: string) => {
      if (copy !== '') {
        fs.copyFileSync(copy, path)
      } else if (fs.accessSync(path)) {
        fs.unlinkSync(path)
      }
    })
  }

  async replace(source: relationalStore.Asset, dest: string, dir: string, digest: string): Promise<void> {
    if (fs.accessSync(dest) && await hash.hash(dest, 'sha256') === digest) {
      return
    }
    this.protect(dest, dir)
    copyVerified(source.path, dest, fs.statSync(source.path).size)
    if (await hash.hash(dest, 'sha256') !== digest) {
      throw new Error('Attachment verification failed')
    }
  }
}

export function favoriteAsset(root: string, icon: string): relationalStore.Asset | null {
  const path = icon.replace(/^file:\/\//, '')
  if (!path.startsWith(root + '/icon/') && !path.startsWith(root + '/favicons/')) {
    return null
  }
  if (!validName(path.substring(root.length + 1).split('/').slice(1).join('/')) || !fs.accessSync(path)) {
    throw new Error('Cloud favorite attachment missing')
  }
  return asset(root, path)
}

export async function verifiedAssetHash(item: relationalStore.Asset, remote: boolean,
  base: string, suffix: string): Promise<string> {
  if (!validName(item.name) || (item.status !== undefined && item.status !== relationalStore.AssetStatus.ASSET_NORMAL) ||
    (remote && (!item.path.startsWith(base + '/') || !item.path.endsWith(suffix) || item.path.includes('/../')))) {
    throw new Error('Invalid attachment')
  }
  const stat = fs.statSync(item.path)
  const declared = Number(item.size)
  if (!stat.isFile() || stat.size <= 0 || (declared !== 0 && stat.size !== declared)) {
    throw new Error('Invalid attachment size')
  }
  const digest = await hash.hash(item.path, 'sha256')
  // 云端回读可能返回大小 0。仅在路径中的内容摘要与实测字节一致时接受缺失的大小。
  const addressed = remote && item.path === base + '/' + digest + suffix
  if (!addressed && (declared === 0 || (remote && item.path !== base + suffix))) {
    throw new Error('Attachment verification failed')
  }
  return digest
}

export function settingAssets(root: string, key: string, value: Object): relationalStore.Assets {
  if (typeof value !== 'string' || !value) {
    return []
  }
  if (key === 'homeBgImage' || key === 'homeLogoImage') {
    if (!value.startsWith(root + '/home/') || !validName(value.substring(root.length + 6))) {
      throw new Error('Invalid home attachment')
    }
    return [asset(root, value)]
  }
  if ((key === 'uifont' || key === 'skin') && !validName(value)) {
    throw new Error('Invalid cloud file name')
  }
  if (key === 'uifont') {
    return [asset(root, root + '/fonts/' + value)]
  }
  if (key === 'skin') {
    const dir = root + '/skins/' + value
    const names = fs.listFileSync(dir).filter((name: string): boolean => validName(name) && /\.png$/i.test(name))
    if (names.length === 0) {
      throw new Error('Missing skin files')
    }
    return names.sort().map((name: string): relationalStore.Asset => asset(root, dir + '/' + name))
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
          files.push(asset(root, path))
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

export function fileDestinations(root: string, key: string, value: Object,
  files: relationalStore.Assets, expected: number): string[] {
  const image = key === 'homeLogoImage' || key === 'homeBgImage'
  if (files.length !== expected || ((image || key === 'uifont' || key === 'skin') && value !== '' && expected === 0)) {
    throw new Error('Cloud attachments incomplete')
  }
  const targets: string[] = []
  for (const item of files) {
    let dir = ''
    if (image && value === item.name && expected === 1) {
      dir = root + '/home'
    } else if (key === 'icon' && typeof value === 'string' && expected === 1 &&
      (value === 'file://' + root + '/icon/' + item.name || value === 'file://' + root + '/favicons/' + item.name)) {
      dir = value.substring(7, value.lastIndexOf('/'))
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
    if (!validName(item.name) || targets.includes(dest)) {
      throw new Error('Cloud attachment unavailable')
    }
    targets.push(dest)
  }
  return targets
}
