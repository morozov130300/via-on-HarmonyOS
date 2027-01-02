const { test } = require('node:test')
const assert = require('node:assert/strict')
const { execFileSync, spawnSync } = require('node:child_process')
const { createHash } = require('node:crypto')
const fs = require('node:fs')
const os = require('node:os')
const path = require('node:path')

const script = fs.readFileSync(path.join(__dirname, 'public-sync.js'), 'utf8')
const fixture = 'test license\n'
const hash = createHash('sha256').update(fixture).digest('hex')

function git(cwd, ...args) {
  return execFileSync('git', args, { cwd, encoding: 'utf8', stdio: ['ignore', 'pipe', 'pipe'] }).trim()
}

test('public messages, filtered snapshots, license overlay and fail-closed behavior', () => {
  const root = fs.mkdtempSync(path.join(os.tmpdir(), 'public-sync-test-'))
  try {
    const remote = path.join(root, 'public.git')
    const repo = path.join(root, 'source')
    fs.mkdirSync(repo)
    git(root, 'init', '--bare', '--initial-branch=main', remote)
    git(repo, 'init', '--initial-branch=main')
    git(repo, 'config', 'user.name', 'Test')
    git(repo, 'config', 'user.email', 'test@example.invalid')
    fs.mkdirSync(path.join(repo, 'entry'))
    const write = (name, value) => {
      const file = path.join(repo, name)
      fs.mkdirSync(path.dirname(file), { recursive: true })
      fs.writeFileSync(file, value)
    }
    function commitFile(name, value, message) {
      write(name, value)
      git(repo, 'add', '.')
      git(repo, 'commit', '-m', message)
    }
    write('README.md', '# Project\n')
    write('entry/oh-package.json5', '{"license":"", "name":"test"}\n')
    write('LICENSE', fixture)
    const decompiledDirs = ['via_v7.5.0反编译产物', 'via_v7.6.1反编译产物', 'via_v7.6.1_cn反编译产物']
    for (const dir of decompiledDirs) {
      fs.mkdirSync(path.join(repo, dir, 'sources'), { recursive: true })
      write(`${dir}/sources/example.java`, 'decompiled source\n')
    }
    write('via_v7.5.0_cn.apk', 'original apk\n')
    write('via_v7.6.1_cn.apk', 'new original apk\n')
    write('.config/gh/config.yml', 'local gh config\n')
    write('.config/gh/hosts.yml', 'local gh host\n')
    write('.local/state/gh/device-id', 'local device id\n')
    write('.local/state/gh/refresh.lock', '')
    const signingPaths = [
      'build-profile.json5', 'signing/via.csr', 'signing/via.p12', 'signing/via侧载.cer',
      'signing/侧载Release.p7b', 'signing/material/fd/0/data', 'backup/Signing/material/ce/data',
      'backup/Uia-sideload.xml', 'backup/request.CSR', 'backup/store.P12', 'backup/store.pfx',
      'backup/cert.cer', 'backup/profile.p7b', 'backup/key.pem', 'backup/store.jks', 'backup/app.keystore'
    ]
    for (const file of signingPaths) write(file, 'fixture\n')
    const packages = [
      'build/outputs/default/Uia-default-unsigned.app', 'build/outputs/sideload/Uia-sideload-all-signed.app',
      'entry/build/default/outputs/default/entry-default-signed.hap', 'entry/build/sideload/outputs/default/app/entry-default.hap'
    ]
    const privateOutputs = [
      'artifacts/archive/main/77000040/build/outputs/default/old.app',
      'artifacts/archive/main/77000086/entry/build/sideload/outputs/default/old.hap',
      'build/outputs/release/old.app', 'entry/build/release/outputs/default/old.hap',
      'entry/build/default/cache/old.hap', 'build/outputs/default/pack.info',
      'entry/build/sideload/outputs/default/mapping/sourceMaps.map', 'build/outputs/sideload/symbol/release/app-symbol.zip'
    ]
    for (const file of [...packages, ...privateOutputs]) write(file, 'fixture\n')
    git(repo, 'add', '.')
    git(repo, 'commit', '-m', 'initial')
    git(repo, 'push', remote, 'main')
    fs.unlinkSync(path.join(repo, 'LICENSE'))
    const first = 'feat: 完善搜索与收藏\n\n1. 增加搜索建议\n2. 优化列表显示'
    commitFile('README.md', '# Project\n\nPrivate update.\n', first)
    const testScript = path.join(root, 'sync.js')
    fs.writeFileSync(testScript, script.replace(/fb981668c18a279e285fc4d83fba1e836cc84dd4daa73c9697d3cfd2d8aca6e0/, hash))
    const run = (target = remote, before = '') => spawnSync(process.execPath, [testScript], {
      cwd: repo, encoding: 'utf8', env: {
        ...process.env, PUBLIC_SYNC_REMOTE: target, PUBLIC_SYNC_SOURCE: 'main',
        PUBLIC_SYNC_BEFORE: before, GITHUB_REPOSITORY: 'example/internal'
      }
    })
    const publicMessage = () => git(remote, 'log', '-1', '--format=%B', 'main')
    const initial = run()
    assert.equal(initial.status, 0, initial.stderr)
    assert.match(git(remote, 'show', 'main:README.md'), /Private update\.[\s\S]*GPL-3\.0-or-later/)
    assert.equal(JSON.parse(git(remote, 'show', 'main:entry/oh-package.json5')).license, 'GPL-3.0-or-later')
    assert.equal(git(remote, 'show', 'main:LICENSE'), fixture.trim())
    assert.equal(publicMessage(), first)
    assert.deepEqual(git(remote, 'ls-tree', '-r', '--name-only', 'main', '--', 'build', 'entry/build', 'artifacts').split('\n'), packages.sort())
    for (const file of privateOutputs) assert.equal(git(repo, 'show', 'main:' + file), 'fixture')
    assert.equal(git(remote, 'ls-tree', '-r', '--name-only', 'main', '--', ...signingPaths), '')
    for (const file of signingPaths) assert.equal(fs.readFileSync(path.join(repo, file), 'utf8'), 'fixture\n')
    assert.equal(git(remote, 'ls-tree', '-r', '--name-only', 'main', '--', ...decompiledDirs, 'via_v7.5.0_cn.apk', 'via_v7.6.1_cn.apk', '.config/gh/config.yml', '.config/gh/hosts.yml', '.local/state/gh/device-id', '.local/state/gh/refresh.lock'), '')
    for (const dir of decompiledDirs) {
      assert.equal(fs.existsSync(path.join(repo, dir, 'sources', 'example.java')), true)
    }
    assert.equal(fs.existsSync(path.join(repo, 'via_v7.5.0_cn.apk')), true)
    assert.equal(fs.existsSync(path.join(repo, 'via_v7.6.1_cn.apk')), true)
    assert.equal(fs.existsSync(path.join(repo, '.config/gh/config.yml')), true)
    assert.equal(fs.existsSync(path.join(repo, '.config/gh/hosts.yml')), true)
    assert.equal(fs.existsSync(path.join(repo, '.local/state/gh/device-id')), true)
    assert.equal(fs.existsSync(path.join(repo, '.local/state/gh/refresh.lock')), true)
    const before = git(repo, 'rev-parse', 'main')
    const older = 'fix: 修复设置页返回手势'
    commitFile('settings.txt', '1', older)
    commitFile('signing/local.txt', '1', 'chore: 不应出现在公开日志中')
    const latest = 'feat(widget): 调整卡片尺寸\n\n支持四档尺寸'
    commitFile('widget.txt', '1', [
      latest, '同步自私有主仓库 ' + before.slice(0, 7), '原版反编译资料', 'private repository',
      '参考 ' + before, '更新 .env', 'example/internal#1', 'token=example',
      'API Key：example', '导入 test.p12', '路径 C:\\local\\test', '地址 192.0.2.1',
      '导入 test.csr', '备份 Uia-sideload.xml', 'keyAlias: example', 'keyPassword: example',
      'storePassword: example', 'UIA_SIDELOAD_KEYSTORE_PASSWORD', '-keyPwd example', '-keystorePwd example',
      'Co-authored-by: Test <test@example.invalid>', '[skip ci]', '保留多行说明'
    ].join('\n'))
    commitFile('.config/gh/hosts.yml', '2', 'chore: 更新本地配置')
    const batch = run(remote, before)
    assert.equal(batch.status, 0, batch.stderr)
    assert.equal(publicMessage(), latest + '\n保留多行说明\n\n' + older)
    const previous = git(remote, 'rev-parse', 'main')
    const privateBase = git(repo, 'rev-parse', 'main')
    commitFile('AGENTS.md', '1', 'docs: 修改规则')
    assert.equal(run(remote, privateBase).status, 0)
    assert.equal(git(remote, 'rev-parse', 'main'), previous)
    commitFile('widget.txt', '2', 'chore: 更新私有仓库\n\n不公开该段正文')
    assert.equal(run(remote, '0'.repeat(40)).status, 0)
    assert.equal(publicMessage(), 'chore(sync): 更新公开仓库内容')
    commitFile('widget.txt', '3', 'fix: 调整布局\n\n保留空行\n\n保留 $HOME 和 EOF')
    assert.equal(run(remote, previous).status, 0)
    assert.equal(publicMessage(), 'fix: 调整布局\n\n保留空行\n\n保留 $HOME 和 EOF')
    const parent = git(remote, 'rev-parse', 'main')
    assert.equal(run().status, 0)
    assert.equal(git(remote, 'rev-parse', 'main'), parent)
    write('entry/oh-package.json5', '{"license":"MIT"}\n')
    git(repo, 'add', '.')
    git(repo, 'commit', '-m', 'conflicting license')
    assert.notEqual(run().status, 0)
    assert.equal(git(remote, 'rev-parse', 'main'), parent)
    assert.notEqual(run(path.join(root, 'missing.git')).status, 0)
    write('LICENSE', 'different license\n')
    git(repo, 'add', '.')
    git(repo, 'commit', '-m', 'change license')
    git(repo, 'push', '--force', remote, 'main')
    const changed = git(remote, 'rev-parse', 'main')
    assert.notEqual(run().status, 0)
    assert.equal(git(remote, 'rev-parse', 'main'), changed)
    fs.unlinkSync(path.join(repo, 'LICENSE'))
    git(repo, 'add', '.')
    git(repo, 'commit', '-m', 'remove license')
    git(repo, 'push', remote, 'main')
    const missing = git(remote, 'rev-parse', 'main')
    assert.notEqual(run().status, 0)
    assert.equal(git(remote, 'rev-parse', 'main'), missing)
  } finally {
    fs.rmSync(root, { recursive: true, force: true })
  }
})
