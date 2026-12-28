export function canUseSystemScanner(): boolean {
  return canIUse('SystemCapability.Multimedia.Scan.ScanBarcode')
}
