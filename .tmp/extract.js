const fs = require('fs');
const path = require('path');
const ROOT = 'D:/Uia/via_v7.5.0反编译产物';
const SRC = path.join(ROOT, 'sources');
const RES = path.join(ROOT, 'resources', 'res');

function read(p){ return fs.readFileSync(p, 'utf8'); }

function parseRFields(p){
  const f = {}; const c = read(p);
  for (const m of c.matchAll(/public static int (\w+) = (\d+);/g)) f[m[1]] = parseInt(m[2]);
  return f;
}
function parsePublic(){
  const m = {};
  const c = read(path.join(RES, 'values', 'public.xml'));
  for (const x of c.matchAll(/<public type="(\w+)" name="(\w+)" id="0x([0-9a-fA-F]+)"/g))
    m[parseInt(x[3],16)] = [x[1], x[2]];
  return m;
}
function parseStrings(dir){
  const t = {};
  const c = read(path.join(RES, dir, 'strings.xml'));
  for (const x of c.matchAll(/<string name="(\w+)">([^<]*(?:<(?!\/string)[^>]*>[^<]*)*)<\/string>/g)) t[x[1]] = x[2];
  return t;
}
function parseArrays(){
  const a = {};
  const c = read(path.join(RES, 'values', 'arrays.xml'));
  for (const x of c.matchAll(/<array name="(\w+)">([\s\S]*?)<\/array>/g))
    a[x[1]] = [...x[2].matchAll(/<item>@string\/(\w+)<\/item>/g)].map(y=>y[1]);
  return a;
}

const rU = parseRFields(path.join(SRC,'w7','u.java'));
const rJ = parseRFields(path.join(SRC,'w7','j.java'));
const pub = parsePublic();
const en = parseStrings('values');
const zh = parseStrings('values-zh-rCN');
const arrays = parseArrays();

providers = [
 ['hb','b4','e4'],['hb','u','k3'],['nb','n','h3'],['hb','w7','s3'],
 ['y7','d','j3'],['y7','t0','F3'],['jb','y4','l3'],['jb','k5','t3'],
 ['jb','v5','r3'],['jb','r0','q3'],['jb','n1','r3'],['jb','y1','q3'],
 ['jb','i0','h3'],['jb','u3','h3'],['jb','i','q3'],['jb','e0','q3'],
 ['jb','f3','q3'],['jb','j2','q3'],['jb','t','q3'],['jb','u2','q3'],
 ['jb','q3','q3'],['jb','z5','g3'],['jb','c1','q3'],['va','e1','r3'],
 ['hb','o4','m3'],['hb','o5','l3'],['hb','l7','p3'],['g8','s','r3'],
 ['g8','w','i3'],['hb','b6','k3'],['hb','i6','q3'],['y8','o','j3'],
 ['hb','v4','o3'],['hb','c8','g3'],['b9','q','t3'],
 ['c9','t','h3'],['c9','u','Z2'],['c9','h','h3'],['c9','k','Z2'],
 ['c9','x','b3'],['hb','y4','g3'],['hb','z','i3'],['oa','f1','b4'],
 ['hb','b2','i3'],['hb','d','i3'],['hb','n0','q3'],
];

function extractMethod(pkg, cls, method){
  const p = path.join(SRC, pkg, cls + '.java');
  if (!fs.existsSync(p)) return [null, 'NOFILE ' + pkg + '/' + cls];
  const c = read(p);
  const re = new RegExp('static\\s+List\\s+' + method + '\\s*\\(');
  const m = re.exec(c);
  if (!m) return [null, 'NOMETHOD ' + method];
  let i = c.indexOf('{', m.index), depth = 0, j = i;
  for (; j < c.length; j++){
    if (c[j] === '{') depth++;
    else if (c[j] === '}'){ depth--; if (depth === 0) break; }
  }
  return [c.slice(m.index, j+1), null];
}

let out = '';
const problems = [];
for (const [pkg, cls, method] of providers){
  const [body, err] = extractMethod(pkg, cls, method);
  if (err){ problems.push(cls + '.' + method + ': ' + err); continue; }
  out += '===== ' + pkg + '/' + cls + '.' + method + ' =====\n' + body + '\n\n';
}
fs.writeFileSync('D:/Uia/.tmp/providers_dump.txt', out, 'utf8');
console.log(problems.length ? problems.join('\n') : 'ALL OK');
