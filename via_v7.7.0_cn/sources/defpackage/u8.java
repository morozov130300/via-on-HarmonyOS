package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u8 extends s80.e.d.a.b {
    public final jg1 a;
    public final s80.e.d.a.b.c b;
    public final s80.a c;
    public final s80.e.d.a.b.AbstractC0058d d;
    public final jg1 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.d.a.b.AbstractC0056b {
        public jg1 a;
        public s80.e.d.a.b.c b;
        public s80.a c;
        public s80.e.d.a.b.AbstractC0058d d;
        public jg1 e;

        @Override // s80.e.d.a.b.AbstractC0056b
        public s80.e.d.a.b a() {
            String strConcat = this.d == null ? " signal" : "";
            if (this.e == null) {
                strConcat = strConcat.concat(" binaries");
            }
            if (strConcat.isEmpty()) {
                return new u8(this.a, this.b, this.c, this.d, this.e);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.d.a.b.AbstractC0056b
        public s80.e.d.a.b.AbstractC0056b b(s80.a aVar) {
            this.c = aVar;
            return this;
        }

        @Override // s80.e.d.a.b.AbstractC0056b
        public s80.e.d.a.b.AbstractC0056b c(jg1 jg1Var) {
            if (jg1Var != null) {
                this.e = jg1Var;
                return this;
            }
            di2.a("Null binaries");
            return null;
        }

        @Override // s80.e.d.a.b.AbstractC0056b
        public s80.e.d.a.b.AbstractC0056b d(s80.e.d.a.b.c cVar) {
            this.b = cVar;
            return this;
        }

        @Override // s80.e.d.a.b.AbstractC0056b
        public s80.e.d.a.b.AbstractC0056b e(s80.e.d.a.b.AbstractC0058d abstractC0058d) {
            if (abstractC0058d != null) {
                this.d = abstractC0058d;
                return this;
            }
            di2.a("Null signal");
            return null;
        }

        @Override // s80.e.d.a.b.AbstractC0056b
        public s80.e.d.a.b.AbstractC0056b f(jg1 jg1Var) {
            this.a = jg1Var;
            return this;
        }
    }

    public u8(jg1 jg1Var, s80.e.d.a.b.c cVar, s80.a aVar, s80.e.d.a.b.AbstractC0058d abstractC0058d, jg1 jg1Var2) {
        this.a = jg1Var;
        this.b = cVar;
        this.c = aVar;
        this.d = abstractC0058d;
        this.e = jg1Var2;
    }

    @Override // s80.e.d.a.b
    public s80.a b() {
        return this.c;
    }

    @Override // s80.e.d.a.b
    public jg1 c() {
        return this.e;
    }

    @Override // s80.e.d.a.b
    public s80.e.d.a.b.c d() {
        return this.b;
    }

    @Override // s80.e.d.a.b
    public s80.e.d.a.b.AbstractC0058d e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.d.a.b) {
            s80.e.d.a.b bVar = (s80.e.d.a.b) obj;
            jg1 jg1Var = this.a;
            if (jg1Var != null ? jg1Var.equals(bVar.f()) : bVar.f() == null) {
                s80.e.d.a.b.c cVar = this.b;
                if (cVar != null ? cVar.equals(bVar.d()) : bVar.d() == null) {
                    s80.a aVar = this.c;
                    if (aVar != null ? aVar.equals(bVar.b()) : bVar.b() == null) {
                        if (this.d.equals(bVar.e()) && this.e.equals(bVar.c())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // s80.e.d.a.b
    public jg1 f() {
        return this.a;
    }

    public int hashCode() {
        jg1 jg1Var = this.a;
        int iHashCode = ((jg1Var == null ? 0 : jg1Var.hashCode()) ^ 1000003) * 1000003;
        s80.e.d.a.b.c cVar = this.b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        s80.a aVar = this.c;
        return ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", signal=" + this.d + ", binaries=" + this.e + "}";
    }
}
