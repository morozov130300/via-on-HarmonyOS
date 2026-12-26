package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.List;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class e2 extends ag2 {
    public boolean u0 = false;
    public st1 v0;
    public ae w0;
    public r82 x0;

    public static boolean f3() {
        return gx.d() || m6.f();
    }

    public static List g3(Context context) {
        ex2 ex2Var = new ex2(context, e2.class, dc2.Qc, dc2.y0);
        ex2Var.b(1, dc2.y0, new String[0]);
        ex2Var.b(2, dc2.j4, new String[0]);
        ex2Var.b(3, dc2.N2, new String[0]);
        ex2Var.b(4, dc2.y5, new String[0]);
        if (f3()) {
            ex2Var.b(5, dc2.K4, new String[0]);
        }
        return ex2Var.f();
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        if (this.u0) {
            l7.b(new Runnable() { // from class: b2
                @Override // java.lang.Runnable
                public final void run() {
                    e2 e2Var = this.c;
                    e2Var.w0.t(e2Var.x0.z0());
                }
            });
        }
        super.J1();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        ArrayList arrayList = new ArrayList();
        boolean zG = this.x0.f2().g();
        arrayList.add(new u73(1, U0(dc2.y0), !zG ? U0(dc2.t3) : V0(dc2.f, Integer.valueOf(this.x0.B()), uu.x(F(), this.x0.t2())), zG));
        arrayList.add(new u73(2, U0(dc2.j4), U0(dc2.k4), this.x0.z0()));
        arrayList.add(new jc3(3, U0(dc2.N2), U0(dc2.O2)));
        arrayList.add(new jc3(4, U0(dc2.y5), U0(dc2.z5)));
        if (f3()) {
            arrayList.add(new u73(5, U0(dc2.K4), U0(dc2.L4), ng0.c()));
        }
        st1 st1Var = new st1(arrayList);
        this.v0 = st1Var;
        st1Var.L(jc3.class, new lc3(new gz1() { // from class: c2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.i3(view2, i, (jc3) obj);
            }
        }));
        this.v0.L(u73.class, new w73(new gz1() { // from class: d2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.h3(view2, i, (u73) obj);
            }
        }));
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(null);
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.y0);
    }

    public final void h3(View view, int i, u73 u73Var) {
        int iD = u73Var.d();
        if (iD == 1) {
            so3 so3VarF2 = this.x0.f2();
            u73Var.k(!u73Var.j());
            so3VarF2.E(u73Var.j());
            this.x0.T1(so3VarF2);
            xh3.e().o(true);
            if (u73Var.j()) {
                u73Var.i(V0(dc2.f, Integer.valueOf(this.x0.B()), uu.x(F(), this.x0.t2())));
            } else {
                u73Var.i(U0(dc2.t3));
            }
            this.v0.m(i);
            return;
        }
        if (iD == 2) {
            this.u0 = true;
            u73Var.k(!u73Var.j());
            this.x0.f0(u73Var.j());
            this.v0.m(i);
            return;
        }
        if (iD != 5) {
            return;
        }
        m5 m5VarU = this.x0.u();
        u73Var.k(!u73Var.j());
        m5VarU.w(u73Var.j());
        this.x0.N1(m5VarU);
        ng0.d(m5VarU.e(), false);
        this.v0.m(i);
    }

    public final void i3(View view, int i, jc3 jc3Var) {
        int iD = jc3Var.d();
        if (iD == 3) {
            FragmentUtils.i(this, ja0.class);
        } else {
            if (iD != 4) {
                return;
            }
            FragmentUtils.i(this, d73.class);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        sg1.b(context).t(this);
    }
}
