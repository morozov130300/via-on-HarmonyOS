import { fileIo as fs } from '@kit.CoreFileKit'
import { BackupCrypto } from './BackupCrypto'

export function writeAtomicText(path: string, text: string): void {
  const temporary = `${path}.next`
  try {
    const file = fs.openSync(temporary, fs.OpenMode.READ_WRITE | fs.OpenMode.CREATE | fs.OpenMode.TRUNC)
    try {
      const bytes = BackupCrypto.utf8Encode(text)
      if (fs.writeSync(file.fd, bytes.buffer) !== bytes.byteLength) {
        throw new Error('Incomplete file write')
      }
      fs.fsyncSync(file.fd)
    } finally {
      fs.closeSync(file)
    }
    fs.renameSync(temporary, path)
  } finally {
    if (fs.accessSync(temporary)) {
      fs.unlinkSync(temporary)
    }
  }
}
