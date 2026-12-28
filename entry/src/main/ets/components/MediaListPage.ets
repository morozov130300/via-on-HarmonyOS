import { EdgeStretch } from '../common/EdgeStretch'
import { showViaToastOptions } from './ViaToast'
import { hostOf } from '../common/SearchEngines'
import { DownloadCoordinator } from '../common/Downloads'
import { TabStore } from '../common/TabStore'
import { AppSettings } from '../common/Settings'
import { common, Want } from '@kit.AbilityKit'
import { SettingsHeader } from './SettingsHeader'
import { UiaIcon } from './UiaIcon'

@ComponentV2
export struct MediaListPage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  @Param mediaUrls: string[] = []
  @Event onClose: () => void = () => {
  }
  @Local playingUrl: string = ''
  private settings: AppSettings = AppSettings.getInstance()
  private videoController: VideoController = new VideoController()

  build() {
    Column() {
      SettingsHeader({
        headerTitle: '资源嗅探',
        rightText: this.mediaUrls.length > 0 ? `${this.mediaUrls.length} 个` : '',
        onBack: () => {
          this.close()
        }
      })

      if (this.playingUrl !== '') {
        Video({ src: this.playingUrl, controller: this.videoController })
          .autoPlay(true)
          .controls(true)
          .width('100%')
          .height(220)
          .objectFit(ImageFit.Contain)
          .backgroundColor(Color.Black)
      }

      if (this.mediaUrls.length === 0) {
        Column({ space: 10 }) {
          UiaIcon({ icon: $r('app.media.uia_ic_download'), iconSize: 40, iconColor: $r('app.color.fg_tertiary') })
          Text('该网站不支持资源嗅探')
            .fontSize('14fp')
            .fontColor($r('app.color.fg_secondary'))
          Text('注：音乐或视频在播放时更容易被获取。资源嗅探不支持部分网站。')
            .fontSize('12fp')
            .fontColor($r('app.color.fg_tertiary'))
            .textAlign(TextAlign.Center)
            .padding({ left: 32, right: 32 })
        }
        .width('100%')
        .layoutWeight(1)
        .justifyContent(FlexAlign.Center)
      } else {
        List({ space: 1, scroller: this.edgeStretch.scroller }) {
          ForEach(this.mediaUrls, (url: string) => {
            ListItem() {
              Row({ space: 12 }) {
                Text(this.mediaType(url))
                  .fontSize('11fp')
                  .fontColor($r('app.color.accent'))
                  .padding({ left: 8, right: 8, top: 3, bottom: 3 })
                  .backgroundColor($r('app.color.chip_bg'))
                  .borderRadius(6)
                Column({ space: 3 }) {
                  Text(this.mediaName(url))
                    .fontSize('14fp')
                    .fontColor(this.playingUrl === url ? $r('app.color.accent') : $r('app.color.fg'))
                    .maxLines(1)
                    .textOverflow({ overflow: TextOverflow.Ellipsis })
                  Text(hostOf(url))
                    .fontSize('11fp')
                    .fontColor($r('app.color.fg_secondary'))
                    .maxLines(1)
                }
                .alignItems(HorizontalAlign.Start)
                .layoutWeight(1)

                UiaIcon({ icon: $r('app.media.uia_ic_download'), iconSize: 20, iconColor: $r('app.color.icon') })
                  .width(36)
                  .height(36)
                  .onClick(() => {
                    this.download(url)
                  })
              }
              .width('100%')
              .padding({ left: 16, right: 12, top: 10, bottom: 10 })
              .alignItems(VerticalAlign.Center)
              .onClick(() => {
                this.play(url)
              })
            }
          }, (url: string) => url)
        }
        .attributeModifier(this.edgeStretch)
        .width('100%')
        .layoutWeight(1)
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor($r('app.color.page_bg'))
  }

  private play(url: string): void {
    // videoplayer 为空/null → 系统 Intent
    // （分发器自选应用）；非空 → 指定播放器直投，直投失败
    // 回退系统 Intent。鸿蒙无法按包名直投，故非空一律走系统 want 分发（等价「直投
    // 失败回退」分支）。注意：「站内播放」是本工程扩展（用户拍板
    // 保留），仅当 videoPlayer 为工程自造值 'builtin' 时走站内；'share' 与外部包名值均走外部。
    if (this.settings.videoPlayer === 'builtin') {
      // 站内播放（本工程扩展，见上注释）
    } else {
      this.playExternal(url)
      return
    }
    if (this.playingUrl === url) {
      return
    }
    try {
      this.videoController.stop()
    } catch (error) {
      console.error('stop previous media failed')
    }
    this.playingUrl = url
  }

  private playExternal(url: string): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const mime = this.mediaType(url) === '音频' ? 'audio/*' : 'video/*'
    const want: Want = {
      action: 'ohos.want.action.viewData',
      uri: url,
      type: mime
    }
    context.startAbility(want).catch(() => {
      showViaToastOptions(this.getUIContext(), { message: '没有可用的外置播放器'})
    })
  }

  private close(): void {
    try {
      this.videoController.stop()
    } catch (error) {
      console.error('stop media failed')
    }
    this.playingUrl = ''
    this.onClose()
  }

  private download(url: string): void {
    // 媒体下载与链接下载同走确认弹层；
    // 带 Referer 与页面 UA 保证登录态/防盗链资源可下载（与其他下载调用点一致）
    let referer = ''
    let pageUa = ''
    try {
      const current = TabStore.getInstance().current()
      referer = current.url
      pageUa = current.controller.getUserAgent()
    } catch (error) {
    }
    const sourceTab = TabStore.getInstance().current()
    DownloadCoordinator.getInstance().requestUrlDownload(url, referer, pageUa, '', sourceTab.id)
  }

  private mediaName(url: string): string {
    const queryIndex = url.indexOf('?')
    const clean = queryIndex >= 0 ? url.substring(0, queryIndex) : url
    const slashIndex = clean.lastIndexOf('/')
    const name = slashIndex >= 0 ? clean.substring(slashIndex + 1) : clean
    return name !== '' ? name : hostOf(url)
  }

  private mediaType(url: string): string {
    const queryIndex = url.indexOf('?')
    const path = (queryIndex >= 0 ? url.substring(0, queryIndex) : url).toLowerCase()
    if (path.endsWith('.m3u8') || path.endsWith('.mpd')) {
      return '直播'
    }
    if (path.endsWith('.mp3') || path.endsWith('.m4a') || path.endsWith('.aac') || path.endsWith('.ogg')) {
      return '音频'
    }
    return '视频'
  }
}
