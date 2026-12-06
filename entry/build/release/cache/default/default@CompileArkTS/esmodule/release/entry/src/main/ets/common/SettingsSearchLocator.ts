// 矩形测量结果（getRectangleById 返回 ComponentInfo，x/y/width/height 为 Length）
interface RectLike {
    x?: Length;
    y?: Length;
    width?: Length;
    height?: Length;
}
// 设置搜索定位器：目标页解析搜索参数，滚动到被索引行并在其位置播放 1800ms 渐隐高亮
// 对照原版 mark/via/settings/search/SettingsSearchLocator：
// settings_search_target（行 id）+ settings_search_consumed（防重复）
export class SearchTargetHost {
    scroller: Scroller;
    show: (x: number, y: number, w: number, h: number) => void;
    constructor(scroller: Scroller, show: (x: number, y: number, w: number, h: number) => void) {
        this.scroller = scroller;
        this.show = show;
    }
}
export function parseSearchTarget(params: string): string {
    if (params === '' || params === undefined) {
        return '';
    }
    try {
        const obj = JSON.parse(params) as Record<string, string>;
        return obj.target ?? '';
    }
    catch (e) {
        return '';
    }
}
// 目标页调用：延时等首帧布局完成，测量行位置后滚动定位，再在行位置播放高亮
export function consumeSearchTarget(ui: UIContext, params: string, host: SearchTargetHost): void {
    const target = parseSearchTarget(params);
    if (target === '') {
        return;
    }
    setTimeout(() => {
        let rect: RectLike;
        try {
            const comp = ui.getComponentUtils();
            rect = comp.getRectangleById(target) as object as RectLike;
            const scrollRect = comp.getRectangleById('searchScroll') as object as RectLike;
            const y = Number(rect.y) - Number(scrollRect.y);
            host.scroller.scrollTo({ xOffset: 0, yOffset: Math.max(y, 0),
                animation: { duration: 220, curve: Curve.EaseInOut } });
        }
        catch (e) {
            // 行未找到（页面布局差异）：不滚动不高亮
            return;
        }
        // 高亮矩形相对 NavDestination（searchRoot）定位
        try {
            const rootRect = ui.getComponentUtils().getRectangleById('searchRoot') as object as RectLike;
            host.show(Number(rect.x) - Number(rootRect.x), Number(rect.y) - Number(rootRect.y), Number(rect.width), Number(rect.height));
        }
        catch (e) {
        }
    }, 100);
}
