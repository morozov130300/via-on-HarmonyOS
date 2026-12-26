package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.utils.FragmentUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class v42 extends ag2 {
    public r82 u0;
    public st1 v0;
    public l42 w0;
    public final qc x0 = new pe0(this);
    public final ec0 y0 = new ec0(this, "text/csv");
    public final gc0 z0 = new gc0(this);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends az2 {
        public a(Context context) {
            super(context);
        }

        @Override // defpackage.rc
        public void onSuccess() {
            v42.this.y0.d(v42.this.U0(dc2.Z) + "_" + v42.this.U0(dc2.na) + "_" + ro1.d() + ".csv", new ec0.a() { // from class: u42
                @Override // ec0.a
                public final void a(Uri uri, String str) {
                    v42.this.n3(uri, str);
                }
            });
        }
    }

    public static /* synthetic */ Boolean c3(v42 v42Var, Uri uri) throws IOException {
        List listN = v42Var.w0.n();
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(q01.l(v42Var.F(), uri)));
        try {
            x42.b(bufferedWriter, listN);
            Boolean bool = Boolean.TRUE;
            bufferedWriter.close();
            return bool;
        } catch (Throwable th) {
            try {
                bufferedWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static /* synthetic */ void d3(v42 v42Var, String str, Boolean bool) {
        v42Var.getClass();
        if (bool.booleanValue()) {
            if (str != null) {
                ab2.l(v42Var.F(), dc2.P8, v42Var.F().getString(dc2.S4, str));
            } else {
                ab2.p(v42Var.F(), dc2.V2, mb2.e0);
            }
        }
    }

    public static /* synthetic */ void e3(v42 v42Var, Integer num) {
        v42Var.getClass();
        if (num.intValue() > 0) {
            ab2.s(v42Var.F(), v42Var.V0(dc2.oa, num), mb2.E0);
        } else if (num.intValue() < 0) {
            ab2.p(v42Var.F(), dc2.b5, mb2.r2);
        }
    }

    public static /* synthetic */ void f3(v42 v42Var, View view, int i, jc3 jc3Var) {
        v42Var.getClass();
        int iD = jc3Var.d();
        if (iD == 2) {
            FragmentUtils.i(v42Var, i42.class);
            return;
        }
        if (iD == 5) {
            FragmentUtils.i(v42Var, of1.class);
        } else if (iD == 4) {
            v42Var.m3();
        } else if (iD == 3) {
            v42Var.p3();
        }
    }

    public static /* synthetic */ void g3(v42 v42Var, View view, int i, u73 u73Var) {
        v42Var.getClass();
        if (u73Var.d() == 1) {
            boolean z = !u73Var.j();
            m5 m5VarU = v42Var.u0.u();
            m5VarU.I(z);
            v42Var.u0.N1(m5VarU);
            u73Var.k(z);
            v42Var.v0.m(i);
        }
    }

    public static /* synthetic */ Integer i3(v42 v42Var, Uri uri) throws IOException {
        v42Var.getClass();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(q01.i(v42Var.F(), uri)));
        try {
            List listA = x42.a(bufferedReader);
            if (listA == null) {
                bufferedReader.close();
                return -1;
            }
            if (listA.isEmpty()) {
                bufferedReader.close();
                return 0;
            }
            Integer numValueOf = Integer.valueOf(v42Var.w0.i(listA) ? listA.size() : -2);
            bufferedReader.close();
            return numValueOf;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private List l3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new u73(1, U0(dc2.T8), this.u0.u().q()));
        arrayList.add(new jc3(2, U0(dc2.na)));
        arrayList.add(new jc3(5, U0(dc2.od)));
        arrayList.add(new jc3(3, U0(dc2.R6), U0(dc2.S6)));
        arrayList.add(new jc3(4, U0(dc2.T4), U0(dc2.U4)));
        return arrayList;
    }

    public static List o3(Context context) {
        ex2 ex2Var = new ex2(context, v42.class, dc2.Qc, dc2.ga);
        ex2Var.b(1, dc2.T8, new String[0]);
        ex2Var.b(2, dc2.na, new String[0]);
        ex2Var.b(5, dc2.od, new String[0]);
        ex2Var.b(3, dc2.R6, new String[0]);
        ex2Var.b(4, dc2.T4, new String[0]);
        return ex2Var.f();
    }

    private void r3(List list) {
        st1 st1Var = this.v0;
        if (st1Var == null) {
            return;
        }
        e.C0016e c0016eB = e.b(new k82(st1Var.H(), list));
        this.v0.M(list);
        c0016eB.c(this.v0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.w0 = sg1.i();
        this.u0 = sg1.j();
        this.t0.setItemAnimator(new d());
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.v0 = new st1(Collections.EMPTY_LIST);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: n42
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                v42.f3(this.a, view2, i, (jc3) obj);
            }
        });
        this.v0.L(jc3.class, lc3Var);
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: o42
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                v42.g3(this.a, view2, i, (u73) obj);
            }
        });
        this.v0.L(u73.class, w73Var);
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        r3(l3());
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.b(pe3Var, U0(dc2.ga));
    }

    public final void m3() {
        if (this.w0.j()) {
            ab2.p(F(), dc2.K8, mb2.r2);
        } else {
            this.x0.a(U0(dc2.T4), U0(dc2.of), new a(F()));
        }
    }

    public final void n3(final Uri uri, final String str) {
        if (uri == null) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: q42
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v42.c3(this.c, uri);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.b(this, Lifecycle.Event.ON_DESTROY))).a(new l20() { // from class: r42
            @Override // defpackage.l20
            public final void accept(Object obj) {
                v42.d3(this.c, str, (Boolean) obj);
            }
        }, new qx2());
    }

    public final void p3() {
        this.z0.b(new String[]{"text/*"}, new gc0.a() { // from class: p42
            @Override // gc0.a
            public final void a(Uri uri) {
                this.a.q3(uri);
            }
        });
    }

    public final void q3(final Uri uri) {
        if (uri == null) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: s42
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v42.i3(this.c, uri);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: t42
            @Override // defpackage.l20
            public final void accept(Object obj) {
                v42.e3(this.c, (Integer) obj);
            }
        }, new qx2());
    }
}
