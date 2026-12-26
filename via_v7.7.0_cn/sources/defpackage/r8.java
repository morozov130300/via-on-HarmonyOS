package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class r8 extends s80.e.c {
    public final int a;
    public final String b;
    public final int c;
    public final long d;
    public final long e;
    public final boolean f;
    public final int g;
    public final String h;
    public final String i;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends s80.e.c.a {
        public Integer a;
        public String b;
        public Integer c;
        public Long d;
        public Long e;
        public Boolean f;
        public Integer g;
        public String h;
        public String i;

        @Override // s80.e.c.a
        public s80.e.c a() {
            String strConcat = this.a == null ? " arch" : "";
            if (this.b == null) {
                strConcat = strConcat.concat(" model");
            }
            if (this.c == null) {
                strConcat = strConcat.concat(" cores");
            }
            if (this.d == null) {
                strConcat = strConcat.concat(" ram");
            }
            if (this.e == null) {
                strConcat = strConcat.concat(" diskSpace");
            }
            if (this.f == null) {
                strConcat = strConcat.concat(" simulator");
            }
            if (this.g == null) {
                strConcat = strConcat.concat(" state");
            }
            if (this.h == null) {
                strConcat = strConcat.concat(" manufacturer");
            }
            if (this.i == null) {
                strConcat = strConcat.concat(" modelClass");
            }
            if (strConcat.isEmpty()) {
                return new r8(this.a.intValue(), this.b, this.c.intValue(), this.d.longValue(), this.e.longValue(), this.f.booleanValue(), this.g.intValue(), this.h, this.i);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // s80.e.c.a
        public s80.e.c.a b(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }

        @Override // s80.e.c.a
        public s80.e.c.a c(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // s80.e.c.a
        public s80.e.c.a d(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        @Override // s80.e.c.a
        public s80.e.c.a e(String str) {
            if (str != null) {
                this.h = str;
                return this;
            }
            di2.a("Null manufacturer");
            return null;
        }

        @Override // s80.e.c.a
        public s80.e.c.a f(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            di2.a("Null model");
            return null;
        }

        @Override // s80.e.c.a
        public s80.e.c.a g(String str) {
            if (str != null) {
                this.i = str;
                return this;
            }
            di2.a("Null modelClass");
            return null;
        }

        @Override // s80.e.c.a
        public s80.e.c.a h(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // s80.e.c.a
        public s80.e.c.a i(boolean z) {
            this.f = Boolean.valueOf(z);
            return this;
        }

        @Override // s80.e.c.a
        public s80.e.c.a j(int i) {
            this.g = Integer.valueOf(i);
            return this;
        }
    }

    public r8(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = j;
        this.e = j2;
        this.f = z;
        this.g = i3;
        this.h = str2;
        this.i = str3;
    }

    @Override // s80.e.c
    public int b() {
        return this.a;
    }

    @Override // s80.e.c
    public int c() {
        return this.c;
    }

    @Override // s80.e.c
    public long d() {
        return this.e;
    }

    @Override // s80.e.c
    public String e() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s80.e.c) {
            s80.e.c cVar = (s80.e.c) obj;
            if (this.a == cVar.b() && this.b.equals(cVar.f()) && this.c == cVar.c() && this.d == cVar.h() && this.e == cVar.d() && this.f == cVar.j() && this.g == cVar.i() && this.h.equals(cVar.e()) && this.i.equals(cVar.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // s80.e.c
    public String f() {
        return this.b;
    }

    @Override // s80.e.c
    public String g() {
        return this.i;
    }

    @Override // s80.e.c
    public long h() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003;
        long j = this.d;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return ((((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode();
    }

    @Override // s80.e.c
    public int i() {
        return this.g;
    }

    @Override // s80.e.c
    public boolean j() {
        return this.f;
    }

    public String toString() {
        return "Device{arch=" + this.a + ", model=" + this.b + ", cores=" + this.c + ", ram=" + this.d + ", diskSpace=" + this.e + ", simulator=" + this.f + ", state=" + this.g + ", manufacturer=" + this.h + ", modelClass=" + this.i + "}";
    }
}
