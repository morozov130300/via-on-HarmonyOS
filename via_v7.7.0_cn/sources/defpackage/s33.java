package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class s33 extends ag2 {
    public st1 u0;
    public r82 x0;
    public y23 y0;
    public String z0;
    public final List v0 = new ArrayList();
    public String w0 = null;
    public final gc0 A0 = new gc0(this);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends fz2 {
        public a() {
        }

        @Override // defpackage.fz2
        public View v(ViewGroup viewGroup) {
            xx xxVar = new xx(viewGroup.getContext());
            xxVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            return xxVar;
        }

        @Override // defpackage.fz2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public void s(mz2 mz2Var, x23 x23Var, int i) {
            mz2Var.U(xx.m, x23Var.a() != null && x23Var.a().equals(s33.this.w0));
            mz2Var.Y(xx.c, x23Var.c());
            mz2Var.Z(xx.e, false);
        }
    }

    public static /* synthetic */ boolean c3(final s33 s33Var, View view, final int i, final x23 x23Var) {
        s33Var.getClass();
        if (i == 0) {
            return false;
        }
        mj0.e(view, x23Var.c(), new Runnable() { // from class: n33
            @Override // java.lang.Runnable
            public final void run() {
                s33.k3(this.c, x23Var, i);
            }
        });
        return true;
    }

    public static /* synthetic */ f12 e3(s33 s33Var, Uri uri) {
        String strK = q01.k(s33Var.F(), uri);
        long j = q01.j(s33Var.F(), uri);
        x23 x23Var = null;
        if (strK == null || j < 0 || j > 12582912) {
            return f12.f(null);
        }
        InputStream inputStreamI = q01.i(s33Var.F(), uri);
        int iLastIndexOf = strK.lastIndexOf(46);
        if (iLastIndexOf >= strK.length() - 5) {
            strK = strK.substring(0, iLastIndexOf);
        }
        File file = new File(s33Var.z0, strK);
        if (pr3.a(inputStreamI, file.getAbsolutePath()) && file.exists()) {
            x23Var = new x23(file.getName(), file.getName(), file.lastModified());
        }
        return f12.f(x23Var);
    }

    public static /* synthetic */ void f3(s33 s33Var, View view) {
        s33Var.getClass();
        FragmentUtils.i(s33Var, c33.class);
    }

    public static /* synthetic */ void h3(s33 s33Var, View view, int i, x23 x23Var) {
        int iN3 = s33Var.n3(s33Var.w0);
        if (iN3 == i) {
            return;
        }
        s33Var.q3(x23Var.a());
        if (iN3 >= 0) {
            s33Var.u0.m(iN3);
        }
        s33Var.u0.m(i);
    }

    public static /* synthetic */ void i3(s33 s33Var, f12 f12Var) {
        s33Var.getClass();
        if (!f12Var.d()) {
            ab2.p(s33Var.F(), dc2.G7, mb2.r2);
            return;
        }
        x23 x23Var = (x23) f12Var.b();
        int iN3 = s33Var.n3(x23Var.a());
        if (iN3 > 0) {
            s33Var.u0.m(iN3);
        } else {
            s33Var.v0.add(1, x23Var);
            s33Var.u0.o(1);
        }
    }

    public static /* synthetic */ void k3(s33 s33Var, x23 x23Var, int i) {
        if (s33Var.y0.b(x23Var.a())) {
            s33Var.v0.remove(i);
            s33Var.u0.u(i);
            String str = s33Var.w0;
            if (str == null || !str.equals(x23Var.a())) {
                return;
            }
            s33Var.q3("");
            s33Var.u0.m(0);
        }
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.x0 = sg1.j();
        String strE = t11.E(F());
        this.z0 = strE;
        this.y0 = new y23(new wn1(strE));
        this.w0 = this.x0.L1();
        this.u0 = new st1(this.v0);
        a aVar = new a();
        aVar.q(new gz1() { // from class: j33
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                s33.h3(this.a, view2, i, (x23) obj);
            }
        });
        aVar.r(new hz1() { // from class: k33
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return s33.c3(this.a, view2, i, (x23) obj);
            }
        });
        this.u0.L(x23.class, aVar);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.t0.setAdapter(this.u0);
        p3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.b(pe3Var, U0(dc2.xd));
        pe3Var.d(dc2.g6, mb2.A0, new View.OnClickListener() { // from class: l33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s33.f3(this.a, view);
            }
        });
        pe3Var.d(dc2.F7, mb2.l, new View.OnClickListener() { // from class: m33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.o3();
            }
        });
    }

    public final void m3(final Uri uri) {
        if (uri == null) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: q33
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return s33.e3(this.c, uri);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: r33
            @Override // defpackage.l20
            public final void accept(Object obj) {
                s33.i3(this.c, (f12) obj);
            }
        }, new qx2());
    }

    public final int n3(String str) {
        int size = this.v0.size();
        for (int i = 0; i < size; i++) {
            String strA = ((x23) this.v0.get(i)).a();
            if (strA != null && strA.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final void o3() {
        this.A0.b(new String[]{"application/zip"}, new gc0.a() { // from class: p33
            @Override // gc0.a
            public final void a(Uri uri) {
                this.a.m3(uri);
            }
        });
    }

    public final void p3() {
        List listA = this.y0.a();
        listA.add(0, new x23("", U0(dc2.c3), 0L));
        this.v0.clear();
        this.v0.addAll(listA);
        this.u0.l();
    }

    public final void q3(String str) {
        this.w0 = str;
        this.x0.I(str);
        com.tuyafeng.support.dialog.a.m(F()).k0(dc2.rd).O(dc2.Eb).d0(dc2.J2, new com.tuyafeng.support.dialog.a.c() { // from class: o33
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                m6.i(this.a.F());
            }
        }).V(dc2.U0, null).m0();
    }
}
