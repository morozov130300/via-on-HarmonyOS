package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class us2 {
    public final vs2 a;
    public final vs2 b;
    public final vs2 c;
    public int e = 0;
    public bq1 d = null;

    public us2(vs2 vs2Var, vs2 vs2Var2, vs2 vs2Var3) {
        this.a = vs2Var;
        this.b = vs2Var2;
        this.c = vs2Var3;
    }

    public void e(String str) {
        vs2 vs2Var = this.c;
        if (vs2Var instanceof cs1) {
            ((cs1) vs2Var).b(str);
        }
    }

    public final void f(String str, List list) {
        if (str == null || list == null) {
            return;
        }
        bq1 bq1Var = this.d;
        if (bq1Var == null) {
            bq1Var = new bq1(128);
            this.d = bq1Var;
        }
        bq1Var.e(str, list);
    }

    public final List g(String str) {
        bq1 bq1Var;
        if (str == null || (bq1Var = this.d) == null) {
            return null;
        }
        return (List) bq1Var.d(str);
    }

    public final void h() {
        bq1 bq1Var = this.d;
        if (bq1Var == null) {
            return;
        }
        bq1Var.c();
        this.d = null;
    }

    public void i(String str) {
        vs2 vs2Var = this.c;
        if (vs2Var instanceof cs1) {
            ((cs1) vs2Var).c(str);
        }
    }

    public final List j(String str, int i) {
        vs2 vs2Var;
        List listA;
        if (str != null) {
            str = str.trim();
            if (!str.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                if (str.length() < 10000) {
                    for (String str2 : pi3.a.f(str)) {
                        String strF = sj3.a.f(str2);
                        if (!strF.isEmpty()) {
                            arrayList.add(new os2(0, strF, str2, 0));
                        }
                    }
                }
                if ((i & 15) != 0 && str.length() < 500 && (vs2Var = this.a) != null && (listA = vs2Var.a(str, 5, i)) != null) {
                    arrayList.addAll(listA);
                }
                return arrayList;
            }
        }
        return (i & 32) != 0 ? this.c.a(str, 5, i) : Collections.EMPTY_LIST;
    }

    public iw1 k(final String str, final int i) {
        return (str == null || str.length() < 10000) ? iw1.x(new Callable() { // from class: qs2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.j(str, i);
            }
        }) : iw1.x(new ps2());
    }

    public final List l(String str, int i) {
        if ((i & 32) == 0) {
            return Collections.EMPTY_LIST;
        }
        if (str != null) {
            str = str.trim();
            if (!str.isEmpty()) {
                return Collections.EMPTY_LIST;
            }
        }
        return this.c.a(str, 5, i);
    }

    public iw1 m(final String str, final int i) {
        return (i & 32) == 0 ? iw1.x(new ps2()) : iw1.x(new Callable() { // from class: ts2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.l(str, i);
            }
        });
    }

    public final List n(String str, int i) {
        if (str != null) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty() && (i & 16) != 0) {
                ArrayList arrayList = new ArrayList();
                List listG = g(strTrim);
                vs2 vs2Var = this.b;
                if (vs2Var != null && listG == null && (listG = vs2Var.a(strTrim, 5, i)) != null) {
                    f(strTrim, listG);
                }
                if (listG != null) {
                    arrayList.addAll(listG);
                }
                return arrayList;
            }
        }
        return Collections.EMPTY_LIST;
    }

    public final List o(String str, int i, int i2) {
        if (str != null) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty() && (i & 16) != 0) {
                String str2 = i2 + ":" + strTrim;
                List listG = g(str2);
                if (listG == null) {
                    vs2 vs2Var = this.b;
                    if ((vs2Var instanceof lg2) && (listG = ((lg2) vs2Var).b(strTrim, 5, i, i2)) != null) {
                        f(str2, listG);
                    }
                }
                return listG == null ? Collections.EMPTY_LIST : new ArrayList(listG);
            }
        }
        return Collections.EMPTY_LIST;
    }

    public iw1 p(final String str, final int i) {
        return ((i & 16) == 0 || (str != null && str.length() > 200) || sj3.a.u(str)) ? iw1.x(new ps2()) : iw1.x(new Callable() { // from class: ss2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.n(str, i);
            }
        });
    }

    public iw1 q(final String str, final int i, final int i2) {
        return ((i & 16) == 0 || (str != null && str.length() > 200) || sj3.a.u(str)) ? iw1.x(new ps2()) : iw1.x(new Callable() { // from class: rs2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.o(str, i, i2);
            }
        });
    }

    public iw1 r(String str, int i, int i2) {
        return iw1.D(k(str, i), q(str, i, i2));
    }

    public void s(int i) {
        if (this.e == i) {
            return;
        }
        vs2 vs2Var = this.b;
        if (vs2Var instanceof lg2) {
            this.e = i;
            ((lg2) vs2Var).c(i);
            h();
        }
    }

    public void t(List list) {
        vs2 vs2Var = this.a;
        if (vs2Var instanceof xn1) {
            ((xn1) vs2Var).e(list);
        }
    }
}
