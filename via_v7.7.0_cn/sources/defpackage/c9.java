package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class c9 extends s80.e.AbstractC0065e {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.AbstractC0065e.a {
        public Integer a;
        public String b;
        public String c;
        public Boolean d;

        @Override // s80.e.AbstractC0065e.a
        public s80.e.AbstractC0065e a() {
            String strConcat = this.a == null ? " platform" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" version");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" buildVersion");
            }
            if (this.d == null) {
                strConcat = strConcat.concat(" jailbroken");
            }
            if (strConcat.isEmpty()) {
                return new c9(this.a.intValue(), this.b, this.c, this.d.booleanValue());
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.AbstractC0065e.a
        public s80.e.AbstractC0065e.a b(String str) {
            if (str != null) {
                this.c = str;
                return this;
            }
            di2.a("Null buildVersion");
            return null;
        }

        @Override // s80.e.AbstractC0065e.a
        public s80.e.AbstractC0065e.a c(boolean z) {
            this.d = Boolean.valueOf(z);
            return this;
        }

        @Override // s80.e.AbstractC0065e.a
        public s80.e.AbstractC0065e.a d(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }

        @Override // s80.e.AbstractC0065e.a
        public s80.e.AbstractC0065e.a e(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null version");
            return null;
        }
    }

    public c9(int i, String str, String str2, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    @Override // s80.e.AbstractC0065e
    public String b() {
        return this.c;
    }

    @Override // s80.e.AbstractC0065e
    public int c() {
        return this.a;
    }

    @Override // s80.e.AbstractC0065e
    public String d() {
        return this.b;
    }

    @Override // s80.e.AbstractC0065e
    public boolean e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.AbstractC0065e) {
            s80.e.AbstractC0065e abstractC0065e = (s80.e.AbstractC0065e) obj;
            if (this.a == abstractC0065e.c() && this.b.equals(abstractC0065e.d()) && this.c.equals(abstractC0065e.b()) && this.d == abstractC0065e.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ (this.d ? 1231 : 1237);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.a + ", version=" + this.b + ", buildVersion=" + this.c + ", jailbroken=" + this.d + "}";
    }
}
