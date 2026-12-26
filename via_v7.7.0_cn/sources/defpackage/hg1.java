package defpackage;

import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hg1 extends AutoDisposeViewModel {
    public final o03 f;
    public final r82 g;
    public lz2 h = null;
    public final wt1 i = new wt1();
    public final wt1 j = new wt1(null);

    public hg1(o03 o03Var, r82 r82Var) {
        this.f = o03Var;
        this.g = r82Var;
    }

    public void l(String str, boolean z) {
        String strA = t23.a(str);
        lz2 lz2Var = this.h;
        if (lz2Var == null || !lz2Var.h(strA, z)) {
            return;
        }
        xt1 xt1VarJ = this.f.j(strA);
        xt1VarJ.P(true);
        xt1VarJ.U(z);
        this.f.e(strA, xt1VarJ);
        this.j.m(this.h);
    }

    public lz2 m() {
        return this.h;
    }

    public LiveData n() {
        return this.j;
    }

    public so3 o() {
        return (so3) this.i.e();
    }

    public LiveData p() {
        return this.i;
    }

    public boolean q() {
        so3 so3VarO = o();
        if (so3VarO == null) {
            so3VarO = this.g.f2();
            this.i.m(so3VarO);
        }
        return so3VarO.q();
    }

    public boolean r(String str) {
        lz2 lz2Var = this.h;
        return lz2Var == null ? q() : lz2Var.k(str, q());
    }

    public void s() {
        this.i.m(this.g.f2());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : this.f.k()) {
            g03 g03VarG = this.f.g(str);
            if (g03VarG != null && g03VarG.s() && g03VarG.y()) {
                if (g03VarG.x(false)) {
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

    public void t(String str) {
        String strA = t23.a(str);
        lz2 lz2Var = this.h;
        if (lz2Var == null || !lz2Var.f(strA)) {
            return;
        }
        this.j.m(this.h);
        xt1 xt1VarJ = this.f.j(strA);
        xt1VarJ.H();
        boolean zR = xt1VarJ.r();
        o03 o03Var = this.f;
        if (zR) {
            o03Var.b(strA);
        } else {
            o03Var.e(strA, xt1VarJ);
        }
    }

    public void u(boolean z, boolean z2) {
        so3 so3VarF2 = this.g.f2();
        so3VarF2.Q(z);
        so3VarF2.P(z2);
        this.g.T1(so3VarF2);
        xh3.e().o(true);
        this.i.m(so3VarF2);
    }
}
