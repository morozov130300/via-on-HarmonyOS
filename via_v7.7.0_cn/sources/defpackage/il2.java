package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class il2 {
    public final tq2 a;
    public final jl2 b;

    public il2(tq2 tq2Var, jl2 jl2Var) {
        if (tq2Var == null) {
            di2.a("Script meta can not be null");
            throw null;
        }
        if (jl2Var == null) {
            di2.a("Script content can not be null");
            throw null;
        }
        this.a = tq2Var;
        this.b = jl2Var;
    }

    public static il2 e(String str, String str2) {
        if (str2 != null && str2.isEmpty()) {
            str2 = null;
        }
        Locale locale = Locale.getDefault();
        yq2 yq2VarC = ar2.a.c(str, str2, locale.getLanguage(), locale.getCountry());
        if (yq2VarC == null) {
            return null;
        }
        tq2 tq2Var = new tq2();
        long jCurrentTimeMillis = System.currentTimeMillis();
        tq2Var.l(jCurrentTimeMillis);
        tq2Var.s(jCurrentTimeMillis);
        tq2Var.n(true);
        tq2Var.t(yq2VarC.k());
        tq2Var.v(yq2VarC.q());
        tq2Var.p(yq2VarC.h());
        tq2Var.o(yq2VarC.g());
        tq2Var.u(yq2VarC.p());
        tq2Var.m(yq2VarC.b());
        jl2 jl2Var = new jl2();
        jl2Var.p(true);
        jl2Var.o(str);
        jl2Var.A(eb1.a(yq2VarC.l() + yq2VarC.a()));
        jl2Var.z(yq2VarC.o());
        jl2Var.t(yq2VarC.f());
        jl2Var.s(yq2VarC.e());
        jl2Var.w(jt1.d(yq2VarC.j()));
        jl2Var.q(jt1.d(yq2VarC.c()));
        jl2Var.v(jt1.d(yq2VarC.i()));
        jl2Var.r(jt1.d(yq2VarC.d()));
        jl2Var.x(jt1.d(yq2VarC.m()));
        jl2Var.y(jt1.e(yq2VarC.n()));
        return new il2(tq2Var, jl2Var);
    }

    public jl2 a() {
        return this.b;
    }

    public int b() {
        return this.b.f();
    }

    public tq2 c() {
        return this.a;
    }

    public String d() {
        return this.b.l();
    }

    public void f(boolean z) {
        this.a.n(z);
        this.b.p(z);
    }

    public void g(int i) {
        this.a.q(i);
        this.b.u(i);
    }

    public String toString() {
        return "Script{meta=" + this.a + ", content=" + this.b + '}';
    }
}
