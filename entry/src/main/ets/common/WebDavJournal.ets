import { fileIo as fs } from '@kit.CoreFileKit'
import { AppContextHolder } from './Reader'
import { BackupCrypto } from './BackupCrypto'

export interface SyncTextOperation {
  id: string
  original: string
  target: string
  before: string
  confirmed: boolean
  upload: boolean
}

export interface SyncTextState {
  local: string
  remote: string
  operation: SyncTextOperation | null
}

export class WebDavJournal {
  readonly key: string
  private path: string

  private constructor(key: string, path: string) {
    this.key = key
    this.path = path
  }

  static async open(identity: string): Promise<WebDavJournal> {
    const context = AppContextHolder.getContext()
    if (context === null) {
      throw new Error('application context unavailable')
    }
    const key = await BackupCrypto.md5Hex(identity)
    return new WebDavJournal(key, `${context.filesDir}/webdav_sync_${key}.json`)
  }

  read(): SyncTextState {
    if (!fs.accessSync(this.path)) {
      return { local: '', remote: '', operation: null }
    }
    const state = JSON.parse(fs.readTextSync(this.path)) as SyncTextState
    if (typeof state.local !== 'string' || typeof state.remote !== 'string' ||
      (state.operation !== null && (typeof state.operation.id !== 'string' ||
        typeof state.operation.original !== 'string' || typeof state.operation.target !== 'string' ||
        typeof state.operation.before !== 'string' || typeof state.operation.confirmed !== 'boolean' ||
        typeof state.operation.upload !== 'boolean'))) {
      throw new Error('Invalid sync state')
    }
    return state
  }

  write(state: SyncTextState): void {
    const temporary = `${this.path}.next`
    try {
      const file = fs.openSync(temporary, fs.OpenMode.READ_WRITE | fs.OpenMode.CREATE | fs.OpenMode.TRUNC)
      try {
        fs.writeSync(file.fd, JSON.stringify(state))
        fs.fsyncSync(file.fd)
      } finally {
        fs.closeSync(file)
      }
      fs.renameSync(temporary, this.path)
    } finally {
      if (fs.accessSync(temporary)) {
        fs.unlinkSync(temporary)
      }
    }
  }
}
