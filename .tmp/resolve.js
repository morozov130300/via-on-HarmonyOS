const fs = require('fs'); const path = require('path');
const ROOT = 'D:/Uia/via_v7.5.0反编译产物';
const RES = path.join(ROOT, 'resources', 'res');
function read(p){ return fs.readFileSync(p, 'utf8'); }
function parseRFields(p){ const f={}; for (const m of read(p).matchAll(/public static int (\w+) = (\d+);/g)) f[m[1]] = parseInt(m[2]); return f; }
function parsePublic(){ const m={}; for (const x of read(path.join(RES,'values','public.xml')).matchAll(/<public type="(\w+)" name="(\w+)" id="0x([0-9a-fA-F]+)"/g)) m[parseInt(x[3],16)] = [x[1],x[2]]; return m; }
function parseStrings(dir){ const t={}; for (const x of read(path.join(RES,dir,'strings.xml')).matchAll(/<string name="(\w+)">([\s\S]*?)<\/string>/g)) t[x[1]] = x[2].replace(/\\'/g,"'").replace(/\\"/g,'"'); return t; }
function parseArrays(){ const a={}; for (const x of read(path.join(RES,'values','arrays.xml')).matchAll(/<array name="(\w+)">([\s\S]*?)<\/array>/g)) a[x[1]] = [...x[2].matchAll(/<item>@string\/(\w+)<\/item>/g)].map(y=>y[1]); return a; }
const rU = parseRFields(path.join(ROOT,'sources','w7','u.java'));
const rJ = parseRFields(path.join(ROOT,'sources','w7','j.java'));
const pub = parsePublic(); const en = parseStrings('values'); const zh = parseStrings('values-zh-rCN'); const arrays = parseArrays();
const name2id = {}; for (const [id,[t,n]] of Object.entries(pub)) if (t==='string') name2id[n]=+id;

function txt(id, lang){ // id int -> name -> text
  const e = pub[id]; if (!e || e[0] !== 'string') return '?' + id;
  const d = lang==='zh' ? zh : en;
  return d[e[1]] !== undefined ? d[e[1]] : ('<missing:' + e[1] + '>');
}
function fld(name){ // w7.u field -> id
  const v = rU[name]; if (v === undefined) return null;
  const e = pub[v]; return (e && e[0]==='string') ? v : ('BAD:' + name);
}
const dump = read('D:/Uia/.tmp/providers_dump.txt');
let out = '', count = 0;
const blocks = dump.match(/===== [\w/.]+ =====[\s\S]*?(?=\n\n===== |\n*$)/g) || [];
for (const block of blocks) {
  const header = block.match(/===== ([\w/.]+) =====/)[1];
  const body = block.slice(block.indexOf('\n')+1);
  const crumbs = [];
  const crumbRe = /new mark\.via\.settings\.search\.h\(context, [\w.]+\.class, (?:bundle, )?((?:w7\.u\.\w+|u\.\w+)(?:, )?)+\)/g;
  const cm = crumbRe.exec(body);
  if (cm) { for (const f of cm[0].match(/(?:w7\.u\.\w+|u\.\w+)/g)) { const id = rU[f.slice(f.lastIndexOf('.')+1)]; crumbs.push({f, zh: txt(id,'zh'), en: txt(id,'en')}); } }
  out += '### ' + header + '\n  crumbs: ' + crumbs.map(c => c.zh + '/' + c.en).join(' > ') + '\n';
  for (const m of body.matchAll(/hVar\.(b|c|a|d)\(([^)]*)\);/g)) {
    const kind = m[1]; const args = m[2];
    const parts = args.split(/,\s*(?=(?:new String\[0\])|(?:w7\.u\.)|(?:w7\.j\.)|(?:u\.))|(?:,\s*")/);
    // simpler: tokenize respecting quotes
    const toks = []; let cur = '', q = false;
    for (let i = 0; i < args.length; i++){
      const ch = args[i];
      if (ch === '"' && args[i-1] !== '\\') q = !q;
      if (ch === ',' && !q) { toks.push(cur.trim()); cur = ''; } else cur += ch;
    }
    if (cur.trim()) toks.push(cur.trim());
    // classify tokens
    const res = [];
    for (const t of toks){
      if (t.startsWith('w7.u.') || t.startsWith('u.')) { const fn = t.slice(t.lastIndexOf('.')+1); const id = rU[fn]; res.push({field: fn, zh: txt(id,'zh'), en: txt(id,'en')}); }
      else if (t.startsWith('w7.j.')) { const id = rJ[t.slice(5)]; const e = pub[id]; const items = e ? (arrays[e[1]]||[]) : []; res.push({array: e?e[1]:'?', items: items.map(n=>(zh[n]||en[n]||n))}); }
      else if (t.startsWith('videoGesture.')) { const vg = {SEEK:['快进/快退','Seek'],HOLD:['长按','Hold'],VOLUME:['音量','Volume'],BRIGHTNESS:['亮度','Brightness']}[t.split('.')[1]] || ['?','?']; res.push({vg: t, zh: vg[0], en: vg[1]}); }
      else if (t === 'new String[0]') res.push({kw: []});
      else res.push({raw: t.replace(/"/g,'')});
    }
    // entry: [uniqueId?] targetId, titleField, keywords...
    const targetId = res[0].raw !== undefined ? res[0].raw : res[0];
    let uniq = null, ti = 1;
    if (res[0].raw !== undefined && kind !== 'a' && isNaN(Number(res[0].raw))) { uniq = res[0].raw; ti = 2; }
    let title = res[ti]; if (title.raw !== undefined) { title = {zh: title.raw, en: title.raw}; } const kws = [];
    for (let k = ti+1; k < res.length; k++){ const r = res[k]; if (r.kw) continue; if (r.array) kws.push('[' + r.items.join('|') + ']'); else if (r.raw) kws.push(r.raw); else if (r.zh) kws.push(r.zh + '/' + r.en); else if (r.vg) kws.push('<' + r.vg + '>'); }
    count++;
    out += '  - id=' + (uniq ? uniq + ', ' : '') + targetId + ' | ' + title.zh + ' / ' + title.en + (kws.length ? ' | kw: ' + kws.join(', ') : '') + '\n';
  }
  out += '\n';
}
fs.writeFileSync('D:/Uia/.tmp/index_resolved.txt', out, 'utf8');
console.log('entries:', count);
