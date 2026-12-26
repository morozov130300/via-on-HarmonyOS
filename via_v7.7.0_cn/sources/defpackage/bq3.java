package defpackage;

import android.webkit.CookieManager;
import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class bq3 {
    public final WebkitToCompatConverterBoundaryInterface a;

    public bq3(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.a = webkitToCompatConverterBoundaryInterface;
    }

    public z20 a(CookieManager cookieManager) {
        return new z20((WebViewCookieManagerBoundaryInterface) uj.a(WebViewCookieManagerBoundaryInterface.class, this.a.convertCookieManager(cookieManager)));
    }

    public gp3 b(WebSettings webSettings) {
        return new gp3((WebSettingsBoundaryInterface) uj.a(WebSettingsBoundaryInterface.class, this.a.convertSettings(webSettings)));
    }
}
