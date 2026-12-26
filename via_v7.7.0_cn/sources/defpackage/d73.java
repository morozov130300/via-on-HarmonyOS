package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.blocker.utils.FilterUtils;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class d73 extends ag2 {
    public r82 A0;
    public List u0;
    public st1 w0;
    public ae z0;
    public final Map v0 = new HashMap();
    public boolean x0 = false;
    public boolean y0 = false;

    public static List C3(Context context) {
        ex2 ex2Var = new ex2(context, d73.class, dc2.Qc, dc2.y0, dc2.y5);
        ex2Var.b(2, dc2.uf, new String[0]);
        return ex2Var.f();
    }

    private void F3() {
        final Context contextF = F();
        final HashMap map = new HashMap();
        ((c03) nz2.k(new Callable() { // from class: h63
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d73.q3(this.c, contextF, map);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.b(Y0(), Lifecycle.Event.ON_DESTROY))).a(new l20() { // from class: i63
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d73.w3(this.c, map, (List) obj);
            }
        }, new c73());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K3(List list) {
        e.C0016e c0016eB = e.b(new e21(this.w0.H(), list));
        this.w0.M(list);
        c0016eB.c(this.w0);
        a3(list.isEmpty());
    }

    public static /* synthetic */ void c3(d73 d73Var, Long l) {
        d73Var.getClass();
        if (l.longValue() > 0) {
            d73Var.A0.l0("filter_subscriptions", System.currentTimeMillis());
            ab2.p(d73Var.F(), dc2.tf, mb2.C1);
        }
        d73Var.I3();
    }

    public static /* synthetic */ FilterUtils.DownloadResult d3(d73 d73Var, c21 c21Var, c21 c21Var2, String str, m22 m22Var) {
        d73Var.getClass();
        if (m22Var.a == FilterUtils.DownloadResult.CHANGED) {
            c21Var.a(c21Var2);
            d73Var.x0 = true;
        }
        d73Var.v0.put(str, (Long) m22Var.b);
        return (FilterUtils.DownloadResult) m22Var.a;
    }

    public static /* synthetic */ void e3(d73 d73Var, c21 c21Var) {
        d73Var.getClass();
        int iE3 = d73Var.E3(c21Var.g());
        if (iE3 < 0) {
            return;
        }
        d73Var.u0.remove(iE3);
        t11.g(c21Var.c());
        d73Var.x0 = true;
        d73Var.K3(d73Var.A3());
    }

    public static /* synthetic */ void h3(d73 d73Var, c21 c21Var, boolean z, View view, a.d dVar) {
        d73Var.getClass();
        String str = dVar.c[0];
        sj3 sj3Var = sj3.a;
        if (!sj3Var.v(str)) {
            ab2.p(d73Var.F(), dc2.Ef, mb2.r2);
            return;
        }
        String strG = c21Var == null ? null : c21Var.g();
        String strX = sj3Var.x(str, null);
        if (d73Var.E3(strX) >= 0) {
            ab2.p(d73Var.F(), dc2.w5, mb2.r2);
            return;
        }
        int iE3 = d73Var.E3(strG);
        if (z) {
            c21Var = new c21();
            c21Var.k(t11.y(d73Var.F(), UUID.randomUUID() + ".txt"));
        }
        c21Var.p(strX);
        List list = d73Var.u0;
        if (iE3 < 0) {
            list.add(c21Var);
        } else {
            list.set(iE3, c21Var);
        }
        d73Var.K3(d73Var.A3());
        d73Var.x0 = true;
    }

    public static /* synthetic */ void i3(d73 d73Var, View view, int i, long j) {
        d73Var.A0.y("filter_subscriptions", new int[]{0, 1, 3, 7, 15}[i] * 86400000);
        d73Var.K3(d73Var.A3());
    }

    public static /* synthetic */ void j3(d73 d73Var, View view, int i, jc3 jc3Var) {
        d73Var.getClass();
        if (jc3Var.d() == 1) {
            d73Var.L3();
        } else {
            d73Var.J3(jc3Var, i);
        }
    }

    public static /* synthetic */ boolean l3(d73 d73Var, c21 c21Var) {
        return !d73Var.u0.contains(c21Var);
    }

    public static /* synthetic */ void o3(final d73 d73Var, final List list) {
        d73Var.getClass();
        final int size = list.size();
        if (size == 0) {
            d73Var.B3(-1, null);
            return;
        }
        String[] strArr = new String[size + 1];
        for (int i = 0; i < size; i++) {
            strArr[i] = ((c21) list.get(i)).f();
        }
        strArr[size] = d73Var.U0(dc2.R2);
        a.m(d73Var.F()).k0(dc2.j).L(strArr, new a.InterfaceC0033a() { // from class: u63
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                d73.y3(this.a, size, list, view, i2, j);
            }
        }).m0();
    }

    public static /* synthetic */ List q3(d73 d73Var, Context context, Map map) {
        List listB = d73Var.z0.h() ? i73.b(t11.G(context), ro1.b(context)) : d73Var.z0.g();
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            String strC = ((c21) it.next()).c();
            map.put(strC, Long.valueOf(t11.t(strC)));
        }
        return listB;
    }

    public static /* synthetic */ void s3(final d73 d73Var, final c21 c21Var, int i, View view, View view2, int i2, long j) {
        d73Var.getClass();
        if (i2 == 0) {
            FragmentUtils.j(d73Var, um3.class, um3.e3(c21Var.c(), c21Var.f()));
            return;
        }
        if (i2 == 1) {
            ab2.p(d73Var.F(), dc2.zf, mb2.C1);
            ((ax1) d73Var.M3(c21Var).N(ji2.a(d73Var.Y0()))).a(new l20() { // from class: r63
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    d73 d73Var2 = this.c;
                    d73Var2.K3(d73Var2.A3());
                }
            }, new c73());
        } else if (i2 == 2) {
            d73Var.B3(i, c21Var);
        } else if (i2 == 3) {
            ab2.a(d73Var.F(), c21Var.g());
        } else {
            if (i2 != 4) {
                return;
            }
            mj0.e(view, c21Var.f() != null ? c21Var.f() : sj3.a.g(c21Var.g()), new Runnable() { // from class: s63
                @Override // java.lang.Runnable
                public final void run() {
                    d73.e3(this.c, c21Var);
                }
            });
        }
    }

    public static /* synthetic */ void w3(final d73 d73Var, Map map, List list) {
        d73Var.u0 = list;
        d73Var.v0.putAll(map);
        d73Var.K3(d73Var.A3());
        pe3 pe3Var = (pe3) d73Var.o0.findViewById(qe3.a);
        pe3Var.d(dc2.x8, mb2.l, new View.OnClickListener() { // from class: j63
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.z3();
            }
        });
        pe3Var.e(dc2.sf, new View.OnClickListener() { // from class: k63
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.L3();
            }
        });
    }

    public static /* synthetic */ boolean x3(d73 d73Var, c21 c21Var, c21 c21Var2, m22 m22Var) {
        int iE3;
        d73Var.getClass();
        return m22Var.a != FilterUtils.DownloadResult.FAILED && (iE3 = d73Var.E3(c21Var.g())) >= 0 && d73Var.u0.get(iE3) == c21Var2;
    }

    public static /* synthetic */ void y3(d73 d73Var, int i, List list, View view, int i2, long j) {
        if (i2 >= i) {
            d73Var.B3(-1, null);
            return;
        }
        d73Var.u0.add((c21) list.get(i2));
        d73Var.K3(d73Var.A3());
        d73Var.x0 = true;
    }

    public final List A3() {
        ArrayList arrayList = new ArrayList();
        if (this.u0.size() > 0) {
            arrayList.add(0, new jc3(2, U0(dc2.uf), e00.c(F(), db2.h, D3())));
            arrayList.add(1, new l82(U0(dc2.y5)));
        }
        arrayList.addAll(this.u0);
        return arrayList;
    }

    public final void B3(int i, final c21 c21Var) {
        final boolean z = i < 0 || c21Var == null;
        a.m(F()).k0(z ? dc2.j : dc2.e4).h(1, z ? "https://" : c21Var.g(), dc2.Cf, 3).w(false).d0(dc2.U8, new a.c() { // from class: t63
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                d73.h3(this.a, c21Var, z, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final int D3() {
        long jW = this.A0.w("filter_subscriptions");
        int[] iArr = {0, 1, 3, 7, 15};
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            if (jW >= iArr[i2] * 86400000) {
                i = i2;
            }
        }
        return i;
    }

    public final int E3(String str) {
        if (str != null && !str.isEmpty()) {
            int size = this.u0.size();
            for (int i = 0; i < size; i++) {
                if (str.equalsIgnoreCase(((c21) this.u0.get(i)).g())) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void G3(View view, int i, c21 c21Var) {
        this.x0 = true;
        c21Var.j(true ^ c21Var.h());
        this.w0.m(i);
    }

    public final boolean H3(final View view, final int i, final c21 c21Var) {
        a.m(F()).I(Arrays.asList(new ds1(0, U0(dc2.Ja), mb2.h0), new ds1(1, U0(dc2.sf), mb2.C1), new ds1(2, U0(dc2.c4), mb2.W), new ds1(3, U0(dc2.z2), mb2.J), new ds1(4, U0(dc2.d3), mb2.N, true)), new a.InterfaceC0033a() { // from class: x63
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                d73.s3(this.a, c21Var, i, view, view2, i2, j);
            }
        }).p0(view);
        return false;
    }

    public final void I3() {
        if (this.x0) {
            this.x0 = false;
            final ArrayList arrayList = new ArrayList(this.u0.size());
            Iterator it = this.u0.iterator();
            while (it.hasNext()) {
                arrayList.add(new c21((c21) it.next()));
            }
            l7.b(new Runnable() { // from class: w63
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.z0.s(arrayList);
                }
            });
        }
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        I3();
        super.J1();
    }

    public final void J3(jc3 jc3Var, int i) {
        a.m(F()).k0(dc2.uf).h0(db2.h, D3(), new a.InterfaceC0033a() { // from class: g63
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                d73.i3(this.a, view, i2, j);
            }
        }).m0();
    }

    public final void L3() {
        if (this.y0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (c21 c21Var : this.u0) {
            if (c21Var.h()) {
                arrayList.add(c21Var);
            }
        }
        if (arrayList.size() == 0) {
            return;
        }
        this.y0 = true;
        ab2.p(F(), dc2.S3, mb2.R);
        ((c03) iw1.y(arrayList).q(new n71() { // from class: y63
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return this.c.M3((c21) obj);
            }
        }).n(new l20() { // from class: z63
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d73 d73Var = this.c;
                d73Var.K3(d73Var.A3());
            }
        }).f().d(new h1() { // from class: a73
            @Override // defpackage.h1
            public final void run() {
                this.a.y0 = false;
            }
        }).t(ji2.a(Y0()))).a(new l20() { // from class: b73
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d73.c3(this.c, (Long) obj);
            }
        }, new c73());
    }

    public final iw1 M3(final c21 c21Var) {
        final String strC = c21Var.c();
        final c21 c21Var2 = new c21(c21Var);
        return iw1.x(new Callable() { // from class: l63
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return m22.a(this.c.z0.c(c21Var2), Long.valueOf(t11.t(strC)));
            }
        }).I(tk2.c()).E(j4.b()).p(new g82() { // from class: m63
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return d73.x3(this.c, c21Var2, c21Var, (m22) obj);
            }
        }).C(new n71() { // from class: n63
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return d73.d3(this.c, c21Var, c21Var2, strC, (m22) obj);
            }
        });
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.v0.clear();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.w0 = new st1(Collections.EMPTY_LIST);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: f63
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                d73.j3(this.a, view2, i, (jc3) obj);
            }
        });
        this.w0.L(jc3.class, lc3Var);
        this.w0.L(l82.class, new m82());
        f21 f21Var = new f21(this.v0);
        f21Var.q(new gz1() { // from class: q63
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.G3(view2, i, (c21) obj);
            }
        });
        f21Var.r(new hz1() { // from class: v63
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return this.a.H3(view2, i, (c21) obj);
            }
        });
        this.w0.L(c21.class, f21Var);
        this.t0.setAdapter(this.w0);
        SettingsSearchLocator.b(this, this.t0);
        F3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.y5);
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        sg1.b(context).v(this);
    }

    public final void z3() {
        ((c03) iw1.y(i73.b(t11.G(F()), ro1.b(F()))).p(new g82() { // from class: o63
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return d73.l3(this.c, (c21) obj);
            }
        }).O().t(ji2.a(Y0()))).a(new l20() { // from class: p63
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d73.o3(this.c, (List) obj);
            }
        }, new c73());
    }
}
