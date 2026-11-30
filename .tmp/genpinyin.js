const fs = require('fs'); const path = require('path');
const SRC = 'D:/Uia/via_v7.5.0反编译产物/sources/a1';
function arr(name){
  const c = fs.readFileSync(path.join(SRC, name), 'utf8');
  const m = c.match(/=\s*\{([^}]*)\}/);
  return m[1].split(',').map(s=>parseInt(s.trim(),10));
}
const d1 = arr('d.java').map(x=>x>127?x-256:x), d2 = arr('d.java'); // same file has two arrays
// each file d/e/f contains f15a(bitmask) and f16b(low byte) — need separate extraction
function twoArrays(name){
  const c = fs.readFileSync(path.join(SRC, name), 'utf8');
  const ms = [...c.matchAll(/= \{([^}]*)\}/g)];
  const a = ms[0][1].split(',').map(s=>parseInt(s.trim(),10)).map(x=>x>127?x-256:x);
  const b = ms[1][1].split(',').map(s=>parseInt(s.trim(),10)).map(x=>x>127?x-256:x);
  return [a,b];
}
const [dA,dB] = twoArrays('d.java');
const [eA,eB] = twoArrays('e.java');
const [fA,fB] = twoArrays('f.java');
const g = fs.readFileSync(path.join(SRC,'g.java'),'utf8');
const syll = [...g.match(/f22b = \{([\s\S]*?)\};/)[1].matchAll(/"([^"]*)"/g)].map(m=>m[1]);
console.log('dA',dA.length,'dB',dB.length,'eA',eA.length,'fA',fA.length,'syllables',syll.length);
function lookup(A,B,off,ch){
  const i = ch - off;
  if (i < 0 || i >= B.length*8/1) return 0;
  const low = B[i] & 255;
  const hi = (A[Math.floor(i/8)] & (1 << (i%8))) ? 256 : 0;
  return low | hi;
}
// sanity: some known chars
const test = (ch)=>{ const c=ch.charCodeAt(0); let v=0;
  if (c-19968>=0 && c-19968<7000) v=lookup(dA,dB,19968,ch);
  else if (c-26968>=0 && c-26968<7000) v=lookup(eA,eB,26968,ch);
  else if (c-33968>=0 && c-33968<7000) v=lookup(fA,fB,33968,ch);
  return syll[v]||''; };
console.log('浏',test('浏'),'览',test('览'),'器',test('器'),'长',test('长'),'按',test('按'),'设',test('设'),'试',test('试'),'〇',test('〇'));

const fmt = (arr)=>{ let s='['; for(let i=0;i<arr.length;i++){ s+=arr[i]; if(i<arr.length-1)s+=','; if(i%60===59)s+='\n'; } return s+']'; };
let out = `// 设置搜索拼音引擎数据：移植自原版 TinyPinyin 变体（a1/d、e、f、g）
// 每组 {bit, low}：低 8 位为音节表下标，bit 数组按位补第 9 位
export const SYLLABLES: string[] = ${JSON.stringify(syll)}

export const T1_BIT: number[] = ${fmt(dA)}

export const T1_LOW: number[] = ${fmt(dB)}

export const T2_BIT: number[] = ${fmt(eA)}

export const T2_LOW: number[] = ${fmt(eB)}

export const T3_BIT: number[] = ${fmt(fA)}

export const T3_LOW: number[] = ${fmt(fB)}
`;
fs.writeFileSync('D:/Uia/.tmp/PinyinData.ets', out, 'utf8');
console.log('written', out.length);
