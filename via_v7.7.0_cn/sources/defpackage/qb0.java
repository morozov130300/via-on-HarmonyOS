package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qb0 extends qg3 {
    public p92 c;
    public p92 e;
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

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements qg3.a {
        public Context a;

        public b() {
        }

        @Override // qg3.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.a = (Context) b82.b(context);
            return this;
        }

        @Override // qg3.a
        public qg3 build() {
            b82.a(this.a, Context.class);
            return new qb0(this.a);
        }
    }

    public qb0(Context context) {
        e(context);
    }

    public static qg3.a d() {
        return new b();
    }

    @Override // defpackage.qg3
    public ax0 a() {
        return (ax0) this.q.get();
    }

    @Override // defpackage.qg3
    public pg3 b() {
        return (pg3) this.w.get();
    }

    public final void e(Context context) {
        this.c = sk0.a(kx0.a());
        sy0 sy0VarA = jh1.a(context);
        this.e = sy0VarA;
        n90 n90VarA = n90.a(sy0VarA, je3.a(), ke3.a());
        this.m = n90VarA;
        this.n = sk0.a(ns1.a(this.e, n90VarA));
        this.o = el2.a(this.e, dx0.a(), fx0.a());
        this.p = sk0.a(ex0.a(this.e));
        this.q = sk0.a(oj2.a(je3.a(), ke3.a(), gx0.a(), this.o, this.p));
        vk2 vk2VarB = vk2.b(je3.a());
        this.r = vk2VarB;
        xk2 xk2VarA = xk2.a(this.e, this.q, vk2VarB, ke3.a());
        this.s = xk2VarA;
        p92 p92Var = this.c;
        p92 p92Var2 = this.n;
        p92 p92Var3 = this.q;
        this.t = ig0.a(p92Var, p92Var2, xk2VarA, p92Var3, p92Var3);
        p92 p92Var4 = this.e;
        p92 p92Var5 = this.n;
        p92 p92Var6 = this.q;
        this.u = ki3.a(p92Var4, p92Var5, p92Var6, this.s, this.c, p92Var6, je3.a(), ke3.a(), this.q);
        p92 p92Var7 = this.c;
        p92 p92Var8 = this.q;
        this.v = jr3.a(p92Var7, p92Var8, this.s, p92Var8);
        this.w = sk0.a(rg3.a(je3.a(), ke3.a(), this.t, this.u, this.v));
    }
}
