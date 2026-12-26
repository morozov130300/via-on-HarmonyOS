package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class j8 extends s80.a {
    public final int a;
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final long g;
    public final String h;
    public final jg1 i;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.a.b {
        public Integer a;
        public String b;
        public Integer c;
        public Integer d;
        public Long e;
        public Long f;
        public Long g;
        public String h;
        public jg1 i;

        @Override // s80.a.b
        public s80.a a() {
            String strConcat = this.a == null ? " pid" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" processName");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" reasonCode");
            }
            if (this.d == null) {
                strConcat = strConcat.concat(" importance");
            }
            if (this.e == null) {
                strConcat = strConcat.concat(" pss");
            }
            if (this.f == null) {
                strConcat = strConcat.concat(" rss");
            }
            if (this.g == null) {
                strConcat = strConcat.concat(" timestamp");
            }
            if (strConcat.isEmpty()) {
                return new j8(this.a.intValue(), this.b, this.c.intValue(), this.d.intValue(), this.e.longValue(), this.f.longValue(), this.g.longValue(), this.h, this.i);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.a.b
        public s80.a.b b(jg1 jg1Var) {
            this.i = jg1Var;
            return this;
        }

        @Override // s80.a.b
        public s80.a.b c(int i) {
            this.d = Integer.valueOf(i);
            return this;
        }

        @Override // s80.a.b
        public s80.a.b d(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }

        @Override // s80.a.b
        public s80.a.b e(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null processName");
            return null;
        }

        @Override // s80.a.b
        public s80.a.b f(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        @Override // s80.a.b
        public s80.a.b g(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // s80.a.b
        public s80.a.b h(long j) {
            this.f = Long.valueOf(j);
            return this;
        }

        @Override // s80.a.b
        public s80.a.b i(long j) {
            this.g = Long.valueOf(j);
            return this;
        }

        @Override // s80.a.b
        public s80.a.b j(String str) {
            this.h = str;
            return this;
        }
    }

    public j8(int i, String str, int i2, int i3, long j, long j2, long j3, String str2, jg1 jg1Var) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = str2;
        this.i = jg1Var;
    }

    @Override // s80.a
    public jg1 b() {
        return this.i;
    }

    @Override // s80.a
    public int c() {
        return this.d;
    }

    @Override // s80.a
    public int d() {
        return this.a;
    }

    @Override // s80.a
    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        String str;
        jg1 jg1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.a) {
            s80.a aVar = (s80.a) obj;
            if (this.a == aVar.d() && this.b.equals(aVar.e()) && this.c == aVar.g() && this.d == aVar.c() && this.e == aVar.f() && this.f == aVar.h() && this.g == aVar.i() && ((str = this.h) != null ? str.equals(aVar.j()) : aVar.j() == null) && ((jg1Var = this.i) != null ? jg1Var.equals(aVar.b()) : aVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // s80.a
    public long f() {
        return this.e;
    }

    @Override // s80.a
    public int g() {
        return this.c;
    }

    @Override // s80.a
    public long h() {
        return this.f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003;
        long j = this.e;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.g;
        int i3 = (i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        String str = this.h;
        int iHashCode2 = (i3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        jg1 jg1Var = this.i;
        return iHashCode2 ^ (jg1Var != null ? jg1Var.hashCode() : 0);
    }

    @Override // s80.a
    public long i() {
        return this.g;
    }

    @Override // s80.a
    public String j() {
        return this.h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.a + ", processName=" + this.b + ", reasonCode=" + this.c + ", importance=" + this.d + ", pss=" + this.e + ", rss=" + this.f + ", timestamp=" + this.g + ", traceFile=" + this.h + ", buildIdMappingForArch=" + this.i + "}";
    }
}
