import { uiMaterial } from '@kit.ArkUI'
import { AppSettings } from './Settings'

// 仅在实验开关打开且设备支持时创建材质。所有窗口沿用同一份只读配置。
export class ImmersiveLight {
  private static instance: ImmersiveLight | undefined = undefined
  private static supported: boolean | undefined = undefined

  readonly dialog: uiMaterial.Material = new uiMaterial.ImmersiveMaterial({
    style: uiMaterial.ImmersiveStyle.ULTRA_THICK
  })
  readonly menu: uiMaterial.Material = new uiMaterial.ImmersiveMaterial({
    style: uiMaterial.ImmersiveStyle.THICK
  })
  readonly regular: uiMaterial.Material = new uiMaterial.ImmersiveMaterial()
  readonly select: uiMaterial.Material = new uiMaterial.ImmersiveMaterial({
    style: uiMaterial.ImmersiveStyle.ULTRA_THIN,
    interactive: true,
    lightEffect: {}
  })

  static get current(): ImmersiveLight | undefined {
    if (!AppSettings.getInstance().immersiveLight) {
      return undefined
    }
    if (ImmersiveLight.supported === undefined) {
      ImmersiveLight.supported = uiMaterial.isImmersiveMaterialSupported()
    }
    if (!ImmersiveLight.supported) {
      return undefined
    }
    if (ImmersiveLight.instance === undefined) {
      ImmersiveLight.instance = new ImmersiveLight()
    }
    return ImmersiveLight.instance
  }

  // 系统背板与内容层只保留一层底色。无系统背板的自绘弹层始终保留自身背景。
  static get hostColor(): Color | undefined {
    return ImmersiveLight.current ? undefined : Color.Transparent
  }

  static innerColor(color: ResourceColor, systemBacked: boolean = true): ResourceColor {
    return systemBacked && ImmersiveLight.current ? Color.Transparent : color
  }
}
