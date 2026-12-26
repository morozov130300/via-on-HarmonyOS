package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class v8 extends s80.e.d.a.b.AbstractC0054a {
    public final long a;
    public final long b;
    public final String c;
    public final String d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.d.a.b.AbstractC0054a.AbstractC0055a {
        public Long a;
        public Long b;
        public String c;
        public String d;

        @Override // s80.e.d.a.b.AbstractC0054a.AbstractC0055a
        public s80.e.d.a.b.AbstractC0054a a() {
            String strConcat = this.a == null ? " baseAddress" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" size");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" name");
            }
            if (strConcat.isEmpty()) {
                return new v8(this.a.longValue(), this.b.longValue(), this.c, this.d);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.d.a.b.AbstractC0054a.AbstractC0055a
        public s80.e.d.a.b.AbstractC0054a.AbstractC0055a b(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // s80.e.d.a.b.AbstractC0054a.AbstractC0055a
        public s80.e.d.a.b.AbstractC0054a.AbstractC0055a c(String str) {
            if (str != null) {
                this.c = str;
                return this;
            }
            di2.a("Null name");
            return null;
        }

        @Override // s80.e.d.a.b.AbstractC0054a.AbstractC0055a
        public s80.e.d.a.b.AbstractC0054a.AbstractC0055a d(long j) {
            this.b = Long.valueOf(j);
            return this;
        }

        @Override // s80.e.d.a.b.AbstractC0054a.AbstractC0055a
        public s80.e.d.a.b.AbstractC0054a.AbstractC0055a e(String str) {
            this.d = str;
            return this;
        }
    }

    public v8(long j, long j2, String str, String str2) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
    }

    @Override // s80.e.d.a.b.AbstractC0054a
    public long b() {
        return this.a;
    }

    @Override // s80.e.d.a.b.AbstractC0054a
    public String c() {
        return this.c;
    }

    @Override // s80.e.d.a.b.AbstractC0054a
    public long d() {
        return this.b;
    }

    @Override // s80.e.d.a.b.AbstractC0054a
    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.d.a.b.AbstractC0054a) {
            s80.e.d.a.b.AbstractC0054a abstractC0054a = (s80.e.d.a.b.AbstractC0054a) obj;
            if (this.a == abstractC0054a.b() && this.b == abstractC0054a.d() && this.c.equals(abstractC0054a.c()) && ((str = this.d) != null ? str.equals(abstractC0054a.e()) : abstractC0054a.e() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.c.hashCode()) * 1000003;
        String str = this.d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.a + ", size=" + this.b + ", name=" + this.c + ", uuid=" + this.d + "}";
    }
}
