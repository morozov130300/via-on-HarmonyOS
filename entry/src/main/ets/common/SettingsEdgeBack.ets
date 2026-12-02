export class SettingsEdgeBackTracker {
  private edgeSwipe: boolean = false

  onPanStart(event: GestureEvent): void {
    this.edgeSwipe = false
    const fingers = event.fingerList
    if (fingers === undefined || fingers.length === 0) {
      return
    }
    const finger = fingers[0]
    if (finger === undefined || finger === null) {
      return
    }
    const displayX = finger.displayX
    this.edgeSwipe = displayX >= 0 && displayX <= 32
  }

  onPanUpdate(event: GestureEvent): void {
    if (this.edgeSwipe && (event.offsetX <= 0 || Math.abs(event.offsetY) > Math.abs(event.offsetX))) {
      this.edgeSwipe = false
    }
  }

  onPanEnd(event: GestureEvent, onBack: () => void): void {
    if (this.edgeSwipe && event.offsetX >= 80 && event.offsetX > Math.abs(event.offsetY)) {
      onBack()
    }
    this.reset()
  }

  private reset(): void {
    this.edgeSwipe = false
  }
}
