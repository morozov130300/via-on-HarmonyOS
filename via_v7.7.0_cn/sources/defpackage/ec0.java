package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ec0 {
    public final Fragment a;
    public final x1 b;
    public final x1 c;
    public Runnable d = null;
    public a e = null;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(Uri uri, String str);
    }

    public ec0(Fragment fragment, String str) {
        x1 x1VarD = null;
        this.a = fragment;
        int i = Build.VERSION.SDK_INT;
        if (i >= 23 && i <= 28) {
            x1VarD = q52.d(fragment, dc2.xa, new Runnable() { // from class: bc0
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.g();
                }
            });
        }
        this.b = x1VarD;
        this.c = fragment.t2(new m73(str), new o1() { // from class: cc0
            @Override // defpackage.o1
            public final void a(Object obj) {
                this.a.f((Uri) obj, null);
            }
        });
    }

    public static /* synthetic */ void a(ec0 ec0Var, String str) {
        Context contextF = ec0Var.a.F();
        Uri uriC = q01.c(contextF, Environment.DIRECTORY_DOWNLOADS, str, et1.c(t11.s(str), "application/octet-stream"));
        if (uriC == null) {
            return;
        }
        ec0Var.f(uriC, t11.q(Environment.DIRECTORY_DOWNLOADS, q01.k(contextF, uriC)));
    }

    public void d(String str, a aVar) {
        this.e = aVar;
        try {
            this.c.a(str);
        } catch (ActivityNotFoundException e) {
            he3.j(e);
            e(str);
        }
    }

    public final void e(final String str) {
        Runnable runnable = new Runnable() { // from class: dc0
            @Override // java.lang.Runnable
            public final void run() {
                ec0.a(this.c, str);
            }
        };
        this.d = runnable;
        x1 x1Var = this.b;
        if (x1Var == null) {
            runnable.run();
        } else {
            x1Var.a("android.permission.WRITE_EXTERNAL_STORAGE");
        }
    }

    public final void f(Uri uri, String str) {
        a aVar = this.e;
        if (aVar == null) {
            return;
        }
        aVar.a(uri, str);
        this.e = null;
    }

    public final void g() {
        Runnable runnable = this.d;
        if (runnable != null) {
            runnable.run();
            this.d = null;
        }
    }
}
