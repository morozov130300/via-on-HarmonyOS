package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class x8 extends s80.e.d.a.b.AbstractC0058d {
    public final String a;
    public final String b;
    public final long c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.d.a.b.AbstractC0058d.AbstractC0059a {
        public String a;
        public String b;
        public Long c;

        @Override // s80.e.d.a.b.AbstractC0058d.AbstractC0059a
        public s80.e.d.a.b.AbstractC0058d a() {
            String strConcat = this.a == null ? " name" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" code");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" address");
            }
            if (strConcat.isEmpty()) {
                return new x8(this.a, this.b, this.c.longValue());
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.d.a.b.AbstractC0058d.AbstractC0059a
        public s80.e.d.a.b.AbstractC0058d.AbstractC0059a b(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // s80.e.d.a.b.AbstractC0058d.AbstractC0059a
        public s80.e.d.a.b.AbstractC0058d.AbstractC0059a c(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null code");
            return null;
        }

        @Override // s80.e.d.a.b.AbstractC0058d.AbstractC0059a
        public s80.e.d.a.b.AbstractC0058d.AbstractC0059a d(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null name");
            return null;
        }
    }

    public x8(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // s80.e.d.a.b.AbstractC0058d
    public long b() {
        return this.c;
    }

    @Override // s80.e.d.a.b.AbstractC0058d
    public String c() {
        return this.b;
    }

    @Override // s80.e.d.a.b.AbstractC0058d
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.d.a.b.AbstractC0058d) {
            s80.e.d.a.b.AbstractC0058d abstractC0058d = (s80.e.d.a.b.AbstractC0058d) obj;
            if (this.a.equals(abstractC0058d.d()) && this.b.equals(abstractC0058d.c()) && this.c == abstractC0058d.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j = this.c;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.a + ", code=" + this.b + ", address=" + this.c + "}";
    }
}
