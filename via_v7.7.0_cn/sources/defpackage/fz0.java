package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class fz0 extends nb {
    public iz0 u0;

    public static List X2(Context context) {
        Bundle bundle = new Bundle();
        bundle.putInt("settings_search_section", ub2.R0);
        ex2 ex2Var = new ex2(context, za0.class, bundle, dc2.Uc, dc2.f5);
        ex2Var.c("custom.favorite.1", 1, dc2.Ng, new String[0]);
        ex2Var.c("custom.favorite.2", 2, dc2.f6, new String[0]);
        ex2Var.c("custom.favorite.3", 3, dc2.G2, new String[0]);
        ex2Var.c("custom.favorite.4", 4, dc2.j5, new String[0]);
        ex2Var.c("custom.favorite.5", 5, dc2.h5, new String[0]);
        return ex2Var.f();
    }

    @Override // defpackage.nb
    public List R2() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cb0.e(1).g(U0(dc2.Ng)).b(s20.e(F(), mb2.t2)).d(24, 80).c(this.u0.d() == 0 ? 24 : this.u0.d()).e(24, U0(dc2.c)).f("%dpx").a());
        arrayList.add(cb0.e(2).g(U0(dc2.f6)).b(s20.e(F(), mb2.z0)).d(24, 80).c(this.u0.b() == 0 ? 24 : this.u0.b()).e(24, U0(dc2.c)).f("%dpx").a());
        arrayList.add(cb0.e(3).g(U0(dc2.G2)).b(s20.e(F(), mb2.z1)).d(0, 100).c(this.u0.c()).f("%d%%").a());
        arrayList.add(cb0.g(4).b(s20.e(F(), mb2.l0)).e(U0(dc2.j5), U0(dc2.se)).c(U0(dc2.j5), U0(dc2.k5)).d(this.u0.f()).a());
        arrayList.add(cb0.g(5).b(s20.e(F(), mb2.j0)).e(U0(dc2.h5), U0(dc2.af)).c(U0(dc2.h5), U0(dc2.i5)).d(this.u0.e()).a());
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    @Override // defpackage.nb
    public void S2(cb0 cb0Var, int i) {
        boolean zH;
        int iB;
        super.S2(cb0Var, i);
        int iJ = 0;
        if (!(cb0Var instanceof zv1)) {
            zH = cb0Var instanceof t73 ? ((t73) cb0Var).h() : false;
            iB = cb0Var.b();
            if (iB != 1) {
                this.u0.l(iJ);
                this.o0.t(this.u0);
                return;
            }
            if (iB != 2) {
                this.u0.h(iJ);
                this.o0.t(this.u0);
                return;
            }
            if (iB != 3) {
                this.u0.k(iJ);
                this.o0.t(this.u0);
            } else if (iB != 4) {
                this.u0.j(zH);
                xh3.e().m(true);
                this.o0.t(this.u0);
            } else {
                if (iB != 5) {
                    return;
                }
                this.u0.i(zH);
                xh3.e().m(true);
                this.o0.t(this.u0);
            }
        }
        zv1 zv1Var = (zv1) cb0Var;
        iJ = zv1Var.j() == zv1Var.k() ? 0 : zv1Var.j();
        iB = cb0Var.b();
        if (iB != 1) {
            this.u0.l(iJ);
            this.o0.t(this.u0);
            return;
        }
        if (iB != 2) {
            this.u0.h(iJ);
            this.o0.t(this.u0);
            return;
        }
        if (iB != 3) {
            this.u0.k(iJ);
            this.o0.t(this.u0);
        } else if (iB != 4) {
            this.u0.j(zH);
            xh3.e().m(true);
            this.o0.t(this.u0);
        } else {
            if (iB != 5) {
                return;
            }
            this.u0.i(zH);
            xh3.e().m(true);
            this.o0.t(this.u0);
        }
    }

    @Override // defpackage.nb, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = this.o0.m();
    }
}
