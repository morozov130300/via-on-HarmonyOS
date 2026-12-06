// 原版「页面重定向控制」的会话态（q4.p.n 的放行机制）。
//
// 原版实现：询问后用户点「允许一次」→ r4.a.u(str)（r4/d.java:561-591）
//   → new k(str, 0, null, false) → shouldOverrideUrlLoading → q4.p.n 读到 k.a()==0
//   → 立刻 return false 放行。
// 也就是说原版**不是**按 URL 匹配放行，而是靠这次二次加载携带的 k.a()==0 标记一次性通过。
//
// 鸿蒙侧 loadUrl 无法携带自定义标记，故用「待放行目标」单值模拟该标记：
//   allow(target) 记录目标 → onLoadIntercept 遇到同一目标时消费并放行 → 立刻清空。
// 用单值而非「来源页+目标」复合键：放行瞬间 tab.url 可能已被导航流程改写，
// 复合键会算不中而反复弹询问。
export class RedirectControl {
    private static instance: RedirectControl | null = null;
    private pendingUrl: string = '';
    static getInstance(): RedirectControl {
        if (RedirectControl.instance === null) {
            RedirectControl.instance = new RedirectControl();
        }
        return RedirectControl.instance;
    }
    allow(targetUrl: string): void {
        this.pendingUrl = targetUrl;
    }
    // 取用即消费：命中同一目标返回 true 并清空，等价原版 k.a()==0 的一次性放行
    consume(targetUrl: string): boolean {
        if (this.pendingUrl === '' || this.pendingUrl !== targetUrl) {
            return false;
        }
        this.pendingUrl = '';
        return true;
    }
}
