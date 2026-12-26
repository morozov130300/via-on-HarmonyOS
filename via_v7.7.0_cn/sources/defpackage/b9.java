package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b9 extends s80.e.d.AbstractC0064d {
    public final String a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.d.AbstractC0064d.a {
        public String a;

        @Override // s80.e.d.AbstractC0064d.a
        public s80.e.d.AbstractC0064d a() {
            String str = this.a == null ? " content" : "";
            if (str.isEmpty()) {
                return new b9(this.a);
            }
            xu.a("Missing required properties:".concat(str));
            return null;
        }

        @Override // s80.e.d.AbstractC0064d.a
        public s80.e.d.AbstractC0064d.a b(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null content");
            return null;
        }
    }

    public b9(String str) {
        this.a = str;
    }

    @Override // s80.e.d.AbstractC0064d
    public String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.d.AbstractC0064d) {
            return this.a.equals(((s80.e.d.AbstractC0064d) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.a + "}";
    }
}
