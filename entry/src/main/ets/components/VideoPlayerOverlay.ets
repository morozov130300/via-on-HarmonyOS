import { webview } from '@kit.ArkWeb'
import { window, display } from '@kit.ArkUI'
import { audio } from '@kit.AudioKit'
import { settings as ohosSettings } from '@kit.BasicServicesKit'
import { AppSettings, applyOrientationSetting } from '../common/Settings'
import { TabItem } from '../common/Types'
import { applyStatusBarVisible } from '../common/Immersive'

// 全屏容器优先，排除不可见视频，同一播放状态下选择可见面积最大的目标。
const FIND_VIDEO_FN: string = 'function visibleArea(e){if(!e)return 0;var t=e.ownerDocument,n=t.defaultView;if(!t.documentElement||!t.documentElement.contains(e))return 0;for(var i=t.fullscreenElement||t.webkitFullscreenElement,r=e.getBoundingClientRect(),a=Math.max(0,r.left),l=Math.max(0,r.top),o=Math.min(n.innerWidth,r.right),u=Math.min(n.innerHeight,r.bottom),m=e,f=e;f;f=f.parentElement){var s=n.getComputedStyle(f);if("none"===s.display||0===parseFloat(s.opacity))return 0;if(f===e&&("hidden"===s.visibility||"collapse"===s.visibility))return 0;var c=f===m;c&&(m="absolute"===s.position||"fixed"===s.position?f.offsetParent:f.parentElement);if(f!==e&&c){var v="visible"!==s.overflowX,d="visible"!==s.overflowY;if(v||d){var E=f.getBoundingClientRect();if(v){a=Math.max(a,E.left);o=Math.min(o,E.right)}if(d){l=Math.max(l,E.top);u=Math.min(u,E.bottom)}}}if(o<=a||u<=l)return 0;if(f===i)break}return n.frameElement&&!visibleArea(n.frameElement)?0:(o-a)*(u-l)}function bestVideo(e,t,n){for(var i="VIDEO"===e.tagName?[e]:e.getElementsByTagName("video"),r=null,a=0,l=0;l<i.length;l++){var o=i[l];if(!/game/i.test(o.className+" "+o.id)){var u=visibleArea(o);if(!(!u||n&&o.paused)){if(o===t)return o;if(!r||!o.paused&&r.paused||o.paused===r.paused&&u>a){r=o;a=u}}}}return r}function videoFullscreenType(e){for(var t=e;t;){var n=t.ownerDocument,i=n.fullscreenElement||n.webkitFullscreenElement;if(i&&i.contains(t))return i===e?1:2;try{t=n.defaultView.frameElement}catch(e){return 0}}return 0}function findVideoElement(){return function e(t){var n=t.fullscreenElement||t.webkitFullscreenElement||t.mozFullScreenElement||t.msFullscreenElement||t,i=bestVideo(n);if(i)return i;for(var r="IFRAME"===n.tagName?[n]:n.getElementsByTagName("iframe"),a=0;a<r.length;a++)try{var l=r[a].contentDocument;if(l&&visibleArea(r[a])&&(i=e(l)))return i}catch(e){}return null}(document)}'

function holdJs(rate: number): string {
  return `(function(){${FIND_VIDEO_FN};var e=window.__VIA_HELD_VIDEO;if(e){window.__VIA_HELD_VIDEO=null;window.removeEventListener("pagehide",e.restore);e.restore()}if(!(${rate}<=0)){var _=findVideoElement();if(_){var t=_.playbackRate;e={restore:function(){try{_.playbackRate=t}catch(e){}}};window.__VIA_HELD_VIDEO=e;window.addEventListener("pagehide",e.restore);try{_.playbackRate=${rate}}catch(_){e.restore()}}}})();`
}
function probeJs(): string {
  return 'javascript:(function(){' + FIND_VIDEO_FN +
    'var a=findVideoElement();return a?"VIDEO"!=a.tagName?"0,1,16,9":a.duration+","+a.playbackRate+","+a.videoWidth+","+a.videoHeight:""})();'
}

// nc.c：按增量秒 seek（clamp 0..duration）
function seekJs(deltaSeconds: number): string {
  return 'javascript:(function(){' + FIND_VIDEO_FN +
    'var b=findVideoElement();if(b)try{var a=' + deltaSeconds + '+b.currentTime,c=b.duration;0>a?a=0:a>c&&(a=c);b.currentTime=a}catch(d){}})();'
}

// nc.e：设置播放速度
function speedJs(rate: number): string {
  return 'javascript:(function(){' + FIND_VIDEO_FN +
    'var a=findVideoElement();if(a)try{a.playbackRate=' + rate + '}catch(b){}})();'
}

// 速度档位
const VIDEO_SPEEDS: number[] = [5.0, 3.0, 2.0, 1.5, 1.25, 1.0, 0.75, 0.5]

// Java String.valueOf(float) 格式：5.0 → "5.0"、1.25 → "1.25"
function formatSpeed(v: number): string {
  if (Number.isInteger(v)) {
    return `${v}.0`
  }
  return `${v}`
}

function pad2(n: number): string {
  return n < 10 ? `0${n}` : `${n}`
}

// youku/youtube/v.qq/film.qq/mgtv/iqiyi/douyin 禁速度/进度手势
function blacklistRS(url: string): boolean {
  if (url === '') {
    return false
  }
  return url.includes('youku.com') || url.includes('youtube.com') || url.includes('v.qq.com') ||
    url.includes('film.qq.com') || url.includes('mgtv.com') || url.includes('iqiyi.com') ||
    url.includes('douyin.com')
}

// youku/youtube/douyin/gaze.run 禁亮度/音量手势
function blacklistY(url: string): boolean {
  if (url === '') {
    return false
  }
  return url.includes('youku.com') || url.includes('youtube.com') ||
    url.includes('douyin.com') || url.includes('gaze.run')
}

// 仅 youtube.com 隐藏工具栏
function blacklistX(url: string): boolean {
  return url !== '' && url.includes('youtube.com')
}

// 手势状态：0=未定 1=边缘透传 2=亮度 3=音量 4=进度
const TOUCH_NONE: number = 0
const TOUCH_PASS: number = 1
const TOUCH_BRIGHTNESS: number = 2
const TOUCH_VOLUME: number = 3
const TOUCH_SEEK: number = 4

// 中央指示图标
const CENTER_ICON_NONE: number = 0
const CENTER_ICON_BRIGHTNESS: number = 1
const CENTER_ICON_VOLUME: number = 2

/**
 * 全屏视频播放器覆盖层状态。
 * 视频仍渲染在 Web 内，本层只承载控件、手势与方向/亮度/音量控制。
 */
@ObservedV2
export class VideoOverlayState {
  private static instance: VideoOverlayState | null = null

  static getInstance(): VideoOverlayState {
    if (VideoOverlayState.instance === null) {
      VideoOverlayState.instance = new VideoOverlayState()
    }
    return VideoOverlayState.instance
  }

  // ---- 渲染状态 ----
  @Trace active: boolean = false
  // 标题（空标题隐藏）
  @Trace showTitle: boolean = false
  @Trace title: string = ''
  // 中央手势指示
  @Trace centerVisible: boolean = false
  @Trace centerText: string = ''
  @Trace centerIcon: number = CENTER_ICON_NONE
  // 网页视频画中画由 ArkWeb 直接承载，记录系统小窗状态供宿主生命周期同步。
  @Trace pictureInPictureActive: boolean = false
  // 速度 chip
  @Trace showChip: boolean = false
  @Trace chipText: string = '1.0X'
  // 锁定按钮
  @Trace showLock: boolean = false
  @Trace locked: boolean = false
  // 旋转按钮
  @Trace showRotate: boolean = false

  // ---- 配置（页面脚本解析结果）----
  speedAdjustable: boolean = false
  progressEnabled: boolean = false
  brightnessEnabled: boolean = false
  volumeEnabled: boolean = false
  // 长按倍速
  holdEnabled: boolean = false
  private holdSavedRate: number = 1.0
  private holding: boolean = false
  private holdTimerId: number = -1
  toolbarEnabled: boolean = false
  orientationSupported: boolean = false // 仅手机形态支持
  videoLandscape: boolean = false // videoWidth > videoHeight
  duration: number = 0
  rate: number = 1.0
  paused: boolean = false
  currentTime: number = 0

  // ---- 手势 ----
  touchState: number = TOUCH_NONE
  downX: number = 0
  downY: number = 0
  lastX: number = 0
  lastY: number = 0
  seekSeconds: number = 0
  volumeBase: number = 0 // 应用音量 0..100
  volumeBaseReady: boolean = false
  brightnessBase: number = -1.0
  widthVp: number = 0
  heightVp: number = 0
  density: number = 1.0

  private hideTimerId: number = -1
  private controller: webview.WebviewController | null = null
  private exitHandler: FullScreenExitHandler | null = null
  private appContext: Context | null = null
  private commandHandler: ((op: string, value: Object) => void) | null = null
  settings: AppSettings = AppSettings.getInstance()

  private mainWindow(): window.Window | null {
    const win = AppStorage.get<window.Window>('mainWindow')
    return win === undefined ? null : win
  }

  // ---- 进入全屏 ----
  begin(tab: TabItem, handler: FullScreenExitHandler, context: Context | undefined,
    commandHandler?: (op: string, value: Object) => void): void {
    if (this.active) {
      return
    }
    this.appContext = context === undefined ? null : context
    this.commandHandler = commandHandler ?? null
    this.exitHandler = handler
    this.controller = tab.controller
    this.active = true
    this.pictureInPictureActive = false
    this.locked = false
    this.touchState = TOUCH_NONE
    this.seekSeconds = 0
    this.brightnessBase = -1.0
    this.volumeBaseReady = false
    this.duration = 0
    this.rate = 1.0
    this.speedAdjustable = false
    this.progressEnabled = false
    this.brightnessEnabled = false
    this.volumeEnabled = false
    this.centerVisible = false
    this.centerIcon = CENTER_ICON_NONE
    // 空标题隐藏
    this.title = tab.title
    this.showTitle = false
    this.showChip = false
    this.showLock = false
    this.showRotate = false
    this.measureDisplay()
    // smallestScreenWidthDp < 600 才支持方向切换
    this.orientationSupported = Math.min(this.widthVp, this.heightVp) < 600
    const win = this.mainWindow()
    if (win !== null) {
      // view.setKeepScreenOn(true)
      try {
        win.setWindowKeepScreenOn(true).catch(() => {
        })
      } catch (error) {
        console.error('setWindowKeepScreenOn failed')
      }
      // 全屏期间沉浸：隐藏状态栏
      applyStatusBarVisible(win, false)
    }
    // 延时 150ms 探测配置
    setTimeout(() => {
      this.configure(tab)
    }, 150)
  }


  private measureDisplay(): void {
    try {
      const d = display.getDefaultDisplaySync()
      this.density = d.densityPixels > 0 ? d.densityPixels : 1.0
      this.widthVp = d.width / this.density
      this.heightVp = d.height / this.density
    } catch (error) {
      console.error('getDefaultDisplaySync failed')
    }
  }

  // ---- 探测视频并应用配置 ----
  private configure(tab: TabItem): void {
    if (!this.active || this.controller === null) {
      return
    }
    const controller = this.controller
    const url = tab.url
    const gameMode = this.settings.gameMode
    const gestureOn = this.settings.videoGesture && !gameMode
    controller.runJavaScript(probeJs()).then((result: string) => {
      if (!this.active) {
        return
      }
      this.applyProbe(result, url, gestureOn, gameMode)
    }).catch(() => {
    })
  }

  // ---- 解析 "duration,playbackRate,videoWidth,videoHeight" 并配置 ----
  private applyProbe(result: string, url: string, gestureOn: boolean, gameMode: boolean): void {
    let raw = result
    if (raw.length > 1 && raw.charAt(0) === raw.charAt(raw.length - 1) && raw.charAt(0) === '"') {
      raw = raw.substring(1, raw.length - 1)
    }
    const parts = raw.split(',')
    if (parts.length <= 2) {
      this.setVideoSize(16, 9)
      return
    }
    let dur: number = 0
    let parsedRate: number = 1.0
    let w: number = 16
    let h: number = 9
    if (parts[0] === 'Infinity') {
      dur = -1
    } else {
      const pd = Number.parseFloat(parts[0])
      dur = Number.isFinite(pd) ? pd : 0
      const pr = Number.parseFloat(parts[1])
      if (Number.isFinite(pr) && pr > 0) {
        parsedRate = pr
      }
      const pw = Number.parseInt(parts[2], 10)
      const ph = Number.parseInt(parts[3], 10)
      if (!Number.isNaN(pw) && !Number.isNaN(ph)) {
        w = pw
        h = ph
      }
    }
    if (dur > 0) {
      this.duration = dur
      this.rate = parsedRate
      this.chipText = `${formatSpeed(parsedRate)}X`
      this.speedAdjustable = !blacklistRS(url)
      // 手势位掩码：bit1 快进快退 bit2 长按倍速 bit4 音量 bit8 亮度
      const flags = this.settings.videoGestureFlags
      this.progressEnabled = gestureOn && !blacklistRS(url) && (flags & 1) !== 0
      this.holdEnabled = gestureOn && !blacklistRS(url) && (flags & 2) !== 0 && this.speedAdjustable
    }
    const vflags = this.settings.videoGestureFlags
    this.volumeEnabled = gestureOn && !blacklistY(url) && (vflags & 4) !== 0
    this.brightnessEnabled = gestureOn && !blacklistY(url) && (vflags & 8) !== 0
    this.toolbarEnabled = !gameMode && !blacklistX(url)
    this.setVideoSize(w, h)
  }

  // ---- 记录视频横竖 + 应用方向 ----
  syncPlaybackState(paused: boolean, rate: number, currentTime: number): void {
    this.paused = paused
    this.rate = rate > 0 ? rate : this.rate
    this.currentTime = Math.max(0, currentTime)
    this.chipText = `${formatSpeed(this.rate)}X`
  }

  sendVideoCommand(op: string, value: Object): void {
    this.commandHandler?.(op, value)
  }

  setVideoSize(videoWidth: number, videoHeight: number): void {
    this.videoLandscape = videoWidth > videoHeight
    this.applyOrientation()
  }

  // ---- 按 videoorientation 设置与锁定态应用方向 ----
  applyOrientation(): void {
    if (!this.orientationSupported || !this.active) {
      return
    }
    const win = this.mainWindow()
    if (win === null) {
      return
    }
    const o0 = this.settings.videoOrientation
    try {
      if (o0 === 3) {
        // 跟随系统：恢复进入前方向 = 应用方向设置接管
        if (this.appContext !== null) {
          applyOrientationSetting(this.appContext)
        }
        return
      }
      const isLandscapeMode = o0 === 1 || o0 === 2
      const forceLandscape = o0 === 1
      const targetLandscape = isLandscapeMode ? forceLandscape : this.videoLandscape
      let orientation: window.Orientation
      if (this.locked) {
        orientation = targetLandscape ? window.Orientation.LANDSCAPE : window.Orientation.PORTRAIT
      } else {
        // Android SENSOR_LANDSCAPE(6)/SENSOR_PORTRAIT(7) → RESTRICTED 变体（受系统旋转开关控制）
        orientation = targetLandscape
          ? window.Orientation.AUTO_ROTATION_LANDSCAPE_RESTRICTED
          : window.Orientation.AUTO_ROTATION_PORTRAIT_RESTRICTED
      }
      win.setPreferredOrientation(orientation).catch(() => {
      })
    } catch (error) {
      console.error('applyOrientation failed')
    }
  }

  // ---- 锁定按钮（锁定方向 + 仅显示锁定按钮 + 禁手势）----
  toggleLock(): void {
    this.cancelHideTimer()
    this.locked = !this.locked
    this.commandHandler?.('lock', this.locked)
    this.showControlsAutoHide()
    this.applyOrientation()
  }

  // ---- 显示控件并 3s 自动隐藏 ----
  showControlsAutoHide(): void {
    if (!this.active) {
      return
    }
    this.cancelHideTimer()
    this.hideTimerId = setTimeout(() => {
      if (this.active) {
        this.hideAllControls()
      }
    }, 3000)
    this.showControls()
  }

  // ---- 按锁定态与各开关显示控件 ----
  showControls(): void {
    this.showLock = true
    if (this.locked) {
      this.showTitle = false
      this.showChip = false
      this.showRotate = false
      return
    }
    if (this.title !== '') {
      this.showTitle = true
    }
    if (this.speedAdjustable) {
      this.showChip = true
    }
    if (this.orientationSupported) {
      this.showRotate = true
    }
  }

  // ---- 隐藏全部控件 ----
  hideAllControls(): void {
    this.showTitle = false
    this.showChip = false
    this.showLock = false
    this.showRotate = false
  }

  cancelHideTimer(): void {
    if (this.hideTimerId >= 0) {
      clearTimeout(this.hideTimerId)
      this.hideTimerId = -1
    }
  }

  // ---- 手势 ----
  handleTouch(event: TouchEvent): void {
    const touch = event.touches[0]
    const width = this.widthVp
    const height = this.heightVp
    if (width <= 0 || height <= 0) {
      return
    }
    if (event.type === TouchType.Down) {
      this.downX = touch.x
      this.downY = touch.y
      // 边缘忽略：y<48dp、y>H-72dp、x<24dp、x>W-48dp
      if (this.downY < 48 || this.downY > height - 72 || this.downX < 24 || this.downX > width - 48) {
        this.touchState = TOUCH_PASS
      } else {
        this.lastX = this.downX
        this.lastY = this.downY
        this.touchState = TOUCH_NONE
        // 按住 500ms 未动 → 长按倍速
        if (this.holdEnabled && !this.locked) {
          if (this.holdTimerId >= 0) {
            clearTimeout(this.holdTimerId)
          }
          this.holdTimerId = setTimeout((): void => {
            this.holdTimerId = -1
            if (this.touchState === TOUCH_NONE) {
              this.startHold()
            }
          }, 500)
        }
      }
    } else if (event.type === TouchType.Move) {
      if (this.touchState === TOUCH_PASS) {
        return
      }
      const dx = touch.x - this.lastX
      const dy = touch.y - this.lastY
      this.lastX = touch.x
      this.lastY = touch.y
      // 触发阈值 12 原始像素
      const threshold = 12 / this.density
      // 位移即取消长按倍速待触发
      if (this.holdTimerId >= 0 && (Math.abs(dx) > threshold || Math.abs(dy) > threshold)) {
        clearTimeout(this.holdTimerId)
        this.holdTimerId = -1
      }
      if (!this.locked && this.touchState === TOUCH_NONE &&
        (Math.abs(dx) > threshold || Math.abs(dy) > threshold)) {
        const ady = Math.abs(dy)
        const adx = Math.abs(dx)
        if (ady > adx * 1.4) {
          if ((this.downX < width / 3 && this.brightnessEnabled) ||
            (this.downX > (width * 2) / 3 && this.volumeEnabled)) {
            const isBrightness = this.downX < width / 3
            if (isBrightness) {
              if (this.brightnessBase === -1.0) {
                this.brightnessBase = this.systemBrightness()
              }
              this.touchState = TOUCH_BRIGHTNESS
              this.showCenter(CENTER_ICON_BRIGHTNESS)
            } else {
              this.volumeBaseReady = false
              this.readVolumeBase()
              this.touchState = TOUCH_VOLUME
              this.showCenter(CENTER_ICON_VOLUME)
            }
          }
        } else if (Math.abs(dx) <= ady * 3) {
          this.touchState = TOUCH_PASS
        } else if (this.progressEnabled) {
          this.touchState = TOUCH_SEEK
          this.showCenter(CENTER_ICON_NONE)
        }
      }
      if (this.touchState === TOUCH_BRIGHTNESS || this.touchState === TOUCH_VOLUME ||
        this.touchState === TOUCH_SEEK) {
        if (this.touchState === TOUCH_SEEK) {
          this.updateSeek((touch.x - this.downX) / width)
        } else {
          // delta = (downY - curY) * 2 / H（上滑增大）
          const delta = ((this.downY - touch.y) * 2) / height
          if (this.touchState === TOUCH_BRIGHTNESS) {
            this.applyBrightness(delta)
          } else {
            this.applyVolume(delta)
          }
        }
      }
    } else if (event.type === TouchType.Up) {
      // 长按倍速松手恢复原倍速
      if (this.holdTimerId >= 0) {
        clearTimeout(this.holdTimerId)
        this.holdTimerId = -1
      }
      if (this.holding) {
        this.stopHold()
      }
      const state = this.touchState
      if (state === TOUCH_BRIGHTNESS || state === TOUCH_VOLUME || state === TOUCH_SEEK) {
        this.centerVisible = false
        if (state === TOUCH_SEEK) {
          this.commitSeek()
        }
      } else if (state === TOUCH_NONE) {
        if (this.showLock) {
          this.cancelHideTimer()
          this.hideAllControls()
        } else if (this.toolbarEnabled) {
          this.showControlsAutoHide()
        }
      }
      this.touchState = TOUCH_NONE
    }
  }

  // ---- 设置中央指示图标并显示 ----
  private showCenter(icon: number): void {
    this.centerIcon = icon
    this.centerText = ''
    this.centerVisible = true
  }

  // ---- 亮度 = base + delta，clamp 0.01..1，窗口亮度 ----
  private applyBrightness(delta: number): void {
    let value = this.brightnessBase + delta
    if (value > 1.0) {
      value = 1.0
    }
    if (value < 0.01) {
      value = 0.01
    }
    const win = this.mainWindow()
    if (win !== null) {
      try {
        win.setWindowBrightness(value).catch(() => {
        })
      } catch (error) {
        console.error('setWindowBrightness failed')
      }
    }
    this.centerText = `${Math.floor(value * 100)}%`
  }

  // 系统亮度归一化（SCREEN_BRIGHTNESS_STATUS 0..255）
  private systemBrightness(): number {
    try {
      if (this.appContext === null) {
        return 0.5
      }
      const raw = ohosSettings.getValueSync(this.appContext,
        ohosSettings.display.SCREEN_BRIGHTNESS_STATUS, '128')
      const level = Number.parseInt(raw, 10)
      if (Number.isNaN(level) || level <= 0) {
        return 0.01
      }
      return Math.min(level / 255, 1.0)
    } catch (error) {
      return 0.5
    }
  }

  // ---- 音量 = base/100 + delta，clamp 0..1，应用音量 0..100 ----
  // 平台差异备注：Android 手势调节系统媒体音量；HarmonyOS 三方应用
  // 无 setVolume 系统音量权限（仅系统应用/音量面板可调），应用音量作用于本应用全部媒体流
  // （含 WebView 视频流），为平台等价实现。
  private readVolumeBase(): void {
    try {
      const manager = audio.getAudioManager().getVolumeManager()
      manager.getAppVolumePercentage().then((value: number) => {
        this.volumeBase = value
        this.volumeBaseReady = true
      }).catch(() => {
        this.volumeBase = 0
        this.volumeBaseReady = true
      })
    } catch (error) {
      this.volumeBase = 0
      this.volumeBaseReady = true
    }
  }

  private applyVolume(delta: number): void {
    if (!this.volumeBaseReady) {
      return
    }
    let value = this.volumeBase / 100 + delta
    if (value < 0) {
      value = 0
    }
    if (value > 1) {
      value = 1
    }
    const percent = Math.floor(value * 100)
    this.centerText = `${percent}%`
    try {
      audio.getAudioManager().getVolumeManager().setAppVolumePercentage(percent).catch(() => {
      })
    } catch (error) {
      console.error('setAppVolumePercentage failed')
    }
  }

  // ---- seek 预览 ±MM:SS（秒 = fraction * min(duration, 300)）----
  private updateSeek(fraction: number): void {
    const seconds = Math.trunc(fraction * Math.min(this.duration, 300))
    this.seekSeconds = seconds
    const sign = seconds >= 0 ? '+' : '-'
    const abs = Math.abs(seconds)
    this.centerText = `${sign}${pad2(Math.floor(abs / 60))}:${pad2(abs % 60)}`
  }

  // ---- UP 提交 seek ----
  private commitSeek(): void {
    if (this.commandHandler !== null) {
      this.commandHandler('seek', this.seekSeconds)
    } else if (this.controller !== null) {
      try {
        this.controller.runJavaScript(seekJs(this.seekSeconds)).catch(() => {
        })
      } catch (error) {
        console.error('seek failed')
      }
    }
    this.seekSeconds = 0
  }

  // ---- 速度菜单选择 ----
  setSpeed(speed: number): void {
    this.rate = speed
    this.chipText = `${formatSpeed(speed)}X`
    if (this.commandHandler !== null) {
      this.commandHandler('rate', speed)
    } else if (this.controller !== null) {
      try {
        this.controller.runJavaScript(speedJs(speed)).catch(() => {
        })
      } catch (error) {
        console.error('set speed failed')
      }
    }
    this.showControlsAutoHide()
  }

  // 长按进入倍速播放
  private startHold(): void {
    if (this.holding || !this.speedAdjustable) {
      return
    }
    this.holding = true
    this.holdSavedRate = this.rate
    if (this.commandHandler !== null) {
      this.commandHandler('hold', 2.0)
    } else try {
      this.controller?.runJavaScript(holdJs(2.0)).catch(() => {
      })
    } catch (error) {
      console.error('hold speed failed')
    }
    this.rate = 2.0
    this.centerIcon = CENTER_ICON_NONE
    this.centerText = this.localized('player_speeding')
    this.centerVisible = true
  }

  private stopHold(): void {
    if (!this.holding) {
      return
    }
    this.holding = false
    this.centerVisible = false
    if (this.commandHandler !== null) {
      this.commandHandler('release', this.holdSavedRate)
    } else try {
      this.controller?.runJavaScript(holdJs(0)).catch(() => {
      })
    } catch (error) {
      console.error('restore speed failed')
    }
    this.rate = this.holdSavedRate
    this.chipText = `${formatSpeed(this.holdSavedRate)}X`
  }

  // 资源字符串（app.string.<name>）
  private localized(name: string): string {
    try {
      if (this.appContext !== null) {
        return this.appContext.resourceManager.getStringByNameSync(name)
      }
    } catch (error) {
    }
    return name
  }

  // ---- 返回键退出入口 ----
  requestExit(): void {
    try {
      this.exitHandler?.exitFullScreen()
    } catch (error) {
      this.end()
    }
  }

  // ---- 退出全屏 ----
  end(): void {
    if (!this.active) {
      return
    }
    // 退出时若长按倍速未释放，恢复原倍速并清计时器
    if (this.holdTimerId >= 0) {
      clearTimeout(this.holdTimerId)
      this.holdTimerId = -1
    }
    if (this.holding) {
      this.stopHold()
    }
    // 恢复进入前方向 = 应用方向设置接管
    if (this.appContext !== null) {
      applyOrientationSetting(this.appContext)
    }
    const win = this.mainWindow()
    if (win !== null) {
      // setKeepScreenOn(false)
      try {
        win.setWindowKeepScreenOn(false).catch(() => {
        })
      } catch (error) {
        console.error('setWindowKeepScreenOn(false) failed')
      }
      // 恢复状态栏显隐
      applyStatusBarVisible(win, this.settings.showStatusBar && !this.settings.fullScreen)
      // 恢复系统亮度
      try {
        win.setWindowBrightness(-1).catch(() => {
        })
      } catch (error) {
        console.error('reset brightness failed')
      }
    }
    this.brightnessBase = -1.0
    this.cancelHideTimer()
    this.active = false
    this.pictureInPictureActive = false
    this.centerVisible = false
    this.hideAllControls()
    this.locked = false
    this.touchState = TOUCH_NONE
    try {
      this.exitHandler?.exitFullScreen()
    } catch (error) {
      // 已退出时忽略
    }
    this.exitHandler = null
    this.controller = null
    this.commandHandler = null
  }

  syncPictureInPicture(active: boolean): void {
    this.pictureInPictureActive = active
  }
}

/**
 * 全屏视频覆盖层。
 * 视频渲染在下方 Web 内，本层透明覆盖窗口：透明根节点接收手势并透传给 Web。
 */
@ComponentV2
export struct VideoPlayerOverlay {
  private state: VideoOverlayState = VideoOverlayState.getInstance()

  build() {
    if (this.state.active) {
      Stack() {
        // 顶部渐变 spacer（32dp，#90000000 → 透明）+ 标题（14sp 白）
        Column() {
          if (this.state.showTitle) {
            Column()
              .width('100%')
              .height(32)
              .linearGradient({
                direction: GradientDirection.Bottom,
                colors: [['#90000000', 0], ['#00000000', 1]]
              })
            Text(this.state.title)
              .fontSize(14)
              .fontColor('#FFFFFF')
              .maxLines(1)
              .textOverflow({ overflow: TextOverflow.Ellipsis })
              .padding(16)
              .margin({ right: 56 })
              .width('100%')
          }
        }
        .width('100%')
        .alignItems(HorizontalAlign.Start)
        .position({ x: 0, y: 0 })
        .hitTestBehavior(HitTestMode.None)

        // 中央手势指示（18dp bold 白 + 24dp 图标）
        if (this.state.centerVisible) {
          Row({ space: 8 }) {
            if (this.state.centerIcon === CENTER_ICON_BRIGHTNESS) {
              Image($r('app.media.uia_ic_video_brightness'))
                .width(24)
                .height(24)
                .fillColor('#FFFFFF')
            } else if (this.state.centerIcon === CENTER_ICON_VOLUME) {
              Image($r('app.media.uia_ic_video_volume'))
                .width(24)
                .height(24)
                .fillColor('#FFFFFF')
            }
            Text(this.state.centerText)
              .fontSize(18)
              .fontWeight(FontWeight.Bold)
              .fontColor('#FFFFFF')
              .maxLines(1)
          }
          .padding(16)
          .alignItems(VerticalAlign.Center)
          .hitTestBehavior(HitTestMode.None)
        }

        // 右侧按钮列：速度 chip、锁定、旋转；40dp 圆形 #33000000 底，图标 20dp
        Row() {
          Column({ space: 8 }) {
            if (this.state.showChip) {
              // 倍速 chip 描述「播放速度，当前 %1$s 倍」
              Row() {
                Text(this.state.chipText)
                  .fontSize(11)
                  .fontWeight(FontWeight.Bold)
                  .fontColor('#FFFFFF')
              }
              .width(40)
              .height(40)
              .borderRadius(20)
              .backgroundColor('#33000000')
              .justifyContent(FlexAlign.Center)
              .alignItems(VerticalAlign.Center)
              .accessibilityText($r('app.string.orig_qu', this.state.chipText))
              .onClick(() => {
                this.showSpeedMenu()
              })
            }
            if (this.state.showLock) {
              Row() {
                Image(this.state.locked
                  ? $r('app.media.uia_ic_video_lock')
                  : $r('app.media.uia_ic_video_unlock'))
                  .width(20)
                  .height(20)
                  .fillColor('#FFFFFF')
              }
              .width(40)
              .height(40)
              .borderRadius(20)
              .backgroundColor('#33000000')
              .justifyContent(FlexAlign.Center)
              .alignItems(VerticalAlign.Center)
              // 锁定态播报「解锁」/「锁定」
              .accessibilityText(this.state.locked
                ? $r('app.string.orig_a0b') : $r('app.string.orig_ml'))
              .onClick(() => {
                this.state.toggleLock()
              })
            }
            if (this.state.showRotate) {
              Row() {
                Image($r('app.media.uia_ic_video_rotate'))
                  .width(20)
                  .height(20)
                  .fillColor('#FFFFFF')
              }
              .width(40)
              .height(40)
              .borderRadius(20)
              .backgroundColor('#33000000')
              .justifyContent(FlexAlign.Center)
              .alignItems(VerticalAlign.Center)
              // 工程自有控件，复用 screen_orientation 资源消灭硬编码
              .accessibilityText($r('app.string.screen_orientation'))
              .onClick(() => {
                this.showOrientationMenu()
              })
            }
          }
          .alignItems(HorizontalAlign.Center)
          .height('100%')
          .justifyContent(FlexAlign.Center)
          .margin({ right: 16 })
        }
        .width('100%')
        .height('100%')
        .justifyContent(FlexAlign.End)
        .alignItems(VerticalAlign.Center)
        .hitTestBehavior(HitTestMode.None)
      }
      .width('100%')
      .height('100%')
      .hitTestBehavior(HitTestMode.Transparent)
      .onTouch((event: TouchEvent) => {
        this.state.handleTouch(event)
      })
    }
  }

  // 速度菜单（78dp 宽列表，档位 5.0..0.5）
  private showSpeedMenu(): void {
    this.state.cancelHideTimer()
    const sheets: Array<SheetInfo> = VIDEO_SPEEDS.map((speed: number): SheetInfo => {
      return {
        title: formatSpeed(speed),
        action: (): void => {
          this.state.setSpeed(speed)
        }
      }
    })
    this.getUIContext().showActionSheet({
      title: '',
      message: '',
      sheets: sheets
    })
  }

  // 方向菜单（110dp 宽列表：自动/横屏/竖屏/跟随系统）
  private showOrientationMenu(): void {
    this.state.cancelHideTimer()
    const items: string[] = ['自动', '横屏', '竖屏', '跟随系统']
    const sheets: Array<SheetInfo> = items.map((item: string, index: number): SheetInfo => {
      return {
        title: item,
        action: (): void => {
          this.state.settings.setVideoOrientation(index)
          this.state.applyOrientation()
        }
      }
    })
    this.getUIContext().showActionSheet({
      title: '',
      message: '',
      sheets: sheets
    })
  }
}
