package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class fl0 {
    public String a;
    public String b;
    public String c;
    public String d;
    public long e;
    public String f;
    public String g;
    public String h;
    public boolean i;
    public String j;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final fl0 a = new fl0();

        public b a(String str) {
            this.a.k(str);
            return this;
        }

        public fl0 b() {
            return this.a;
        }

        public b c(String str) {
            this.a.l(str);
            return this;
        }

        public b d(long j) {
            this.a.m(j);
            return this;
        }

        public b e(String str) {
            this.a.n(str);
            return this;
        }

        public b f(boolean z) {
            this.a.o(z);
            return this;
        }

        public b g(String str) {
            this.a.p(str);
            return this;
        }

        public b h(String str) {
            this.a.q(str);
            return this;
        }

        public b i(String str) {
            this.a.r(str);
            return this;
        }

        public b j(String str) {
            this.a.s(str);
            return this;
        }

        public b k(String str) {
            this.a.t(str);
            return this;
        }
    }

    public fl0() {
        this.i = true;
    }

    public String a() {
        return this.j;
    }

    public String b() {
        return this.c;
    }

    public long c() {
        return this.e;
    }

    public String d() {
        return this.g;
    }

    public String e() {
        return this.d;
    }

    public String f() {
        return this.f;
    }

    public String g() {
        return this.h;
    }

    public String h() {
        return this.a;
    }

    public String i() {
        return this.b;
    }

    public boolean j() {
        return this.i;
    }

    public void k(String str) {
        this.j = str;
    }

    public void l(String str) {
        this.c = str;
    }

    public void m(long j) {
        this.e = j;
    }

    public void n(String str) {
        this.g = str;
    }

    public void o(boolean z) {
        this.i = z;
    }

    public void p(String str) {
        this.d = str;
    }

    public void q(String str) {
        this.f = str;
    }

    public void r(String str) {
        this.h = str;
    }

    public void s(String str) {
        this.a = str;
    }

    public void t(String str) {
        this.b = str;
    }

    public String toString() {
        return "DownloadRequest{url='" + this.a + "', userAgent='" + this.b + "', contentDisposition='" + this.c + "', mimeType='" + this.d + "', contentLength=" + this.e + ", path='" + this.f + "', fileName='" + this.g + "', referer='" + this.h + "'}";
    }
}
