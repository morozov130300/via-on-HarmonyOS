package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class id {
    public static final a i = new a(null);
    public final gd a;
    public final y61 b;
    public long c;
    public String d;
    public long e;
    public boolean f;
    public boolean g;
    public long h;

    public id(gd gdVar, long j, y61 y61Var) {
        gdVar.getClass();
        y61Var.getClass();
        this.a = gdVar;
        this.b = y61Var;
        this.d = "";
        this.h = j;
    }

    public final void a(int i2) {
        if (this.g) {
            return;
        }
        this.g = true;
        this.a.c();
        y61 y61Var = this.b;
        if (1 > i2 || i2 >= 8) {
            i2 = -1;
        }
        y61Var.invoke(Integer.valueOf(i2));
    }

    public final boolean b(long j, String str, long j2) {
        str.getClass();
        if (this.g) {
            return false;
        }
        if (this.f || j < 0) {
            return h(7);
        }
        this.c = j;
        this.d = str;
        this.f = true;
        if (!this.a.a()) {
            return h(6);
        }
        this.h = j2;
        return true;
    }

    public final boolean c(long j, int i2, long j2, w61 w61Var) {
        w61Var.getClass();
        if (this.g) {
            return false;
        }
        int iMin = (int) Math.min(65536L, this.c - this.e);
        if (!this.f || j != this.e || iMin <= 0 || i2 != iMin) {
            return h(7);
        }
        if (!((Boolean) w61Var.invoke()).booleanValue()) {
            return h(6);
        }
        this.e += (long) i2;
        this.h = j2;
        return true;
    }

    public final void d(long j) {
        if (j - this.h >= 60000) {
            a(4);
        }
    }

    public final boolean e() {
        if (this.g) {
            return false;
        }
        if (!this.f || this.e != this.c) {
            return h(7);
        }
        if (!this.a.d() || !this.a.close()) {
            return h(6);
        }
        if (this.a.length() != this.c) {
            return h(7);
        }
        if (!this.a.b()) {
            return h(6);
        }
        this.g = true;
        this.b.invoke(0);
        return true;
    }

    public final String f() {
        return this.d;
    }

    public final long g() {
        return this.c;
    }

    public final boolean h(int i2) {
        a(i2);
        return false;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public a() {
        }
    }
}
