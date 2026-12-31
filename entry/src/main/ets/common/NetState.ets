import { connection } from '@kit.NetworkKit'

// 为「仅 Wi-Fi 有图」提供当前网络状态。
@ObservedV2
export class NetMonitor {
  private static instance: NetMonitor | null = null
  @Trace onWifi: boolean = false
  private started: boolean = false
  private receivedChange: boolean = false

  static getInstance(): NetMonitor {
    if (NetMonitor.instance === null) {
      NetMonitor.instance = new NetMonitor()
    }
    return NetMonitor.instance
  }

  start(): void {
    if (this.started) {
      return
    }
    this.started = true
    this.readInitialNetwork()
    try {
      const conn = connection.createNetConnection()
      conn.on('netCapabilitiesChange', (info: connection.NetCapabilityInfo) => {
        this.receivedChange = true
        this.updateWifi(info.netCap)
      })
      conn.register(() => {
      })
    } catch (error) {
      console.error('register net connection failed')
    }
  }

  private async readInitialNetwork(): Promise<void> {
    try {
      const handle = await connection.getDefaultNet()
      const caps = await connection.getNetCapabilities(handle)
      // 等待查询期间收到的网络变化优先。
      if (!this.receivedChange) {
        this.updateWifi(caps)
      }
    } catch (error) {
      console.error('read initial network failed')
    }
  }

  private updateWifi(caps: connection.NetCapabilities): void {
    this.onWifi = caps.bearerTypes.includes(connection.NetBearType.BEARER_WIFI)
  }
}
