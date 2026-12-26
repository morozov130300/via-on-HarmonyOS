package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class au2 extends ag2 {
    public static final String x0 = "au2";
    public cu2 u0;
    public st1 v0;
    public boolean w0;

    public static /* synthetic */ void c3(au2 au2Var, View view, int i, oi oiVar) {
        au2Var.getClass();
        if (oiVar == null || oiVar.c()) {
            return;
        }
        int size = au2Var.v0.H().size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = au2Var.v0.H().get(i2);
            if (i2 != i && (obj instanceof oi)) {
                oi oiVar2 = (oi) obj;
                if (oiVar2.c()) {
                    oiVar2.d(false);
                    au2Var.v0.m(i2);
                    break;
                }
            }
        }
        oiVar.d(!oiVar.c());
        au2Var.v0.m(i);
        au2Var.u0.p(oiVar.a().b());
    }

    public static /* synthetic */ void e3(au2 au2Var, String str, Bundle bundle) {
        au2Var.getClass();
        String string = bundle.getString("id");
        if (string != null) {
            au2Var.u0.o(string);
        }
        au2Var.I0().x(aq0.z0);
    }

    public static /* synthetic */ void g3(au2 au2Var, List list) {
        au2Var.getClass();
        ArrayList arrayList = new ArrayList(list);
        if (au2Var.w0) {
            arrayList.add(new j90(i33.a(au2Var.F(), mb2.r0), au2Var.U0(dc2.w8)));
        }
        e.C0016e c0016eB = e.b(new pi(au2Var.v0.H(), arrayList));
        au2Var.v0.M(arrayList);
        c0016eB.c(au2Var.v0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h3() {
        I0().z1(aq0.z0, this, new v51() { // from class: zt2
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                au2.e3(this.a, str, bundle);
            }
        });
        FragmentUtils.j(this, aq0.class, aq0.k3(null, this.u0.n(), true));
    }

    public static Bundle i3(String str, boolean z) {
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("selected_id", str);
        }
        if (z) {
            bundle.putBoolean("creation_enabled", true);
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j3() {
        I0().y1(x0, kv.b().e("result_id", this.u0.n()).a());
        f0().onBackPressed();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0.setItemAnimator(new d());
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.v0 = new st1(Collections.EMPTY_LIST);
        si siVar = new si();
        siVar.q(new gz1() { // from class: wt2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                au2.c3(this.a, view2, i, (oi) obj);
            }
        });
        this.v0.L(oi.class, siVar);
        k90 k90Var = new k90();
        k90Var.q(new gz1() { // from class: xt2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.h3();
            }
        });
        this.v0.L(j90.class, k90Var);
        this.t0.setAdapter(this.v0);
        this.u0.m().g(Y0(), new fx1() { // from class: yt2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                au2.g3(this.a, (List) obj);
            }
        });
        boolean z = false;
        if (t0() != null && t0().getBoolean("creation_enabled", false)) {
            z = true;
        }
        this.w0 = z;
        this.u0.o(t0() == null ? null : t0().getString("selected_id"));
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.Gc));
        pe3Var.e(dc2.A3, new View.OnClickListener() { // from class: vt2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.j3();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = (cu2) new k(this, sg1.n()).a(cu2.class);
    }
}
