package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class d74 {
    public long A;
    public long B;
    public long C;
    public long D;
    public String E;
    public boolean F;
    public long G;
    public long H;
    public final p54 a;
    public final String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public long g;
    public long h;
    public long i;
    public String j;
    public long k;
    public String l;
    public long m;
    public long n;
    public boolean o;
    public boolean p;
    public String q;
    public Boolean r;
    public long s;
    public List t;
    public String u;
    public boolean v;
    public long w;
    public long x;
    public long y;
    public long z;

    public d74(p54 p54Var, String str) {
        c82.h(p54Var);
        c82.d(str);
        this.a = p54Var;
        this.b = str;
        p54Var.f().h();
    }

    public final long A() {
        this.a.f().h();
        return 0L;
    }

    public final void B(String str) {
        this.a.f().h();
        this.F |= !g54.a(this.E, str);
        this.E = str;
    }

    public final void C(long j) {
        this.a.f().h();
        this.F |= this.i != j;
        this.i = j;
    }

    public final void D(long j) {
        c82.a(j >= 0);
        this.a.f().h();
        this.F |= this.g != j;
        this.g = j;
    }

    public final void E(long j) {
        this.a.f().h();
        this.F |= this.h != j;
        this.h = j;
    }

    public final void F(boolean z) {
        this.a.f().h();
        this.F |= this.o != z;
        this.o = z;
    }

    public final void G(Boolean bool) {
        this.a.f().h();
        this.F |= !g54.a(this.r, bool);
        this.r = bool;
    }

    public final void H(String str) {
        this.a.f().h();
        this.F |= !g54.a(this.e, str);
        this.e = str;
    }

    public final void I(List list) {
        this.a.f().h();
        if (g54.a(this.t, list)) {
            return;
        }
        this.F = true;
        this.t = list != null ? new ArrayList(list) : null;
    }

    public final void J(String str) {
        this.a.f().h();
        this.F |= !g54.a(this.u, str);
        this.u = str;
    }

    public final void K(long j) {
        this.a.f().h();
        this.F |= this.x != j;
        this.x = j;
    }

    public final void L(boolean z) {
        this.a.f().h();
        this.F |= this.v != z;
        this.v = z;
    }

    public final void M(long j) {
        this.a.f().h();
        this.F |= this.w != j;
        this.w = j;
    }

    public final boolean N() {
        this.a.f().h();
        return this.p;
    }

    public final boolean O() {
        this.a.f().h();
        return this.o;
    }

    public final boolean P() {
        this.a.f().h();
        return this.F;
    }

    public final boolean Q() {
        this.a.f().h();
        return this.v;
    }

    public final long R() {
        this.a.f().h();
        return this.k;
    }

    public final long S() {
        this.a.f().h();
        return this.G;
    }

    public final long T() {
        this.a.f().h();
        return this.B;
    }

    public final long U() {
        this.a.f().h();
        return this.C;
    }

    public final long V() {
        this.a.f().h();
        return this.A;
    }

    public final long W() {
        this.a.f().h();
        return this.z;
    }

    public final long X() {
        this.a.f().h();
        return this.D;
    }

    public final long Y() {
        this.a.f().h();
        return this.y;
    }

    public final long Z() {
        this.a.f().h();
        return this.n;
    }

    public final String a() {
        this.a.f().h();
        return this.d;
    }

    public final long a0() {
        this.a.f().h();
        return this.s;
    }

    public final String b() {
        this.a.f().h();
        return this.E;
    }

    public final long b0() {
        this.a.f().h();
        return this.H;
    }

    public final String c() {
        this.a.f().h();
        return this.e;
    }

    public final long c0() {
        this.a.f().h();
        return this.m;
    }

    public final String d() {
        this.a.f().h();
        return this.u;
    }

    public final long d0() {
        this.a.f().h();
        return this.i;
    }

    public final List e() {
        this.a.f().h();
        return this.t;
    }

    public final long e0() {
        this.a.f().h();
        return this.g;
    }

    public final void f() {
        this.a.f().h();
        this.F = false;
    }

    public final long f0() {
        this.a.f().h();
        return this.h;
    }

    public final void g() {
        this.a.f().h();
        long j = this.g + 1;
        if (j > 2147483647L) {
            this.a.d().w().b("Bundle index overflow. appId", w24.z(this.b));
            j = 0;
        }
        this.F = true;
        this.g = j;
    }

    public final long g0() {
        this.a.f().h();
        return this.x;
    }

    public final void h(String str) {
        this.a.f().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.F |= true ^ g54.a(this.q, str);
        this.q = str;
    }

    public final long h0() {
        this.a.f().h();
        return this.w;
    }

    public final void i(boolean z) {
        this.a.f().h();
        this.F |= this.p != z;
        this.p = z;
    }

    public final Boolean i0() {
        this.a.f().h();
        return this.r;
    }

    public final void j(String str) {
        this.a.f().h();
        this.F |= !g54.a(this.c, str);
        this.c = str;
    }

    public final String j0() {
        this.a.f().h();
        return this.q;
    }

    public final void k(String str) {
        this.a.f().h();
        this.F |= !g54.a(this.l, str);
        this.l = str;
    }

    public final String k0() {
        this.a.f().h();
        String str = this.E;
        B(null);
        return str;
    }

    public final void l(String str) {
        this.a.f().h();
        this.F |= !g54.a(this.j, str);
        this.j = str;
    }

    public final String l0() {
        this.a.f().h();
        return this.b;
    }

    public final void m(long j) {
        this.a.f().h();
        this.F |= this.k != j;
        this.k = j;
    }

    public final String m0() {
        this.a.f().h();
        return this.c;
    }

    public final void n(long j) {
        this.a.f().h();
        this.F |= this.G != j;
        this.G = j;
    }

    public final String n0() {
        this.a.f().h();
        return this.l;
    }

    public final void o(long j) {
        this.a.f().h();
        this.F |= this.B != j;
        this.B = j;
    }

    public final String o0() {
        this.a.f().h();
        return this.j;
    }

    public final void p(long j) {
        this.a.f().h();
        this.F |= this.C != j;
        this.C = j;
    }

    public final String p0() {
        this.a.f().h();
        return this.f;
    }

    public final void q(long j) {
        this.a.f().h();
        this.F |= this.A != j;
        this.A = j;
    }

    public final void r(long j) {
        this.a.f().h();
        this.F |= this.z != j;
        this.z = j;
    }

    public final void s(long j) {
        this.a.f().h();
        this.F |= this.D != j;
        this.D = j;
    }

    public final void t(long j) {
        this.a.f().h();
        this.F |= this.y != j;
        this.y = j;
    }

    public final void u(long j) {
        this.a.f().h();
        this.F |= this.n != j;
        this.n = j;
    }

    public final void v(long j) {
        this.a.f().h();
        this.F |= this.s != j;
        this.s = j;
    }

    public final void w(long j) {
        this.a.f().h();
        this.F |= this.H != j;
        this.H = j;
    }

    public final void x(String str) {
        this.a.f().h();
        this.F |= !g54.a(this.f, str);
        this.f = str;
    }

    public final void y(String str) {
        this.a.f().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.F |= true ^ g54.a(this.d, str);
        this.d = str;
    }

    public final void z(long j) {
        this.a.f().h();
        this.F |= this.m != j;
        this.m = j;
    }
}
