import { fileIo } from '@kit.CoreFileKit'
import { common, Want } from '@kit.AbilityKit'
import { zlib } from '@kit.BasicServicesKit'
import { image } from '@kit.ImageKit'
import { util } from '@kit.ArkTS'

// 皮肤条目：name = 皮肤目录名（默认项为空字符串），mtime = 目录最后修改时间
export class SkinEntry {
  name: string
  mtime: number

  constructor(name: string, mtime: number) {
    this.name = name
    this.mtime = mtime
  }
}

// 皮肤仓库（skins 目录，皮肤 = 含 ic_*.png 的目录，按修改时间倒序）
// 列出 skins 下所有目录，按 lastModified 降序
// 导入大小上限为 12MB，图标从皮肤目录直接按 ic_*.png 读取。
@ObservedV2
export class SkinStore {
  private static instance: SkinStore | null = null
  // 当前生效的皮肤目录名：应用启动时按设置快照一次，选择新皮肤后需重启才生效
  private activeSkin: string = ''
  @Trace revision: number = 0
  private icons: util.LRUCache<string, image.PixelMap> = new util.LRUCache<string, image.PixelMap>(32)
  private missing: Set<string> = new Set<string>()
  private pending: Map<string, Promise<image.PixelMap | undefined>> = new Map()
  private queue: Promise<void> = Promise.resolve()

  private constructor() {
  }

  static getInstance(): SkinStore {
    if (SkinStore.instance === null) {
      SkinStore.instance = new SkinStore()
    }
    return SkinStore.instance
  }

  // 冷启动加载当前皮肤（空串 = 默认皮肤）
  loadSkin(name: string): void {
    if (this.activeSkin !== name) {
      this.activeSkin = name
      this.invalidate()
    }
  }

  private invalidate(): void {
    this.icons.clear()
    this.missing.clear()
    this.pending.clear()
    this.revision++
  }

  // skins 根目录（外部私有目录不可用时回退 filesDir）
  dir(context: common.Context): string {
    return `${context.filesDir}/skins`
  }

  ensureDir(context: common.Context): void {
    const dir = this.dir(context)
    if (!fileIo.accessSync(dir)) {
      fileIo.mkdirSync(dir, true)
    }
  }

  // 目录按 mtime 降序
  list(context: common.Context): SkinEntry[] {
    const result: SkinEntry[] = []
    const dir = this.dir(context)
    try {
      if (!fileIo.accessSync(dir)) {
        return result
      }
      const names = fileIo.listFileSync(dir)
      for (const name of names) {
        // 隐藏内部临时目录（导入中的解压目录与备份目录）
        if (name.startsWith('.')) {
          continue
        }
        const path = `${dir}/${name}`
        try {
          const stat = fileIo.statSync(path)
          if (stat.isDirectory()) {
            result.push(new SkinEntry(name, stat.mtime))
          }
        } catch (error) {
          // Skip inaccessible entries.
        }
      }
    } catch (error) {
      return result
    }
    result.sort((a: SkinEntry, b: SkinEntry) => {
      if (a.mtime === b.mtime) {
        return 0
      }
      return a.mtime > b.mtime ? -1 : 1
    })
    return result
  }

  private removeTree(path: string): boolean {
    try {
      const stat = fileIo.statSync(path)
      if (stat.isDirectory()) {
        const names = fileIo.listFileSync(path)
        for (const name of names) {
          if (!this.removeTree(`${path}/${name}`)) {
            return false
          }
        }
        fileIo.rmdirSync(path)
      } else {
        fileIo.unlinkSync(path)
      }
      return true
    } catch (error) {
      return false
    }
  }

  // 皮肤目录绝对路径
  skinPath(context: common.Context, name: string): string {
    return `${this.dir(context)}/${name}`
  }

  private options(source: image.ImageSource): image.DecodingOptions {
    const size = source.getImageInfoSync().size
    const side = Math.min(size.width, size.height)
    const target = Math.min(side, 96)
    return {
      desiredRegion: {
        x: Math.floor((size.width - side) / 2),
        y: Math.floor((size.height - side) / 2),
        size: { width: side, height: side }
      },
      desiredSize: { width: target, height: target },
      cropAndScaleStrategy: image.CropAndScaleStrategy.CROP_FIRST
    }
  }

  private decode(path: string, sync: boolean): image.PixelMap | Promise<image.PixelMap> | undefined {
    let source: image.ImageSource | undefined = undefined
    try {
      source = image.createImageSource(path)
      const options = this.options(source)
      if (sync) {
        const bitmap = source.createPixelMapSync(options)
        source.release()
        return bitmap
      }
      const decoder = source
      return decoder.createPixelMap(options).finally((): void => {
        decoder.release()
      })
    } catch {
      source?.release()
      return undefined
    }
  }

  // 列表首帧可以同步取图，其他请求串行解码并共享同名任务。
  icon(context: common.Context, name: string, sync: boolean): image.PixelMap | Promise<image.PixelMap | undefined> | undefined {
    if (this.activeSkin === '' || !name.startsWith('ic_') || this.missing.has(name)) {
      return undefined
    }
    const cached = this.icons.get(name)
    if (cached !== undefined) {
      return cached
    }
    const path = `${this.skinPath(context, this.activeSkin)}/${name}.png`
    if (sync) {
      const bitmap = this.decode(path, true) as image.PixelMap | undefined
      if (bitmap !== undefined) {
        this.icons.put(name, bitmap)
      } else {
        this.missing.add(name)
      }
      return bitmap
    }
    const existing = this.pending.get(name)
    if (existing !== undefined) {
      return existing
    }
    const revision = this.revision
    const task = this.queue.then(async (): Promise<image.PixelMap | undefined> => {
      if (revision !== this.revision) {
        return undefined
      }
      let bitmap: image.PixelMap | undefined = undefined
      try {
        bitmap = this.icons.get(name) ?? await this.decode(path, false)
      } catch {
        // 损坏或不支持的位图按缺失处理。
      }
      if (revision !== this.revision) {
        return undefined
      }
      this.pending.delete(name)
      bitmap = this.icons.get(name) ?? bitmap
      if (bitmap === undefined) {
        this.missing.add(name)
      } else {
        this.missing.delete(name)
        this.icons.put(name, bitmap)
      }
      return bitmap
    })
    this.pending.set(name, task)
    this.queue = task.then((): void => {})
    return task
  }

  // 导入皮肤（zip ≤ 12MB，解压到 skins/<去扩展名文件名>）
  // 返回 null = 失败（toast u.E7「加载皮肤失败」），否则返回新皮肤名
  importFromUri(context: common.Context, uri: string): Promise<string | null> {
    return new Promise<string | null>((resolve) => {
      const cleanUri = uri.split('?')[0].split('#')[0]
      let name = cleanUri.substring(cleanUri.lastIndexOf('/') + 1)
      try {
        name = decodeURIComponent(name)
      } catch (error) {
        // 保留原样
      }
      // 取显示名，扩展名在末 5 字符内则去掉
      const dot = name.lastIndexOf('.')
      if (dot >= 0 && dot >= name.length - 5) {
        name = name.substring(0, dot)
      }
      if (name === '') {
        resolve(null)
        return
      }
      this.ensureDir(context)
      let srcFile: fileIo.File | null = null
      let tempZip = ''
      try {
        const srcStat = fileIo.statSync(uri)
        // > 12MB 直接失败
        if (srcStat.size > 12582912) {
          resolve(null)
          return
        }
        srcFile = fileIo.openSync(uri, fileIo.OpenMode.READ_ONLY)
        tempZip = `${context.cacheDir}/skin_import_${Date.now()}.zip`
        fileIo.copyFileSync(srcFile.fd, tempZip)
      } catch (error) {
        if (srcFile !== null) {
          try {
            fileIo.closeSync(srcFile)
          } catch (closeError) {
            // 忽略
          }
        }
        resolve(null)
        return
      }
      try {
        if (srcFile !== null) {
          fileIo.closeSync(srcFile)
        }
      } catch (error) {
        // 忽略
      }
      const importDir = `${this.dir(context)}/.skin_import_${Date.now()}`
      const destDir = this.skinPath(context, name)
      // decompressFile 要求输出目录已存在，否则直接解压失败
      try {
        fileIo.mkdirSync(importDir, true)
      } catch (error) {
        try {
          fileIo.unlinkSync(tempZip)
        } catch (cleanupError) {
          // 忽略临时文件清理失败
        }
        resolve(null)
        return
      }
      zlib.decompressFile(tempZip, importDir).then(() => {
        try {
          fileIo.unlinkSync(tempZip)
        } catch (error) {
          // Ignore temporary archive cleanup failures.
        }
        const backupDir = `${this.dir(context)}/.skin_backup_${Date.now()}`
        let hasBackup = false
        try {
          if (fileIo.accessSync(destDir)) {
            fileIo.renameSync(destDir, backupDir)
            hasBackup = true
          }
          fileIo.renameSync(importDir, destDir)
          if (name === this.activeSkin) {
            this.invalidate()
          }
          if (hasBackup) {
            this.removeTree(backupDir)
          }
          resolve(name)
        } catch (error) {
          if (hasBackup) {
            try {
              fileIo.renameSync(backupDir, destDir)
            } catch (restoreError) {
              // Preserve the backup when restoration fails.
            }
          }
          this.removeTree(importDir)
          resolve(null)
        }
      }).catch(() => {
        try {
          fileIo.unlinkSync(tempZip)
        } catch (error) {
          // Ignore temporary archive cleanup failures.
        }
        this.removeTree(importDir)
        resolve(null)
      })
    })
  }

  // 递归删除皮肤目录
  remove(context: common.Context, name: string): boolean {
    if (name === '') {
      return false
    }
    const removed = this.removeTree(this.skinPath(context, name))
    if (removed && name === this.activeSkin) {
      this.invalidate()
    }
    return removed
  }

  restartApp(context: common.UIAbilityContext): void {
    const want: Want = {
      bundleName: context.abilityInfo.bundleName,
      abilityName: context.abilityInfo.name
    }
    context.getApplicationContext().restartApp(want)
  }
}
