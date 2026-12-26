package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a9 extends s80.e.d.c {
    public final Double a;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.d.c.a {
        public Double a;
        public Integer b;
        public Boolean c;
        public Integer d;
        public Long e;
        public Long f;

        @Override // s80.e.d.c.a
        public s80.e.d.c a() {
            String strConcat = this.b == null ? " batteryVelocity" : "";
            if (this.c == null) {
                strConcat = strConcat.concat(" proximityOn");
            }
            if (this.d == null) {
                strConcat = strConcat.concat(" orientation");
            }
            if (this.e == null) {
                strConcat = strConcat.concat(" ramUsed");
            }
            if (this.f == null) {
                strConcat = strConcat.concat(" diskUsed");
            }
            if (strConcat.isEmpty()) {
                return new a9(this.a, this.b.intValue(), this.c.booleanValue(), this.d.intValue(), this.e.longValue(), this.f.longValue());
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.d.c.a
        public s80.e.d.c.a b(Double d) {
            this.a = d;
            return this;
        }

        @Override // s80.e.d.c.a
        public s80.e.d.c.a c(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // s80.e.d.c.a
        public s80.e.d.c.a d(long j) {
            this.f = Long.valueOf(j);
            return this;
        }

        @Override // s80.e.d.c.a
        public s80.e.d.c.a e(int i) {
            this.d = Integer.valueOf(i);
            return this;
        }

        @Override // s80.e.d.c.a
        public s80.e.d.c.a f(boolean z) {
            this.c = Boolean.valueOf(z);
            return this;
        }

        @Override // s80.e.d.c.a
        public s80.e.d.c.a g(long j) {
            this.e = Long.valueOf(j);
            return this;
        }
    }

    public a9(Double d, int i, boolean z, int i2, long j, long j2) {
        this.a = d;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
    }

    @Override // s80.e.d.c
    public Double b() {
        return this.a;
    }

    @Override // s80.e.d.c
    public int c() {
        return this.b;
    }

    @Override // s80.e.d.c
    public long d() {
        return this.f;
    }

    @Override // s80.e.d.c
    public int e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.d.c) {
            s80.e.d.c cVar = (s80.e.d.c) obj;
            Double d = this.a;
            if (d != null ? d.equals(cVar.b()) : cVar.b() == null) {
                if (this.b == cVar.c() && this.c == cVar.g() && this.d == cVar.e() && this.e == cVar.f() && this.f == cVar.d()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // s80.e.d.c
    public long f() {
        return this.e;
    }

    @Override // s80.e.d.c
    public boolean g() {
        return this.c;
    }

    public int hashCode() {
        Double d = this.a;
        int iHashCode = ((((((((d == null ? 0 : d.hashCode()) ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ (this.c ? 1231 : 1237)) * 1000003) ^ this.d) * 1000003;
        long j = this.e;
        long j2 = this.f;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "Device{batteryLevel=" + this.a + ", batteryVelocity=" + this.b + ", proximityOn=" + this.c + ", orientation=" + this.d + ", ramUsed=" + this.e + ", diskUsed=" + this.f + "}";
    }
}
