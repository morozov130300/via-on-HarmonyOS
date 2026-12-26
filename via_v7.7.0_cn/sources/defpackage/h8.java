package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class h8 extends s80 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final s80.e h;
    public final s80.d i;
    public final s80.a j;

    public h8(String str, String str2, int i, String str3, String str4, String str5, s80.e eVar, s80.d dVar, s80.a aVar) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = eVar;
        this.i = dVar;
        this.j = aVar;
    }

    @Override // defpackage.s80
    public s80.a c() {
        return this.j;
    }

    @Override // defpackage.s80
    public String d() {
        return this.f;
    }

    @Override // defpackage.s80
    public String e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        s80.e eVar;
        s80.d dVar;
        s80.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80) {
            s80 s80Var = (s80) obj;
            if (this.b.equals(s80Var.j()) && this.c.equals(s80Var.f()) && this.d == s80Var.i() && this.e.equals(s80Var.g()) && this.f.equals(s80Var.d()) && this.g.equals(s80Var.e()) && ((eVar = this.h) != null ? eVar.equals(s80Var.k()) : s80Var.k() == null) && ((dVar = this.i) != null ? dVar.equals(s80Var.h()) : s80Var.h() == null) && ((aVar = this.j) != null ? aVar.equals(s80Var.c()) : s80Var.c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.s80
    public String f() {
        return this.c;
    }

    @Override // defpackage.s80
    public String g() {
        return this.e;
    }

    @Override // defpackage.s80
    public s80.d h() {
        return this.i;
    }

    public int hashCode() {
        int iHashCode = (((((((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003;
        s80.e eVar = this.h;
        int iHashCode2 = (iHashCode ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        s80.d dVar = this.i;
        int iHashCode3 = (iHashCode2 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        s80.a aVar = this.j;
        return iHashCode3 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // defpackage.s80
    public int i() {
        return this.d;
    }

    @Override // defpackage.s80
    public String j() {
        return this.b;
    }

    @Override // defpackage.s80
    public s80.e k() {
        return this.h;
    }

    @Override // defpackage.s80
    public s80.b l() {
        return new b(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", buildVersion=" + this.f + ", displayVersion=" + this.g + ", session=" + this.h + ", ndkPayload=" + this.i + ", appExitInfo=" + this.j + "}";
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.b {
        public String a;
        public String b;
        public Integer c;
        public String d;
        public String e;
        public String f;
        public s80.e g;
        public s80.d h;
        public s80.a i;

        public b(s80 s80Var) {
            this.a = s80Var.j();
            this.b = s80Var.f();
            this.c = Integer.valueOf(s80Var.i());
            this.d = s80Var.g();
            this.e = s80Var.d();
            this.f = s80Var.e();
            this.g = s80Var.k();
            this.h = s80Var.h();
            this.i = s80Var.c();
        }

        @Override // s80.b
        public s80 a() {
            String strConcat = this.a == null ? " sdkVersion" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" gmpAppId");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" platform");
            }
            if (this.d == null) {
                strConcat = strConcat.concat(" installationUuid");
            }
            if (this.e == null) {
                strConcat = strConcat.concat(" buildVersion");
            }
            if (this.f == null) {
                strConcat = strConcat.concat(" displayVersion");
            }
            if (strConcat.isEmpty()) {
                return new h8(this.a, this.b, this.c.intValue(), this.d, this.e, this.f, this.g, this.h, this.i);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.b
        public s80.b b(s80.a aVar) {
            this.i = aVar;
            return this;
        }

        @Override // s80.b
        public s80.b c(String str) {
            if (str != null) {
                this.e = str;
                return this;
            }
            di2.a("Null buildVersion");
            return null;
        }

        @Override // s80.b
        public s80.b d(String str) {
            if (str != null) {
                this.f = str;
                return this;
            }
            di2.a("Null displayVersion");
            return null;
        }

        @Override // s80.b
        public s80.b e(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null gmpAppId");
            return null;
        }

        @Override // s80.b
        public s80.b f(String str) {
            if (str != null) {
                this.d = str;
                return this;
            }
            di2.a("Null installationUuid");
            return null;
        }

        @Override // s80.b
        public s80.b g(s80.d dVar) {
            this.h = dVar;
            return this;
        }

        @Override // s80.b
        public s80.b h(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // s80.b
        public s80.b i(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null sdkVersion");
            return null;
        }

        @Override // s80.b
        public s80.b j(s80.e eVar) {
            this.g = eVar;
            return this;
        }

        public b() {
        }
    }
}
