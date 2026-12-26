package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xp1 extends nb {
    public yp1 u0;
    public c11 v0;
    public final x1 w0 = t2(new p73(), new o1() { // from class: pp1
        @Override // defpackage.o1
        public final void a(Object obj) {
            xp1 xp1Var = this.a;
            ((as1) a2.c(xp1Var.F(), (Uri) obj, "logo", ".png").l(j4.b()).q(ji2.a(xp1Var.Y0()))).a(new l20() { // from class: rp1
                @Override // defpackage.l20
                public final void accept(Object obj2) {
                    xp1.X2(xp1Var, (String) obj2);
                }
            }, new c73());
        }
    });

    public static /* synthetic */ void X2(xp1 xp1Var, String str) {
        xp1Var.p0.k(1);
        xp1Var.p0.v0("<img class=\"smaller\" src=\"file://" + str + "\" />");
        xh3.e().m(true);
        xp1Var.u0.k(80);
        xp1Var.u0.n(80);
        xp1Var.u0.m(100);
        xp1Var.W2();
        xp1Var.o0.j();
        xp1Var.o0.u(xp1Var.u0);
    }

    public static /* synthetic */ void b3(final xp1 xp1Var, FragmentManager fragmentManager, String str, Bundle bundle) {
        xp1Var.getClass();
        final String string = bundle.getString("text", null);
        if (string != null) {
            xp1Var.p0.v0(string.isEmpty() ? "<br>" : string);
            xp1Var.p0.k(3);
            xp1Var.W2();
            xh3.e().m(true);
            xp1Var.o0.p();
            l7.b(new Runnable() { // from class: up1
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.c.v0.d("KEY_LOGO_HTML", string);
                }
            });
        }
        fragmentManager.x("edit_text_result");
    }

    public static /* synthetic */ void c3(final xp1 xp1Var, boolean z, View view, a.d dVar) {
        xp1Var.getClass();
        final String str = dVar.c[0];
        if (str == null) {
            return;
        }
        if (z && !"<img class=\"smaller\" src=\"file:///android_asset/logo.svg\" />".contains(str)) {
            xp1Var.p0.v0(str);
            xp1Var.p0.k(3);
            xp1Var.W2();
            l7.b(new Runnable() { // from class: vp1
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.c.v0.d("KEY_LOGO_HTML", str);
                }
            });
        } else if (!z) {
            xp1Var.p0.k(2);
            xp1Var.p0.v0(str);
            xp1Var.W2();
            l7.b(new Runnable() { // from class: wp1
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.c.v0.d("KEY_LOGO_TEXT", str);
                }
            });
        }
        xh3.e().m(true);
        xp1Var.o0.p();
    }

    public static /* synthetic */ void d3(xp1 xp1Var, View view, int i, long j) {
        xp1Var.getClass();
        if (i == 0) {
            xp1Var.i3();
            return;
        }
        if (i == 1) {
            try {
                xp1Var.w0.a(null);
                return;
            } catch (ActivityNotFoundException e) {
                he3.e(e);
                return;
            }
        }
        if (i == 2) {
            xp1Var.g3(false);
            return;
        }
        if (i == 3) {
            xp1Var.j3();
            return;
        }
        if (i != 4) {
            return;
        }
        xp1Var.p0.v0("<br>");
        xp1Var.p0.k(4);
        xp1Var.W2();
        xh3.e().m(true);
        xp1Var.o0.p();
    }

    public static List f3(Context context) {
        Bundle bundle = new Bundle();
        bundle.putInt("settings_search_section", ub2.S0);
        ex2 ex2Var = new ex2(context, za0.class, bundle, dc2.Uc, dc2.vd);
        ex2Var.c("custom.logo.1", 1, dc2.vd, new String[0]);
        int iI1 = sg1.j().I1();
        if (iI1 == 2) {
            ex2Var.c("custom.logo.5", 5, dc2.pd, new String[0]);
            ex2Var.c("custom.logo.6", 6, dc2.K5, new String[0]);
        } else if (iI1 == 0 || iI1 == 1) {
            ex2Var.c("custom.logo.3", 3, dc2.Ng, new String[0]);
            ex2Var.c("custom.logo.2", 2, dc2.f6, new String[0]);
            ex2Var.c("custom.logo.4", 4, dc2.G2, new String[0]);
        }
        return ex2Var.f();
    }

    @Override // defpackage.nb
    public List R2() {
        int iI1 = this.p0.I1();
        ArrayList arrayList = new ArrayList();
        arrayList.add(cb0.f(1).d(U0(dc2.vd)).b(s20.e(F(), mb2.N0)).c(e00.c(F(), db2.d, this.p0.I1())).a());
        if (iI1 == 0 || iI1 == 1) {
            arrayList.add(cb0.e(3).g(U0(dc2.Ng)).b(s20.e(F(), mb2.t2)).d(10, 127).c(this.u0.e() == 0 ? 10 : this.u0.e()).f("%dpx").e(10, U0(dc2.c)).a());
            arrayList.add(cb0.e(2).g(U0(dc2.f6)).b(s20.e(F(), mb2.z0)).d(10, 127).c(this.u0.c() == 0 ? 10 : this.u0.c()).f("%dpx").e(10, U0(dc2.c)).a());
            arrayList.add(cb0.e(4).g(U0(dc2.G2)).b(s20.e(F(), mb2.z1)).d(0, 100).c(this.u0.d()).f("%d%%").e(-1, null).a());
            return arrayList;
        }
        if (iI1 != 2) {
            return arrayList;
        }
        arrayList.add(cb0.e(5).g(U0(dc2.pd)).b(s20.e(F(), mb2.t0)).d(10, 63).c(this.u0.b()).f("%dpx").a());
        arrayList.add(cb0.f(6).d(U0(dc2.K5)).b(s20.e(F(), mb2.u0)).c((this.u0.f() || this.u0.g()) ? String.format(Locale.getDefault(), "%s %s", U0(dc2.C0), U0(dc2.k7)).trim() : null).a());
        return arrayList;
    }

    @Override // defpackage.nb
    public void S2(cb0 cb0Var, int i) {
        String strTrim;
        super.S2(cb0Var, i);
        switch (cb0Var.b()) {
            case 1:
                h3();
                break;
            case 2:
                zv1 zv1Var = (zv1) cb0Var;
                this.u0.k(zv1Var.j() != zv1Var.k() ? zv1Var.j() : 0);
                this.o0.u(this.u0);
                break;
            case 3:
                zv1 zv1Var2 = (zv1) cb0Var;
                this.u0.n(zv1Var2.j() != zv1Var2.k() ? zv1Var2.j() : 0);
                this.o0.u(this.u0);
                break;
            case 4:
                this.u0.m(((zv1) cb0Var).j());
                this.o0.u(this.u0);
                break;
            case 5:
                this.u0.j(((zv1) cb0Var).j());
                this.o0.u(this.u0);
                break;
            case 6:
                int i2 = (this.u0.f() ? 1 : 0) + (this.u0.g() ? 2 : 0) + 1;
                if (i2 > 3) {
                    i2 = 0;
                }
                this.u0.h((i2 & 1) != 0);
                this.u0.l((i2 & 2) != 0);
                this.o0.u(this.u0);
                if (this.u0.f() || this.u0.g()) {
                    strTrim = String.format(Locale.getDefault(), "%s %s", this.u0.f() ? U0(dc2.C0) : "", this.u0.g() ? U0(dc2.k7) : "").trim();
                } else {
                    strTrim = null;
                }
                ((cz2) cb0Var).h(strTrim);
                this.r0.m(i);
                break;
        }
    }

    public final void g3(final boolean z) {
        int iI1 = this.p0.I1();
        String strW = ((iI1 != 2 || z) && !(z && iI1 == 3)) ? null : this.p0.W();
        if (strW == null || strW.isEmpty()) {
            strW = this.v0.b(z ? "KEY_LOGO_HTML" : "KEY_LOGO_TEXT", "");
        }
        a.m(F()).k0(z ? dc2.u6 : dc2.se).i(0, strW, "", 4).d0(dc2.U8, new a.c() { // from class: sp1
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                xp1.c3(this.a, z, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final void h3() {
        a.m(F()).k0(dc2.vd).h0(db2.d, this.p0.I1(), new a.InterfaceC0033a() { // from class: qp1
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                xp1.d3(this.a, view, i, j);
            }
        }).m0();
    }

    public final void i3() {
        this.p0.k(0);
        this.p0.v0(null);
        xh3.e().m(true);
        this.u0.k(72);
        this.u0.n(0);
        this.u0.m(0);
        W2();
        this.o0.u(this.u0);
    }

    public final void j3() {
        final FragmentManager fragmentManagerI0 = H0() == null ? I0() : H0().I0();
        fragmentManagerI0.z1("edit_text_result", this, new v51() { // from class: tp1
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                xp1.b3(this.a, fragmentManagerI0, str, bundle);
            }
        });
        String strW = this.p0.I1() == 3 ? this.p0.W() : null;
        if (strW == null || strW.isEmpty()) {
            strW = this.v0.b("KEY_LOGO_HTML", "");
        }
        FragmentUtils.j(H0(), vu0.class, vu0.c3(U0(dc2.u6), strW, U0(dc2.u6), true));
    }

    @Override // defpackage.nb, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.v0 = new c11(t11.D(F()));
        this.u0 = this.o0.n();
    }
}
