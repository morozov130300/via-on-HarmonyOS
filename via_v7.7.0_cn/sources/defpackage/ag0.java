package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ag0 implements l42 {
    public final ik1 a;
    public final w42 b;
    public final r82 c;
    public final uj2 d;
    public final CountDownLatch e = new CountDownLatch(1);
    public final CountDownLatch f = new CountDownLatch(1);
    public final Object g = new Object();
    public String h;

    public ag0(ik1 ik1Var, r82 r82Var, w42 w42Var, uj2 uj2Var) {
        this.a = ik1Var;
        this.c = r82Var;
        this.b = w42Var;
        this.d = uj2Var;
        y();
        x();
    }

    public static /* synthetic */ int q(ag0 ag0Var, String str, String str2, t22 t22Var, t22 t22Var2) {
        int iW = ag0Var.w(t22Var, str, str2);
        int iW2 = ag0Var.w(t22Var2, str, str2);
        if (iW2 > iW) {
            return 1;
        }
        return (iW2 >= iW && t22Var.a() >= t22Var2.a()) ? 1 : -1;
    }

    public static /* synthetic */ void r(ag0 ag0Var) {
        ag0Var.getClass();
        try {
            ag0Var.d.f();
        } finally {
            ag0Var.f.countDown();
        }
    }

    public static /* synthetic */ void s(ag0 ag0Var) {
        ag0Var.getClass();
        try {
            try {
                synchronized (ag0Var.g) {
                    ag0Var.h = ag0Var.c.l2();
                    ag0Var.z();
                }
            } catch (Exception e) {
                he3.j(e);
            }
            ag0Var.e.countDown();
        } catch (Throwable th) {
            ag0Var.e.countDown();
            throw th;
        }
    }

    public static boolean t(CountDownLatch countDownLatch) {
        try {
            countDownLatch.await();
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            he3.j(e);
            return false;
        }
    }

    public final boolean A(String str) {
        if (this.c.M2(str)) {
            this.h = str;
            return true;
        }
        if (!this.c.M2(this.h)) {
            he3.i("Failed to restore password secret preference", new Object[0]);
        }
        return false;
    }

    @Override // defpackage.l42
    public boolean a(String str) {
        boolean zA;
        synchronized (this.g) {
            zA = this.b.a(str);
        }
        return zA;
    }

    @Override // defpackage.l42
    public boolean b(String str, t22 t22Var) {
        boolean z = false;
        if (str == null || str.isEmpty() || t22Var == null || !t(this.e)) {
            return false;
        }
        synchronized (this.g) {
            try {
                if (t22Var.e() == null) {
                    return this.b.g(str, t22Var);
                }
                t22 t22VarU = u(t22Var, v());
                if (t22VarU != null && this.b.g(str, t22VarU)) {
                    z = true;
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.l42
    public void c(String str, boolean z) {
        if (this.d.h(str, z)) {
            this.d.b();
        }
    }

    @Override // defpackage.l42
    public List d(String str) {
        return this.b.l(str);
    }

    @Override // defpackage.l42
    public List e(String str) {
        sj3 sj3Var = sj3.a;
        final String strF = sj3Var.f(str);
        if (strF.isEmpty()) {
            return new ArrayList();
        }
        final String strC = sj3Var.c(str);
        boolean zEquals = strC.equals(strF);
        w42 w42Var = this.b;
        List listB = zEquals ? w42Var.b(new String[]{strF, ".".concat(strF)}) : w42Var.b(new String[]{strF, strC, ".".concat(strC)});
        Collections.sort(listB, new Comparator() { // from class: zf0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ag0.q(this.c, strF, strC, (t22) obj, (t22) obj2);
            }
        });
        return listB;
    }

    @Override // defpackage.l42
    public t22 f(String str) {
        t22 t22VarH;
        boolean zT = t(this.e);
        synchronized (this.g) {
            try {
                t22VarH = this.b.h(str);
                if (t22VarH != null && t22VarH.e() != null) {
                    t22VarH.m(dw0.b(zT ? z() : null, t22VarH.e()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t22VarH;
    }

    @Override // defpackage.l42
    public List g() {
        return this.b.e();
    }

    @Override // defpackage.l42
    public t22 h(String str) {
        return this.b.h(str);
    }

    @Override // defpackage.l42
    public boolean i(List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t22 t22Var = (t22) it.next();
            if (t22Var == null || t22Var.b() == null || t22Var.b().isEmpty() || t22Var.e() == null) {
                return false;
            }
        }
        if (!t(this.e)) {
            return false;
        }
        synchronized (this.g) {
            try {
                byte[] bArrV = v();
                ArrayList arrayList = new ArrayList(list.size());
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    t22 t22VarU = u((t22) it2.next(), bArrV);
                    if (t22VarU == null) {
                        return false;
                    }
                    arrayList.add(t22VarU);
                }
                return this.b.k(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.l42
    public boolean j() {
        return this.b.j() <= 0;
    }

    @Override // defpackage.l42
    public void k(List list) {
        if (this.d.g(list)) {
            this.d.b();
        }
    }

    @Override // defpackage.l42
    public List l() {
        return this.d.d();
    }

    @Override // defpackage.l42
    public String m(String str, String str2) {
        return this.b.d(str, str2);
    }

    @Override // defpackage.l42
    public List n() {
        boolean zT = t(this.e);
        synchronized (this.g) {
            try {
                List<t22> listE = this.b.e();
                if (listE != null && !listE.isEmpty()) {
                    byte[] bArrZ = zT ? z() : null;
                    for (t22 t22Var : listE) {
                        if (t22Var.e() != null) {
                            t22Var.m(dw0.b(bArrZ, t22Var.e()));
                        }
                    }
                    return listE;
                }
                return listE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.l42
    public boolean o(t22 t22Var) {
        boolean z = false;
        if (t22Var == null || t22Var.b() == null || t22Var.b().isEmpty() || t22Var.e() == null || !t(this.e)) {
            return false;
        }
        synchronized (this.g) {
            try {
                t22 t22VarU = u(t22Var, v());
                if (t22VarU != null && this.b.f(t22VarU)) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.l42
    public boolean p(String str) {
        return this.c.u().q() && t(this.f) && this.d.e(str);
    }

    public final t22 u(t22 t22Var, byte[] bArr) {
        String strG = dw0.g(bArr, t22Var.e());
        if (strG == null) {
            return null;
        }
        t22 t22Var2 = new t22(t22Var);
        t22Var2.m(strG);
        return t22Var2;
    }

    public final byte[] v() {
        String strJ;
        byte[] bArrZ = z();
        if (bArrZ != null) {
            return bArrZ;
        }
        try {
            dw0.i(this.a);
            byte[] bArrK = dw0.k(UUID.randomUUID().toString().replace("-", ""), this.c.q1());
            byte[] bArrE = dw0.e(this.a, bArrK);
            if (bArrK == null || bArrE == null || !Arrays.equals(bArrK, dw0.d(this.a, bArrE)) || (strJ = dw0.j(bArrE)) == null || !A(strJ)) {
                return null;
            }
            return bArrK;
        } catch (Exception e) {
            he3.j(e);
            return null;
        }
    }

    public final int w(t22 t22Var, String str, String str2) {
        if (str.equalsIgnoreCase(t22Var.c())) {
            return 3;
        }
        return str2.equalsIgnoreCase(t22Var.c()) ? 2 : 1;
    }

    public final void x() {
        tk2.c().d(new Runnable() { // from class: yf0
            @Override // java.lang.Runnable
            public final void run() {
                ag0.r(this.c);
            }
        });
    }

    public final void y() {
        tk2.c().d(new Runnable() { // from class: xf0
            @Override // java.lang.Runnable
            public final void run() {
                ag0.s(this.c);
            }
        });
    }

    public final byte[] z() {
        byte[] bArrD;
        String str = this.h;
        if (str == null || str.isEmpty() || (bArrD = dw0.d(this.a, dw0.l(this.h))) == null || bArrD.length < 32) {
            return null;
        }
        return bArrD;
    }
}
