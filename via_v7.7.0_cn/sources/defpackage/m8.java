package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class m8 extends s80.d {
    public final jg1 a;
    public final String b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.d.a {
        public jg1 a;
        public String b;

        @Override // s80.d.a
        public s80.d a() {
            String str = this.a == null ? " files" : "";
            if (str.isEmpty()) {
                return new m8(this.a, this.b);
            }
            xu.a("Missing required properties:".concat(str));
            return null;
        }

        @Override // s80.d.a
        public s80.d.a b(jg1 jg1Var) {
            if (jg1Var != null) {
                this.a = jg1Var;
                return this;
            }
            di2.a("Null files");
            return null;
        }

        @Override // s80.d.a
        public s80.d.a c(String str) {
            this.b = str;
            return this;
        }
    }

    public m8(jg1 jg1Var, String str) {
        this.a = jg1Var;
        this.b = str;
    }

    @Override // s80.d
    public jg1 b() {
        return this.a;
    }

    @Override // s80.d
    public String c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.d) {
            s80.d dVar = (s80.d) obj;
            if (this.a.equals(dVar.b()) && ((str = this.b) != null ? str.equals(dVar.c()) : dVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FilesPayload{files=" + this.a + ", orgId=" + this.b + "}";
    }
}
