package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class mp3 {
    public static final Uri a = Uri.parse("*");
    public static final Uri b = Uri.parse("");
    public static final WeakHashMap c = new WeakHashMap();

    public static co2 a(WebView webView, String str, Set set) {
        if (op3.W.d()) {
            return f(webView).a(str, (String[]) set.toArray(new String[0]));
        }
        throw op3.a();
    }

    public static WebViewProviderBoundaryInterface b(WebView webView) {
        return d().createWebView(webView);
    }

    public static PackageInfo c() {
        if (Build.VERSION.SDK_INT >= 26) {
            return x4.a();
        }
        try {
            return e();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static tp3 d() {
        return pp3.d();
    }

    public static PackageInfo e() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static sp3 f(WebView webView) {
        if (!op3.B0.d()) {
            return new sp3(b(webView));
        }
        WeakHashMap weakHashMap = c;
        sp3 sp3Var = (sp3) weakHashMap.get(webView);
        if (sp3Var != null) {
            return sp3Var;
        }
        sp3 sp3Var2 = new sp3(b(webView));
        weakHashMap.put(webView, sp3Var2);
        return sp3Var2;
    }

    public static boolean g() {
        if (op3.S.d()) {
            return d().getStatics().isMultiProcessEnabled();
        }
        throw op3.a();
    }
}
