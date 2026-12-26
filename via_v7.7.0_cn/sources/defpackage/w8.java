package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class w8 extends s80.e.d.a.b.c {
    public final String a;
    public final String b;
    public final jg1 c;
    public final s80.e.d.a.b.c d;
    public final int e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.d.a.b.c.AbstractC0057a {
        public String a;
        public String b;
        public jg1 c;
        public s80.e.d.a.b.c d;
        public Integer e;

        @Override // s80.e.d.a.b.c.AbstractC0057a
        public s80.e.d.a.b.c a() {
            String strConcat = this.a == null ? " type" : "";
            if (this.c == null) {
                strConcat = strConcat.concat(" frames");
            }
            if (this.e == null) {
                strConcat = strConcat.concat(" overflowCount");
            }
            if (strConcat.isEmpty()) {
                return new w8(this.a, this.b, this.c, this.d, this.e.intValue());
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.d.a.b.c.AbstractC0057a
        public s80.e.d.a.b.c.AbstractC0057a b(s80.e.d.a.b.c cVar) {
            this.d = cVar;
            return this;
        }

        @Override // s80.e.d.a.b.c.AbstractC0057a
        public s80.e.d.a.b.c.AbstractC0057a c(jg1 jg1Var) {
            if (jg1Var != null) {
                this.c = jg1Var;
                return this;
            }
            di2.a("Null frames");
            return null;
        }

        @Override // s80.e.d.a.b.c.AbstractC0057a
        public s80.e.d.a.b.c.AbstractC0057a d(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // s80.e.d.a.b.c.AbstractC0057a
        public s80.e.d.a.b.c.AbstractC0057a e(String str) {
            this.b = str;
            return this;
        }

        @Override // s80.e.d.a.b.c.AbstractC0057a
        public s80.e.d.a.b.c.AbstractC0057a f(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null type");
            return null;
        }
    }

    public w8(String str, String str2, jg1 jg1Var, s80.e.d.a.b.c cVar, int i) {
        this.a = str;
        this.b = str2;
        this.c = jg1Var;
        this.d = cVar;
        this.e = i;
    }

    @Override // s80.e.d.a.b.c
    public s80.e.d.a.b.c b() {
        return this.d;
    }

    @Override // s80.e.d.a.b.c
    public jg1 c() {
        return this.c;
    }

    @Override // s80.e.d.a.b.c
    public int d() {
        return this.e;
    }

    @Override // s80.e.d.a.b.c
    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        String str;
        s80.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.d.a.b.c) {
            s80.e.d.a.b.c cVar2 = (s80.e.d.a.b.c) obj;
            if (this.a.equals(cVar2.f()) && ((str = this.b) != null ? str.equals(cVar2.e()) : cVar2.e() == null) && this.c.equals(cVar2.c()) && ((cVar = this.d) != null ? cVar.equals(cVar2.b()) : cVar2.b() == null) && this.e == cVar2.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // s80.e.d.a.b.c
    public String f() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        s80.e.d.a.b.c cVar = this.d;
        return ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003) ^ this.e;
    }

    public String toString() {
        return "Exception{type=" + this.a + ", reason=" + this.b + ", frames=" + this.c + ", causedBy=" + this.d + ", overflowCount=" + this.e + "}";
    }
}
