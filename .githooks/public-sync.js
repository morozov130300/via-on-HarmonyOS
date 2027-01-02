// Synchronize the private tree with the public license overlay.
const { execFileSync, spawnSync } = require('child_process')
const { createHash } = require('crypto')
const fs = require('fs')
const os = require('os')
const path = require('path')

const LICENSE_HASH = 'fb981668c18a279e285fc4d83fba1e836cc84dd4daa73c9697d3cfd2d8aca6e0'
const LICENSE_NOTICE = '本项目采用 GPL-3.0-or-later 许可证，详见 [LICENSE](LICENSE)。第三方内容仍受其各自的权利和许可证约束。'
const sensitiveExact = ['.env', 'AGENTS.md', 'build-profile.json5', 'local.properties', '.github/workflows/public-sync.yml']
const sensitiveDirs = ['signing/', '.config/gh/', '.local/state/gh/', 'artifacts/archive/']
const publicPackage = /^(?:build\/outputs\/(?:default|sideload)|entry\/build\/(?:default|sideload)\/outputs)\/.+\.(?:hap|app)$/
const signingFile = /\.(?:p12|pfx|p7b|cer|csr|pem|keystore|jks)\b|\buia-sideload\.xml\b/i
const sensitivePathPatterns = [
  /^via_v\d+(?:\.\d+)*(?:_[^/]+)?(?:反编译产物\/|\.apk$)/,
  signingFile
]
const remote = process.env.PUBLIC_SYNC_REMOTE || 'public'
const source = process.env.PUBLIC_SYNC_SOURCE || 'main'
const fallbackMessage = 'chore(sync): 更新公开仓库内容'

function isSensitivePath(file) {
  // 构建目录只公开两个在用产品的安装包，符号表、映射和清单保留在私仓。
  if (/^(?:entry\/)?build\//.test(file) && !publicPackage.test(file)) return true
  const normalized = '/' + file.replace(/\\/g, '/').toLowerCase()
  return sensitiveExact.includes(file) || sensitiveDirs.some(dir => normalized.includes('/' + dir)) ||
    sensitivePathPatterns.some(pattern => pattern.test(file))
}

// 复用敏感路径清单，另外排除提交描述中的来源、联系方式、凭据和 CI 控制指令。
const sensitiveNames = [...sensitiveExact, ...sensitiveDirs, process.env.GITHUB_REPOSITORY]
  .filter(Boolean).map(name => name.toLowerCase())
const sensitiveLinePatterns = [
  /反编译|原版|私有(?:主)?仓|私仓|私库|内网|private[\s_-]*repo|decompil|via_v[\d.]+\S*\.apk/i,
  /(?:https?|ssh|git):\/\/|git@|[\w.+-]+@[\w.-]+\.\w+|\b(?:\d{1,3}\.){3}\d{1,3}\b/i,
  /(?:[a-z]:|\/(?:home|users|root))\//i,
  signingFile,
  /(?:storePassword|keyPassword|keyAlias|keystorePwd|keyPwd|UIA_SIDELOAD_KEY\w*)\b/i,
  /\b(?:[a-f\d]{12,64}|(?=[a-f\d]*[a-f])[a-f\d]{7,11})\b/i,
  /(?:api[\s_-]?key|token|password|passwd|secret|credential|authorization|cookie|密钥|口令|密码|令牌)["']?\s*[:=]/i,
  /bearer\s+\S+|gh[pousr]_|github_pat_|sk-[\w-]{12,}/i,
  /^\s*(?:merge (?:pull request|branch|remote-tracking branch)|(?:co-authored-by|signed-off-by|reviewed-by|change-id|skip-checks):)/i,
  /\[(?:skip ci|ci skip|no ci|skip actions|actions skip)\]/i
]

function isPrivateLine(line) {
  const text = line.normalize('NFKC').replace(/\\/g, '/').toLowerCase()
  return sensitiveNames.some(name => text.includes(name)) || sensitiveLinePatterns.some(pattern => pattern.test(text))
}

function git(args, options = {}) {
  return execFileSync('git', args, { maxBuffer: 1 << 28, ...options })
}

function blob(commit, file) {
  return git(['show', `${commit}:${file}`])
}

function publicMessage(commit) {
  const paths = git(['diff-tree', '--root', '--diff-merges=first-parent', '--no-commit-id',
    '--no-renames', '-r', '-z', '--name-only', commit]).toString('utf8').split('\0')
  if (!paths.some(file => file && !isSensitivePath(file))) return ''

  const message = git(['log', '-1', '--format=%B', commit]).toString('utf8').trim()
  if (!message || /-----BEGIN .*PRIVATE KEY-----/i.test(message)) return ''
  const [title, ...lines] = message.split(/\r\n?|\n/)
  // 标题涉敏时连同正文跳过，避免将失去上下文的内容拼到其他提交下。
  if (isPrivateLine(title)) return ''
  const body = lines.filter(line => !isPrivateLine(line)).join('\n').trim()
  return body ? title + '\n\n' + body : title
}

function syncMessage(head) {
  const before = process.env.PUBLIC_SYNC_BEFORE
  let commits = [head]
  // 仅展开有明确起点的正常推送。手动同步、建分支或重写历史时不追溯旧提交。
  if (/^[a-f0-9]{40}$/.test(before) && !/^0+$/.test(before) &&
      spawnSync('git', ['merge-base', '--is-ancestor', before, head]).status === 0) {
    commits = git(['rev-list', '--topo-order', before + '..' + head]).toString().trim().split('\n').filter(Boolean)
  }
  const messages = commits.map(publicMessage).filter(Boolean)
  return (messages.join('\n\n') || fallbackMessage) + '\n'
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
  const drop = files.filter(isSensitivePath)
  if (drop.length) git(['update-index', '--force-remove', '-z', '--stdin'], { env, input: drop.join('\0') + '\0' })
  installBlob(env, 'LICENSE', license)
  installBlob(env, 'README.md', readme.replace(/\s*$/, '') + '\n\n## 许可证\n\n' + LICENSE_NOTICE + '\n')
  installBlob(env, 'entry/oh-package.json5', updatedPackage)
  const tree = git(['write-tree'], { env }).toString().trim()
  const parentTree = git(['rev-parse', `${parent}^{tree}`]).toString().trim()
  if (tree === parentTree) {
    console.log('[public-sync] 公开内容无变化，跳过')
  } else {
    const msg = syncMessage(sourceCommit)
    const commit = git(['commit-tree', tree, '-p', parent], { input: msg }).toString().trim()
    git(['push', remote, `${commit}:refs/heads/main`], { stdio: 'inherit' })
    console.log(`[public-sync] 已推送 ${commit.slice(0, 7)} 到 public/main（剔除 ${drop.length} 个敏感文件）`)
  }
} finally {
  fs.rmSync(temp, { recursive: true, force: true })
}
