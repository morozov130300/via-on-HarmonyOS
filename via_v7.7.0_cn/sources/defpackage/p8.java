package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p8 extends s80.e.a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.a.AbstractC0052a {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;

        @Override // s80.e.a.AbstractC0052a
        public s80.e.a a() {
            String strConcat = this.a == null ? " identifier" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" version");
            }
            if (strConcat.isEmpty()) {
                return new p8(this.a, this.b, this.c, null, this.d, this.e, this.f);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.a.AbstractC0052a
        public s80.e.a.AbstractC0052a b(String str) {
            this.e = str;
            return this;
        }

        @Override // s80.e.a.AbstractC0052a
        public s80.e.a.AbstractC0052a c(String str) {
            this.f = str;
            return this;
        }

        @Override // s80.e.a.AbstractC0052a
        public s80.e.a.AbstractC0052a d(String str) {
            this.c = str;
            return this;
        }

        @Override // s80.e.a.AbstractC0052a
        public s80.e.a.AbstractC0052a e(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null identifier");
            return null;
        }

        @Override // s80.e.a.AbstractC0052a
        public s80.e.a.AbstractC0052a f(String str) {
            this.d = str;
            return this;
        }

        @Override // s80.e.a.AbstractC0052a
        public s80.e.a.AbstractC0052a g(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null version");
            return null;
        }
    }

    public p8(String str, String str2, String str3, s80.e.a.b bVar, String str4, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
    }

    @Override // s80.e.a
    public String b() {
        return this.e;
    }

    @Override // s80.e.a
    public String c() {
        return this.f;
    }

    @Override // s80.e.a
    public String d() {
        return this.c;
    }

    @Override // s80.e.a
    public String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.a) {
            s80.e.a aVar = (s80.e.a) obj;
            if (this.a.equals(aVar.e()) && this.b.equals(aVar.h()) && ((str = this.c) != null ? str.equals(aVar.d()) : aVar.d() == null)) {
                aVar.g();
                String str2 = this.d;
                if (str2 != null ? str2.equals(aVar.f()) : aVar.f() == null) {
                    String str3 = this.e;
                    if (str3 != null ? str3.equals(aVar.b()) : aVar.b() == null) {
                        String str4 = this.f;
                        if (str4 != null ? str4.equals(aVar.c()) : aVar.c() == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // s80.e.a
    public String f() {
        return this.d;
    }

    @Override // s80.e.a
    public s80.e.a.b g() {
        return null;
    }

    @Override // s80.e.a
    public String h() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.e;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.a + ", version=" + this.b + ", displayVersion=" + this.c + ", organization=null, installationUuid=" + this.d + ", developmentPlatform=" + this.e + ", developmentPlatformVersion=" + this.f + "}";
    }
}
