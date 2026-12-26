package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.List;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pe2 extends ag2 {
    public r82 u0;
    public st1 v0;

    public static /* synthetic */ void d3(pe2 pe2Var, FragmentManager fragmentManager, String str, Bundle bundle) {
        pe2Var.getClass();
        String string = bundle.getString("text", null);
        if (string != null) {
            pe2Var.u0.d2(string);
            xh3.e().n(true);
        }
        fragmentManager.x("edit_text_result");
    }

    public static /* synthetic */ void e3(pe2 pe2Var, int i) {
        pe2Var.u0.h1(i);
        xh3.e().n(true);
    }

    public static /* synthetic */ void f3(pe2 pe2Var, View view, int i, u73 u73Var) {
        pe2Var.getClass();
        boolean z = !u73Var.j();
        u73Var.k(z);
        pe2Var.v0.m(i);
        m5 m5VarU = pe2Var.u0.u();
        m5VarU.G(z);
        pe2Var.u0.N1(m5VarU);
    }

    public static /* synthetic */ void g3(pe2 pe2Var, int i) {
        pe2Var.u0.P2(i);
        xh3.e().n(true);
    }

    public static List i3(Context context) {
        ex2 ex2Var = new ex2(context, pe2.class, dc2.Qc, dc2.ab);
        ex2Var.b(1, dc2.nb, new String[0]);
        ex2Var.b(2, dc2.pd, "字号", "font size");
        ex2Var.b(3, dc2.Q2, new String[0]);
        ex2Var.b(-10003, dc2.a0, new String[0]);
        return ex2Var.f();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = sg1.j();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new u73(1, U0(dc2.nb), U0(dc2.pb), U0(dc2.ob), this.u0.u().o()));
        arrayList.add(new l82(U0(dc2.a0)));
        arrayList.add(new te2(this.u0.U1()));
        arrayList.add(new mc3(2, U0(dc2.pd), "%dpx", m6.a(), this.u0.R1(), 10, 30, 1, 17));
        arrayList.add(new jc3(3, U0(dc2.Q2)));
        st1 st1Var = new st1(arrayList);
        this.v0 = st1Var;
        st1Var.L(l82.class, new m82());
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: ke2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                pe2.f3(this.a, view2, i, (u73) obj);
            }
        });
        this.v0.L(u73.class, w73Var);
        oc3 oc3Var = new oc3();
        oc3Var.x(new oc3.b() { // from class: le2
            @Override // oc3.b
            public final void a(int i) {
                pe2.g3(this.a, i);
            }
        });
        this.v0.L(mc3.class, oc3Var);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: me2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.h3();
            }
        });
        this.v0.L(jc3.class, lc3Var);
        ve2 ve2Var = new ve2();
        ve2Var.t(this.u0.e());
        ve2Var.u(new ve2.a() { // from class: ne2
            @Override // ve2.a
            public final void a(int i) {
                pe2.e3(this.a, i);
            }
        });
        this.v0.L(te2.class, ve2Var);
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.ab);
    }

    public final void h3() {
        final FragmentManager fragmentManagerI0 = I0();
        fragmentManagerI0.z1("edit_text_result", this, new v51() { // from class: oe2
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                pe2.d3(this.a, fragmentManagerI0, str, bundle);
            }
        });
        FragmentUtils.j(this, vu0.class, vu0.c3(U0(dc2.Q2), this.u0.u0(), U0(dc2.Q2), true));
    }
}
