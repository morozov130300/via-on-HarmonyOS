package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tr2 extends nb {
    public ur2 u0;

    public static List X2(Context context) {
        Bundle bundle = new Bundle();
        bundle.putInt("settings_search_section", ub2.T0);
        ex2 ex2Var = new ex2(context, za0.class, bundle, dc2.Uc, dc2.wd);
        ex2Var.c("custom.searchbar.1", 1, dc2.G2, new String[0]);
        ex2Var.c("custom.searchbar.2", 2, dc2.Z8, new String[0]);
        ex2Var.c("custom.searchbar.4", 4, dc2.Td, new String[0]);
        ex2Var.c("custom.searchbar.3", 3, dc2.Sd, new String[0]);
        ex2Var.c("custom.searchbar.5", 5, dc2.lc, new String[0]);
        return ex2Var.f();
    }

    @Override // defpackage.nb
    public List R2() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cb0.e(1).g(U0(dc2.G2)).b(s20.e(F(), mb2.z1)).d(0, 100).c(this.u0.c()).f("%d%%").a());
        arrayList.add(cb0.e(2).g(U0(dc2.Z8)).b(s20.e(F(), mb2.x)).d(0, 100).c(this.u0.a()).f("%d%%").a());
        arrayList.add(cb0.e(4).g(U0(dc2.Td)).b(s20.e(F(), mb2.c2)).d(0, 7).c(this.u0.e()).f("%dpx").a());
        arrayList.add(cb0.e(3).g(U0(dc2.Sd)).b(s20.e(F(), mb2.b2)).d(0, 100).c(this.u0.d()).f("%d%%").a());
        arrayList.add(cb0.g(5).b(s20.e(F(), mb2.y)).e(U0(dc2.lc), U0(dc2.mc)).c(U0(dc2.lc), U0(dc2.nc)).d(this.u0.l()).a());
        return arrayList;
    }

    @Override // defpackage.nb
    public void S2(cb0 cb0Var, int i) {
        super.S2(cb0Var, i);
        int iB = cb0Var.b();
        if (iB == 1) {
            this.u0.h(((zv1) cb0Var).j());
            this.o0.v(this.u0);
            return;
        }
        if (iB == 2) {
            this.u0.f(((zv1) cb0Var).j());
            this.o0.v(this.u0);
            return;
        }
        if (iB == 3) {
            this.u0.i(((zv1) cb0Var).j());
            this.o0.v(this.u0);
        } else if (iB == 4) {
            this.u0.j(((zv1) cb0Var).j());
            this.o0.v(this.u0);
        } else {
            if (iB != 5) {
                return;
            }
            this.u0.k(((t73) cb0Var).h());
            this.o0.v(this.u0);
        }
    }

    @Override // defpackage.nb, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = this.o0.o();
    }
}
