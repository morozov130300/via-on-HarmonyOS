package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ud3 extends g5 {
    public final vd3 a;
    public final r82 b;
    public final a c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void b0(int i);
    }

    public ud3(vd3 vd3Var, r82 r82Var, a aVar) {
        this.a = vd3Var;
        this.b = r82Var;
        this.c = aVar;
    }

    public static /* synthetic */ void J(ud3 ud3Var, WeakReference weakReference, String str) {
        ud3Var.getClass();
        f5 f5Var = (f5) weakReference.get();
        if (f5Var == null) {
            return;
        }
        int iE = vp3.e(f5Var);
        if (iE == 0) {
            iE = e00.a(f5Var.getContext(), fb2.c);
        }
        ud3Var.a.f(str, iE);
        f5Var.setAccentColor(iE);
        if (f5Var.isShown()) {
            ud3Var.c.b0(iE);
        }
    }

    public static int K(Context context, int i) {
        if (i == 1) {
            return 0;
        }
        return xd3.b(context);
    }

    @Override // defpackage.g5
    public void G(f5 f5Var, int i) {
        if (f5Var == null || (i & 1) != 1) {
            return;
        }
        String url = f5Var.getUrl();
        int iC = to3.c(f5Var.getContext(), url);
        if (to3.j(iC)) {
            this.c.b0(K(f5Var.getContext(), iC));
            return;
        }
        int iD = this.a.d(url, xd3.b(f5Var.getContext()));
        if (iD == 0) {
            iD = xd3.b(f5Var.getContext());
        }
        this.c.b0(iD);
    }

    public final void L(f5 f5Var, final String str) {
        if (f5Var == null || str == null || str.isEmpty() || this.b.e() || this.a.a(str)) {
            return;
        }
        if (!sj3.a.w(str)) {
            this.a.f(str, 0);
            final WeakReference weakReference = new WeakReference(f5Var);
            f5Var.postDelayed(new Runnable() { // from class: td3
                @Override // java.lang.Runnable
                public final void run() {
                    ud3.J(this.c, weakReference, str);
                }
            }, 200L);
        } else {
            int iB = xd3.b(f5Var.getContext());
            f5Var.setAccentColor(iB);
            if (f5Var.isShown()) {
                this.c.b0(iB);
            }
        }
    }

    @Override // defpackage.g5
    public void o(f5 f5Var, String str) {
        if (to3.k(f5Var.getContext(), str)) {
            return;
        }
        L(f5Var, str);
    }

    @Override // defpackage.g5
    public void p(f5 f5Var, String str, Bitmap bitmap) {
        int iD;
        int iC = to3.c(f5Var.getContext(), str);
        if (to3.j(iC)) {
            iD = K(f5Var.getContext(), iC);
            f5Var.setAccentColor(iD);
        } else {
            iD = this.a.d(str, 0);
            if (iD != 0) {
                f5Var.setAccentColor(iD);
            } else {
                iD = xd3.b(f5Var.getContext());
            }
        }
        if (f5Var.isShown()) {
            this.c.b0(iD);
        }
    }

    @Override // defpackage.g5
    public void t(f5 f5Var, int i) {
        if (i <= 70 || i > 100) {
            return;
        }
        String url = f5Var.getUrl();
        if (!to3.k(f5Var.getContext(), url) && this.a.d(url, 0) == 0) {
            L(f5Var, url);
        }
    }
}
