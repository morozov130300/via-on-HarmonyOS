const fs = require('fs');
const glob = ['SettingsGeneralPage','SyncPage','SettingsNightPage','SettingsAdBlockPage','SettingsSearchPage','SettingsSearchToolbarPage','SettingsPrivacyPage','SettingsAdvancedPage','SettingsScriptPage','SettingsExperimentalPage','SettingsGesturePage','SettingsToolbarPage','SettingsAiPage','SettingsAiProvidersPage','SettingsReaderPage','SiteSettingsPage','SiteSubPages','SiteConfPages','UaPage'];

// 1) SettingRows：去掉行级高亮（统一改用页级 overlay）
{
  const p = 'D:/Uia/entry/src/main/ets/components/SettingRows.ets';
  let s = fs.readFileSync(p, 'utf8');
  s = s.replace(/\n  @Param highlighted: boolean = false/g, '');
  s = s.replace(/\n  @Local hlAlpha: number = 0/g, '');
  s = s.replace(/\n  @Event onHighlightDone: \(\) => void = \(\) => \{\}/g, '');
  s = s.replace(/\n  @Monitor\('highlighted'\)\n  onHighlightChange\(\): void \{[\s\S]*?\n  \}\n/g, '\n');
  s = s.replace(/\n  \/\/ 原版 ItemDecoration 高亮：18dp 圆角矩形，颜色随主题亮暗（base\/dark 双色资源）\n  @Builder\n  HlRect\(\) \{[\s\S]*?\n  \}\n/g, '\n');
  s = s.replace(/\n    \.overlay\(this\.HlRect\(\)\)/g, '');
  fs.writeFileSync(p, s);
  console.log('SettingRows cleaned');
}

// 2) 页面成员块替换
const newMembers = `  private scroller: Scroller = new Scroller()
  // 搜索定位高亮（页级 overlay，SettingsSearchLocator 触发）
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
const oldMembersRe = /  private scroller: Scroller = new Scroller\(\)\n(  \/\/[^\n]*\n)?(@Local searchHighlightId: string = ''\n\n  private isHl\(id: string\): boolean \{\n    return this\.searchHighlightId === id\n  \}\n\n  private consumeTarget\(params: string\): void \{[\s\S]*?\n  \}\n\n)/;
for (const f of glob) {
  const p = 'D:/Uia/entry/src/main/ets/view/' + f + '.ets';
  let s = fs.readFileSync(p, 'utf8');
  let count = 0
  const isNew = s.includes('showHighlight(x: number, y: number')
  if (isNew) { console.log('skip', f); continue }
  while (true) {
    const start = s.indexOf('  private scroller: Scroller');
    if (start < 0) break
    const end = s.indexOf('  build() {', start);
    if (end < 0) break
    s = s.slice(0, start) + newMembers + s.slice(end);
    count++
  }
  // 去掉行级 highlighted 参数
  s = s.replace(/, highlighted: this\.isHl\('[^']*'\)/g, '');
  // NavDestination 定位根与高亮 overlay
  s = s.replace(/(\.hideTitleBar\(true\)\n)/g, "$1    .id('searchRoot')\n    .overlay(this.HlBox(), { align: Alignment.TopStart })\n");
  fs.writeFileSync(p, s);
  console.log('refactored', f);
}
console.log('done');
