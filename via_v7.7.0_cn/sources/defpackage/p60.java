package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class p60 extends ag2 {
    public r82 u0;
    public k60 v0;
    public st1 w0;

    public static /* synthetic */ void d3(p60 p60Var, View view, int i, jc3 jc3Var) {
        p60Var.getClass();
        int iD = jc3Var.d();
        if (iD == 1) {
            FragmentUtils.i(p60Var, r30.class);
        } else if (iD == 2) {
            FragmentUtils.i(p60Var, d70.class);
        }
    }

    public static /* synthetic */ void e3(p60 p60Var, f12 f12Var) {
        p60Var.getClass();
        p60Var.i3(p60Var.f3((g30) f12Var.c()));
    }

    public static List g3(Context context) {
        ex2 ex2Var = new ex2(context, p60.class, dc2.Qc, dc2.M);
        ex2Var.b(1, dc2.L, new String[0]);
        ex2Var.b(2, dc2.K, new String[0]);
        return ex2Var.f();
    }

    private void h3() {
        i3(f3(null));
        final String strJ0 = this.u0.j0();
        if (strJ0 == null || strJ0.isEmpty()) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: n60
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f12.f(this.c.v0.g(strJ0));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: o60
            @Override // defpackage.l20
            public final void accept(Object obj) {
                p60.e3(this.c, (f12) obj);
            }
        }, new qx2());
    }

    private void i3(List list) {
        e.C0016e c0016eB = e.b(new k82(this.w0.H(), list));
        this.w0.M(list);
        c0016eB.c(this.w0);
    }

    @Override // androidx.fragment.app.Fragment
    public void D1(boolean z) {
        super.D1(z);
        if (z) {
            return;
        }
        h3();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = sg1.j();
        this.v0 = sg1.e();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        ce3.e(this.t0);
        st1 st1Var = new st1(Collections.EMPTY_LIST);
        this.w0 = st1Var;
        st1Var.L(l82.class, new m82());
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: m60
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                p60.d3(this.a, view2, i, (jc3) obj);
            }
        });
        this.w0.L(jc3.class, lc3Var);
        this.t0.setAdapter(this.w0);
        SettingsSearchLocator.b(this, this.t0);
        h3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.M);
    }

    public final List f3(g30 g30Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jc3(1, U0(dc2.L), g30Var == null ? U0(dc2.N8) : g30Var.g()));
        arrayList.add(new jc3(2, U0(dc2.K)));
        return arrayList;
    }
}
