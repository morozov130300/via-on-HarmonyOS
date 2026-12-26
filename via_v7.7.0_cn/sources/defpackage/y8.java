package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class y8 extends s80.e.d.a.b.AbstractC0060e {
    public final String a;
    public final int b;
    public final jg1 c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.d.a.b.AbstractC0060e.AbstractC0061a {
        public String a;
        public Integer b;
        public jg1 c;

        @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0061a
        public s80.e.d.a.b.AbstractC0060e a() {
            String strConcat = this.a == null ? " name" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" importance");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" frames");
            }
            if (strConcat.isEmpty()) {
                return new y8(this.a, this.b.intValue(), this.c);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0061a
        public s80.e.d.a.b.AbstractC0060e.AbstractC0061a b(jg1 jg1Var) {
            if (jg1Var != null) {
                this.c = jg1Var;
                return this;
            }
            di2.a("Null frames");
            return null;
        }

        @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0061a
        public s80.e.d.a.b.AbstractC0060e.AbstractC0061a c(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // s80.e.d.a.b.AbstractC0060e.AbstractC0061a
        public s80.e.d.a.b.AbstractC0060e.AbstractC0061a d(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null name");
            return null;
        }
    }

    public y8(String str, int i, jg1 jg1Var) {
        this.a = str;
        this.b = i;
        this.c = jg1Var;
    }

    @Override // s80.e.d.a.b.AbstractC0060e
    public jg1 b() {
        return this.c;
    }

    @Override // s80.e.d.a.b.AbstractC0060e
    public int c() {
        return this.b;
    }

    @Override // s80.e.d.a.b.AbstractC0060e
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.d.a.b.AbstractC0060e) {
            s80.e.d.a.b.AbstractC0060e abstractC0060e = (s80.e.d.a.b.AbstractC0060e) obj;
            if (this.a.equals(abstractC0060e.d()) && this.b == abstractC0060e.c() && this.c.equals(abstractC0060e.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.a + ", importance=" + this.b + ", frames=" + this.c + "}";
    }
}
