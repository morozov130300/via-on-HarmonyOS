package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class z8 extends s80.e.d.a.b.AbstractC0060e.AbstractC0062b {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a {
        public Long a;
        public String b;
        public String c;
        public Long d;
        public Integer e;

        @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a
        public s80.e.d.a.b.AbstractC0060e.AbstractC0062b a() {
            String strConcat = this.a == null ? " pc" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" symbol");
            }
            if (this.d == null) {
                strConcat = strConcat.concat(" offset");
            }
            if (this.e == null) {
                strConcat = strConcat.concat(" importance");
            }
            if (strConcat.isEmpty()) {
                return new z8(this.a.longValue(), this.b, this.c, this.d.longValue(), this.e.intValue());
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a
        public s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a b(String str) {
            this.c = str;
            return this;
        }

        @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a
        public s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a c(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a
        public s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a d(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a
        public s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a e(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a
        public s80.e.d.a.b.AbstractC0060e.AbstractC0062b.AbstractC0063a f(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null symbol");
            return null;
        }
    }

    public z8(long j, String str, String str2, long j2, int i) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = i;
    }

    @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0062b
    public String b() {
        return this.c;
    }

    @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0062b
    public int c() {
        return this.e;
    }

    @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0062b
    public long d() {
        return this.d;
    }

    @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0062b
    public long e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.d.a.b.AbstractC0060e.AbstractC0062b) {
            s80.e.d.a.b.AbstractC0060e.AbstractC0062b abstractC0062b = (s80.e.d.a.b.AbstractC0060e.AbstractC0062b) obj;
            if (this.a == abstractC0062b.e() && this.b.equals(abstractC0062b.f()) && ((str = this.c) != null ? str.equals(abstractC0062b.b()) : abstractC0062b.b() == null) && this.d == abstractC0062b.d() && this.e == abstractC0062b.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0062b
    public String f() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j2 = this.d;
        return this.e ^ ((iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "Frame{pc=" + this.a + ", symbol=" + this.b + ", file=" + this.c + ", offset=" + this.d + ", importance=" + this.e + "}";
    }
}
