package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Base64;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.tuyafeng.blocker.utils.FilterUtils;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ae {
    public static final String c = "ae";
    public static final WebResourceResponse d = new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
    public static final WebResourceResponse e = new WebResourceResponse("image/gif", "UTF-8", new ByteArrayInputStream(Base64.decode("R0lGODlhAQABAID/AMDAwAAAACH5BAEAAAAALAAAAAABAAEAAAICRAEAOw==", 0)));
    public final z11 a;
    public final Map b = new HashMap();

    public ae(z11 z11Var) {
        this.a = z11Var;
    }

    public static ae m(Context context, String str, String str2, boolean z, int i) {
        return new ae(new if0(new ah1(context), new v90(str), new b21(str2), z, i));
    }

    public void a(String str) {
        if (str == null || str.isEmpty() || str.charAt(0) == '!') {
            return;
        }
        this.a.d(str);
    }

    public boolean b(String str) {
        return this.a.f(str) != null;
    }

    public FilterUtils.DownloadResult c(c21 c21Var) throws Throwable {
        String strC = c21Var.c();
        FilterUtils.DownloadResult downloadResultC = FilterUtils.c(c21Var.g(), strC);
        if (downloadResultC == FilterUtils.DownloadResult.FAILED) {
            return downloadResultC;
        }
        synchronized (this.a) {
            try {
                c21 c21Var2 = (c21) this.b.get(strC);
                FilterUtils.DownloadResult downloadResult = FilterUtils.DownloadResult.CHANGED;
                if (downloadResultC == downloadResult) {
                    FilterUtils.b(c21Var);
                    this.b.put(strC, new c21(c21Var));
                } else if (c21Var.equals(c21Var2)) {
                    c21Var.a(c21Var2);
                    return downloadResult;
                }
                return downloadResultC;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String d() {
        return this.a.o();
    }

    public String e() {
        return this.a.k();
    }

    public String f(String str) {
        return this.a.g(str);
    }

    public List g() {
        return this.a.i();
    }

    public boolean h() {
        return this.a.e();
    }

    public void i() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.a.n();
        de.a(c, "load all filters done, cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
    }

    public ah2 j(WebResourceRequest webResourceRequest, String str) {
        return this.a.l(webResourceRequest, str);
    }

    public ah2 k(String str, int i, String str2) {
        return this.a.b(str, i, str2);
    }

    public ah2 l(String str, String str2) {
        return this.a.p(str, str2);
    }

    public boolean n() {
        synchronized (this.a) {
            try {
                if (this.b.isEmpty()) {
                    return true;
                }
                return q(this.a.i(), false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(String str) {
        if (str == null || str.isEmpty() || str.charAt(0) == '!') {
            return;
        }
        this.a.c(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0012  */
    public boolean p(String str, List list) {
        boolean z;
        boolean z2;
        synchronized (this.a) {
            z = true;
            if (str != null) {
                try {
                    if (this.a.m(str)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                z2 = false;
            }
            if (list.isEmpty() || !this.a.a(list)) {
                z = z2;
            }
            if (z) {
                i();
            }
        }
        return z;
    }

    public final boolean q(List list, boolean z) {
        Iterator it = list.iterator();
        boolean zH = z;
        boolean z2 = false;
        while (it.hasNext()) {
            c21 c21Var = (c21) it.next();
            c21 c21Var2 = (c21) this.b.get(c21Var.c());
            if (c21Var.equals(c21Var2)) {
                c21Var.a(c21Var2);
                zH |= c21Var.h();
                z2 = true;
            }
        }
        if (!z && !z2) {
            this.b.clear();
            return false;
        }
        if (!this.a.h(list)) {
            return false;
        }
        if (zH) {
            this.a.n();
        }
        this.b.clear();
        return true;
    }

    public boolean r(String str) {
        synchronized (this.a) {
            try {
                if (!this.a.m(str)) {
                    return false;
                }
                this.a.n();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s(List list) {
        synchronized (this.a) {
            q(list, true);
        }
    }

    public void t(boolean z) {
        synchronized (this.a) {
            try {
                if (this.a.j(z)) {
                    this.a.n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean u(WebResourceRequest webResourceRequest, String str) {
        ah2 ah2VarJ = j(webResourceRequest, str);
        return (ah2VarJ == null || ah2VarJ.g()) ? false : true;
    }

    public boolean v(String str, String str2) {
        ah2 ah2VarL = l(str, str2);
        return (ah2VarL == null || ah2VarL.g()) ? false : true;
    }

    public boolean w(String str, String str2) {
        ah2 ah2VarK = k(str, (str == null ? 0 : FilterUtils.h(str, str2)) | 4096, str2);
        return (ah2VarK == null || ah2VarK.g()) ? false : true;
    }
}
