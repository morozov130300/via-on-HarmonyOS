package defpackage;

import androidx.lifecycle.LiveData;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zz0 extends wm3 {
    public final wt1 d;
    public LiveData e;
    public final wt1 f;
    public LiveData g;
    public final wt1 h;
    public LiveData i;
    public final wt1 j;
    public LiveData k;

    public zz0() {
        wt1 wt1Var = new wt1();
        this.d = wt1Var;
        this.e = wt1Var;
        wt1 wt1Var2 = new wt1();
        this.f = wt1Var2;
        this.g = wt1Var2;
        wt1 wt1Var3 = new wt1();
        this.h = wt1Var3;
        this.i = wt1Var3;
        wt1 wt1Var4 = new wt1();
        this.j = wt1Var4;
        this.k = wt1Var4;
    }

    public void j(boolean z) {
        this.j.m(Boolean.valueOf(z));
    }

    public void k(xc1 xc1Var) {
        if (xc1Var != null) {
            this.f.m(xc1Var);
        }
        this.d.m(1);
    }

    public void l(xc1 xc1Var) {
        if (xc1Var != null) {
            this.h.m(xc1Var);
        }
        this.d.m(0);
    }
}
