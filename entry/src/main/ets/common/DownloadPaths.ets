import { fileIo, fileShare, fileUri } from '@kit.CoreFileKit'
import { AppSettings } from './Settings'

const USER_DIRECTORY_URI_PREFIX: string = 'file://docs/'

function pathForFile(path: string): string {
  return DownloadPaths.isUserFileUri(path) ? new fileUri.FileUri(path).path : path
}

export class DownloadPaths {
  static fileUri(path: string): string {
    if (path.startsWith('file://')) {
      return path
    }
    return fileUri.getUriFromPath(path)
  }

  static isUserFileUri(path: string): boolean {
    return path.startsWith(USER_DIRECTORY_URI_PREFIX)
  }

  // 激活用户下载目录的持久化读写授权；未设置用户目录时无需处理
  static async activateDownloadDir(): Promise<void> {
    const dir = AppSettings.getInstance().downloadDir
    if (dir === '') {
      return
    }
    const policy: fileShare.PolicyInfo = {
      uri: dir,
      operationMode: fileShare.OperationMode.READ_MODE | fileShare.OperationMode.WRITE_MODE
    }
    await fileShare.activatePermission([policy])
  }

  static filePath(path: string): string {
    return pathForFile(path)
  }

  // 计算下载目标路径；同名文件已存在时用数字序号 (1) (2) … 命名
  static async createTarget(fileName: string, fallbackDir: string): Promise<string> {
    const dir = AppSettings.getInstance().downloadDir
    const target = dir !== '' ? dir : fallbackDir
    if (dir !== '') {
      await DownloadPaths.activateDownloadDir()
    }
    const dirPath = target.endsWith('/') ? target.substring(0, target.length - 1) : target
    const isUri = DownloadPaths.isUserFileUri(dirPath)
    const dirFsPath = isUri ? new fileUri.FileUri(dirPath).path : dirPath
    const dot = fileName.lastIndexOf('.')
    const stem = dot > 0 ? fileName.substring(0, dot) : fileName
    const ext = dot > 0 ? fileName.substring(dot) : ''
    let candidate = fileName
    let counter = 1
    while (DownloadPaths.targetExists(dirFsPath, candidate)) {
      candidate = `${stem} (${counter})${ext}`
      counter++
    }
    return `${dirPath}/${isUri ? encodeURIComponent(candidate) : candidate}`
  }

  // 通过只读打开探测目标文件是否已存在；入参为解码后的文件系统路径
  private static targetExists(dirFsPath: string, name: string): boolean {
    try {
      const file = fileIo.openSync(`${dirFsPath}/${name}`, fileIo.OpenMode.READ_ONLY)
      fileIo.closeSync(file)
      return true
    } catch (error) {
      return false
    }
  }

  static exists(path: string): boolean {
    try {
      return fileIo.accessSync(pathForFile(path))
    } catch (error) {
      return false
    }
  }

  static delete(path: string): void {
    fileIo.unlinkSync(pathForFile(path))
  }
}
