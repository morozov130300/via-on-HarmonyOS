package defpackage;

import androidx.lifecycle.LiveData;
import java.util.HashMap;
import java.util.Map;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yc3 extends AutoDisposeViewModel {
    public final o03 f;
    public final r82 g;
    public int h = 100;
    public final HashMap i = new HashMap();
    public final wt1 j = new wt1();

    public yc3(o03 o03Var, r82 r82Var) {
        this.f = o03Var;
        this.g = r82Var;
    }

    public void l(String str, int i) {
        String strA = t23.a(str);
        if (strA == null || strA.isEmpty()) {
            return;
        }
        xt1 xt1VarJ = this.f.j(strA);
        xt1VarJ.P(true);
        xt1VarJ.Z(i);
        this.f.e(strA, xt1VarJ);
        xh3.e().o(true);
        this.i.put(strA, Integer.valueOf(i));
        this.j.m(this.i);
    }

    public int m() {
        return this.g.B0();
    }

    public Map n() {
        return this.i;
    }

    public LiveData o() {
        return this.j;
    }

    public void p() {
        for (String str : this.f.k()) {
            g03 g03VarG = this.f.g(str);
            int i = g03VarG != null ? g03VarG.i(0) : 0;
            if (g03VarG != null && g03VarG.s() && i > 0) {
                this.i.put(str, Integer.valueOf(i));
            }
        }
        this.j.m(this.i);
    }

    public void q(String str) {
        String strA = t23.a(str);
        if (strA == null || strA.isEmpty() || !this.i.containsKey(strA)) {
            return;
        }
        xt1 xt1VarJ = this.f.j(strA);
        xt1VarJ.Z(0);
        boolean zR = xt1VarJ.r();
        o03 o03Var = this.f;
        if (zR) {
            o03Var.b(strA);
        } else {
            o03Var.e(strA, xt1VarJ);
        }
        xh3.e().o(true);
        this.i.remove(strA);
        this.j.m(this.i);
    }

    public void r(int i) {
        if (i <= 0) {
            return;
        }
        this.g.E(i);
        xh3.e().o(true);
    }
}
