package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class o8 extends s80.e {
    public final String a;
    public final String b;
    public final long c;
    public final Long d;
    public final boolean e;
    public final s80.e.a f;
    public final s80.e.f g;
    public final s80.e.AbstractC0065e h;
    public final s80.e.c i;
    public final jg1 j;
    public final int k;

    public o8(String str, String str2, long j, Long l, boolean z, s80.e.a aVar, s80.e.f fVar, s80.e.AbstractC0065e abstractC0065e, s80.e.c cVar, jg1 jg1Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = l;
        this.e = z;
        this.f = aVar;
        this.g = fVar;
        this.h = abstractC0065e;
        this.i = cVar;
        this.j = jg1Var;
        this.k = i;
    }

    @Override // s80.e
    public s80.e.a b() {
        return this.f;
    }

    @Override // s80.e
    public s80.e.c c() {
        return this.i;
    }

    @Override // s80.e
    public Long d() {
        return this.d;
    }

    @Override // s80.e
    public jg1 e() {
        return this.j;
    }

    public boolean equals(Object obj) {
        Long l;
        s80.e.f fVar;
        s80.e.AbstractC0065e abstractC0065e;
        s80.e.c cVar;
        jg1 jg1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e) {
            s80.e eVar = (s80.e) obj;
            if (this.a.equals(eVar.f()) && this.b.equals(eVar.h()) && this.c == eVar.k() && ((l = this.d) != null ? l.equals(eVar.d()) : eVar.d() == null) && this.e == eVar.m() && this.f.equals(eVar.b()) && ((fVar = this.g) != null ? fVar.equals(eVar.l()) : eVar.l() == null) && ((abstractC0065e = this.h) != null ? abstractC0065e.equals(eVar.j()) : eVar.j() == null) && ((cVar = this.i) != null ? cVar.equals(eVar.c()) : eVar.c() == null) && ((jg1Var = this.j) != null ? jg1Var.equals(eVar.e()) : eVar.e() == null) && this.k == eVar.g()) {
                return true;
            }
        }
        return false;
    }

    @Override // s80.e
    public String f() {
        return this.a;
    }

    @Override // s80.e
    public int g() {
        return this.k;
    }

    @Override // s80.e
    public String h() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j = this.c;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        Long l = this.d;
        int iHashCode2 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.e ? 1231 : 1237)) * 1000003) ^ this.f.hashCode()) * 1000003;
        s80.e.f fVar = this.g;
        int iHashCode3 = (iHashCode2 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        s80.e.AbstractC0065e abstractC0065e = this.h;
        int iHashCode4 = (iHashCode3 ^ (abstractC0065e == null ? 0 : abstractC0065e.hashCode())) * 1000003;
        s80.e.c cVar = this.i;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        jg1 jg1Var = this.j;
        return ((iHashCode5 ^ (jg1Var != null ? jg1Var.hashCode() : 0)) * 1000003) ^ this.k;
    }

    @Override // s80.e
    public s80.e.AbstractC0065e j() {
        return this.h;
    }

    @Override // s80.e
    public long k() {
        return this.c;
    }

    @Override // s80.e
    public s80.e.f l() {
        return this.g;
    }

    @Override // s80.e
    public boolean m() {
        return this.e;
    }

    @Override // s80.e
    public s80.e.b n() {
        return new b(this);
    }

    public String toString() {
        return "Session{generator=" + this.a + ", identifier=" + this.b + ", startedAt=" + this.c + ", endedAt=" + this.d + ", crashed=" + this.e + ", app=" + this.f + ", user=" + this.g + ", os=" + this.h + ", device=" + this.i + ", events=" + this.j + ", generatorType=" + this.k + "}";
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.b {
        public String a;
        public String b;
        public Long c;
        public Long d;
        public Boolean e;
        public s80.e.a f;
        public s80.e.f g;
        public s80.e.AbstractC0065e h;
        public s80.e.c i;
        public jg1 j;
        public Integer k;

        public b(s80.e eVar) {
            this.a = eVar.f();
            this.b = eVar.h();
            this.c = Long.valueOf(eVar.k());
            this.d = eVar.d();
            this.e = Boolean.valueOf(eVar.m());
            this.f = eVar.b();
            this.g = eVar.l();
            this.h = eVar.j();
            this.i = eVar.c();
            this.j = eVar.e();
            this.k = Integer.valueOf(eVar.g());
        }

        @Override // s80.e.b
        public s80.e a() {
            String strConcat = this.a == null ? " generator" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" identifier");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" startedAt");
            }
            if (this.e == null) {
                strConcat = strConcat.concat(" crashed");
            }
            if (this.f == null) {
                strConcat = strConcat.concat(" app");
            }
            if (this.k == null) {
                strConcat = strConcat.concat(" generatorType");
            }
            if (strConcat.isEmpty()) {
                return new o8(this.a, this.b, this.c.longValue(), this.d, this.e.booleanValue(), this.f, this.g, this.h, this.i, this.j, this.k.intValue());
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.b
        public s80.e.b b(s80.e.a aVar) {
            if (aVar != null) {
                this.f = aVar;
                return this;
            }
            di2.a("Null app");
            return null;
        }

        @Override // s80.e.b
        public s80.e.b c(boolean z) {
            this.e = Boolean.valueOf(z);
            return this;
        }

        @Override // s80.e.b
        public s80.e.b d(s80.e.c cVar) {
            this.i = cVar;
            return this;
        }

        @Override // s80.e.b
        public s80.e.b e(Long l) {
            this.d = l;
            return this;
        }

        @Override // s80.e.b
        public s80.e.b f(jg1 jg1Var) {
            this.j = jg1Var;
            return this;
        }

        @Override // s80.e.b
        public s80.e.b g(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null generator");
            return null;
        }

        @Override // s80.e.b
        public s80.e.b h(int i) {
            this.k = Integer.valueOf(i);
            return this;
        }

        @Override // s80.e.b
        public s80.e.b i(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null identifier");
            return null;
        }

        @Override // s80.e.b
        public s80.e.b k(s80.e.AbstractC0065e abstractC0065e) {
            this.h = abstractC0065e;
            return this;
        }

        @Override // s80.e.b
        public s80.e.b l(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // s80.e.b
        public s80.e.b m(s80.e.f fVar) {
            this.g = fVar;
            return this;
        }

        public b() {
        }
    }
}
