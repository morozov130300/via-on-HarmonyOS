package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class o9 extends ev2 {
    public final kg3 a;
    public final String b;
    public final mw0 c;
    public final of3 d;
    public final zv0 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends ev2.a {
        public kg3 a;
        public String b;
        public mw0 c;
        public of3 d;
        public zv0 e;

        @Override // ev2.a
        public ev2 a() {
            String strConcat = this.a == null ? " transportContext" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" transportName");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" event");
            }
            if (this.d == null) {
                strConcat = strConcat.concat(" transformer");
            }
            if (this.e == null) {
                strConcat = strConcat.concat(" encoding");
            }
            if (strConcat.isEmpty()) {
                return new o9(this.a, this.b, this.c, this.d, this.e);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // ev2.a
        public ev2.a b(zv0 zv0Var) {
            if (zv0Var != null) {
                this.e = zv0Var;
                return this;
            }
            di2.a("Null encoding");
            return null;
        }

        @Override // ev2.a
        public ev2.a c(mw0 mw0Var) {
            if (mw0Var != null) {
                this.c = mw0Var;
                return this;
            }
            di2.a("Null event");
            return null;
        }

        @Override // ev2.a
        public ev2.a d(of3 of3Var) {
            if (of3Var != null) {
                this.d = of3Var;
                return this;
            }
            di2.a("Null transformer");
            return null;
        }

        @Override // ev2.a
        public ev2.a e(kg3 kg3Var) {
            if (kg3Var != null) {
                this.a = kg3Var;
                return this;
            }
            di2.a("Null transportContext");
            return null;
        }

        @Override // ev2.a
        public ev2.a f(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null transportName");
            return null;
        }
    }

    public o9(kg3 kg3Var, String str, mw0 mw0Var, of3 of3Var, zv0 zv0Var) {
        this.a = kg3Var;
        this.b = str;
        this.c = mw0Var;
        this.d = of3Var;
        this.e = zv0Var;
    }

    @Override // defpackage.ev2
    public zv0 b() {
        return this.e;
    }

    @Override // defpackage.ev2
    public mw0 c() {
        return this.c;
    }

    @Override // defpackage.ev2
    public of3 e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ev2) {
            ev2 ev2Var = (ev2) obj;
            if (this.a.equals(ev2Var.f()) && this.b.equals(ev2Var.g()) && this.c.equals(ev2Var.c()) && this.d.equals(ev2Var.e()) && this.e.equals(ev2Var.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ev2
    public kg3 f() {
        return this.a;
    }

    @Override // defpackage.ev2
    public String g() {
        return this.b;
    }

    public int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.a + ", transportName=" + this.b + ", event=" + this.c + ", transformer=" + this.d + ", encoding=" + this.e + "}";
    }
}
