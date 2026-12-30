import { fileIo } from '@kit.CoreFileKit'
import { writeAtomicText } from './AtomicText'

export class RuleCache {
  private static base(filesDir: string, key: string): string {
    if (!key || /[\\/]/.test(key)) {
      throw new Error('Invalid subscription key')
    }
    return `${filesDir}/rulesubs/${key}`
  }

  static read(context: Context, key: string): string {
    return RuleCache.readFromDir(context.filesDir, key)
  }

  static readFromDir(filesDir: string, key: string): string {
    const base = RuleCache.base(filesDir, key)
    if (fileIo.accessSync(base + '.txt')) {
      return fileIo.readTextSync(base + '.txt')
    }
    const parts: string[] = []
    for (const suffix of ['.block', '.allow']) {
      if (fileIo.accessSync(base + suffix)) {
        const text = fileIo.readTextSync(base + suffix)
        if (text !== '') {
          parts.push(text)
        }
      }
    }
    return parts.join('\n')
  }

  static textPath(context: Context, key: string): string {
    return RuleCache.base(context.filesDir, key) + '.txt'
  }

  static write(context: Context, key: string, text: string): boolean {
    const path = RuleCache.textPath(context, key)
    const dir = `${context.filesDir}/rulesubs`
    if (!fileIo.accessSync(dir)) {
      fileIo.mkdirSync(dir)
    }
    if (fileIo.accessSync(path) && fileIo.readTextSync(path) === text) {
      return false
    }
    writeAtomicText(path, text)
    return true
  }

  static remove(context: Context, key: string): void {
    const base = RuleCache.base(context.filesDir, key)
    for (const suffix of ['.block', '.allow', '.txt']) {
      if (fileIo.accessSync(base + suffix)) {
        fileIo.unlinkSync(base + suffix)
      }
    }
  }
}
