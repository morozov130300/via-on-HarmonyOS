package defpackage;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class x40 extends AutoDisposeViewModel {
    public final k60 f;
    public final r82 g;
    public final sq1 h;
    public long l;
    public int m;
    public String i = null;
    public final List j = new ArrayList();
    public final List k = new ArrayList();
    public g30 n = null;
    public final wt1 o = new wt1();
    public final wt1 p = new wt1();
    public final wt1 q = new wt1();
    public final wt1 r = new wt1();
    public final wt1 s = new wt1();
    public final wt1 t = new wt1();
    public final wt1 u = new wt1();
    public final xz2 v = new xz2();
    public final wt1 w = new wt1();
    public final wt1 x = new wt1();
    public final wt1 y = new wt1();
    public final xz2 z = new xz2();
    public final xz2 A = new xz2();
    public final xz2 B = new xz2();

    public x40(r82 r82Var, k60 k60Var, sq1 sq1Var) {
        this.f = k60Var;
        this.g = r82Var;
        this.h = sq1Var;
    }

    public static /* synthetic */ void A(x40 x40Var, f12 f12Var) {
        x40Var.getClass();
        x40Var.n = (g30) f12Var.c();
    }

    public static /* synthetic */ Boolean B(x40 x40Var, g70 g70Var) {
        if (!x40Var.f.e(g70Var.c())) {
            return Boolean.FALSE;
        }
        g70Var.k(null);
        g70Var.l(System.currentTimeMillis());
        x40Var.f.d(g70Var.c(), g70Var);
        return Boolean.TRUE;
    }

    public static /* synthetic */ void C(x40 x40Var, m22 m22Var) {
        x40Var.getClass();
        Object obj = m22Var.a;
        if (obj != null) {
            x40Var.p.m((g70) obj);
            x40Var.q.m((List) m22Var.b);
            x40Var.r.m(Boolean.FALSE);
        }
        x40Var.v0();
    }

    public static /* synthetic */ List D(x40 x40Var) {
        boolean z = x40Var.h0() == null;
        ArrayList arrayList = new ArrayList();
        List<r60> listJ = x40Var.f.j(z ? 1 : 2);
        boolean z2 = z && x40Var.q0();
        for (r60 r60Var : listJ) {
            if (!z || r60Var.g() != 2) {
                if (z || r60Var.g() != 1) {
                    if (z2 != ((r60Var.c() & 1) == 0)) {
                        arrayList.add(new e70(r60Var, false));
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            r60 r60Var2 = new r60();
            r60Var2.o("default");
            r60Var2.p("Casual chat");
            arrayList.add(0, new e70(r60Var2, true));
        }
        return arrayList;
    }

    public static /* synthetic */ void E(x40 x40Var, g70 g70Var, Boolean bool) {
        x40Var.getClass();
        if (bool.booleanValue()) {
            x40Var.u0(g70Var.c(), true);
            x40Var.A.o();
        }
    }

    public static /* synthetic */ void F(x40 x40Var, boolean z, int i) {
        if (z) {
            x40Var.getClass();
            he3.a("message completed", new Object[0]);
            x40Var.r.m(Boolean.FALSE);
        }
        x40Var.s.m(Integer.valueOf(i));
    }

    public static /* synthetic */ void G(x40 x40Var, String str, Boolean bool) {
        List list;
        boolean z;
        boolean z2;
        x40Var.getClass();
        if (!bool.booleanValue() || (list = (List) x40Var.q.e()) == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        int size = arrayList.size() - 1;
        int i = size;
        while (true) {
            z = false;
            if (i < 0) {
                z2 = false;
                break;
            } else {
                if (str.equals(((js1) arrayList.get(i)).getId())) {
                    arrayList.remove(i);
                    z2 = i == size;
                    z = true;
                    break;
                }
                i--;
            }
        }
        if (z) {
            g70 g70VarH0 = x40Var.h0();
            if (z2 && g70VarH0 != null) {
                if (arrayList.isEmpty()) {
                    g70VarH0.k(null);
                } else {
                    CharSequence charSequenceI = f53.i(((js1) arrayList.get(arrayList.size() - 1)).a(), 200);
                    g70VarH0.k(f53.n(charSequenceI != null ? charSequenceI.toString() : null, " "));
                }
                x40Var.f.d(g70VarH0.c(), g70VarH0);
                x40Var.A.o();
            }
            x40Var.q.m(arrayList);
        }
    }

    public static /* synthetic */ Boolean l(x40 x40Var, String str, g70 g70Var) {
        x40Var.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new px("Act as an Expert Title Summarizer. Generate a concise summary title (max 10 words, one sentence) in the same language as the input text. If the input contains proper terms (e.g., 'Java/Python'), prioritize the user's language context over term language. Avoid markdown formatting.", "system"));
        d30 d30Var = (d30) x40Var.u.e();
        if (d30Var != null) {
            arrayList.add(px.l(d30Var.getTitle()));
        }
        arrayList.add(px.l(str));
        rx rxVarB = x40Var.f.B(arrayList, x40Var.g.j0(), x40Var.U());
        if (!rxVarB.i() || rxVarB.d() == null || TextUtils.isEmpty(rxVarB.d().b())) {
            g70Var.j(f53.j(str, 20));
        } else {
            g70Var.j(rxVarB.d().b().trim());
        }
        return Boolean.valueOf(x40Var.f.d(g70Var.c(), g70Var));
    }

    public static /* synthetic */ Boolean m(x40 x40Var, String str) {
        if (!x40Var.f.l(str)) {
            return Boolean.FALSE;
        }
        int iIndexOf = x40Var.k.indexOf(str);
        if (iIndexOf >= 0) {
            x40Var.k.remove(iIndexOf);
            x40Var.j.remove(iIndexOf);
        }
        return Boolean.TRUE;
    }

    public static /* synthetic */ String n(x40 x40Var) {
        g70 g70VarH0 = x40Var.h0();
        if (g70VarH0 == null) {
            return null;
        }
        List<z40> listX = x40Var.f.x(g70VarH0.c());
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (z40 z40Var : listX) {
            if (z) {
                if (!"system".equals(z40Var.g())) {
                    z = false;
                }
            }
            if ("user".equals(z40Var.g())) {
                sb.append("## ");
                sb.append(z40Var.b());
                sb.append("\n\n");
            } else {
                if (!TextUtils.isEmpty(z40Var.f())) {
                    sb.append("> ");
                    sb.append(z40Var.f().replace("\n", "\n> "));
                }
                sb.append(z40Var.b());
                sb.append("\n\n");
            }
        }
        if (sb.length() <= 0) {
            return null;
        }
        return sb.toString();
    }

    public static /* synthetic */ m22 o(x40 x40Var, String[] strArr) {
        g70 g70VarH0 = x40Var.h0();
        boolean z = false;
        if (g70VarH0 != null) {
            for (String str : strArr) {
                if (str.equals(g70VarH0.c())) {
                    z = true;
                    break;
                }
            }
        }
        return m22.a(Boolean.valueOf(x40Var.f.k(strArr)), Boolean.valueOf(z));
    }

    public static /* synthetic */ void p(final x40 x40Var, z40 z40Var, WeakReference weakReference, int i, g50 g50Var, final int i2, rx rxVar) {
        x40Var.getClass();
        if (rxVar.d() != null) {
            z40Var.o(rxVar.d().c());
            z40Var.k(rxVar.d().b());
            z40Var.r(System.currentTimeMillis());
        }
        final boolean z = rxVar.i() || rxVar.h();
        boolean z2 = (!rxVar.i() && TextUtils.isEmpty(z40Var.b()) && TextUtils.isEmpty(z40Var.f())) ? false : true;
        if (z && !z2) {
            z40Var.m(1);
            z40Var.k(String.format(Locale.getDefault(), "❗%s", u70.e((Context) weakReference.get(), rxVar)));
        }
        if (x40Var.m != i) {
            return;
        }
        g50Var.b(x40Var.W(z40Var));
        if (z || System.currentTimeMillis() - x40Var.l > 2000) {
            x40Var.f.b(z40Var.e(), z40Var);
            x40Var.l = System.currentTimeMillis();
        }
        if (z) {
            g70 g70VarH0 = x40Var.h0();
            g70VarH0.l(System.currentTimeMillis());
            CharSequence charSequenceI = f53.i(g50Var.a(), 200);
            g70VarH0.k(f53.n(charSequenceI == null ? null : charSequenceI.toString(), " "));
            x40Var.A.k(null);
            if (z2) {
                x40Var.H(z40Var);
            }
            x40Var.f.d(g70VarH0.c(), g70VarH0);
        }
        j4.b().d(new Runnable() { // from class: k40
            @Override // java.lang.Runnable
            public final void run() {
                x40.F(this.c, z, i2);
            }
        });
    }

    public static /* synthetic */ m22 q(x40 x40Var, String str) {
        g70 g70VarP = x40Var.f.p(str);
        List listX = x40Var.f.x(str);
        x40Var.i = null;
        int size = listX.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (x40Var.i == null && "system".equals(((z40) listX.get(i2)).g())) {
                x40Var.i = ((z40) listX.get(i2)).b();
                i = i2;
                break;
            }
        }
        x40Var.j.clear();
        x40Var.k.clear();
        int size2 = listX.size();
        int i3 = i + 1;
        int iMax = Math.max(i3, size2 - 18);
        ArrayList arrayList = new ArrayList();
        while (i3 < size2) {
            z40 z40Var = (z40) listX.get(i3);
            arrayList.add(x40Var.Z(z40Var));
            if (i3 >= iMax && (z40Var.d() & 1) == 0 && z40Var.b() != null && !z40Var.b().isEmpty()) {
                x40Var.j.add(z40Var.t());
                x40Var.k.add(z40Var.e());
            }
            i3++;
        }
        return m22.a(g70VarP, arrayList);
    }

    public static /* synthetic */ void v(x40 x40Var, int i, Boolean bool) {
        x40Var.getClass();
        if (bool.booleanValue() && i == x40Var.m) {
            wt1 wt1Var = x40Var.p;
            wt1Var.m((g70) wt1Var.e());
        }
    }

    public static /* synthetic */ void w(x40 x40Var, m22 m22Var) {
        x40Var.getClass();
        if (((Boolean) m22Var.a).booleanValue()) {
            x40Var.w0();
            if (((Boolean) m22Var.b).booleanValue()) {
                x40Var.t0(null);
            }
        }
    }

    public static /* synthetic */ String y(x40 x40Var, String str) {
        z40 z40VarO;
        x40Var.getClass();
        if (str == null || str.isEmpty() || (z40VarO = x40Var.f.o(str)) == null) {
            return null;
        }
        return x40Var.X(z40VarO);
    }

    public void A0(d30 d30Var) {
        this.u.m(d30Var);
    }

    public void B0(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.g.f(str);
    }

    public void C0(String str) {
        List<e70> list = (List) this.x.e();
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (e70 e70Var : list) {
            boolean z = str != null && str.equals(e70Var.a().d());
            if (z != e70Var.b()) {
                arrayList.add(new e70(e70Var.a(), z));
                i++;
            } else {
                arrayList.add(e70Var);
            }
        }
        if (i > 0) {
            this.x.m(arrayList);
        }
    }

    public void D0(boolean z) {
        this.w.m(Boolean.valueOf(z));
    }

    public void E0(String str, int i) {
        this.B.m(m22.a(str, Integer.valueOf(i)));
    }

    public void F0() {
        final k60 k60Var = this.f;
        Objects.requireNonNull(k60Var);
        ((as1) nz2.k(new Callable() { // from class: w40
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(k60Var.C());
            }
        }).i(new g82() { // from class: b40
            @Override // defpackage.g82
            public final boolean test(Object obj) {
                return ((Boolean) obj).booleanValue();
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.c(this))).a(new l20() { // from class: c40
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.r.m(Boolean.FALSE);
            }
        }, new qx2());
    }

    public final void H(z40 z40Var) {
        if (z40Var == null || (z40Var.d() & 1) != 0 || TextUtils.isEmpty(z40Var.b())) {
            return;
        }
        if (this.j.size() > 18) {
            this.j.remove(0);
            this.k.remove(0);
        }
        this.j.add(z40Var.t());
        this.k.add(z40Var.e());
    }

    public final void I(js1... js1VarArr) {
        if (js1VarArr == null || js1VarArr.length == 0) {
            return;
        }
        ArrayList arrayList = this.q.e() == null ? new ArrayList() : new ArrayList((Collection) this.q.e());
        for (js1 js1Var : js1VarArr) {
            arrayList.add(js1Var);
        }
        this.q.m(arrayList);
    }

    public void J(int i) {
        this.y.m(Integer.valueOf(i));
    }

    public void K() {
        this.z.o();
    }

    public void L(int i) {
        this.v.m(Integer.valueOf(i));
    }

    public void M() {
        final g70 g70VarH0 = h0();
        if (g70VarH0 == null) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: m40
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return x40.B(this.c, g70VarH0);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: n40
            @Override // defpackage.l20
            public final void accept(Object obj) {
                x40.E(this.c, g70VarH0, (Boolean) obj);
            }
        }, new qx2());
    }

    public void N(final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: i40
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return x40.m(this.c, str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: j40
            @Override // defpackage.l20
            public final void accept(Object obj) {
                x40.G(this.c, str, (Boolean) obj);
            }
        }, new qx2());
    }

    public void O(final String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: d40
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return x40.o(this.c, strArr);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: e40
            @Override // defpackage.l20
            public final void accept(Object obj) {
                x40.w(this.c, (m22) obj);
            }
        }, new qx2());
    }

    public LiveData P() {
        return this.v;
    }

    public pr1 Q() {
        return pr1.i(new Callable() { // from class: o40
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return x40.n(this.c);
            }
        });
    }

    public LiveData R() {
        return this.u;
    }

    public List S() {
        g30 g30Var = this.n;
        if (g30Var == null) {
            return null;
        }
        return g30Var.f();
    }

    public LiveData T() {
        return this.y;
    }

    public String U() {
        g30 g30Var = this.n;
        if (g30Var == null || g30Var.f() == null) {
            return null;
        }
        String strP0 = this.g.P0();
        return this.n.f().contains(strP0) ? strP0 : this.n.b();
    }

    public LiveData V() {
        return this.z;
    }

    public final CharSequence W(z40 z40Var) {
        return this.h.b(X(z40Var));
    }

    public final String X(z40 z40Var) {
        if (z40Var.f() == null || z40Var.f().isEmpty()) {
            return f53.m(z40Var.b());
        }
        StringBuilder sb = new StringBuilder(">");
        sb.append(z40Var.f().replace("\n", "\n>"));
        if (z40Var.b() != null && !z40Var.b().isEmpty()) {
            sb.append("\n\n");
            sb.append(z40Var.b());
        }
        return sb.toString();
    }

    public final String Y(String str) {
        r60 r60VarE0 = e0();
        if (r60VarE0 == null || "default".equals(r60VarE0.d())) {
            return str;
        }
        if (r60VarE0.i()) {
            return r60VarE0.a() + "\n" + str;
        }
        String strA = r60VarE0.a();
        for (String str2 : r60VarE0.f()) {
            strA = strA.replace(str2, f53.m(o0(str2, null, str)));
        }
        return strA;
    }

    public final js1 Z(z40 z40Var) {
        return "user".equals(z40Var.g()) ? new yk3(z40Var.e(), this.h.b(z40Var.b())) : new g50(z40Var.e(), W(z40Var));
    }

    public pr1 a0(final String str) {
        return pr1.i(new Callable() { // from class: h40
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return x40.y(this.c, str);
            }
        });
    }

    public LiveData b0() {
        return this.r;
    }

    public LiveData c0() {
        return this.q;
    }

    public LiveData d0() {
        return this.t;
    }

    public final r60 e0() {
        List<e70> list = (List) this.x.e();
        if (list != null && !list.isEmpty()) {
            for (e70 e70Var : list) {
                if (e70Var.b()) {
                    return e70Var.a();
                }
            }
        }
        return null;
    }

    public LiveData f0() {
        return this.x;
    }

    public final String g0(d30 d30Var) {
        r60 r60VarE0 = e0();
        if (r60VarE0 == null || "default".equals(r60VarE0.d())) {
            return u70.h(d30Var, null);
        }
        if (r60VarE0.i()) {
            return r60VarE0.a();
        }
        String strA = r60VarE0.a();
        for (String str : r60VarE0.f()) {
            if (str != null && !str.isEmpty()) {
                strA = strA.replace(str, f53.m(o0(str, d30Var, null)));
            }
        }
        return strA;
    }

    public final g70 h0() {
        return (g70) this.p.e();
    }

    public LiveData i0() {
        return this.A;
    }

    public LiveData j0() {
        return this.p;
    }

    public LiveData k0() {
        return this.o;
    }

    public LiveData l0() {
        return this.B;
    }

    public LiveData m0() {
        return this.s;
    }

    public LiveData n0() {
        return this.w;
    }

    public final String o0(String str, d30 d30Var, String str2) {
        if ("{{webpage_url}}".equals(str)) {
            if (d30Var == null) {
                return null;
            }
            return d30Var.a();
        }
        if ("{{webpage_title}}".equals(str)) {
            if (d30Var == null) {
                return null;
            }
            return d30Var.getTitle();
        }
        if ("{{webpage_content}}".equals(str)) {
            if (d30Var instanceof v70) {
                return ((v70) d30Var).b();
            }
            return null;
        }
        if ("{{time}}".equals(str)) {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss EEEE (ZZZZ)", Locale.getDefault()).format(new Date());
        }
        if ("{{input}}".equals(str)) {
            return str2;
        }
        return null;
    }

    public final void p0(final String str) {
        final g70 g70VarH0 = h0();
        if (g70VarH0 == null) {
            return;
        }
        final int i = this.m;
        ((c03) nz2.k(new Callable() { // from class: f40
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return x40.l(this.c, str, g70VarH0);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: g40
            @Override // defpackage.l20
            public final void accept(Object obj) {
                x40.v(this.c, i, (Boolean) obj);
            }
        }, new qx2());
    }

    public boolean q0() {
        return this.u.e() != null;
    }

    public boolean r0() {
        return this.r.e() != null && this.r.e() == Boolean.TRUE;
    }

    public void s0() {
        ((c03) nz2.k(new Callable() { // from class: r40
            @Override // java.util.concurrent.Callable
            public final Object call() {
                x40 x40Var = this.c;
                return f12.f(x40Var.f.g(x40Var.g.j0()));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: s40
            @Override // defpackage.l20
            public final void accept(Object obj) {
                x40.A(this.c, (f12) obj);
            }
        }, new qx2());
    }

    public void t0(String str) {
        u0(str, false);
    }

    public void u0(final String str, boolean z) {
        g70 g70VarH0 = h0();
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                if (g70VarH0 == null) {
                    return;
                }
            } else if (g70VarH0 != null && str.equals(g70VarH0.c())) {
                return;
            }
        }
        this.m++;
        F0();
        if (str != null && !str.isEmpty()) {
            ((c03) nz2.k(new Callable() { // from class: p40
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return x40.q(this.c, str);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: q40
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    x40.C(this.c, (m22) obj);
                }
            }, new qx2());
            return;
        }
        this.i = null;
        this.j.clear();
        this.k.clear();
        this.p.m(null);
        this.q.m(new ArrayList());
        this.r.m(Boolean.FALSE);
        v0();
    }

    public void v0() {
        ((c03) nz2.k(new Callable() { // from class: a40
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return x40.D(this.c);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: l40
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.x.m((List) obj);
            }
        }, new qx2());
    }

    public void w0() {
        ((c03) nz2.k(new Callable() { // from class: t40
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.f.n();
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: u40
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.o.m((List) obj);
            }
        }, new qx2());
    }

    public final g70 x0(String str) {
        g70 g70Var = new g70();
        g70Var.i(UUID.randomUUID().toString());
        g70Var.g(System.currentTimeMillis());
        g70Var.l(g70Var.a());
        g70Var.k(f53.n(f53.j(str, 200), " "));
        this.A.o();
        this.p.m(g70Var);
        d30 d30Var = (d30) this.u.e();
        this.i = g0(d30Var);
        this.f.s(g70Var);
        this.f.a(z40.s(this.i, g70Var.c()));
        p0(str);
        if (d30Var instanceof v70) {
            this.f.z(g70Var.c(), ((v70) d30Var).c());
        }
        return g70Var;
    }

    public void y0(int i) {
        this.t.m(Integer.valueOf(i));
    }

    public void z0(String str, final WeakReference weakReference) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.m++;
        this.r.m(Boolean.TRUE);
        g70 g70VarH0 = h0();
        if (g70VarH0 == null) {
            g70VarH0 = x0(str);
            v0();
        } else {
            str = Y(str);
        }
        ArrayList arrayList = new ArrayList();
        String str2 = this.i;
        if (str2 != null && !str2.isEmpty()) {
            arrayList.add(new px(this.i, "system"));
        }
        z40 z40VarU = z40.u(str, g70VarH0.c());
        this.f.a(z40VarU);
        H(z40VarU);
        arrayList.addAll(this.j);
        final z40 z40VarA = z40.a("", g70VarH0.c());
        final g50 g50Var = (g50) Z(z40VarA);
        I(Z(z40VarU), g50Var);
        final int size = ((List) this.q.e()).size() - 1;
        String strJ0 = this.g.j0();
        String strU = U();
        this.f.a(z40VarA);
        final int i = this.m;
        he3.a("send message", new Object[0]);
        this.f.D(arrayList, strJ0, strU, new sx() { // from class: v40
            @Override // defpackage.sx
            public final void a(rx rxVar) {
                x40.p(this.a, z40VarA, weakReference, i, g50Var, size, rxVar);
            }
        });
    }
}
