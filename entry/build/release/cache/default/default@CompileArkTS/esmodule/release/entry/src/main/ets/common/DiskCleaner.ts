import fileIo from "@ohos:file.fs";
import Logger from "@normalized:N&&&entry/src/main/ets/common/Logger&";
import type { BusinessError } from "@ohos:base";
const TAG: string = 'DiskCleaner';
// 原版 o0.c(File)：递归删子项 → 删自身；返回 true 表示已删除或不存在。
export function removeDirRecursive(path: string): boolean {
    try {
        if (!fileIo.accessSync(path)) {
            return true;
        }
    }
    catch (error) {
        return true;
    }
    let stat: fileIo.Stat;
    try {
        stat = fileIo.statSync(path);
    }
    catch (error) {
        return true;
    }
    if (stat.isDirectory()) {
        let names: string[] = [];
        try {
            names = fileIo.listFileSync(path);
        }
        catch (error) {
            return false;
        }
        for (let i = 0; i < names.length; i++) {
            removeDirRecursive(`${path}/${names[i]}`);
        }
        try {
            fileIo.rmdirSync(path);
            return true;
        }
        catch (error) {
            Logger.error(TAG, 'rmdir failed:', path);
            return false;
        }
    }
    try {
        fileIo.unlinkSync(path);
        return true;
    }
    catch (error) {
        Logger.error(TAG, 'unlink failed:', path);
        return false;
    }
}
// 原版 b0.i(context) → o0.a(context) + b0.o(context)：
// 清空应用 cacheDir（含 ArkWeb cache/web、preload_caches、blobShader、ddkShader、rawheap），
// 保留 filesDir/__arkweb 中的 Cookie/IndexedDB（对应原版「不删 Default 目录」语义）。
// 注意：调用方应确保 WebviewController.removeAllCache(true) 已先执行（清 ArkWeb 内存+磁盘缓存）。
export function clearAllCache(context: Context): void {
    try {
        removeDirRecursive(context.cacheDir);
        // 重建空 cacheDir，避免系统组件后续写入失败
        if (!fileIo.accessSync(context.cacheDir)) {
            fileIo.mkdirSync(context.cacheDir);
        }
    }
    catch (error) {
        Logger.error(TAG, 'clear cacheDir failed:', `${(error as BusinessError).code}`);
    }
}
