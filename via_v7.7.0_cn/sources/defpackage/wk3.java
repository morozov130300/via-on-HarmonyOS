package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslCertificate;
import android.text.TextUtils;
import java.util.HashMap;
import mark.via.browser.FreeSelectController;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wk3 extends g5 {
    public final r82 a;
    public final a b;
    public final FreeSelectController c;
    public final HashMap d = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void C(String str);

        void J(int i);

        void Z(String str, String str2);

        void c0(f5 f5Var);

        void q(String str, String str2, SslCertificate sslCertificate);

        void w(int i);
    }

    public wk3(r82 r82Var, a aVar, FreeSelectController freeSelectController) {
        this.a = r82Var;
        this.b = aVar;
        this.c = freeSelectController;
    }

    @Override // defpackage.g5
    public void D(f5 f5Var, String str) {
        this.c.v(f5Var);
        this.d.put(Integer.valueOf(f5Var.getTabId()), Boolean.valueOf(to3.k(f5Var.getContext(), str)));
    }

    @Override // defpackage.g5
    public void G(f5 f5Var, int i) {
        boolean z = (i & 1) == 1;
        if (f5Var == null) {
            if (z) {
                this.b.c0(null);
                return;
            }
            return;
        }
        if ((i & 8) == 0) {
            this.b.J(f5Var.getTabId());
        }
        if (z) {
            this.b.c0(f5Var);
            String url = f5Var.getUrl();
            String title = f5Var.getTitle();
            SslCertificate certificate = f5Var.getCertificate();
            boolean zK = to3.k(f5Var.getContext(), url);
            this.b.C(url);
            this.b.w(zK ? 100 : f5Var.getProgress());
            if (!TextUtils.isEmpty(title)) {
                this.b.q(title, url, certificate);
            } else {
                if (zK || TextUtils.isEmpty(url)) {
                    return;
                }
                this.b.q(url, url, certificate);
            }
        }
    }

    @Override // defpackage.g5
    public void o(f5 f5Var, String str) {
        f5Var.setVisibility(0);
        if (str == null || !str.startsWith("http") || !this.a.J0() || this.a.L2()) {
            return;
        }
        f5Var.setBackgroundColor(-1);
    }

    @Override // defpackage.g5
    public void p(f5 f5Var, String str, Bitmap bitmap) {
        this.c.v(f5Var);
        boolean zK = to3.k(f5Var.getContext(), str);
        this.d.put(Integer.valueOf(f5Var.getTabId()), Boolean.valueOf(zK));
        if (f5Var.isShown()) {
            if (!TextUtils.isEmpty(str) && !zK && this.a.e() && this.a.t1() && this.a.f2().t()) {
                f5Var.setVisibility(8);
            }
            this.b.C(str);
        }
        if (zK) {
            return;
        }
        this.b.J(f5Var.getTabId());
    }

    @Override // defpackage.g5
    public void t(f5 f5Var, int i) {
        if (f5Var.isShown()) {
            Boolean bool = (Boolean) this.d.get(Integer.valueOf(f5Var.getTabId()));
            Boolean bool2 = Boolean.FALSE;
            a aVar = this.b;
            if (bool == bool2) {
                aVar.w(i);
            } else {
                aVar.w(100);
            }
        }
    }

    @Override // defpackage.g5
    public void v(f5 f5Var, final Bitmap bitmap) {
        this.b.J(f5Var.getTabId());
        if (bitmap == null) {
            return;
        }
        final Context context = f5Var.getContext();
        final String url = f5Var.getUrl();
        l7.b(new Runnable() { // from class: vk3
            @Override // java.lang.Runnable
            public final void run() {
                dz0.f(context, url, bitmap);
            }
        });
    }

    @Override // defpackage.g5
    public void y(f5 f5Var, String str) {
        String url = f5Var.getUrl();
        if (f5Var.isShown()) {
            this.b.q(str, url, f5Var.getCertificate());
        }
        this.b.Z(str, url);
        this.b.J(f5Var.getTabId());
    }

    @Override // defpackage.g5
    public void z(f5 f5Var, final String str, boolean z) {
        if (str.contains("favicon.ico")) {
            return;
        }
        sj3 sj3Var = sj3.a;
        final String url = f5Var.getUrl();
        if (sj3Var.m(url)) {
            return;
        }
        final String strM = if3.m(f5Var.getContext());
        l7.b(new Runnable() { // from class: uk3
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if3.b(strM, str, url);
            }
        });
    }
}
