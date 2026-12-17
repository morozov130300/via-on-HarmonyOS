// 下载完成落盘路径统一：用户设置目录（downloadDir）存在时把沙箱中转文件导出到该目录，
// 删除沙箱副本并返回目标路径；否则维持沙箱路径。引擎与 blob 下载共用。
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

function encodedName(path: string): string {
  return encodeURIComponent(decodedName(path))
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

  static name(path: string): string {
    return decodedName(path)
  }

  static filePath(path: string): string {
    return pathForFile(path)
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

  static async exportFromSandbox(sandboxPath: string): Promise<string> {
    const dir = AppSettings.getInstance().downloadDir
    if (dir === '' || sandboxPath === '') {
      return sandboxPath
    }
    try {
      const name = decodedName(sandboxPath)
      if (name === '') {
        return sandboxPath
      }
      const policy: fileShare.PolicyInfo = {
        uri: dir,
        operationMode: fileShare.OperationMode.READ_MODE | fileShare.OperationMode.WRITE_MODE
      }
      await fileShare.activatePermission([policy])
      const source = fileIo.openSync(sandboxPath, fileIo.OpenMode.READ_ONLY)
      let destination: fileIo.File | null = null
      let destinationUri = ''
      try {
        let candidate = name
        let attempt = 0
        while (attempt < 1000) {
          const options = new fileIo.Options()
          options.mode = fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.EXCL
          try {
            destinationUri = `${dir}${dir.endsWith('/') ? '' : '/'}${encodeURIComponent(candidate)}`
            destination = fileIo.openSync(destinationUri, options.mode)
            break
          } catch (error) {
            attempt++
            const dot = name.lastIndexOf('.')
            const stem = dot > 0 ? name.substring(0, dot) : name
            const extension = dot > 0 ? name.substring(dot) : ''
            candidate = `${stem} (${attempt})${extension}`
          }
        }
        if (destination === null) {
          throw new Error('Unable to create a unique file in selected directory')
        }
        const buffer = new ArrayBuffer(1024 * 1024)
        let bytesRead = 0
        while ((bytesRead = fileIo.readSync(source.fd, buffer)) > 0) {
          const chunk = bytesRead === buffer.byteLength ? buffer : buffer.slice(0, bytesRead)
          writeAll(destination.fd, chunk)
        }
      } finally {
        fileIo.closeSync(source)
        if (destination !== null) {
          fileIo.closeSync(destination)
        }
      }
      if (!this.exists(destinationUri)) {
        throw new Error('Exported download is not accessible')
      }
      fileIo.unlinkSync(sandboxPath)
      return destinationUri
    } catch (error) {
      console.error(`export download to user dir failed: ${JSON.stringify(error)}`)
      throw new Error(`Export download to selected directory failed: ${JSON.stringify(error)}`)
    }
  }
}
