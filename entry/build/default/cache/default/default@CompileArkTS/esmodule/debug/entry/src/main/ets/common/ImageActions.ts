import http from "@ohos:net.http";
import fileIo from "@ohos:file.fs";
import util from "@ohos:util";
import pasteboard from "@ohos:pasteboard";
import photoAccessHelper from "@ohos:file.photoAccessHelper";
import image from "@ohos:multimedia.image";
import abilityAccessCtrl from "@ohos:abilityAccessCtrl";
import type { Permissions } from "@ohos:abilityAccessCtrl";
import type { PermissionRequestResult } from "@ohos:abilityAccessCtrl";
import type common from "@ohos:app.ability.common";
// v7.5.0 对齐（原版 PageImageActions.java）：
//   复制图片（7.5.0 新增）：图片字节 → pasteboard MIMETYPE_PIXELMAP →「已复制图片」；
//   保存图片（本工程对齐）：图片字节 → photoAccessHelper 写入系统相册
//   （需 ohos.permission.WRITE_IMAGEVIDEO 受限权限，调试 ACL 授权、上架需审批）。
const DOWNLOAD_UA: string = 'Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) ' +
    'Chrome/120.0.0.0 Mobile Safari/537.36';
// 拉取图片字节（http/data:image/file 复用）
async function fetchImageBytes(src: string, referer: string, ua: string): Promise<Uint8Array | null> {
    let bytes: Uint8Array | null = null;
    if (src.startsWith('data:')) {
        const comma = src.indexOf(',');
        if (comma < 0) {
            return null;
        }
        try {
            bytes = new util.Base64Helper().decodeSync(src.substring(comma + 1));
        }
        catch (error) {
            return null;
        }
    }
    else if (src.startsWith('file://')) {
        try {
            const file = fileIo.openSync(src, fileIo.OpenMode.READ_ONLY);
            const stat = fileIo.statSync(file.fd);
            const buf = new ArrayBuffer(stat.size);
            fileIo.readSync(file.fd, buf);
            fileIo.closeSync(file);
            bytes = new Uint8Array(buf);
        }
        catch (error) {
            return null;
        }
    }
    else {
        const client = http.createHttp();
        try {
            const resp = await client.request(src, {
                method: http.RequestMethod.GET,
                header: {
                    'User-Agent': ua !== '' ? ua : DOWNLOAD_UA,
                    'Referer': referer
                },
                expectDataType: http.HttpDataType.ARRAY_BUFFER,
                connectTimeout: 15000,
                readTimeout: 30000
            });
            if (resp.responseCode >= 200 && resp.responseCode < 300 && resp.result instanceof ArrayBuffer) {
                bytes = new Uint8Array(resp.result);
            }
        }
        catch (error) {
            bytes = null;
        }
        finally {
            client.destroy();
        }
    }
    if (bytes === null || bytes.byteLength === 0) {
        return null;
    }
    return bytes;
}
// 复制图片到剪贴板（MIMETYPE_PIXELMAP）。返回 true →「已复制图片」
export async function copyImageToPasteboard(src: string, referer: string, ua: string): Promise<boolean> {
    const bytes = await fetchImageBytes(src, referer, ua);
    if (bytes === null) {
        return false;
    }
    try {
        const source = image.createImageSource(bytes.buffer as ArrayBuffer);
        const pixelmap = await source.createPixelMap();
        source.release();
        const data = pasteboard.createData(pasteboard.MIMETYPE_PIXELMAP, pixelmap);
        await pasteboard.getSystemPasteboard().setData(data);
        return true;
    }
    catch (error) {
        return false;
    }
}
// 保存图片到系统相册（photoAccessHelper.createAsset + packToFile；WRITE_IMAGEVIDEO 须先授权）
export async function saveImageToGallery(context: Context, src: string, referer: string, ua: string, suggestedName: string): Promise<boolean> {
    const bytes = await fetchImageBytes(src, referer, ua);
    if (bytes === null) {
        return false;
    }
    let pixelmap: image.PixelMap | null = null;
    try {
        const source = image.createImageSource(bytes.buffer as ArrayBuffer);
        pixelmap = await source.createPixelMap();
        source.release();
    }
    catch (error) {
        return false;
    }
    const helper = photoAccessHelper.getPhotoAccessHelper(context);
    // createAsset(path 后缀)：jpg/webp 按源后缀，兜底 png；packToFile 直接写相册文件
    let ext = extensionOf(src, suggestedName);
    if (ext !== 'jpg' && ext !== 'webp' && ext !== 'png') {
        ext = 'png';
    }
    try {
        const uri = await helper.createAsset(photoAccessHelper.PhotoType.IMAGE, ext);
        const file = await fileIo.open(uri, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE);
        const packer = image.createImagePacker();
        const packOpts: image.PackingOption = {
            format: ext === 'png' ? 'image/png' : (ext === 'webp' ? 'image/webp' : 'image/jpeg'),
            quality: 95
        };
        await packer.packToFile(pixelmap, file.fd, packOpts);
        packer.release();
        await fileIo.close(file.fd);
        return true;
    }
    catch (error) {
        return false;
    }
}
// WRITE_IMAGEVIDEO 受限权限申请：已授权直接通过；未授权弹系统授权框
// （受限权限需调试 ACL：build-profile.json5 debug.autoGrants 同步配置）
export async function ensureImageVideoPermission(context: common.UIAbilityContext): Promise<boolean> {
    const perm: Permissions = 'ohos.permission.WRITE_IMAGEVIDEO';
    try {
        const result: PermissionRequestResult = await abilityAccessCtrl.createAtManager()
            .requestPermissionsFromUser(context, [perm]);
        return result.authResults.length > 0 && result.authResults[0] === 0;
    }
    catch (error) {
        return false;
    }
}
function extensionOf(src: string, title: string): string {
    const probe = title !== '' ? title : src;
    const dot = probe.lastIndexOf('.');
    if (dot >= 0) {
        const ext = probe.substring(dot + 1).toLowerCase();
        if (ext === 'jpg' || ext === 'jpeg') {
            return 'jpg';
        }
        if (ext === 'webp') {
            return 'webp';
        }
        if (ext === 'gif') {
            return 'gif';
        }
    }
    return 'png';
}
