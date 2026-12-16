// 下载完成落盘路径统一：用户设置目录（downloadDir）存在时把沙箱中转文件导出到该目录，
// 删除沙箱副本并返回目标路径；否则维持沙箱路径。引擎与 blob 下载共用。
import { fileIo, fileShare, fileUri } from '@kit.CoreFileKit'
import { AppSettings } from './Settings'

export class DownloadPaths {
  static fileUri(path: string): string {
    if (path.startsWith('file://')) {
      return path
    }
    return fileUri.getUriFromPath(path)
  }

  // sandboxPath：沙箱绝对路径。返回最终落盘路径（用户目录 URI 路径或原沙箱路径）。
  static async exportFromSandbox(sandboxPath: string): Promise<string> {
    const dir = AppSettings.getInstance().downloadDir
    if (dir === '' || sandboxPath === '') {
      return sandboxPath
    }
    try {
      const slash = sandboxPath.lastIndexOf('/')
      const name = slash >= 0 ? sandboxPath.substring(slash + 1) : ''
      if (name === '') {
        return sandboxPath
      }
      const dirUri = dir.endsWith('/') ? dir.substring(0, dir.length - 1) : dir
      const policy: fileShare.PolicyInfo = {
        uri: dir,
        operationMode: fileShare.OperationMode.READ_MODE | fileShare.OperationMode.WRITE_MODE
      }
      await fileShare.activatePermission([policy])
      let destUri = `${dirUri}/${name}`
      if (fileIo.accessSync(destUri)) {
        const dot = name.lastIndexOf('.')
        const suffix = `_${Date.now().toString(16)}`
        const conflictName = dot > 0
          ? `${name.substring(0, dot)}${suffix}${name.substring(dot)}`
          : `${name}${suffix}`
        destUri = `${dirUri}/${conflictName}`
      }
      const src = fileIo.openSync(sandboxPath, fileIo.OpenMode.READ_ONLY)
      let dst: fileIo.File | null = null
      try {
        dst = fileIo.openSync(destUri, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
        fileIo.copyFileSync(src.fd, dst.fd)
      } finally {
        fileIo.closeSync(src)
        if (dst !== null) {
          fileIo.closeSync(dst)
        }
      }
      if (!fileIo.accessSync(destUri)) {
        throw new Error('Exported download is not accessible')
      }
      fileIo.unlinkSync(sandboxPath)
      return destUri
    } catch (error) {
      console.error(`export download to user dir failed: ${JSON.stringify(error)}`)
      throw new Error(`Export download to selected directory failed: ${JSON.stringify(error)}`)
    }
  }
}
