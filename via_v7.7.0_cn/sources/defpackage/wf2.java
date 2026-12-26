package defpackage;

import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wf2 extends AutoDisposeViewModel {
    public final lk f;
    public final ca3 g;
    public final List h = new ArrayList();
    public final xz2 i;
    public LiveData j;
    public final xz2 k;
    public LiveData l;
    public final xz2 m;
    public LiveData n;
    public final xz2 o;
    public LiveData p;
    public final wt1 q;
    public LiveData r;
    public final wt1 s;
    public LiveData t;
    public int u;
    public long v;
    public final wt1 w;
    public LiveData x;

    public wf2(lk lkVar, ca3 ca3Var) {
        xz2 xz2Var = new xz2();
        this.i = xz2Var;
        this.j = xz2Var;
        xz2 xz2Var2 = new xz2();
        this.k = xz2Var2;
        this.l = xz2Var2;
        xz2 xz2Var3 = new xz2();
        this.m = xz2Var3;
        this.n = xz2Var3;
        xz2 xz2Var4 = new xz2();
        this.o = xz2Var4;
        this.p = xz2Var4;
        wt1 wt1Var = new wt1();
        this.q = wt1Var;
        this.r = wt1Var;
        wt1 wt1Var2 = new wt1();
        this.s = wt1Var2;
        this.t = wt1Var2;
        this.u = 0;
        wt1 wt1Var3 = new wt1();
        this.w = wt1Var3;
        this.x = wt1Var3;
        this.f = lkVar;
        this.g = ca3Var;
    }

    public static /* synthetic */ void n(wf2 wf2Var, int i, int i2, List list) {
        wf2Var.getClass();
        if (list.isEmpty()) {
            if (i == 0 || wf2Var.s.e() == null) {
                wf2Var.s.m(new ArrayList());
            }
            wf2Var.w.m(Boolean.FALSE);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (i > 0 && wf2Var.s.e() != null) {
            arrayList.addAll((Collection) wf2Var.s.e());
        }
        arrayList.addAll(list);
        wf2Var.u = arrayList.size();
        wf2Var.s.m(arrayList);
        wf2Var.w.m(Boolean.valueOf(list.size() >= i2));
    }

    public static /* synthetic */ void o(wf2 wf2Var, Boolean bool) {
        wf2Var.u = 0;
        wf2Var.s.m(new ArrayList());
        wf2Var.w.m(Boolean.FALSE);
        wf2Var.H();
    }

    public static /* synthetic */ boolean p(wf2 wf2Var, long j, List list) {
        return j == wf2Var.v;
    }

    public static /* synthetic */ void q(wf2 wf2Var, Boolean bool) {
        wf2Var.u = 0;
        wf2Var.s.m(new ArrayList());
        wf2Var.w.m(Boolean.FALSE);
        wf2Var.H();
    }

    public static /* synthetic */ Boolean s(wf2 wf2Var, int[] iArr) {
        wf2Var.f.f(iArr);
        return Boolean.TRUE;
    }

    public static /* synthetic */ boolean t(wf2 wf2Var, long j, List list) {
        return j == wf2Var.v;
    }

    public static /* synthetic */ List v(List list) {
        long rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        long jCurrentTimeMillis = ((((System.currentTimeMillis() / 1000) + rawOffset) / 86400) * 86400) - rawOffset;
        int[] iArr = new int[5];
        iArr[0] = ((Integer) ((m22) list.get(0)).b).intValue();
        long[] jArr = {((Long) ((m22) list.get(0)).a).longValue(), jCurrentTimeMillis, jCurrentTimeMillis - 86400, jCurrentTimeMillis - 518400, 0};
        int size = list.size();
        for (int i = 1; i < size; i++) {
            for (int i2 = 1; i2 < 5; i2++) {
                if (((Long) ((m22) list.get(i)).a).longValue() >= jArr[i2]) {
                    iArr[i2] = iArr[i2] + ((Integer) ((m22) list.get(i)).b).intValue();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 5; i3++) {
            arrayList.add(new m22(Long.valueOf(jArr[i3]), Integer.valueOf(iArr[i3])));
        }
        return arrayList;
    }

    public static /* synthetic */ void w(wf2 wf2Var, List list) {
        wf2Var.w.m(Boolean.FALSE);
        wf2Var.s.m(list);
    }

    public static /* synthetic */ Boolean x(wf2 wf2Var, long j, boolean z) {
        wf2Var.f.k(j);
        return Boolean.valueOf(wf2Var.g.g(z ? 0L : j * 1000));
    }

    public nz2 A() {
        final lk lkVar = this.f;
        Objects.requireNonNull(lkVar);
        return nz2.k(new Callable() { // from class: jf2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return lkVar.i();
            }
        }).m(new n71() { // from class: kf2
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return wf2.v((List) obj);
            }
        }).r(tk2.c()).n(j4.b());
    }

    public final void B(final int[] iArr, boolean z) {
        if (!z) {
            l7.b(new Runnable() { // from class: tf2
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.f.f(iArr);
                }
            });
        } else {
            this.w.m(Boolean.FALSE);
            ((c03) nz2.k(new Callable() { // from class: uf2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return wf2.s(this.c, iArr);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: vf2
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    wf2.q(this.c, (Boolean) obj);
                }
            }, new qx2());
        }
    }

    public void C(final long j, final boolean z) {
        ((c03) nz2.k(new Callable() { // from class: lf2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return wf2.x(this.c, j, z);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: mf2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                wf2.o(this.c, (Boolean) obj);
            }
        }, new c73());
    }

    public final void D(final int i) {
        l7.b(new Runnable() { // from class: sf2
            @Override // java.lang.Runnable
            public final void run() {
                this.c.f.m(i);
            }
        });
    }

    public String E(int i) {
        List list = (List) this.s.e();
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return ((xc1) list.get(i)).g();
    }

    public List F() {
        return this.h;
    }

    public void G() {
        this.v++;
        this.w.m(Boolean.FALSE);
    }

    public void H() {
        I(120);
    }

    public void I(final int i) {
        final long j = this.v + 1;
        this.v = j;
        final int i2 = this.u;
        ((as1) nz2.k(new Callable() { // from class: pf2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.f.n(i2, i);
            }
        }).r(tk2.c()).n(j4.b()).i(new g82() { // from class: qf2
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return wf2.t(this.c, j, (List) obj);
            }
        }).q(ji2.c(this))).a(new l20() { // from class: rf2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                wf2.n(this.c, i2, i, (List) obj);
            }
        }, new c73());
    }

    public void J(int i, int i2) {
        List list = (List) this.s.e();
        if (list == null || i < 0 || i >= list.size()) {
            return;
        }
        K(((xc1) list.get(i)).g(), i2);
    }

    public void K(String str, int i) {
        if (str == null || str.isEmpty()) {
            return;
        }
        y(str, i);
        if (i != 2) {
            this.k.o();
        } else {
            this.m.o();
        }
    }

    public void L(List list) {
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            ni3 ni3Var = (ni3) it.next();
            if (!z && (ni3Var.b() == 1 || ni3Var.b() == 0)) {
                z = true;
            }
            y(ni3Var.a(), ni3Var.b());
        }
        if (z) {
            this.k.o();
        } else {
            this.m.o();
        }
    }

    public boolean M(int[] iArr, boolean z) {
        List list = this.s.e() == null ? null : (List) this.s.e();
        if (list == null || iArr == null || iArr.length == 0 || iArr.length > list.size()) {
            return false;
        }
        this.u -= iArr.length;
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = ((xc1) list.remove(iArr[i])).c();
        }
        boolean z2 = !z && list.isEmpty();
        B(iArr2, z2);
        if (z2 || !list.isEmpty()) {
            return true ^ z2;
        }
        this.s.m(new ArrayList());
        return false;
    }

    public xc1 N(int i) {
        List list = (List) this.s.e();
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        this.u--;
        xc1 xc1Var = (xc1) list.remove(i);
        D(xc1Var.c());
        if (!list.isEmpty()) {
            return xc1Var;
        }
        this.s.m(list);
        return null;
    }

    public void O(final String str) {
        if (str == null || str.isEmpty()) {
            this.u = 0;
            H();
        } else {
            final long j = this.v + 1;
            this.v = j;
            ((as1) nz2.k(new Callable() { // from class: if2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.c.f.j(str, 1024);
                }
            }).r(tk2.c()).n(j4.b()).i(new g82() { // from class: nf2
                @Override // defpackage.g82
                public final boolean test(Object obj) {
                    return wf2.p(this.c, j, (List) obj);
                }
            }).q(ji2.c(this))).a(new l20() { // from class: of2
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    wf2.w(this.c, (List) obj);
                }
            }, new c73());
        }
    }

    public void P(boolean z) {
        this.q.m(Boolean.valueOf(z));
    }

    public final void y(String str, int i) {
        ni3 ni3Var = new ni3(str, i);
        int iIndexOf = this.h.indexOf(ni3Var);
        List list = this.h;
        if (iIndexOf >= 0) {
            ((ni3) list.get(iIndexOf)).c(i);
        } else {
            list.add(ni3Var);
        }
    }

    public boolean z(xc1 xc1Var) {
        xh3.e().m(true);
        return this.f.d(xc1Var) > 0;
    }
}
