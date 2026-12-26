package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class l8 extends s80.c {
    public final String a;
    public final String b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.c.a {
        public String a;
        public String b;

        @Override // s80.c.a
        public s80.c a() {
            String strConcat = this.a == null ? " key" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" value");
            }
            if (strConcat.isEmpty()) {
                return new l8(this.a, this.b);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.c.a
        public s80.c.a b(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null key");
            return null;
        }

        @Override // s80.c.a
        public s80.c.a c(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null value");
            return null;
        }
    }

    public l8(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // s80.c
    public String b() {
        return this.a;
    }

    @Override // s80.c
    public String c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.c) {
            s80.c cVar = (s80.c) obj;
            if (this.a.equals(cVar.b()) && this.b.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        return "CustomAttribute{key=" + this.a + ", value=" + this.b + "}";
    }
}
