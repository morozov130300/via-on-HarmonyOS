package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class uk0 {
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;

    public long a() {
        return this.c + this.e;
    }

    public long b() {
        return this.e;
    }

    public long c() {
        return (this.c + this.d) - 1;
    }

    public long d() {
        return this.a;
    }

    public long e() {
        return this.d;
    }

    public long f() {
        return this.c;
    }

    public long g() {
        return this.f;
    }

    public long h() {
        return this.b;
    }

    public void i(long j) {
        this.e = j;
    }

    public void j(long j) {
        this.a = j;
    }

    public void k(long j) {
        this.d = j;
    }

    public void l(long j) {
        this.c = j;
    }

    public void m(long j) {
        this.f = j;
    }

    public void n(long j) {
        this.b = j;
    }

    public String toString() {
        return "Chunk{id=" + this.a + ", taskId=" + this.b + ", offset=" + this.c + ", length=" + this.d + ", begin=" + a() + ", end=" + c() + ", downloaded=" + this.e + '}';
    }
}
