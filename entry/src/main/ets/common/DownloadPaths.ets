// 下载任务直接写入用户选择的目录；未选择时写入应用下载目录。
import { fileIo, fileShare, fileUri } from '@kit.CoreFileKit'
import { AppSettings } from './Settings'

const USER_DIRECTORY_URI_PREFIX: string = 'file://docs/'

function decodedName(path: string): string {
  const slash = path.lastIndexOf('/')
  const name = slash >= 0 ? path.substring(slash + 1) : path
  try {
    return decodeURIComponent(name)
  } catch (error) {
    return name
  }
}

function pathForFile(path: string): string {
  return DownloadPaths.isUserFileUri(path) ? new fileUri.FileUri(path).path : path
}

function writeAll(fd: number, data: ArrayBuffer): void {
  let offset = 0
  while (offset < data.byteLength) {
    const written = fileIo.writeSync(fd, data, { offset: offset, length: data.byteLength - offset })
    if (written <= 0) {
      throw new Error('Incomplete download export write')
    }
    offset += written
  }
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

  static filePath(path: string): string {
    return pathForFile(path)
  }

  // 解码路径末段文件名
  static decodedName(path: string): string {
    return decodedName(path)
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

  static rename(path: string, newName: string): string {
    const source = pathForFile(path)
    const slash = source.lastIndexOf('/')
    if (slash < 0) {
      throw new Error('Download path has no parent directory')
    }
    const newPath = `${source.substring(0, slash + 1)}${newName}`
    fileIo.renameSync(source, newPath)
    if (DownloadPaths.isUserFileUri(path)) {
      return `${path.substring(0, path.lastIndexOf('/') + 1)}${encodeURIComponent(newName)}`
    }
    return newPath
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

  // 将沙箱内已完成的文件导出到用户选择的目录；无用户目录时原样返回沙箱路径
  static async exportFromSandbox(sandboxPath: string): Promise<string> {
    const dir = AppSettings.getInstance().downloadDir
    if (dir === '') {
      return sandboxPath
    }
    const name = decodedName(sandboxPath)
    if (name === '') {
      return sandboxPath
    }
    const policy: fileShare.PolicyInfo = {
      uri: dir,
      operationMode: fileShare.OperationMode.READ_MODE | fileShare.OperationMode.WRITE_MODE
    }
    await fileShare.activatePermission([policy])
    const dirPath = dir.endsWith('/') ? dir.substring(0, dir.length - 1) : dir
    let candidate = name
    const dot = candidate.lastIndexOf('.')
    const stem = dot > 0 ? candidate.substring(0, dot) : candidate
    const ext = dot > 0 ? candidate.substring(dot) : ''
    let counter = 1
    try {
      const existing = new Set<string>(fileIo.listFileSync(dirPath))
      while (existing.has(candidate)) {
        candidate = `${stem} (${counter})${ext}`
        counter++
      }
    } catch (error) {
      // 无法列目录时保持原名，openSync 会再次尝试创建
    }
    const destinationPath = `${dirPath}/${candidate}`
    const source = fileIo.openSync(sandboxPath, fileIo.OpenMode.READ_ONLY)
    const destination = fileIo.openSync(destinationPath, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE)
    const buffer = new ArrayBuffer(1024 * 1024)
    let bytesRead = 0
    while ((bytesRead = fileIo.readSync(source.fd, buffer)) > 0) {
      const chunk = bytesRead === buffer.byteLength ? buffer : buffer.slice(0, bytesRead)
      writeAll(destination.fd, chunk)
    }
    fileIo.closeSync(source)
    fileIo.closeSync(destination)
    if (!DownloadPaths.exists(destinationPath)) {
      throw new Error('Exported download is not accessible')
    }
    fileIo.unlinkSync(sandboxPath)
    return destinationPath
  }
}
