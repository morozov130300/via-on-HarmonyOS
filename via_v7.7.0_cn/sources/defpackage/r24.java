package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class r24 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ w24 p;

    public r24(w24 w24Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.p = w24Var;
        this.c = i;
        this.e = str;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b44 b44VarF = this.p.a.F();
        boolean zN = b44VarF.n();
        w24 w24Var = this.p;
        if (!zN) {
            Log.println(6, w24Var.D(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (w24Var.c == 0) {
            boolean zH = w24Var.a.z().H();
            w24 w24Var2 = this.p;
            if (zH) {
                w24Var2.a.b();
                w24Var2.c = 'C';
            } else {
                w24Var2.a.b();
                w24Var2.c = 'c';
            }
        }
        w24 w24Var3 = this.p;
        if (w24Var3.d < 0) {
            w24Var3.a.z().q();
            w24Var3.d = 79000L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.c);
        w24 w24Var4 = this.p;
        String strSubstring = "2" + cCharAt + w24Var4.c + w24Var4.d + ":" + w24.A(true, this.e, this.m, this.n, this.o);
        if (strSubstring.length() > 1024) {
            strSubstring = this.e.substring(0, 1024);
        }
        y34 y34Var = b44VarF.d;
        if (y34Var != null) {
            y34Var.b(strSubstring, 1L);
        }
    }
}
