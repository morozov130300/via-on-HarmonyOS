package defpackage;

import java.io.Closeable;
import okhttp3.Protocol;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class oh2 implements Closeable {
    public final yg2 c;
    public final Protocol e;
    public final int m;
    public final String n;
    public final za1 o;
    public final hb1 p;
    public final ph2 q;
    public final oh2 r;
    public final oh2 s;
    public final oh2 t;
    public final long u;
    public final long v;
    public volatile vv w;

    public oh2(a aVar) {
        this.c = aVar.a;
        this.e = aVar.b;
        this.m = aVar.c;
        this.n = aVar.d;
        this.o = aVar.e;
        this.p = aVar.f.d();
        this.q = aVar.g;
        this.r = aVar.h;
        this.s = aVar.i;
        this.t = aVar.j;
        this.u = aVar.k;
        this.v = aVar.l;
    }

    public ph2 a() {
        return this.q;
    }

    public vv b() {
        vv vvVar = this.w;
        if (vvVar != null) {
            return vvVar;
        }
        vv vvVarK = vv.k(this.p);
        this.w = vvVarK;
        return vvVarK;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ph2 ph2Var = this.q;
        if (ph2Var != null) {
            ph2Var.close();
        } else {
            xu.a("response is not eligible for a body and must not be closed");
        }
    }

    public int d() {
        return this.m;
    }

    public za1 e() {
        return this.o;
    }

    public String f(String str) {
        return g(str, null);
    }

    public String g(String str, String str2) {
        String strC = this.p.c(str);
        return strC != null ? strC : str2;
    }

    public hb1 h() {
        return this.p;
    }

    public boolean j() {
        int i = this.m;
        return i >= 200 && i < 300;
    }

    public String k() {
        return this.n;
    }

    public a l() {
        return new a(this);
    }

    public oh2 m() {
        return this.t;
    }

    public long n() {
        return this.v;
    }

    public yg2 o() {
        return this.c;
    }

    public long p() {
        return this.u;
    }

    public String toString() {
        return "Response{protocol=" + this.e + ", code=" + this.m + ", message=" + this.n + ", url=" + this.c.h() + '}';
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public yg2 a;
        public Protocol b;
        public int c;
        public String d;
        public za1 e;
        public hb1.a f;
        public ph2 g;
        public oh2 h;
        public oh2 i;
        public oh2 j;
        public long k;
        public long l;

        public a(oh2 oh2Var) {
            this.c = -1;
            this.a = oh2Var.c;
            this.b = oh2Var.e;
            this.c = oh2Var.m;
            this.d = oh2Var.n;
            this.e = oh2Var.o;
            this.f = oh2Var.p.g();
            this.g = oh2Var.q;
            this.h = oh2Var.r;
            this.i = oh2Var.s;
            this.j = oh2Var.t;
            this.k = oh2Var.u;
            this.l = oh2Var.v;
        }

        public a a(String str, String str2) {
            this.f.a(str, str2);
            return this;
        }

        public a b(ph2 ph2Var) {
            this.g = ph2Var;
            return this;
        }

        public oh2 c() {
            if (this.a == null) {
                xu.a("request == null");
                return null;
            }
            if (this.b == null) {
                xu.a("protocol == null");
                return null;
            }
            if (this.c < 0) {
                nh2.a("code < 0: ", this.c);
                return null;
            }
            if (this.d != null) {
                return new oh2(this);
            }
            xu.a("message == null");
            return null;
        }

        public a d(oh2 oh2Var) {
            if (oh2Var != null) {
                f("cacheResponse", oh2Var);
            }
            this.i = oh2Var;
            return this;
        }

        public final void e(oh2 oh2Var) {
            if (oh2Var.q == null) {
                return;
            }
            py1.a("priorResponse.body != null");
        }

        public final void f(String str, oh2 oh2Var) {
            if (oh2Var.q != null) {
                el3.a(str, ".body != null");
                return;
            }
            if (oh2Var.r != null) {
                el3.a(str, ".networkResponse != null");
            } else if (oh2Var.s != null) {
                el3.a(str, ".cacheResponse != null");
            } else {
                if (oh2Var.t == null) {
                    return;
                }
                el3.a(str, ".priorResponse != null");
            }
        }

        public a g(int i) {
            this.c = i;
            return this;
        }

        public a h(za1 za1Var) {
            this.e = za1Var;
            return this;
        }

        public a i(String str, String str2) {
            this.f.f(str, str2);
            return this;
        }

        public a j(hb1 hb1Var) {
            this.f = hb1Var.g();
            return this;
        }

        public a k(String str) {
            this.d = str;
            return this;
        }

        public a l(oh2 oh2Var) {
            if (oh2Var != null) {
                f("networkResponse", oh2Var);
            }
            this.h = oh2Var;
            return this;
        }

        public a m(oh2 oh2Var) {
            if (oh2Var != null) {
                e(oh2Var);
            }
            this.j = oh2Var;
            return this;
        }

        public a n(Protocol protocol) {
            this.b = protocol;
            return this;
        }

        public a o(long j) {
            this.l = j;
            return this;
        }

        public a p(yg2 yg2Var) {
            this.a = yg2Var;
            return this;
        }

        public a q(long j) {
            this.k = j;
            return this;
        }

        public a() {
            this.c = -1;
            this.f = new hb1.a();
        }
    }
}
