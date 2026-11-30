const fs = require('fs');
const read = p => fs.readFileSync(p, 'utf8');

// 我们的字符串资源：zh(base) 与 en
function loadStrings(p){ const t={}; for (const x of read(p).matchAll(/"name": *"([^"]+)",\s*"value": *"((?:[^"\\]|\\.)*)"/g)) t[x[1]] = x[2].replace(/\\'/g,"'").replace(/\\"/g,'"'); return t; }
const zhStr = loadStrings('D:/Uia/entry/src/main/resources/base/element/string.json');
const zhToKey = {}; for (const [k,v] of Object.entries(zhStr)) if (!(v in zhToKey)) zhToKey[v] = k;

// 当前索引的既有路由（按 zh 文案 → {route, params, descZh}）
const cur = read('D:/Uia/entry/src/main/ets/common/SettingsSearchIndex.ets');
const routeByZh = {};
for (const m of cur.matchAll(/new SettingsIndexEntry\(([^)]+)\)/g)) {
  const arg = m[1];
  const parts = []; let d = 0, q = false, cu = '';
  for (const ch of arg) {
    if (ch === "'" ) q = !q;
    if (ch === '(' ) d++;
    if (ch === ')' ) d--;
    if (ch === ',' && d === 0 && !q) { parts.push(cu.trim()); cu=''; } else cu += ch;
  }
  parts.push(cu.trim());
  const label = parts[0], route = (parts[1]||'').replace(/'/g,''), desc = parts[2]||'', params = parts[3]||'';
  let zh = null;
  const km = label.match(/\$r\('app\.string\.(\w+)'\)/);
  if (km) zh = zhStr[km[1]];
  else { const lm = label.match(/^'(.*)'$/); if (lm) zh = lm[1]; }
  if (zh) routeByZh[zh] = { route, params: params.replace(/^'|"$/g,'') };
}

// 解析 dump：组 → {crumbs, entries}
const dump = read('D:/Uia/.tmp/index_resolved.txt');
const groups = [];
for (const block of dump.match(/### [\w/.]+[\s\S]*?(?=\n### |\n*$)/g) || []) {
  const name = block.match(/### ([\w/.]+)/)[1];
  const crumbsZh = (block.match(/crumbs: (.*)\n/) || ['',''])[1].trim();
  const crumbs = crumbsZh === '' ? [] : crumbsZh.split(' > ').map(s => s.split('/')[0]);
  const entries = [];
  for (const m of block.matchAll(/  - id=(.*)\n/g)) {
    const line = m[1];
    const seg = line.split(' | ');
    let uniq = null, tid = seg[0];
    if (/, /.test(seg[0])) { uniq = seg[0].split(', ')[0]; tid = seg[0].split(', ')[1]; }
    const title = (seg[1] || ' / ').split(' / ');
    const kwRaw = (seg[2] || '').replace(/^kw: /, '');
    const kws = kwRaw === '' ? [] : kwRaw.split(', ');
    entries.push({ uniq, tid, zh: title[0], en: title[1] || title[0], kws, raw: line });
  }
  groups.push({ name, crumbs, entries });
}

// 组 → 默认路由 & 特殊参数
const GROUP_ROUTE = {
  'hb/b4.e4': 'settingsGeneral', 'hb/u.k3': 'syncPage', 'nb/n.h3': 'syncPage',
  'hb/w7.s3': 'uaPage', 'y7/d.j3': 'settingsAdBlock', 'y7/t0.F3': 'ruleSub',
  'jb/y4.l3': 'siteSettings', 'jb/k5.t3': 'fontSettings', 'jb/v5.r3': 'uaException',
  'jb/r0.q3': 'desktopMode', 'jb/n1.r3': 'imageSetting', 'jb/y1.q3': 'jsSetting',
  'jb/i0.h3': 'cookiesSetting', 'jb/u3.h3': 'popupSetting', 'jb/i.q3': 'adBlockException',
  'jb/e0.q3': 'permissionPage', 'jb/f3.q3': 'permissionPage', 'jb/j2.q3': 'permissionPage',
  'jb/t.q3': 'permissionPage', 'jb/u2.q3': 'permissionPage', 'jb/q3.q3': 'permissionPage',
  'jb/z5.g3': 'permissionPage', 'jb/c1.q3': 'permissionPage',
  'va/e1.r3': 'settingsGeneral', 'hb/o4.m3': 'settingsNight', 'hb/o5.l3': 'settingsReader',
  'hb/l7.p3': 'toolbarCustom', 'g8/s.r3': 'menuCustom', 'g8/w.i3': 'longPressCustom',
  'hb/b6.k3': 'settingsSearch', 'hb/i6.q3': 'settingsSearchToolbar', 'y8/o.j3': 'aiProviders',
  'hb/v4.o3': 'settingsGesture', 'hb/c8.g3': 'settingsGesture', 'b9/q.t3': 'settingsCustom',
  'c9/t.h3': 'settingsCustom', 'c9/u.Z2': 'settingsCustom', 'c9/h.h3': 'settingsCustom',
  'c9/k.Z2': 'settingsCustom', 'c9/x.b3': 'settingsCustom', 'hb/y4.g3': 'settingsPrivacy',
  'hb/z.i3': 'settingsAdvanced', 'oa/f1.b4': 'settingsScript', 'hb/b2.i3': 'settingsExperimental',
  'hb/d.i3': 'settingsAbout', 'hb/n0.q3': 'settingsExperimental'
};
// 组附加 params
const GROUP_PARAMS = {
  'hb/u.k3': '\'{"syncMode":0}\'', 'nb/n.h3': '\'{"syncMode":1}\'',
  'c9/t.h3': '\'{"section":"logo"}\'', 'c9/u.Z2': '\'{"section":"search"}\'',
  'c9/h.h3': '\'{"section":"bg"}\'', 'c9/k.Z2': '\'{"section":"fav"}\'',
  'c9/x.b3': '\'{"section":"adv"}\''
};
// 组面包屑
const GROUP_CRUMBS = {};
for (const g of groups) GROUP_CRUMBS[g.name] = g.crumbs;

// 已知条目的路由覆盖（与现有索引保持一致）
const OVERRIDES = {
  '同步': 'syncPage', '浏览器标识': 'uaPage', '广告拦截': 'settingsAdBlock', '网站设定': 'siteSettings',
  '夜间模式': 'settingsNight', '阅读模式': 'settingsReader', '工具栏设置': 'toolbarCustom',
  '定制菜单': 'menuCustom', '定制长按菜单': 'longPressCustom', '语言': 'settingsGeneral',
  '主页': 'settingsGeneral', '搜索设置': 'settingsSearch', 'AI 设置': 'aiSettings',
  '字体': 'fontPage', '操作设定': 'settingsGesture', '所有网站': 'siteAll',
  '字体大小': 'fontSettings', '电脑模式': 'desktopMode', '图像': 'imageSetting',
  'JavaScript': 'jsSetting', 'Cookies': 'cookiesSetting', '弹出式窗口': 'popupSetting',
  '剪贴板': 'permissionPage', '打开应用': 'permissionPage', '位置信息': 'permissionPage',
  '摄像头': 'permissionPage', '麦克风': 'permissionPage', '页面重定向': 'permissionPage',
  '振动': 'permissionPage', '返回不重载': 'permissionPage',
  '自定义阅读模式 CSS': 'readerCss', '自定义 CSS': 'homeCss', '规则订阅': 'ruleSub',
  '忽略 SSL 证书警告': 'sslWhitelist', '键盘快捷键': 'keyboardShortcuts',
  'AI 服务提供商': 'aiProviders', 'AI 提示词': 'aiPrompts', '搜索引擎': 'settingsSearch',
  '搜索建议': 'settingsSearch', '搜索工具栏': 'settingsSearchToolbar', '皮肤': 'skinPage',
  '开源许可协议': 'licensePage', '启用内建规则': 'settingsAdBlock', '自定义规则': 'rules'
};
// permissionPage 的 kind 参数
const GROUP_FIX = { 'jb/y4.l3': { '广告拦截': 'adBlockException' } };
const KINDS = { '剪贴板': 'clipboard', '打开应用': 'openapp', '位置信息': 'geo', '摄像头': 'camera',
  '麦克风': 'mic', '页面重定向': 'redirect', '振动': 'vibrate', '返回不重载': 'backreload' };
// AI 组特殊
const AI_ROUTE = { 'AI 服务提供商': 'aiProviders', 'AI 提示词': 'aiPrompts' };

function esc(s){ return s.replace(/\\/g,'\\\\').replace(/'/g,"\\'"); }
function labelExpr(zh, en){
  const key = zhToKey[zh];
  if (key) return `$r('app.string.${key}')`;
  return `'${esc(zh && zh !== '?' && !zh.startsWith('<missing') ? zh : (en || zh))}'`;
}
function crumbExpr(zh){
  const key = zhToKey[zh];
  return key ? `$r('app.string.${key}')` : `'${esc(zh)}'`;
}
function sid(gname, entry){
  if (entry.uniq) return entry.uniq.replace(/\./g, '_');
  const base = gname.split('/')[1].split('.')[0];
  return `ssi_${base}_${entry.tid}`.replace(/-/g, 'm');
}

let out = `// 设置内搜索：全部设置条目的集中索引（对齐原版 7.5.0 mark/via/settings/search 48 个 provider）
// 条目 = { label: 展示文案, desc: 副标题(可选), crumbs: 面包屑, keywords: 额外关键词,
//          route: 点击结果跳转的路由名, params: 路由参数, targetId: 目标页内行定位 id }
// targetId 与各设置子页中行的 searchId 一一对应；params 支持
// {"target": "..."}（行定位）、{"section": "..."}（定制页分区）、{"syncMode": 0|1}（同步页）
export class SettingsIndexEntry {
  label: ResourceStr
  desc?: ResourceStr
  crumbs: ResourceStr[]
  keywords: string[]
  route: string
  params?: string
  targetId: string

  constructor(label: ResourceStr, route: string, crumbs: ResourceStr[], keywords: string[],
    targetId: string, desc?: ResourceStr, params?: string) {
    this.label = label
    this.desc = desc
    this.crumbs = crumbs
    this.keywords = keywords
    this.route = route
    this.params = params
    this.targetId = targetId
  }
}
`;

const rootGroup = groups.find(g => g.name === 'hb/b4.e4');
function emitGroup(g) {
  const fn = 'g_' + g.name.replace(/[/.]/g, '_');
  const crumbsE = '[' + g.crumbs.map(crumbExpr).join(', ') + ']';
  out += `\n// ${g.name}（原版面包屑：${g.crumbs.join(' > ') || '—'}）\nfunction ${fn}(): SettingsIndexEntry[] {\n  const crumbs: ResourceStr[] = ${crumbsE}\n  return [\n`;
  for (const e of g.entries) {
    // 标题：kw 里混入的标题（ti bug 的组）已在 resolve 修复；c9 组标题在 kw 首
    let zh = e.zh, en = e.en, kws = e.kws;
    if (g.name.startsWith('c9/')) { zh = e.kws.length ? e.kws[0].split('/')[0] : e.zh; en = e.kws.length && e.kws[0].includes('/') ? e.kws[0].split('/')[1] : e.en; kws = e.kws.slice(1); }
    // videoGesture 占位
    if (zh === '?' || zh === '[object Object]') continue;
    // 关键词清洗：去掉与标题相同的
    kws = kws.filter(k => k && k !== zh && k !== en && !/^[a-zA-Z]*\/[a-zA-Z]*$/.test(k));
    const route = AI_ROUTE[zh] || GROUP_FIX[g.name]?.[zh] || OVERRIDES[zh] || routeByZh[zh]?.route || GROUP_ROUTE[g.name];
    let params = routeByZh[zh]?.params || GROUP_PARAMS[g.name];
    if (KINDS[zh] && route === 'permissionPage') params = `'{"kind":"${KINDS[zh]}"}'`;
    const tid = sid(g.name, e);
    const kwArr = kws.length ? ", keywords: ['" + kws.map(esc).join("', '") + "']" : '';
    const descE = routeByZh[zh]?.desc || '';
    let line = `    new SettingsIndexEntry(${labelExpr(zh, en)}, '${route}', crumbs, [] as string[], '${tid}'`;
    if (kwArr) line = `    new SettingsIndexEntry(${labelExpr(zh, en)}, '${route}', crumbs, ['${kws.map(esc).join("', '")}'], '${tid}'`;
    if (descE) line += `, ${descE}`;
    if (params) line += params.startsWith("'") ? `, ${params}` : `, '${params}'`;
    out += line + `),\n`;
  }
  out += `  ]\n}\n`;
}
// root 组（无面包屑）也走 emit；rootEntries 单独保留
out += `// 设置首页分类行（原版 hb/o6）\nfunction rootEntries(): SettingsIndexEntry[] {\n  return [\n`;
for (const e of groups.find(g => g.name === 'hb/b4.e4')?.entries || []) {}
out += `    new SettingsIndexEntry($r('app.string.general'), 'settingsGeneral', [] as ResourceStr[], [] as string[], 'ssi_root_0'),\n`;
out += `    new SettingsIndexEntry($r('app.string.customize'), 'settingsCustom', [] as ResourceStr[], [] as string[], 'ssi_root_1'),\n`;
out += `    new SettingsIndexEntry($r('app.string.privacy'), 'settingsPrivacy', [] as ResourceStr[], [] as string[], 'ssi_root_2'),\n`;
out += `    new SettingsIndexEntry($r('app.string.advanced'), 'settingsAdvanced', [] as ResourceStr[], [] as string[], 'ssi_root_3'),\n`;
out += `    new SettingsIndexEntry($r('app.string.scripts'), 'userScripts', [] as ResourceStr[], [] as string[], 'ssi_root_4'),\n`;
out += `    new SettingsIndexEntry($r('app.string.orig_ic'), 'settingsExperimental', [] as ResourceStr[], [] as string[], 'ssi_root_5'),\n`;
out += `    new SettingsIndexEntry($r('app.string.about'), 'settingsAbout', [] as ResourceStr[], [] as string[], 'ssi_root_6')\n`;
out += `  ]\n}\n`;

for (const g of groups) {
  if (g.name === 'b9/q.t3') continue; // 定制根页分区行与 root 重复，跳过
  if (g.name === 'hb/b4.e4') continue; // b4 的面包屑仅「通用」；其条目并入 generalEntries
}
// b4 组条目需要独立面包屑常量；其余组正常 emit
for (const g of groups) {
  if (g.name === 'b9/q.t3') continue;
  emitGroup(g);
}

out += `
// 全量索引：按页面分组静态构建（文案随系统语言，通过资源引用运行时解析）
export function buildSettingsIndex(): SettingsIndexEntry[] {
  const all: SettingsIndexEntry[] = []
  const groups: SettingsIndexEntry[][] = [
    rootEntries${''}()
`;
const fns = ['g_hb_b4_e4'];
for (const g of groups) { if (g.name === 'b9/q.t3') continue; fns.push('g_' + g.name.replace(/[/.]/g, '_')); }
for (const f of fns) out += `    ${f}(),\n`;
out += `  ]
  for (let i = 0; i < groups.length; i++) {
    for (let j = 0; j < groups[i].length; j++) {
      all.push(groups[i][j])
    }
  }
  return all
}
`;
fs.writeFileSync('D:/Uia/.tmp/SettingsSearchIndex.gen.ets', out, 'utf8');
const cnt = (out.match(/new SettingsIndexEntry\(/g) || []).length;
console.log('emitted entries:', cnt);
