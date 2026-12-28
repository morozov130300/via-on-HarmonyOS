import { EdgeStretch } from '../common/EdgeStretch'
import { common, Want } from '@kit.AbilityKit'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { AppBar, AppBarHeader } from '../components/AppBar'

interface LicenseEntry {
  name: string
  license: string
  url: string
}

// 共 21 项：名称带作者后缀，VasDolly=BSD 3-Clause，
// Viewer.js / translate=MIT，其余 Apache License 2.0；每行点击跳 GitHub URL。
const LICENSES: LicenseEntry[] = [
  { name: 'AndroidX - AndroidX', license: 'Apache License 2.0', url: 'https://github.com/androidx/androidx' },
  { name: 'Dagger - Google', license: 'Apache License 2.0', url: 'https://github.com/google/dagger' },
  { name: 'RxJava - ReactiveX', license: 'Apache License 2.0', url: 'https://github.com/ReactiveX/RxJava' },
  { name: 'RxAndroid - ReactiveX', license: 'Apache License 2.0', url: 'https://github.com/ReactiveX/RxAndroid' },
  { name: 'AutoDispose - Uber', license: 'Apache License 2.0', url: 'https://github.com/uber/AutoDispose' },
  { name: 'OkHttp - Square', license: 'Apache License 2.0', url: 'https://github.com/square/okhttp' },
  { name: 'LeakCanary - Square', license: 'Apache License 2.0', url: 'https://github.com/square/leakcanary/' },
  { name: 'AndResGuard - shwenzhang', license: 'Apache License 2.0', url: 'https://github.com/shwenzhang/AndResGuard' },
  { name: 'VasDolly - Tencent', license: 'BSD 3-Clause License', url: 'https://github.com/Tencent/VasDolly' },
  { name: 'Timber - Jake Wharton', license: 'Apache License 2.0', url: 'https://github.com/JakeWharton/timber' },
  { name: 'TinyPinyin - promeG', license: 'Apache License 2.0', url: 'https://github.com/promeG/TinyPinyin' },
  { name: 'ZXing - ZXing', license: 'Apache License 2.0', url: 'https://github.com/zxing/zxing' },
  { name: '@ohos/zxing - OpenHarmony TPC', license: 'Apache License 2.0', url: 'https://gitcode.com/openharmony-tpc/zxing' },
  { name: 'okhttp-digest - rburgst', license: 'Apache License 2.0', url: 'https://github.com/rburgst/okhttp-digest' },
  { name: 'sardine-android - The Grizzly Labs', license: 'Apache License 2.0', url: 'https://github.com/thegrizzlylabs/sardine-android' },
  { name: 'AutoUnfold - AirBashX', license: 'Apache License 2.0', url: 'https://github.com/AirBashX/UserScript' },
  { name: 'readability - mozilla', license: 'Apache License 2.0', url: 'https://github.com/mozilla/readability' },
  { name: 'drag-select-recyclerview - afollestad', license: 'Apache License 2.0', url: 'https://github.com/afollestad/drag-select-recyclerview' },
  { name: 'Viewer.js - Chen Fengyuan', license: 'MIT License', url: 'https://github.com/fengyuanchen/viewerjs' },
  { name: 'translate - xnx3', license: 'MIT License', url: 'https://github.com/xnx3/translate' },
  { name: 'okhttp-eventsource - LaunchDarkly', license: 'Apache License 2.0', url: 'https://github.com/launchdarkly/okhttp-eventsource' },
  { name: 'Markwon - Dimitry', license: 'Apache License 2.0', url: 'https://github.com/noties/Markwon' }
]

@ComponentV2
export struct LicensePage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        this.Licenses()
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
    .hideTitleBar(true)
    .gestureModifier(this.pageMotion)
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
    })
    .onWillAppear(() => {
      this.pageBar.apply({ title: $r('app.string.open_source_license'), onBack: () => { this.navPathStack.pop() } })
    })
    .onDisAppear(() => {
      this.pageMotion.detach()
    })
  }

  @Builder
  Licenses() {
    Scroll(this.edgeStretch.scroller) {
      Column() {
        ForEach(LICENSES, (entry: LicenseEntry) => {
          Row() {
            Text(entry.name)
              .fontSize(15)
              .fontColor($r('app.color.fg'))
              .maxLines(1)
              .layoutWeight(1)
            Text(entry.license)
              .fontSize(13)
              .fontColor($r('app.color.fg_secondary'))
              .maxLines(1)
          }
          .width('100%')
          .padding({ left: 16, right: 16, top: 13, bottom: 13 })
          .alignItems(VerticalAlign.Center)
          // 点击每行打开对应开源项目 URL
          .onClick(() => {
            // 点击每行打开对应开源项目 URL（工程内既有 Want 写法）
            const context = this.getUIContext().getHostContext() as common.UIAbilityContext
            const want: Want = {
              action: 'ohos.want.action.viewData',
              entities: ['entity.system.browsable'],
              uri: entry.url
            }
            context.startAbility(want).catch(() => {})
          })
        }, (entry: LicenseEntry) => entry.name)
      }
      .width('100%')
    }
    .attributeModifier(this.edgeStretch)
    .width('100%')
    .layoutWeight(1)
    .align(Alignment.Top)
  }
}

@Builder
export function LicensePageBuilder() {
  LicensePage()
}
