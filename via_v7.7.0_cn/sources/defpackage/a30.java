package defpackage;

import android.webkit.CookieManager;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class a30 {
    public static z20 a(CookieManager cookieManager) {
        return pp3.c().a(cookieManager);
    }

    public static List b(CookieManager cookieManager, String str) {
        if (op3.a0.d()) {
            return a(cookieManager).a(str);
        }
        throw op3.a();
    }
}
