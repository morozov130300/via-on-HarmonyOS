package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class h9 extends bx0 {
    public final long b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends bx0.a {
        public Long a;
        public Integer b;
        public Integer c;
        public Long d;
        public Integer e;

        @Override // bx0.a
        public bx0 a() {
            String strConcat = this.a == null ? " maxStorageSizeInBytes" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" loadBatchSize");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" criticalSectionEnterTimeoutMs");
            }
            if (this.d == null) {
                strConcat = strConcat.concat(" eventCleanUpAge");
            }
            if (this.e == null) {
                strConcat = strConcat.concat(" maxBlobByteSizePerRow");
            }
            if (strConcat.isEmpty()) {
                return new h9(this.a.longValue(), this.b.intValue(), this.c.intValue(), this.d.longValue(), this.e.intValue());
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // bx0.a
        public bx0.a b(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // bx0.a
        public bx0.a c(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // bx0.a
        public bx0.a d(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // bx0.a
        public bx0.a e(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // bx0.a
        public bx0.a f(long j) {
            this.a = Long.valueOf(j);
            return this;
        }
    }

    public h9(long j, int i, int i2, long j2, int i3) {
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
    }

    @Override // defpackage.bx0
    public int b() {
        return this.d;
    }

    @Override // defpackage.bx0
    public long c() {
        return this.e;
    }

    @Override // defpackage.bx0
    public int d() {
        return this.c;
    }

    @Override // defpackage.bx0
    public int e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bx0) {
            bx0 bx0Var = (bx0) obj;
            if (this.b == bx0Var.f() && this.c == bx0Var.d() && this.d == bx0Var.b() && this.e == bx0Var.c() && this.f == bx0Var.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.bx0
    public long f() {
        return this.b;
    }

    public int hashCode() {
        long j = this.b;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003;
        long j2 = this.e;
        return this.f ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.b + ", loadBatchSize=" + this.c + ", criticalSectionEnterTimeoutMs=" + this.d + ", eventCleanUpAge=" + this.e + ", maxBlobByteSizePerRow=" + this.f + "}";
    }
}
