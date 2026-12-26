package defpackage;

import androidx.lifecycle.LiveData;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ii extends AutoDisposeViewModel {
    public final cj f;
    public final r82 g;
    public final wt1 h = new wt1();
    public final wt1 i = new wt1();
    public final wt1 j = new wt1();
    public final uf k;
    public final xz2 l;
    public final xz2 m;
    public int n;
    public long o;
    public String p;

    public ii(cj cjVar, r82 r82Var) {
        uf ufVarC = uf.c(0);
        this.k = ufVarC;
        this.l = new xz2();
        this.m = new xz2();
        this.p = null;
        this.f = cjVar;
        this.g = r82Var;
        ufVarC.d(r82Var.R0());
    }

    public static /* synthetic */ void B(ii iiVar, String str, Integer num) {
        iiVar.getClass();
        if (num.intValue() == 0) {
            iiVar.m.m(null);
            return;
        }
        if (num.intValue() > 0) {
            xz2 xz2Var = iiVar.m;
            if (str == null) {
                xz2Var.m("");
            } else {
                xz2Var.m(str);
            }
        }
    }

    public static /* synthetic */ Integer C(ii iiVar, InputStream inputStream) {
        iiVar.getClass();
        try {
            return Integer.valueOf(iiVar.f.B(mi.e(inputStream)));
        } catch (Exception e) {
            he3.j(e);
            return 0;
        } finally {
            df1.a(inputStream);
        }
    }

    public static /* synthetic */ List D(ii iiVar, String str) {
        List listO = iiVar.f.o(str);
        if (listO == null || listO.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add(((wi) it.next()).g());
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static /* synthetic */ void E(ii iiVar, Boolean bool) {
        iiVar.getClass();
        if (bool.booleanValue()) {
            iiVar.n0();
        }
    }

    public static /* synthetic */ void G(ii iiVar, Boolean bool) {
        iiVar.getClass();
        if (bool.booleanValue()) {
            iiVar.n0();
        }
    }

    public static /* synthetic */ Boolean H(ii iiVar, m22 m22Var, String str) {
        int i;
        Object obj;
        iiVar.getClass();
        if (((List) m22Var.b).size() > 0) {
            int iM = iiVar.f.m(str);
            long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - ((long) ((List) m22Var.b).size());
            for (wi wiVar : (List) m22Var.b) {
                wiVar.i(str);
                iM++;
                wiVar.k(iM);
                jCurrentTimeMillis++;
                wiVar.m(jCurrentTimeMillis);
            }
            iiVar.f.c((List) m22Var.b);
            i = 1;
        } else {
            i = 0;
        }
        if (((List) m22Var.a).size() > 0) {
            HashSet hashSet = new HashSet();
            String strD = str;
            while (strD != null) {
                hashSet.add(strD);
                ni niVarD = iiVar.f.d(strD);
                strD = niVarD == null ? null : niVarD.d();
            }
            int size = ((List) m22Var.a).size() - 1;
            while (true) {
                obj = m22Var.a;
                if (size < 0) {
                    break;
                }
                ni niVar = (ni) ((List) obj).get(size);
                if (niVar != null && hashSet.contains(niVar.b())) {
                    ((List) m22Var.a).remove(size);
                }
                size--;
            }
            if (((List) obj).size() > 0) {
                int iG = iiVar.f.g(str);
                long jCurrentTimeMillis2 = (System.currentTimeMillis() / 1000) - ((long) ((List) m22Var.a).size());
                for (ni niVar2 : (List) m22Var.a) {
                    niVar2.o(str);
                    iG++;
                    niVar2.n(iG);
                    jCurrentTimeMillis2++;
                    niVar2.q(jCurrentTimeMillis2);
                }
                iiVar.f.f((List) m22Var.a);
                i++;
            }
        }
        return Boolean.valueOf(i > 0);
    }

    public static /* synthetic */ List I(ii iiVar, String str, String str2) {
        iiVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = iiVar.f.y(str, str2, 0).iterator();
        while (it.hasNext()) {
            arrayList.add(new tf((ni) it.next()));
        }
        iiVar.T(arrayList);
        iiVar.n = arrayList.size();
        Iterator it2 = iiVar.f.C(str, str2, 0).iterator();
        while (it2.hasNext()) {
            arrayList.add(new tf((wi) it2.next()));
        }
        return arrayList;
    }

    public static /* synthetic */ m22 K(ii iiVar, ni niVar) {
        ni niVarD = iiVar.f.d(niVar.b());
        if (niVarD == null) {
            niVarD = ni.r();
        }
        String strB = niVarD.b();
        ArrayList arrayList = new ArrayList();
        if (!ni.g(strB)) {
            ni niVarK = ni.k(iiVar.f.d(niVarD.d()));
            if (niVarK == null) {
                niVarK = ni.i("", null);
            }
            niVarK.p("..");
            tf tfVar = new tf(niVarK);
            tfVar.k(true);
            arrayList.add(tfVar);
        }
        Iterator it = iiVar.f.v(strB).iterator();
        while (it.hasNext()) {
            arrayList.add(new tf((ni) it.next()));
        }
        iiVar.T(arrayList);
        iiVar.n = arrayList.size();
        Iterator it2 = iiVar.f.o(strB).iterator();
        while (it2.hasNext()) {
            arrayList.add(new tf((wi) it2.next()));
        }
        return m22.a(niVarD, arrayList);
    }

    public static /* synthetic */ void M(ii iiVar, f12 f12Var) {
        iiVar.getClass();
        iiVar.i0(f12Var.d() ? (ni) f12Var.b() : null);
    }

    public static /* synthetic */ void N(ii iiVar, Boolean bool) {
        iiVar.getClass();
        if (bool.booleanValue()) {
            iiVar.n0();
        }
    }

    public static /* synthetic */ boolean l(ii iiVar, long j, List list) {
        return j == iiVar.o;
    }

    public static /* synthetic */ Integer m(ii iiVar, OutputStream outputStream) {
        int iG;
        iiVar.getClass();
        try {
            try {
                iG = mi.g(outputStream, m22.a(iiVar.f.j(), iiVar.f.w()));
                df1.a(outputStream);
            } catch (Exception e) {
                he3.j(e);
                df1.a(outputStream);
                iG = 0;
            }
            return Integer.valueOf(iG);
        } catch (Throwable th) {
            df1.a(outputStream);
            throw th;
        }
    }

    public static /* synthetic */ boolean n(ii iiVar, long j, m22 m22Var) {
        return j == iiVar.o;
    }

    public static /* synthetic */ List o(ii iiVar, int[] iArr) {
        m22 m22VarZ = iiVar.Z(iArr);
        if (((List) m22VarZ.a).isEmpty() && ((List) m22VarZ.b).isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) m22VarZ.a).iterator();
        while (it.hasNext()) {
            Iterator it2 = iiVar.f.o(((ni) it.next()).b()).iterator();
            while (it2.hasNext()) {
                arrayList.add(((wi) it2.next()).g());
            }
        }
        Iterator it3 = ((List) m22VarZ.b).iterator();
        while (it3.hasNext()) {
            arrayList.add(((wi) it3.next()).g());
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static /* synthetic */ void p(ii iiVar, Integer num) {
        iiVar.getClass();
        if (num.intValue() > 0) {
            iiVar.n0();
        }
        iiVar.l.m(num);
    }

    public static /* synthetic */ void q(ii iiVar, Boolean bool) {
        iiVar.getClass();
        if (bool.booleanValue()) {
            iiVar.n0();
        }
    }

    public static /* synthetic */ void r(ii iiVar, List list) {
        Collections.sort(list, iiVar.k);
        iiVar.j.m(Boolean.valueOf(list.isEmpty()));
        iiVar.h.m(list);
    }

    public static /* synthetic */ Boolean s(ii iiVar, m22 m22Var) {
        int i;
        iiVar.getClass();
        if (((List) m22Var.a).size() > 0) {
            String[] strArr = new String[((List) m22Var.a).size()];
            Iterator it = ((List) m22Var.a).iterator();
            int i2 = 0;
            while (it.hasNext()) {
                strArr[i2] = ((ni) it.next()).b();
                i2++;
            }
            iiVar.f.q(strArr);
            i = 1;
        } else {
            i = 0;
        }
        if (((List) m22Var.b).size() > 0) {
            String[] strArr2 = new String[((List) m22Var.b).size()];
            Iterator it2 = ((List) m22Var.b).iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                strArr2[i3] = ((wi) it2.next()).c();
                i3++;
            }
            iiVar.f.b(strArr2);
            i++;
        }
        return Boolean.valueOf(i > 0);
    }

    public static /* synthetic */ boolean t(ii iiVar, long j, f12 f12Var) {
        return j == iiVar.o;
    }

    public static /* synthetic */ void u(ii iiVar, m22 m22Var) {
        if (!dw1.a(iiVar.i.e(), m22Var.a)) {
            iiVar.i.m((ni) m22Var.a);
        }
        Collections.sort((List) m22Var.b, iiVar.k);
        iiVar.j.m(Boolean.valueOf(((List) m22Var.b).isEmpty()));
        iiVar.h.m((List) m22Var.b);
    }

    public static /* synthetic */ boolean w(ii iiVar, long j, f12 f12Var) {
        return j == iiVar.o;
    }

    public static /* synthetic */ void x(ii iiVar, String str, f12 f12Var) {
        iiVar.getClass();
        iiVar.r0(str, f12Var.d() ? (ni) f12Var.b() : null);
    }

    public void P(final String str) {
        ((c03) nz2.k(new Callable() { // from class: th
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.c.f.z(str));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).b(new l20() { // from class: uh
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ii.G(this.c, (Boolean) obj);
            }
        });
    }

    public void Q(final String str) {
        ((c03) nz2.k(new Callable() { // from class: yh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.c.f.t(str));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).b(new l20() { // from class: zh
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ii.E(this.c, (Boolean) obj);
            }
        });
    }

    public void R(int[] iArr) {
        final m22 m22VarZ = Z(iArr);
        if (((List) m22VarZ.a).isEmpty() && ((List) m22VarZ.b).isEmpty()) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: jh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ii.s(this.c, m22VarZ);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: kh
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ii.N(this.c, (Boolean) obj);
            }
        }, new qx2());
    }

    public void S(final OutputStream outputStream, final String str) {
        ((c03) nz2.k(new Callable() { // from class: vh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ii.m(this.c, outputStream);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: wh
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ii.B(this.c, str, (Integer) obj);
            }
        }, new qx2());
    }

    public final void T(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            tf tfVar = (tf) it.next();
            if (!tfVar.i() && tfVar.h()) {
                i++;
            }
        }
        if (i == 0) {
            return;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        int size = list.size();
        int i2 = i;
        for (int i3 = 0; i3 < size; i3++) {
            tf tfVar2 = (tf) list.get(i3);
            if (!tfVar2.i() && tfVar2.h()) {
                i2--;
                strArr[i2] = tfVar2.e();
                iArr[i2] = i3;
                if (i2 == 0) {
                    break;
                }
            }
        }
        Map mapA = this.f.A(strArr);
        for (int i4 = 0; i4 < i; i4++) {
            tf tfVar3 = (tf) list.get(iArr[i4]);
            Integer num = (Integer) mapA.get(tfVar3.e());
            if (num != null) {
                tfVar3.j(num.intValue());
            }
        }
    }

    public LiveData U() {
        return this.h;
    }

    public LiveData V() {
        return this.m;
    }

    public LiveData W() {
        return this.l;
    }

    public wt1 X() {
        return this.i;
    }

    public int Y() {
        return this.n;
    }

    public final m22 Z(int[] iArr) {
        List list = (List) this.h.e();
        if (iArr == null || iArr.length == 0 || list == null) {
            List list2 = Collections.EMPTY_LIST;
            return m22.a(list2, list2);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i : iArr) {
            tf tfVar = (tf) list.get(i);
            if (tfVar.a() != null) {
                arrayList.add(tfVar.a());
            } else if (tfVar.b() != null) {
                arrayList2.add(tfVar.b());
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: mh
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((ni) obj).c(), ((ni) obj2).c());
            }
        });
        Collections.sort(arrayList2, new Comparator() { // from class: nh
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((wi) obj).d(), ((wi) obj2).d());
            }
        });
        return m22.a(arrayList, arrayList2);
    }

    public pr1 a0(final int[] iArr) {
        return pr1.i(new Callable() { // from class: lh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ii.o(this.c, iArr);
            }
        }).o(tk2.c()).l(j4.b());
    }

    public int b0() {
        return this.k.b();
    }

    public pr1 c0(final String str) {
        return pr1.i(new Callable() { // from class: xh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ii.D(this.c, str);
            }
        }).o(tk2.c()).l(j4.b());
    }

    public int d0() {
        return this.g.K2();
    }

    public void e0(final InputStream inputStream) {
        ((c03) nz2.k(new Callable() { // from class: rh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ii.C(this.c, inputStream);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: sh
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ii.p(this.c, (Integer) obj);
            }
        }, new c73());
    }

    public void f0() {
        this.o++;
    }

    public LiveData g0() {
        return this.j;
    }

    public boolean h0(int i) {
        List list = (List) this.h.e();
        if (list == null || i < 0 || i >= list.size()) {
            return true;
        }
        return ((tf) list.get(i)).i();
    }

    public void i0(final ni niVar) {
        this.p = null;
        if (niVar == null) {
            niVar = ni.r();
        }
        if (!dw1.a(this.i.e(), niVar)) {
            this.i.m(niVar);
        }
        final long j = this.o + 1;
        this.o = j;
        ((as1) nz2.k(new Callable() { // from class: eh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ii.K(this.c, niVar);
            }
        }).r(tk2.c()).n(j4.b()).i(new g82() { // from class: ph
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return ii.n(this.c, j, (m22) obj);
            }
        }).q(ji2.c(this))).a(new l20() { // from class: ai
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ii.u(this.c, (m22) obj);
            }
        }, new c73());
    }

    public void j0(final String str) {
        final long j = this.o + 1;
        this.o = j;
        ((as1) nz2.k(new Callable() { // from class: bi
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f12.f(this.c.f.d(str));
            }
        }).r(tk2.c()).n(j4.b()).i(new g82() { // from class: ci
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return ii.t(this.c, j, (f12) obj);
            }
        }).q(ji2.c(this))).a(new l20() { // from class: di
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ii.M(this.c, (f12) obj);
            }
        }, new qx2());
    }

    public void k0(int i, int i2) {
        int iB0 = b0();
        List list = (List) this.h.e();
        if (i == i2 || iB0 == 2 || list == null || list.isEmpty()) {
            return;
        }
        boolean z = iB0 == 1;
        int iY = Y();
        if (i >= iY) {
            final ArrayList arrayList = new ArrayList();
            int size = list.size();
            for (int i3 = iY; i3 < size; i3++) {
                wi wiVarB = ((tf) list.get(i3)).b();
                if (wiVarB != null) {
                    wiVarB.k(z ? size - i3 : (i3 - iY) + 1);
                    arrayList.add(wiVarB);
                }
            }
            l7.b(new Runnable() { // from class: hi
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.f.c(arrayList);
                }
            });
            return;
        }
        final ArrayList arrayList2 = new ArrayList();
        int i4 = !ni.g(p0()) ? 1 : 0;
        for (int i5 = i4; i5 < iY; i5++) {
            ni niVarA = ((tf) list.get(i5)).a();
            if (niVarA != null) {
                niVarA.n(z ? (iY - i5) + i4 : (i5 - i4) + 1);
                arrayList2.add(niVarA);
            }
        }
        l7.b(new Runnable() { // from class: fh
            @Override // java.lang.Runnable
            public final void run() {
                this.c.f.f(arrayList2);
            }
        });
    }

    public void l0(int i, int i2) {
        List list = (List) this.h.e();
        if (list == null) {
            return;
        }
        list.add(i2, (tf) list.remove(i));
    }

    public void m0(int[] iArr, final String str) {
        final m22 m22VarZ = Z(iArr);
        if (((List) m22VarZ.a).isEmpty() && ((List) m22VarZ.b).isEmpty()) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: oh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ii.H(this.c, m22VarZ, str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: qh
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ii.q(this.c, (Boolean) obj);
            }
        }, new qx2());
    }

    public void n0() {
        String str = this.p;
        if (str == null || str.isEmpty()) {
            i0(o0());
        } else {
            q0(this.p);
        }
    }

    public ni o0() {
        ni niVar = (ni) this.i.e();
        return niVar == null ? ni.r() : niVar;
    }

    public String p0() {
        return o0().b();
    }

    public void q0(String str) {
        r0(str, (ni) this.i.e());
    }

    public void r0(String str, ni niVar) {
        if (str != null) {
            final String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                this.p = strTrim;
                final long j = this.o + 1;
                this.o = j;
                if (niVar == null) {
                    niVar = ni.r();
                }
                if (niVar != this.i.e()) {
                    this.i.m(niVar);
                }
                final String strB = niVar.b();
                ((as1) nz2.k(new Callable() { // from class: gh
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return ii.I(this.c, strTrim, strB);
                    }
                }).r(tk2.c()).n(j4.b()).i(new g82() { // from class: hh
                    @Override // defpackage.g82
                    public final boolean test(Object obj) {
                        return ii.l(this.c, j, (List) obj);
                    }
                }).q(ji2.c(this))).a(new l20() { // from class: ih
                    @Override // defpackage.l20
                    public final void accept(Object obj) {
                        ii.r(this.c, (List) obj);
                    }
                }, new qx2());
                return;
            }
        }
        i0(niVar);
    }

    public void s0(final String str, final String str2) {
        final long j = this.o + 1;
        this.o = j;
        ((as1) nz2.k(new Callable() { // from class: ei
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f12.f(this.c.f.d(str2));
            }
        }).r(tk2.c()).n(j4.b()).i(new g82() { // from class: fi
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return ii.w(this.c, j, (f12) obj);
            }
        }).q(ji2.c(this))).a(new l20() { // from class: gi
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ii.x(this.c, str, (f12) obj);
            }
        }, new qx2());
    }

    public void t0(int i) {
        if (this.k.b() == i) {
            return;
        }
        this.k.d(i);
        this.g.f1(i);
        n0();
    }

    public void u0(int i) {
        this.g.i(i);
    }
}
