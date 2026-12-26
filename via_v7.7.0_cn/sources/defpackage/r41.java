package defpackage;

import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class r41 extends ag2 {
    public st1 u0;
    public r82 w0;
    public f41 x0;
    public String v0 = "";
    public final List y0 = new ArrayList();
    public final LruCache z0 = new LruCache(12);
    public final Set A0 = new HashSet();
    public final gc0 B0 = new gc0(this);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends yx {
        public a() {
        }

        @Override // defpackage.yx, defpackage.hi1
        /* JADX INFO: renamed from: t */
        public void e(mz2 mz2Var, wx wxVar) {
            super.e(mz2Var, wxVar);
            c41 c41Var = (c41) r41.this.y0.get(mz2Var.m());
            TextView textView = (TextView) mz2Var.Q(xx.c);
            if (c41Var.a().isEmpty()) {
                textView.setTypeface(Typeface.DEFAULT);
            } else {
                textView.setTypeface(r41.this.s3(c41Var));
                textView.setAlpha(r41.this.u3(c41Var) ? 0.5f : 1.0f);
            }
        }
    }

    public static /* synthetic */ boolean c3(final r41 r41Var, View view, final int i, wx wxVar) {
        r41Var.getClass();
        if (i == 0) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        if (!r41Var.u3((c41) r41Var.y0.get(i))) {
            arrayList.add(new ds1(1, r41Var.U0(dc2.c4), mb2.W));
        }
        arrayList.add(new ds1(2, r41Var.U0(dc2.d3), mb2.N, true));
        com.tuyafeng.support.dialog.a.m(r41Var.F()).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: n41
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                r41.h3(this.a, i, view2, i2, j);
            }
        }).p0(view);
        return true;
    }

    public static /* synthetic */ m22 e3(r41 r41Var, Uri uri) {
        String strK = q01.k(r41Var.F(), uri);
        String strS = t11.s(strK);
        if (strS == null || !(strS.equalsIgnoreCase("ttf") || strS.equalsIgnoreCase("otf") || strS.equalsIgnoreCase("woff") || strS.equalsIgnoreCase("woff2"))) {
            return m22.a(1, null);
        }
        if (q01.j(r41Var.F(), uri) > 52428800) {
            return m22.a(2, null);
        }
        File fileI = r41Var.x0.i(strK);
        if (fileI == null) {
            return m22.a(4, null);
        }
        if (fileI.exists() && !fileI.delete()) {
            return m22.a(3, null);
        }
        String strB = t11.b(r41Var.F(), uri, fileI);
        if (strB == null) {
            return m22.a(4, null);
        }
        c41 c41VarC = r41Var.x0.c(strB);
        return c41VarC == null ? m22.a(5, null) : m22.a(0, c41VarC);
    }

    public static /* synthetic */ void f3(r41 r41Var, m22 m22Var) {
        r41Var.getClass();
        c41 c41Var = (c41) m22Var.b;
        if (c41Var == null) {
            ab2.s(r41Var.F(), r41Var.V0(dc2.ff, m22Var.a), mb2.r2);
            return;
        }
        r41Var.A0.remove(c41Var.b());
        r41Var.z0.remove(c41Var.b());
        String str = r41Var.v0;
        if (str != null && str.equals(c41Var.a()) && r41Var.s3(c41Var) == Typeface.DEFAULT && !r41Var.y0.isEmpty()) {
            r41Var.x3((c41) r41Var.y0.get(0));
        }
        r41Var.v3();
    }

    public static /* synthetic */ void g3(r41 r41Var, String str, String str2, String str3, int i, View view, com.tuyafeng.support.dialog.a.d dVar) {
        r41Var.getClass();
        if (e00.e(dVar.c, 1)) {
            return;
        }
        String str4 = dVar.c[0];
        if (str.equalsIgnoreCase(str4)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        sb.append(str2.isEmpty() ? "" : ".".concat(str2));
        String string = sb.toString();
        boolean zEquals = str3.equals(r41Var.v0);
        c41 c41VarH = r41Var.x0.h(str3, string);
        if (c41VarH == null) {
            return;
        }
        r41Var.y0.set(i, c41VarH);
        if (zEquals) {
            r41Var.x3(c41VarH);
        }
        r41Var.y3(r41Var.q3());
    }

    public static /* synthetic */ void h3(r41 r41Var, int i, View view, int i2, long j) {
        if (j == 1) {
            r41Var.w3(i);
        } else {
            r41Var.r3(i);
        }
    }

    public static /* synthetic */ void k3(r41 r41Var, List list) {
        r41Var.v0 = r41Var.w0.V0();
        r41Var.y0.clear();
        r41Var.y0.addAll(list);
        r41Var.y3(r41Var.q3());
    }

    public static /* synthetic */ void l3(r41 r41Var, View view, int i, wx wxVar) {
        if (r41Var.x3((c41) r41Var.y0.get(i))) {
            r41Var.y3(r41Var.q3());
        }
    }

    private List q3() {
        ArrayList arrayList = new ArrayList();
        for (c41 c41Var : this.y0) {
            arrayList.add(new wx(c41Var.hashCode(), f53.n(c41Var.a(), U0(dc2.c3)), c41Var.a().equals(this.v0)));
        }
        return arrayList;
    }

    private void v3() {
        ((c03) nz2.k(new Callable() { // from class: k41
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.x0.g();
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: l41
            @Override // defpackage.l20
            public final void accept(Object obj) {
                r41.k3(this.c, (List) obj);
            }
        }, new qx2());
    }

    private void y3(List list) {
        st1 st1Var = this.u0;
        if (st1Var == null) {
            return;
        }
        e.C0016e c0016eB = e.b(new k82(st1Var.H(), list));
        this.u0.M(list);
        c0016eB.c(this.u0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.w0 = sg1.j();
        this.x0 = sg1.g();
        this.u0 = new st1(Collections.EMPTY_LIST);
        a aVar = new a();
        aVar.q(new gz1() { // from class: i41
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                r41.l3(this.a, view2, i, (wx) obj);
            }
        });
        aVar.r(new hz1() { // from class: j41
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return r41.c3(this.a, view2, i, (wx) obj);
            }
        });
        this.u0.L(wx.class, aVar);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.t0.setAdapter(this.u0);
        v3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.J5);
        pe3Var.d(dc2.x8, mb2.l, new View.OnClickListener() { // from class: h41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.p3();
            }
        });
    }

    public final void p3() {
        this.B0.b(new String[]{"font/ttf", "font/otf", "font/woff", "font/woff2"}, new gc0.a() { // from class: m41
            @Override // gc0.a
            public final void a(Uri uri) {
                this.a.t3(uri);
            }
        });
    }

    public final void r3(int i) {
        c41 c41Var;
        if (i < 0 || i >= this.y0.size() || (c41Var = (c41) this.y0.get(i)) == null || !this.x0.d(c41Var.a())) {
            return;
        }
        this.y0.remove(i);
        if (c41Var.a().equals(this.v0)) {
            x3((c41) this.y0.get(0));
        }
        y3(q3());
    }

    public final Typeface s3(c41 c41Var) {
        if (c41Var == null || f53.f(c41Var.a())) {
            return Typeface.DEFAULT;
        }
        String strB = c41Var.b();
        if (this.A0.contains(strB)) {
            return Typeface.DEFAULT;
        }
        Typeface typefaceCreateFromFile = (Typeface) this.z0.get(strB);
        if (typefaceCreateFromFile == null) {
            try {
                typefaceCreateFromFile = Typeface.createFromFile(c41Var.b());
            } catch (Exception e) {
                he3.a(e.getMessage(), new Object[0]);
            }
            if (typefaceCreateFromFile == null) {
                this.A0.add(strB);
                return Typeface.DEFAULT;
            }
            this.z0.put(strB, typefaceCreateFromFile);
        }
        return typefaceCreateFromFile;
    }

    public final void t3(final Uri uri) {
        if (uri == null) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: o41
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r41.e3(this.c, uri);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: p41
            @Override // defpackage.l20
            public final void accept(Object obj) {
                r41.f3(this.c, (m22) obj);
            }
        }, new qx2());
    }

    public final boolean u3(c41 c41Var) {
        if (c41Var == null || f53.f(c41Var.a())) {
            return false;
        }
        return this.A0.contains(c41Var.b());
    }

    public final void w3(final int i) {
        c41 c41Var;
        if (i < 0 || i >= this.y0.size() || (c41Var = (c41) this.y0.get(i)) == null) {
            return;
        }
        final String strA = c41Var.a();
        int iLastIndexOf = strA.lastIndexOf(46);
        final String strSubstring = iLastIndexOf > 0 ? strA.substring(0, iLastIndexOf) : strA;
        final String strSubstring2 = iLastIndexOf > 0 ? strA.substring(iLastIndexOf + 1) : "";
        com.tuyafeng.support.dialog.a.m(F()).l0(U0(dc2.ib)).i(1, strSubstring, strSubstring, 1).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: q41
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                r41.g3(this.a, strSubstring, strSubstring2, strA, i, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final boolean x3(c41 c41Var) {
        if (c41Var == null || c41Var.a().equals(this.v0) || u3(c41Var)) {
            return false;
        }
        String strA = c41Var.a();
        this.v0 = strA;
        this.w0.p(strA);
        return true;
    }
}
