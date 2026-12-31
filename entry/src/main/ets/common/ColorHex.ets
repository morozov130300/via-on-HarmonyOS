export function hexByte(value: number): string {
  return value.toString(16).padStart(2, '0')
}

// 只保留 RGB，供需要六位数字的样式和带 # 的颜色值共用。
export function hex6(argb: number): string {
  return (argb & 0xFFFFFF).toString(16).padStart(6, '0')
}

// SRC_IN：目标色的透明度与图标逐像素的覆盖率相乘。
export function iconTintMatrix(color: number): number[] {
  const alpha = ((color >>> 24) & 0xFF) / 255
  const red = ((color >>> 16) & 0xFF) / 255
  const green = ((color >>> 8) & 0xFF) / 255
  const blue = (color & 0xFF) / 255
  return [0, 0, 0, 0, red, 0, 0, 0, 0, green, 0, 0, 0, 0, blue, 0, 0, 0, alpha, 0]
}
