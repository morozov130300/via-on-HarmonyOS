package defpackage;

import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ys1 extends AutoDisposeViewModel {
    public final o03 f;
    public final r82 g;
    public w43 h = null;
    public final wt1 i = new wt1();
    public final wt1 j = new wt1();

    public ys1(o03 o03Var, r82 r82Var) {
        this.f = o03Var;
        this.g = r82Var;
    }

    public void l(String str, int i) {
        String strA = t23.a(str);
        w43 w43Var = this.h;
        if (w43Var == null || !w43Var.a(strA, i)) {
            return;
        }
        xt1 xt1VarJ = this.f.j(strA);
        xt1VarJ.P(true);
        xt1VarJ.X(i);
        this.f.e(strA, xt1VarJ);
        this.j.m(this.h);
    }

    public int m() {
        if (this.i.e() != null) {
            return ((Integer) this.i.e()).intValue();
        }
        u();
        return ((Integer) this.i.e()).intValue();
    }

    public LiveData n() {
        return this.i;
    }

    public int o(String str) {
        return str == null ? m() : this.h.d(str, m());
    }

    public w43 p() {
        return this.h;
    }

    public wt1 q() {
        return this.j;
    }

    public void r() {
        u();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (String str : this.f.k()) {
            g03 g03VarG = this.f.g(str);
            int iG = g03VarG == null ? 0 : g03VarG.g();
            if (g03VarG != null && g03VarG.s() && iG != 0) {
                if (iG == 3) {
                    arrayList3.add(str);
                } else if (iG == 2) {
                    arrayList2.add(str);
                } else {
                    arrayList.add(str);
                }
            }
        }
        w43 w43Var = new w43();
        this.h = w43Var;
        w43Var.b(arrayList, 1);
        this.h.b(arrayList2, 2);
        this.h.b(arrayList3, 3);
        this.j.m(this.h);
    }

    public void s(String str) {
        String strA = t23.a(str);
        w43 w43Var = this.h;
        if (w43Var == null || !w43Var.f(strA)) {
            return;
        }
        this.j.m(this.h);
        xt1 xt1VarJ = this.f.j(strA);
        xt1VarJ.L(0);
        boolean zR = xt1VarJ.r();
        o03 o03Var = this.f;
        if (zR) {
            o03Var.b(strA);
        } else {
            o03Var.e(strA, xt1VarJ);
        }
    }

    public void t(int i) {
        so3 so3VarF2 = this.g.f2();
        so3VarF2.U(i == 3);
        this.g.T1(so3VarF2);
        u();
    }

    public final void u() {
        this.i.m(Integer.valueOf(this.g.f2().v() ? 3 : 2));
    }
}
