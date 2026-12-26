package defpackage;

import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class t2 extends AutoDisposeViewModel {
    public final o03 f;
    public final r82 g;
    public lz2 h = null;
    public final wt1 i = new wt1();
    public final wt1 j = new wt1(null);

    public t2(o03 o03Var, r82 r82Var) {
        this.f = o03Var;
        this.g = r82Var;
    }

    public void l(String str, boolean z) {
        lz2 lz2Var = this.h;
        if (lz2Var == null || !lz2Var.h(str, z)) {
            return;
        }
        xt1 xt1VarJ = this.f.j(str);
        xt1VarJ.P(true);
        xt1VarJ.J(z);
        this.f.e(str, xt1VarJ);
        this.j.m(this.h);
    }

    public LiveData m() {
        return this.i;
    }

    public lz2 n() {
        return this.h;
    }

    public LiveData o() {
        return this.j;
    }

    public boolean p() {
        return this.i.e() != null && ((Boolean) this.i.e()).booleanValue();
    }

    public boolean q(String str) {
        lz2 lz2Var = this.h;
        return lz2Var == null ? p() : lz2Var.k(str, p());
    }

    public void r() {
        this.i.m(Boolean.valueOf(this.g.f2().g()));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : this.f.k()) {
            g03 g03VarG = this.f.g(str);
            if (g03VarG != null && g03VarG.s() && g03VarG.l(true) == g03VarG.l(false)) {
                if (g03VarG.l(false)) {
                    arrayList.add(str);
                } else {
                    arrayList2.add(str);
                }
            }
        }
        lz2 lz2Var = new lz2(arrayList2, arrayList);
        this.h = lz2Var;
        this.j.m(lz2Var);
    }

    public void s(String str) {
        lz2 lz2Var = this.h;
        if (lz2Var == null || !lz2Var.f(str)) {
            return;
        }
        this.j.m(this.h);
        xt1 xt1VarJ = this.f.j(str);
        xt1VarJ.B();
        boolean zR = xt1VarJ.r();
        o03 o03Var = this.f;
        if (zR) {
            o03Var.b(str);
        } else {
            o03Var.e(str, xt1VarJ);
        }
    }

    public void t(boolean z) {
        so3 so3VarF2 = this.g.f2();
        so3VarF2.E(z);
        this.g.T1(so3VarF2);
        xh3.e().o(true);
        this.i.m(Boolean.valueOf(z));
    }
}
