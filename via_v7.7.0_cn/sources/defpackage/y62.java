package defpackage;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class y62 {
    public v72 a;
    public WebView b;
    public boolean c;
    public boolean d;
    public int e = -1;

    public y62 b(WebView webView) {
        this.b = webView;
        return this;
    }

    public y62 c(boolean z) {
        this.c = z;
        return this;
    }

    public void d() {
        this.a.setSystemOrientation(this.e);
        String strG = sj3.a.g(this.b.getUrl());
        boolean z = false;
        this.a.setVolumeGestureEnabled(this.c && uu.X(strG));
        this.a.setBrightnessGestureEnabled(this.c && uu.X(strG));
        v72 v72Var = this.a;
        if (this.d && uu.W(strG)) {
            z = true;
        }
        v72Var.setToolbarEnabled(z);
        im3.p(this.b).B(new Runnable() { // from class: x62
            @Override // java.lang.Runnable
            public final void run() {
                this.c.h();
            }
        });
    }

    public void e() {
        this.a.setControllerCallback(null);
        im3.p(this.b).C();
    }

    public y62 f(int i) {
        this.e = i;
        return this;
    }

    public y62 g(boolean z) {
        this.d = z;
        return this;
    }

    public final void h() {
        im3 im3VarP = im3.p(this.b);
        String strG = sj3.a.g(this.b.getUrl());
        int iS = im3VarP.s();
        int iQ = im3VarP.q();
        v72 v72Var = this.a;
        if (iS <= 0) {
            iS = 16;
        }
        if (iQ <= 0) {
            iQ = 9;
        }
        v72Var.H(iS, iQ);
        boolean zT = im3VarP.t();
        v72 v72Var2 = this.a;
        if (!zT) {
            v72Var2.setControllerCallback(null);
            return;
        }
        v72Var2.setSpeedAdjustable(uu.Q(strG));
        this.a.setProgressGestureEnabled(this.c && uu.R(strG));
        this.a.setControllerCallback(im3VarP);
    }

    public y62 i(v72 v72Var) {
        this.a = v72Var;
        return this;
    }
}
