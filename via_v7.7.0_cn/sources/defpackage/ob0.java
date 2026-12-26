package defpackage;

import android.app.Application;
import androidx.lifecycle.k;
import mark.via.Shell;
import mark.via.syncing.manager.SyncingManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ob0 implements k5 {
    public p92 A;
    public p92 B;
    public p92 C;
    public p92 D;
    public p92 E;
    public p92 F;
    public p92 G;
    public p92 H;
    public p92 I;
    public p92 J;
    public p92 K;
    public p92 L;
    public p92 M;
    public p92 N;
    public p92 O;
    public p92 P;
    public p92 Q;
    public p92 R;
    public p92 S;
    public p92 T;
    public p92 U;
    public p92 V;
    public p92 W;
    public p92 X;
    public p92 a;
    public p92 b;
    public p92 c;
    public p92 d;
    public p92 e;
    public p92 f;
    public p92 g;
    public p92 h;
    public p92 i;
    public p92 j;
    public p92 k;
    public p92 l;
    public p92 m;
    public p92 n;
    public p92 o;
    public p92 p;
    public p92 q;
    public p92 r;
    public p92 s;
    public p92 t;
    public p92 u;
    public p92 v;
    public p92 w;
    public p92 x;
    public p92 y;
    public p92 z;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class b implements mark.via.browser.b.a {
        public b() {
        }

        @Override // mark.via.browser.b.a
        public mark.via.browser.b a(vu vuVar) {
            e82.a(vuVar);
            return new c(vuVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class c implements mark.via.browser.b {
        public p92 a;
        public p92 b;

        public c(vu vuVar) {
            b(vuVar);
        }

        @Override // mark.via.browser.b
        public void a(mark.via.browser.d dVar) {
            c(dVar);
        }

        public final void b(vu vuVar) {
            ry0 ry0VarA = ih1.a(vuVar);
            this.a = ry0VarA;
            this.b = rk0.a(rt.a(ry0VarA, ob0.this.c, ob0.this.l, ob0.this.n, ob0.this.e, ob0.this.o, ob0.this.r, ob0.this.s, ob0.this.v));
        }

        public final mark.via.browser.d c(mark.via.browser.d dVar) {
            iq.b(dVar, (qt) this.b.get());
            iq.a(dVar, (r82) ob0.this.c.get());
            return dVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class d implements k5.a {
        public d() {
        }

        @Override // k5.a
        public k5 a(Application application) {
            e82.a(application);
            return new ob0(new y5(), application);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class e implements gx1.a {
        public e() {
        }

        @Override // gx1.a
        public gx1 a() {
            return new f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class f implements gx1 {
        public p92 a;
        public p92 b;
        public p92 c;

        public f() {
            b();
        }

        @Override // defpackage.gx1
        public void a(zx1 zx1Var) {
            c(zx1Var);
        }

        public final void b() {
            p92 p92VarA = rk0.a(ln1.a(ob0.this.b));
            this.a = p92VarA;
            p92 p92VarA2 = rk0.a(vf0.a(p92VarA));
            this.b = p92VarA2;
            this.c = oz2.a(iy1.a(p92VarA2));
        }

        public final zx1 c(zx1 zx1Var) {
            ay1.a(zx1Var, (hy1) this.c.get());
            return zx1Var;
        }
    }

    public ob0(y5 y5Var, Application application) {
        J(y5Var, application);
    }

    public static k5.a I() {
        return new d();
    }

    public final void J(y5 y5Var, Application application) {
        ry0 ry0VarA = ih1.a(application);
        this.a = ry0VarA;
        p92 p92VarA = rk0.a(z5.a(y5Var, ry0VarA));
        this.b = p92VarA;
        this.c = rk0.a(f6.a(y5Var, p92VarA));
        p92 p92VarA2 = rk0.a(k6.a(y5Var, this.b));
        this.d = p92VarA2;
        this.e = rk0.a(a6.a(y5Var, this.b, this.c, p92VarA2));
        p92 p92VarA3 = rk0.a(cf0.a(this.b));
        this.f = p92VarA3;
        this.g = rk0.a(zm1.a(p92VarA3));
        this.h = rk0.a(hn1.a(this.f));
        this.i = rk0.a(fn1.a(this.f));
        this.j = rk0.a(qn1.a(this.f));
        p92 p92VarA4 = rk0.a(sn1.a(this.f));
        this.k = p92VarA4;
        this.l = rk0.a(te0.a(this.g, this.h, this.i, this.j, p92VarA4));
        p92 p92VarA5 = rk0.a(un1.a(this.f));
        this.m = p92VarA5;
        this.n = rk0.a(tg0.a(p92VarA5));
        this.o = rk0.a(i6.a(y5Var, this.b, this.c, this.i));
        this.p = rk0.a(j6.a(y5Var, this.b, this.c));
        p92 p92VarA6 = rk0.a(bn1.a(this.f));
        this.q = p92VarA6;
        this.r = rk0.a(re0.a(p92VarA6));
        this.s = rk0.a(h6.a(y5Var));
        this.t = rk0.a(p5.a(this.b));
        p92 p92VarA7 = rk0.a(zn1.a(this.f));
        this.u = p92VarA7;
        p92 p92VarA8 = rk0.a(ih0.a(this.t, p92VarA7));
        this.v = p92VarA8;
        this.w = xf2.a(this.l, p92VarA8);
        this.x = ig1.a(this.n, this.c);
        this.y = vi1.a(this.n, this.c);
        this.z = sk3.a(this.l, this.n, this.c);
        this.A = ry.a(this.n, this.c);
        this.B = j02.a(this.n, this.c);
        this.C = u2.a(this.n, this.c);
        this.D = c22.a(this.n, this.c);
        this.E = zs1.a(this.n, this.c);
        this.F = qw.a(this.n, this.c);
        this.G = dp1.a(this.n, this.c);
        this.H = zc3.a(this.n, this.c);
        this.I = oa1.a(this.n, this.c);
        this.J = wi0.a(this.n, this.c);
        this.K = op0.a(this.l, this.r);
        this.L = gr0.a(this.l, this.r);
        this.M = kq0.a(this.r);
        this.N = ji.a(this.r, this.c);
        this.O = du2.a(this.r);
        this.P = bo2.a(this.p);
        this.Q = rk0.a(b6.a(y5Var, this.b));
        p92 p92VarA9 = rk0.a(d6.a(y5Var, this.b));
        this.R = p92VarA9;
        this.S = y40.a(this.c, this.Q, p92VarA9);
        kq1 kq1VarB = kq1.b(21).c(wf2.class, this.w).c(hg1.class, this.x).c(ui1.class, this.y).c(rk3.class, this.z).c(qy.class, this.A).c(i02.class, this.B).c(t2.class, this.C).c(b22.class, this.D).c(ys1.class, this.E).c(pw.class, this.F).c(cp1.class, this.G).c(yc3.class, this.H).c(na1.class, this.I).c(vi0.class, this.J).c(np0.class, this.K).c(fr0.class, this.L).c(jq0.class, this.M).c(ii.class, this.N).c(cu2.class, this.O).c(ao2.class, this.P).c(x40.class, this.S).b();
        this.T = kq1VarB;
        this.U = rk0.a(an3.a(kq1VarB));
        this.V = rk0.a(g6.a(y5Var, this.b));
        this.W = rk0.a(c6.a(y5Var, this.b));
        this.X = rk0.a(e6.a(y5Var, this.b, this.c));
    }

    public final e2 K(e2 e2Var) {
        f2.a(e2Var, (ae) this.e.get());
        f2.b(e2Var, (r82) this.c.get());
        return e2Var;
    }

    public final ja0 L(ja0 ja0Var) {
        ka0.a(ja0Var, (ae) this.e.get());
        return ja0Var;
    }

    public final t91 M(t91 t91Var) {
        u91.c(t91Var, (r82) this.c.get());
        u91.a(t91Var, (ae) this.e.get());
        u91.b(t91Var, (cj) this.r.get());
        return t91Var;
    }

    public final mf1 N(mf1 mf1Var) {
        nf1.a(mf1Var, (r82) this.c.get());
        return mf1Var;
    }

    public final ba2 O(ba2 ba2Var) {
        ca2.a(ba2Var, (ea2) this.V.get());
        return ba2Var;
    }

    public final Shell P(Shell shell) {
        tx2.a(shell, (r82) this.c.get());
        tx2.b(shell, (ea2) this.V.get());
        return shell;
    }

    public final m03 Q(m03 m03Var) {
        n03.a(m03Var, (o03) this.n.get());
        return m03Var;
    }

    public final d73 R(d73 d73Var) {
        e73.a(d73Var, (ae) this.e.get());
        e73.b(d73Var, (r82) this.c.get());
        return d73Var;
    }

    public final mark.via.syncing.a S(mark.via.syncing.a aVar) {
        n83.a(aVar, (SyncingManager) this.o.get());
        return aVar;
    }

    public final nj3 T(nj3 nj3Var) {
        pj3.a(nj3Var, (r82) this.c.get());
        pj3.b(nj3Var, (us2) this.s.get());
        return nj3Var;
    }

    @Override // defpackage.k5
    public lk a() {
        return (lk) this.l.get();
    }

    @Override // defpackage.k5
    public rp3 b() {
        return (rp3) this.d.get();
    }

    @Override // defpackage.k5
    public gx1.a c() {
        return new e();
    }

    @Override // defpackage.k5
    public o03 d() {
        return (o03) this.n.get();
    }

    @Override // defpackage.k5
    public void e(m03 m03Var) {
        Q(m03Var);
    }

    @Override // defpackage.k5
    public mark.via.browser.b.a f() {
        return new b();
    }

    @Override // defpackage.k5
    public sq1 g() {
        return (sq1) this.R.get();
    }

    @Override // defpackage.k5
    public ae h() {
        return (ae) this.e.get();
    }

    @Override // defpackage.k5
    public ca3 i() {
        return (ca3) this.v.get();
    }

    @Override // defpackage.k5
    public l42 j() {
        return (l42) this.X.get();
    }

    @Override // defpackage.k5
    public r82 k() {
        return (r82) this.c.get();
    }

    @Override // defpackage.k5
    public jb3 l() {
        return (jb3) this.p.get();
    }

    @Override // defpackage.k5
    public void m(ba2 ba2Var) {
        O(ba2Var);
    }

    @Override // defpackage.k5
    public k.b n() {
        return (k.b) this.U.get();
    }

    @Override // defpackage.k5
    public void o(t91 t91Var) {
        M(t91Var);
    }

    @Override // defpackage.k5
    public void p(mf1 mf1Var) {
        N(mf1Var);
    }

    @Override // defpackage.k5
    public void q(mark.via.syncing.a aVar) {
        S(aVar);
    }

    @Override // defpackage.k5
    public void r(ja0 ja0Var) {
        L(ja0Var);
    }

    @Override // defpackage.k5
    public void s(Shell shell) {
        P(shell);
    }

    @Override // defpackage.k5
    public void t(e2 e2Var) {
        K(e2Var);
    }

    @Override // defpackage.k5
    public f41 u() {
        return (f41) this.W.get();
    }

    @Override // defpackage.k5
    public void v(d73 d73Var) {
        R(d73Var);
    }

    @Override // defpackage.k5
    public void w(nj3 nj3Var) {
        T(nj3Var);
    }

    @Override // defpackage.k5
    public cj x() {
        return (cj) this.r.get();
    }

    @Override // defpackage.k5
    public k60 y() {
        return (k60) this.Q.get();
    }
}
