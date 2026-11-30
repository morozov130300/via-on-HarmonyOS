const fs = require('fs');
const glob = ['SiteConfPages', 'SiteSubPages'];
for (const f of glob) {
  const p = 'D:/Uia/entry/src/main/ets/view/' + f + '.ets';
  let s = fs.readFileSync(p, 'utf8');
  let count = 0;
  while (true) {
    const start = s.indexOf("  @Local searchHighlightId: string = ''");
    if (start < 0) break;
    const memberStart = s.lastIndexOf('  private scroller: Scroller', start);
    const end = s.indexOf('  build() {', start);
    // 找到旧 consumeTarget 结束（其后的空行 + build）
    const tail = '  }\n\n  build() {';
    const tailIdx = s.indexOf(tail, start);
    if (memberStart < 0 || tailIdx < 0) { console.log('MISS', f); break; }
    const newMembers = `  // 搜索定位高亮（页级 overlay，SettingsSearchLocator 触发）
  @Local hlX: number = 0
  @Local hlY: number = 0
  @Local hlW: number = 0
  @Local hlH: number = 0
  @Local hlAlpha: number = 0

  // 原版 ValueAnimator：alpha 85→25→85→0 共 1800ms，四段各 450ms
  showHighlight(x: number, y: number, w: number, h: number): void {
    this.hlX = x
    this.hlY = y
    this.hlW = w
    this.hlH = h
    this.hlAlpha = 0.333
    this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
      this.hlAlpha = 0.098
    })
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0.333
      })
    }, 450)
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0
      })
    }, 900)
    setTimeout(() => {
      this.hlAlpha = 0
      this.hlH = 0
    }, 1800)
  }

  // 原版 ItemDecoration 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
  @Builder
  HlBox() {
    if (this.hlH > 0) {
      Rect()
        .width(this.hlW)
        .height(this.hlH)
        .radius(18)
        .fill($r('app.color.search_highlight'))
        .opacity(this.hlAlpha)
        .position({ x: this.hlX, y: this.hlY })
    }
  }

  private consumeTarget(params: string): void {
    consumeSearchTarget(this.getUIContext(), params, {
      scroller: this.scroller,
      showHighlight: (x: number, y: number, w: number, h: number): void => {
        this.showHighlight(x, y, w, h)
      } as SearchTargetHost)
  }

`;
    s = s.slice(0, memberStart) + newMembers + s.slice(tailIdx);
    count++;
  }
  fs.writeFileSync(p, s);
  console.log(f, 'replaced', count);
}
