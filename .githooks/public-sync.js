// Synchronize the private tree with the public license overlay.
const { execFileSync } = require('child_process')
const { createHash } = require('crypto')
const fs = require('fs')
const os = require('os')
const path = require('path')

const LICENSE_HASH = 'fb981668c18a279e285fc4d83fba1e836cc84dd4daa73c9697d3cfd2d8aca6e0'
const LICENSE_NOTICE = '本项目采用 GPL-3.0-or-later 许可证，详见 [LICENSE](LICENSE)。第三方内容仍受其各自的权利和许可证约束。'
const sensitiveExact = ['.env', 'AGENTS.md', 'build-profile.json5', 'local.properties', '.github/workflows/public-sync.yml']
const sensitiveDirs = ['signing/', '.config/gh/', '.local/state/gh/']
const sensitivePathPatterns = [/^via_v\d+(?:\.\d+)*(?:_[^/]+)?(?:反编译产物\/|\.apk$)/]
const remote = process.env.PUBLIC_SYNC_REMOTE || 'public'
const source = process.env.PUBLIC_SYNC_SOURCE || 'main'

function git(args, options = {}) {
  return execFileSync('git', args, { maxBuffer: 1 << 28, ...options })
}

function blob(commit, file) {
  return git(['show', `${commit}:${file}`])
}

function installBlob(indexEnv, file, content) {
  const hash = git(['hash-object', '-w', '--stdin'], { input: content }).toString().trim()
  git(['update-index', '--add', '--cacheinfo', `100644,${hash},${file}`], { env: indexEnv })
}

const temp = fs.mkdtempSync(path.join(os.tmpdir(), 'public-sync-'))
try {
  // Fetch must succeed: never build from a stale or missing public parent.
  git(['fetch', '--no-tags', remote, 'main'])
  const parent = git(['rev-parse', 'FETCH_HEAD^{commit}']).toString().trim()
  const sourceCommit = git(['rev-parse', `${source}^{commit}`]).toString().trim()
  const license = blob(parent, 'LICENSE')
  if (createHash('sha256').update(license).digest('hex') !== LICENSE_HASH) {
    throw new Error('Public LICENSE is missing or differs from the expected GPL-3.0 text')
  }

  const readme = blob(sourceCommit, 'README.md').toString('utf8')
  if (!readme.trim() || /^#{1,6}\s*(许可证|license|licen[cs]ing)\s*$/im.test(readme) || /GPL-3\.0/i.test(readme)) {
    throw new Error('Private README has an empty or conflicting license declaration')
  }
  const packageText = blob(sourceCommit, 'entry/oh-package.json5').toString('utf8')
  let pkg
  try { pkg = JSON.parse(packageText) } catch (_) {
    throw new Error('entry/oh-package.json5 must be valid JSON for safe license overlay')
  }
  if (!pkg || Array.isArray(pkg) || typeof pkg !== 'object' ||
      !Object.prototype.hasOwnProperty.call(pkg, 'license') ||
      !['', 'GPL-3.0-or-later'].includes(pkg.license)) {
    throw new Error('Unexpected package license field')
  }
  const matches = [...packageText.matchAll(/"license"\s*:\s*"(?:[^"\\]|\\.)*"/g)]
  if (matches.length !== 1) throw new Error('Ambiguous package license field')
  const updatedPackage = packageText.replace(matches[0][0], '"license": "GPL-3.0-or-later"')
  if (JSON.parse(updatedPackage).license !== 'GPL-3.0-or-later') throw new Error('License overlay failed')

  const env = { ...process.env, GIT_INDEX_FILE: path.join(temp, 'index') }
  git(['read-tree', sourceCommit], { env })
  const files = git(['ls-tree', '-r', '-z', '--name-only', sourceCommit]).toString('utf8').split('\0').filter(Boolean)
  const drop = files.filter(p => sensitiveExact.includes(p) || sensitiveDirs.some(d => p.startsWith(d)) || sensitivePathPatterns.some(pattern => pattern.test(p)))
  if (drop.length) git(['update-index', '--force-remove', '-z', '--stdin'], { env, input: drop.join('\0') + '\0' })
  installBlob(env, 'LICENSE', license)
  installBlob(env, 'README.md', readme.replace(/\s*$/, '') + '\n\n## 许可证\n\n' + LICENSE_NOTICE + '\n')
  installBlob(env, 'entry/oh-package.json5', updatedPackage)
  const tree = git(['write-tree'], { env }).toString().trim()
  const parentTree = git(['rev-parse', `${parent}^{tree}`]).toString().trim()
  if (tree === parentTree) {
    console.log('[public-sync] 公开内容无变化，跳过')
  } else {
    const msg = 'chore(sync): 更新公开仓库内容\n'
    const commit = git(['commit-tree', tree, '-p', parent], { input: msg }).toString().trim()
    git(['push', remote, `${commit}:refs/heads/main`], { stdio: 'inherit' })
    console.log(`[public-sync] 已推送 ${commit.slice(0, 7)} 到 public/main（剔除 ${drop.length} 个敏感文件）`)
  }
} finally {
  fs.rmSync(temp, { recursive: true, force: true })
}
