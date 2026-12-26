package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class t8 extends s80.e.d.a {
    public final s80.e.d.a.b a;
    public final jg1 b;
    public final jg1 c;
    public final Boolean d;
    public final int e;

    public t8(s80.e.d.a.b bVar, jg1 jg1Var, jg1 jg1Var2, Boolean bool, int i) {
        this.a = bVar;
        this.b = jg1Var;
        this.c = jg1Var2;
        this.d = bool;
        this.e = i;
    }

    @Override // s80.e.d.a
    public Boolean b() {
        return this.d;
    }

    @Override // s80.e.d.a
    public jg1 c() {
        return this.b;
    }

    @Override // s80.e.d.a
    public s80.e.d.a.b d() {
        return this.a;
    }

    @Override // s80.e.d.a
    public jg1 e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        jg1 jg1Var;
        jg1 jg1Var2;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.d.a) {
            s80.e.d.a aVar = (s80.e.d.a) obj;
            if (this.a.equals(aVar.d()) && ((jg1Var = this.b) != null ? jg1Var.equals(aVar.c()) : aVar.c() == null) && ((jg1Var2 = this.c) != null ? jg1Var2.equals(aVar.e()) : aVar.e() == null) && ((bool = this.d) != null ? bool.equals(aVar.b()) : aVar.b() == null) && this.e == aVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // s80.e.d.a
    public int f() {
        return this.e;
    }

    @Override // s80.e.d.a
    public s80.e.d.a.AbstractC0053a g() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        jg1 jg1Var = this.b;
        int iHashCode2 = (iHashCode ^ (jg1Var == null ? 0 : jg1Var.hashCode())) * 1000003;
        jg1 jg1Var2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (jg1Var2 == null ? 0 : jg1Var2.hashCode())) * 1000003;
        Boolean bool = this.d;
        return ((iHashCode3 ^ (bool != null ? bool.hashCode() : 0)) * 1000003) ^ this.e;
    }

    public String toString() {
        return "Application{execution=" + this.a + ", customAttributes=" + this.b + ", internalKeys=" + this.c + ", background=" + this.d + ", uiOrientation=" + this.e + "}";
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.d.a.AbstractC0053a {
        public s80.e.d.a.b a;
        public jg1 b;
        public jg1 c;
        public Boolean d;
        public Integer e;

        public b(s80.e.d.a aVar) {
            this.a = aVar.d();
            this.b = aVar.c();
            this.c = aVar.e();
            this.d = aVar.b();
            this.e = Integer.valueOf(aVar.f());
        }

        @Override // s80.e.d.a.AbstractC0053a
        public s80.e.d.a a() {
            String strConcat = this.a == null ? " execution" : "";
            if (this.e == null) {
                strConcat = strConcat.concat(" uiOrientation");
            }
            if (strConcat.isEmpty()) {
                return new t8(this.a, this.b, this.c, this.d, this.e.intValue());
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.d.a.AbstractC0053a
        public s80.e.d.a.AbstractC0053a b(Boolean bool) {
            this.d = bool;
            return this;
        }

        @Override // s80.e.d.a.AbstractC0053a
        public s80.e.d.a.AbstractC0053a c(jg1 jg1Var) {
            this.b = jg1Var;
            return this;
        }

        @Override // s80.e.d.a.AbstractC0053a
        public s80.e.d.a.AbstractC0053a d(s80.e.d.a.b bVar) {
            if (bVar != null) {
                this.a = bVar;
                return this;
            }
            di2.a("Null execution");
            return null;
        }

        @Override // s80.e.d.a.AbstractC0053a
        public s80.e.d.a.AbstractC0053a e(jg1 jg1Var) {
            this.c = jg1Var;
            return this;
        }

        @Override // s80.e.d.a.AbstractC0053a
        public s80.e.d.a.AbstractC0053a f(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        public b() {
        }
    }
}
