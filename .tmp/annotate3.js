const fs = require('fs');
const read = f => fs.readFileSync('D:/Uia/entry/src/main/ets/view/' + f + '.ets', 'utf8');
const write = (f, s) => fs.writeFileSync('D:/Uia/entry/src/main/ets/view/' + f + '.ets', s);

const members = `  private scroller: Scroller = new Scroller()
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

// ---- SettingsMenuPage ----
{
  let s = read('SettingsMenuPage');
  s = s.replace('  build() {\n    NavDestination() {', members + '  build() {\n    NavDestination() {');
  s = s.replace('Grid(undefined, this.layoutOptions) {', 'Grid(this.scroller, this.layoutOptions) {');
  s = s.replace("          .layoutWeight(1)\n          .padding({ left: 0, right: 0 })",
    "          .layoutWeight(1)\n          .padding({ left: 0, right: 0 })\n          .id('searchScroll')");
  // GridItem 定位 id
  s = s.replace("            .height(item.kind === KIND_ACTIVE || item.kind === KIND_POOL ? CELL_HEIGHT : SEP_HEIGHT)",
    "            .id('ssi_s_' + menuKeyToNumericId(item.id))\n            .height(item.kind === KIND_ACTIVE || item.kind === KIND_POOL ? CELL_HEIGHT : SEP_HEIGHT)");
  s = s.replace("import { MENU_DEFAULT_ORDER", "import { menuKeyToNumericId } from '../common/MenuItems'\nimport { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'\nimport { MENU_DEFAULT_ORDER");
  s = s.replace(".hideTitleBar(true)\n", ".hideTitleBar(true)\n    .id('searchRoot')\n    .overlay(this.HlBox(), { align: Alignment.TopStart })\n");
  s = s.replace(/(\.onReady\(\(ctx: NavDestinationContext\) => \{\s*\n\s*this\.navPathStack = ctx\.pathStack)/,
    "$1\n      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')");
  write('SettingsMenuPage', s);
  console.log('menu ok');
}

// ---- SettingsLongPressPage ----
{
  let s = read('SettingsLongPressPage');
  const ids = {
    open_background: 'ssi_w_0', open_new_tab: 'ssi_w_1', view_image: 'ssi_w_2', save_image: 'ssi_w_6',
    download_image: 'ssi_w_38', copy_image: 'ssi_w_39', share_image: 'ssi_w_33', search_by_image: 'ssi_w_7',
    picture_mode: 'ssi_w_8', page_info: 'ssi_w_22', mark_ad: 'ssi_w_23', copy_link_text: 'ssi_w_29',
    scan_qr: 'ssi_w_34', copy_link: 'ssi_w_3', share: 'ssi_w_31'
  };
  const mapConst = '// 原版定制长按菜单行 id（g8/w.i3 targetId）→ 本工程条目 id\nconst LP_SEARCH_IDS: Record<string, string> = ' + JSON.stringify(ids, null, 2) + '\n\n';
  s = s.replace('@ComponentV2\nexport struct SettingsLongPressPage {', mapConst + '@ComponentV2\nexport struct SettingsLongPressPage {');
  s = s.replace('  build() {\n    NavDestination() {', members + '  build() {\n    NavDestination() {');
  s = s.replace('        Scroll() {', '        Scroll(this.scroller) {');
  s = s.replace("rowLabel: entry.label,", "rowLabel: entry.label,\n              searchId: LP_SEARCH_IDS[entry.id] ?? '',");
  s = s.replace(/\.layoutWeight\(1\)\n(\s*)\.align\(Alignment\.Top\)/, m => m + "\n$1.id('searchScroll')");
  s = s.replace("import { SettingNavRow }", "import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'\nimport { SettingNavRow }");
  s = s.replace(".hideTitleBar(true)\n", ".hideTitleBar(true)\n    .id('searchRoot')\n    .overlay(this.HlBox(), { align: Alignment.TopStart })\n");
  s = s.replace(/(\.onReady\(\(ctx: NavDestinationContext\) => \{\s*\n\s*this\.navPathStack = ctx\.pathStack)/,
    "$1\n      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')");
  write('SettingsLongPressPage', s);
  console.log('longpress ok');
}

// ---- SettingsAboutPage ----
{
  let s = read('SettingsAboutPage');
  s = s.replace('  build() {\n    NavDestination() {', members + '  build() {\n    NavDestination() {');
  s = s.replace('        Scroll() {', '        Scroll(this.scroller) {');
  s = s.replace(/\.layoutWeight\(1\)\n(\s*)\.align\(Alignment\.Top\)/, m => m + "\n$1.id('searchScroll')");
  // AboutRow / AboutValueRow 增加 id 参数并挂 .id
  s = s.replace(/  AboutRow\(label: string, action: \(\) => void\) \{/, "  AboutRow(label: string, action: () => void, searchId: string = '') {");
  s = s.replace(/  AboutValueRow\(label: string, value: string\) \{/, "  AboutValueRow(label: string, value: string, searchId: string = '') {");
  // builder 内容器挂 .id（label 行容器）
  s = s.replace(/(\.padding\(\{ left: 16, right: 16, top: 20, bottom: 20 \}\))/g, "$1\n      .id(searchId)");
  // 调用处传 id（原版 hb/d.i3 targetId）
  s = s.replace("this.AboutRow('检查更新', () => {", "this.AboutRow('检查更新', () => {", );
  const calls = [
    ["this.AboutRow('检查更新', () => {\n            this.checkUpdate()\n          })", "this.AboutRow('检查更新', () => {\n            this.checkUpdate()\n          }, 'ssi_d_12')"],
    ["this.AboutValueRow('QQ 群组', '1137069520')", "this.AboutValueRow('QQ 群组', '1137069520', 'ssi_d_6')"],
    ["this.AboutRow('通过邮件联系我', () => {\n            this.copyEmail()\n          })", "this.AboutRow('通过邮件联系我', () => {\n            this.copyEmail()\n          }, 'ssi_d_13')"],
    ["this.AboutRow('隐私政策', () => {\n            this.openLink(PRIVACY_POLICY_URL)\n          })", "this.AboutRow('隐私政策', () => {\n            this.openLink(PRIVACY_POLICY_URL)\n          }, 'ssi_d_3')"],
    ["this.AboutRow('开源许可协议', () => {\n            this.navPathStack.pushPathByName('licensePage', '', true)\n          })", "this.AboutRow('开源许可协议', () => {\n            this.navPathStack.pushPathByName('licensePage', '', true)\n          }, 'ssi_d_1')"]
  ];
  for (const [a, b] of calls) { if (s.includes(a)) { s = s.replace(a, b); } else { console.log('about MISS', a.slice(0, 30)); } }
  s = s.replace("import { AppBar", "import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'\nimport { AppBar");
  s = s.replace(".hideTitleBar(true)\n", ".hideTitleBar(true)\n    .id('searchRoot')\n    .overlay(this.HlBox(), { align: Alignment.TopStart })\n");
  s = s.replace(/(\.onReady\(\(ctx: NavDestinationContext\) => \{\s*\n\s*this\.navPathStack = ctx\.pathStack)/,
    "$1\n      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')");
  write('SettingsAboutPage', s);
  console.log('about ok');
}
