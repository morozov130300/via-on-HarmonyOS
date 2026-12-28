export function menuWidthVp(): number {
  const size: number = AppStorage.get<number>('uia_menu_size_vp') ?? 0
  return size > 0 ? size : 0
}
