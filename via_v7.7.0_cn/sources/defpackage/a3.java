package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.List;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a3 extends ag2 {
    public final r82 u0;
    public final so3 v0;
    public final m5 w0;
    public st1 x0;

    public a3() {
        r82 r82VarJ = sg1.j();
        this.u0 = r82VarJ;
        this.v0 = r82VarJ.f2();
        this.w0 = r82VarJ.u();
    }

    public static /* synthetic */ void c3(a3 a3Var, View view, a.d dVar) {
        a3Var.getClass();
        FragmentUtils.i(a3Var, mf1.class);
    }

    public static /* synthetic */ void e3(a3 a3Var, View view, int i, jc3 jc3Var) {
        a3Var.getClass();
        if (jc3Var.d() == 6) {
            a3Var.h3();
        }
    }

    public static List f3(Context context) {
        ex2 ex2Var = new ex2(context, a3.class, dc2.Oc);
        ex2Var.b(9, dc2.N5, new String[0]);
        ex2Var.b(1, dc2.cd, new String[0]);
        ex2Var.b(3, dc2.ig, new String[0]);
        if (x93.h(context)) {
            ex2Var.b(8, dc2.r3, new String[0]);
        }
        ex2Var.b(7, dc2.p3, new String[0]);
        ex2Var.b(6, dc2.w6, new String[0]);
        return ex2Var.f();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        ce3.e(this.t0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new u73(9, U0(dc2.N5), this.v0.n()));
        arrayList.add(new u73(1, U0(dc2.cd), this.u0.A()));
        arrayList.add(new u73(3, U0(dc2.ig), this.v0.C()));
        if (x93.h(F())) {
            arrayList.add(new u73(8, U0(dc2.r3), !this.w0.m()));
        }
        arrayList.add(new u73(7, U0(dc2.p3), U0(dc2.q3), true ^ this.w0.j()));
        arrayList.add(new jc3(6, U0(dc2.w6), U0(dc2.y6)));
        this.x0 = new st1(arrayList);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: x2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                a3.e3(this.a, view2, i, (jc3) obj);
            }
        });
        this.x0.L(jc3.class, lc3Var);
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: y2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.g3(view2, i, (u73) obj);
            }
        });
        this.x0.L(u73.class, w73Var);
        this.t0.setAdapter(this.x0);
        SettingsSearchLocator.b(this, this.t0);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.Oc);
    }

    public final void g3(View view, int i, u73 u73Var) {
        int iD = u73Var.d();
        if (iD == 9) {
            u73Var.k(!u73Var.j());
            this.v0.M(u73Var.j());
            this.u0.T1(this.v0);
        } else if (iD == 1) {
            u73Var.k(!u73Var.j());
            this.u0.i2(u73Var.j());
        } else if (iD == 2) {
            u73Var.k(!u73Var.j());
            this.v0.O(u73Var.j());
            this.u0.T1(this.v0);
            xh3.e().o(true);
        } else if (iD == 3) {
            u73Var.k(!u73Var.j());
            this.v0.d0(u73Var.j());
            this.u0.T1(this.v0);
            xh3.e().o(true);
            if (u73Var.j()) {
                ab2.k(F(), dc2.ig, dc2.jg);
            }
        } else if (iD == 6) {
            h3();
        } else if (iD == 7) {
            u73Var.k(!u73Var.j());
            i3(!u73Var.j());
        } else if (iD == 8) {
            u73Var.k(!u73Var.j());
            this.w0.E(!u73Var.j());
            this.u0.N1(this.w0);
        }
        this.x0.m(i);
    }

    public final void h3() {
        if (this.u0.z2() != 0) {
            FragmentUtils.i(this, mf1.class);
        } else {
            a.m(F()).k0(dc2.w6).O(dc2.Kb).z(dc2.x6, false).U(true).d0(dc2.U8, new a.c() { // from class: z2
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    a3.c3(this.a, view, dVar);
                }
            }).V(dc2.U0, null).m0();
        }
    }

    public final void i3(boolean z) {
        this.w0.B(z);
        this.u0.N1(this.w0);
    }
}
