package defpackage;

import com.tuyafeng.wormhole.ScriptRules;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class br2 {
    public int a;
    public String b;
    public ScriptRules c;
    public String[] d;
    public Map e;
    public l73 f;
    public int g;
    public volatile int h;
    public int i;

    public static br2 l(jl2 jl2Var) {
        if (jl2Var == null) {
            return null;
        }
        String strA = jl2Var.a();
        return m(jl2Var, strA == null ? 0 : strA.getBytes(StandardCharsets.UTF_8).length, null);
    }

    public static br2 m(jl2 jl2Var, int i, l73 l73Var) {
        br2 br2Var = new br2();
        ir2 ir2VarA = ir2.a(jl2Var.m());
        br2Var.r(jl2Var.f());
        br2Var.u(jl2Var.l());
        br2Var.o(jl2Var.n());
        br2Var.t((ir2VarA == null || ir2VarA.f() == 0) ? jl2Var.k() : ir2VarA.f());
        br2Var.q(jl2Var.e());
        br2Var.p(jl2Var.d());
        br2Var.c = ScriptRules.e.h(jt1.b(jl2Var.h(), jl2Var.g()), jt1.b(jl2Var.b(), jl2Var.c()), ir2VarA == null ? Collections.EMPTY_LIST : jt1.b(ir2VarA.e(), ir2VarA.d()), ir2VarA == null ? Collections.EMPTY_LIST : jt1.b(ir2VarA.b(), ir2VarA.c()));
        List listA = jt1.a(jl2Var.i());
        br2Var.s((listA == null || listA.isEmpty()) ? null : (String[]) listA.toArray(new String[0]));
        Map mapC = jt1.c(jl2Var.j());
        if (mapC == null) {
            mapC = Collections.EMPTY_MAP;
        }
        br2Var.e = mapC;
        br2Var.f = l73Var;
        br2Var.g = i;
        return br2Var;
    }

    public int a() {
        return this.g;
    }

    public int b() {
        return this.h >> 4;
    }

    public int c() {
        return this.i;
    }

    public int d() {
        return this.a;
    }

    public String[] e() {
        return this.d;
    }

    public Map f() {
        return this.e;
    }

    public int g() {
        return (this.h >> 1) & 7;
    }

    public String h() {
        return this.b;
    }

    public String i() {
        l73 l73Var = this.f;
        if (l73Var == null) {
            return null;
        }
        return (String) l73Var.get();
    }

    public boolean j() {
        return this.a < 0;
    }

    public boolean k() {
        return (this.h & 1) == 1;
    }

    public void n(int i) {
        this.g = i;
    }

    public void o(boolean z) {
        int i = this.h;
        if (z) {
            this.h = i | 1;
        } else {
            this.h = i & (-2);
        }
    }

    public void p(int i) {
        this.h = (i << 4) | (this.h & 15);
    }

    public void q(int i) {
        this.i = i;
    }

    public void r(int i) {
        this.a = i;
    }

    public void s(String[] strArr) {
        this.d = strArr;
    }

    public void t(int i) {
        this.h = ((i & 7) << 1) | (this.h & (-15));
    }

    public String toString() {
        return "ScriptPattern{id=" + this.a + ", scriptId='" + this.b + "', includes=" + this.c.b() + ", excludes=" + this.c.a() + ", requires=" + Arrays.toString(this.d) + ", resources=" + this.e + ", contentSize=" + this.g + ", flags=" + this.h + ", grant=" + this.i + '}';
    }

    public void u(String str) {
        this.b = str;
    }

    public boolean v(String str) {
        return this.c.c(str);
    }
}
