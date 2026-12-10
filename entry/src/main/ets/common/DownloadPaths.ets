// 下载完成落盘路径统一：用户设置目录（downloadDir）存在时把沙箱中转文件导出到该目录，
// 删除沙箱副本、返回目标路径；否则维持沙箱路径。引擎与 blob 下载共用（对齐原版 downloaddir 单副本语义）。
import { fileIo } from '@kit.CoreFileKit'
import { AppSettings } from './Settings'

export class DownloadPaths {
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
      const destUri = dir.endsWith('/') ? `${dir}${name}` : `${dir}/${name}`
      const src = fileIo.openSync(sandboxPath, fileIo.OpenMode.READ_ONLY)
      const dst = fileIo.openSync(destUri, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
      fileIo.copyFileSync(src.fd, dst.fd)
      fileIo.closeSync(src)
      fileIo.closeSync(dst)
      fileIo.unlinkSync(sandboxPath)
      return destUri
    } catch (error) {
      console.error('export download to user dir failed')
      return sandboxPath
    }
  }
}
