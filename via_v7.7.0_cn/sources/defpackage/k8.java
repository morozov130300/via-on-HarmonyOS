package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class k8 extends s80.a.AbstractC0050a {
    public final String a;
    public final String b;
    public final String c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.a.AbstractC0050a.AbstractC0051a {
        public String a;
        public String b;
        public String c;

        @Override // s80.a.AbstractC0050a.AbstractC0051a
        public s80.a.AbstractC0050a a() {
            String strConcat = this.a == null ? " arch" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" libraryName");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" buildId");
            }
            if (strConcat.isEmpty()) {
                return new k8(this.a, this.b, this.c);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.a.AbstractC0050a.AbstractC0051a
        public s80.a.AbstractC0050a.AbstractC0051a b(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null arch");
            return null;
        }

        @Override // s80.a.AbstractC0050a.AbstractC0051a
        public s80.a.AbstractC0050a.AbstractC0051a c(String str) {
            if (str != null) {
                this.c = str;
                return this;
            }
            di2.a("Null buildId");
            return null;
        }

        @Override // s80.a.AbstractC0050a.AbstractC0051a
        public s80.a.AbstractC0050a.AbstractC0051a d(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null libraryName");
            return null;
        }
    }

    public k8(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // s80.a.AbstractC0050a
    public String b() {
        return this.a;
    }

    @Override // s80.a.AbstractC0050a
    public String c() {
        return this.c;
    }

    @Override // s80.a.AbstractC0050a
    public String d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.a.AbstractC0050a) {
            s80.a.AbstractC0050a abstractC0050a = (s80.a.AbstractC0050a) obj;
            if (this.a.equals(abstractC0050a.b()) && this.b.equals(abstractC0050a.d()) && this.c.equals(abstractC0050a.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "BuildIdMappingForArch{arch=" + this.a + ", libraryName=" + this.b + ", buildId=" + this.c + "}";
    }
}
