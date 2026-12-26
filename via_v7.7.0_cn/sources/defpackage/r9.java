package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class r9 extends v43.a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final bj0 f;

    public r9(String str, String str2, String str3, String str4, int i, bj0 bj0Var) {
        if (str == null) {
            di2.a("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            di2.a("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            di2.a("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            di2.a("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        if (bj0Var != null) {
            this.f = bj0Var;
        } else {
            di2.a("Null developmentPlatformProvider");
            throw null;
        }
    }

    @Override // v43.a
    public String a() {
        return this.a;
    }

    @Override // v43.a
    public int c() {
        return this.e;
    }

    @Override // v43.a
    public bj0 d() {
        return this.f;
    }

    @Override // v43.a
    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v43.a) {
            v43.a aVar = (v43.a) obj;
            if (this.a.equals(aVar.a()) && this.b.equals(aVar.f()) && this.c.equals(aVar.g()) && this.d.equals(aVar.e()) && this.e == aVar.c() && this.f.equals(aVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // v43.a
    public String f() {
        return this.b;
    }

    @Override // v43.a
    public String g() {
        return this.c;
    }

    public int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode();
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + this.e + ", developmentPlatformProvider=" + this.f + "}";
    }
}
