package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class s8 extends s80.e.d {
    public final long a;
    public final String b;
    public final s80.e.d.a c;
    public final s80.e.d.c d;
    public final s80.e.d.AbstractC0064d e;

    public s8(long j, String str, s80.e.d.a aVar, s80.e.d.c cVar, s80.e.d.AbstractC0064d abstractC0064d) {
        this.a = j;
        this.b = str;
        this.c = aVar;
        this.d = cVar;
        this.e = abstractC0064d;
    }

    @Override // s80.e.d
    public s80.e.d.a b() {
        return this.c;
    }

    @Override // s80.e.d
    public s80.e.d.c c() {
        return this.d;
    }

    @Override // s80.e.d
    public s80.e.d.AbstractC0064d d() {
        return this.e;
    }

    @Override // s80.e.d
    public long e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        s80.e.d.AbstractC0064d abstractC0064d;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.d) {
            s80.e.d dVar = (s80.e.d) obj;
            if (this.a == dVar.e() && this.b.equals(dVar.f()) && this.c.equals(dVar.b()) && this.d.equals(dVar.c()) && ((abstractC0064d = this.e) != null ? abstractC0064d.equals(dVar.d()) : dVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // s80.e.d
    public String f() {
        return this.b;
    }

    @Override // s80.e.d
    public s80.e.d.b g() {
        return new b(this);
    }

    public int hashCode() {
        long j = this.a;
        int iHashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        s80.e.d.AbstractC0064d abstractC0064d = this.e;
        return (abstractC0064d == null ? 0 : abstractC0064d.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + "}";
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.d.b {
        public Long a;
        public String b;
        public s80.e.d.a c;
        public s80.e.d.c d;
        public s80.e.d.AbstractC0064d e;

        public b(s80.e.d dVar) {
            this.a = Long.valueOf(dVar.e());
            this.b = dVar.f();
            this.c = dVar.b();
            this.d = dVar.c();
            this.e = dVar.d();
        }

        @Override // s80.e.d.b
        public s80.e.d a() {
            String strConcat = this.a == null ? " timestamp" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" type");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" app");
            }
            if (this.d == null) {
                strConcat = strConcat.concat(" device");
            }
            if (strConcat.isEmpty()) {
                return new s8(this.a.longValue(), this.b, this.c, this.d, this.e);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.d.b
        public s80.e.d.b b(s80.e.d.a aVar) {
            if (aVar != null) {
                this.c = aVar;
                return this;
            }
            di2.a("Null app");
            return null;
        }

        @Override // s80.e.d.b
        public s80.e.d.b c(s80.e.d.c cVar) {
            if (cVar != null) {
                this.d = cVar;
                return this;
            }
            di2.a("Null device");
            return null;
        }

        @Override // s80.e.d.b
        public s80.e.d.b d(s80.e.d.AbstractC0064d abstractC0064d) {
            this.e = abstractC0064d;
            return this;
        }

        @Override // s80.e.d.b
        public s80.e.d.b e(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // s80.e.d.b
        public s80.e.d.b f(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null type");
            return null;
        }

        public b() {
        }
    }
}
