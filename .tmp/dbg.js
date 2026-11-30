const fs=require('fs');
const s=fs.readFileSync('D:/Uia/entry/src/main/ets/view/SettingsNightPage.ets','utf8');
const parts=['  private scroller: Scroller = new Scroller()\n',
'  // 搜索定位高亮（SettingsSearchLocator 触发）\n',
"  @Local searchHighlightId: string = ''\n\n",
'  private isHl(id: string): boolean {\n',
'    return this.searchHighlightId === id\n',
'  }\n\n',
'  private consumeTarget(params: string): void {\n'];
let idx=0;
for (const p of parts){ const i=s.indexOf(p, idx); console.log(i, JSON.stringify(p.slice(0,30))); if(i<0){break;} idx=i+p.length; }
