package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class g9 extends rw0 {
    public final String a;
    public final Integer b;
    public final vv0 c;
    public final long d;
    public final long e;
    public final Map f;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends rw0.a {
        public String a;
        public Integer b;
        public vv0 c;
        public Long d;
        public Long e;
        public Map f;

        @Override // rw0.a
        public rw0 d() {
            String strConcat = this.a == null ? " transportName" : "";
            if (this.c == null) {
                strConcat = strConcat.concat(" encodedPayload");
            }
            if (this.d == null) {
                strConcat = strConcat.concat(" eventMillis");
            }
            if (this.e == null) {
                strConcat = strConcat.concat(" uptimeMillis");
            }
            if (this.f == null) {
                strConcat = strConcat.concat(" autoMetadata");
            }
            if (strConcat.isEmpty()) {
                return new g9(this.a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f);
            }
            xu.a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // rw0.a
        public Map e() {
            Map map = this.f;
            if (map != null) {
                return map;
            }
            xu.a("Property \"autoMetadata\" has not been set");
            return null;
        }

        @Override // rw0.a
        public rw0.a f(Map map) {
            if (map != null) {
                this.f = map;
                return this;
            }
            di2.a("Null autoMetadata");
            return null;
        }

        @Override // rw0.a
        public rw0.a g(Integer num) {
            this.b = num;
            return this;
        }

        @Override // rw0.a
        public rw0.a h(vv0 vv0Var) {
            if (vv0Var != null) {
                this.c = vv0Var;
                return this;
            }
            di2.a("Null encodedPayload");
            return null;
        }

        @Override // rw0.a
        public rw0.a i(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // rw0.a
        public rw0.a j(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            di2.a("Null transportName");
            return null;
        }

        @Override // rw0.a
        public rw0.a k(long j) {
            this.e = Long.valueOf(j);
            return this;
        }
    }

    public g9(String str, Integer num, vv0 vv0Var, long j, long j2, Map map) {
        this.a = str;
        this.b = num;
        this.c = vv0Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    @Override // defpackage.rw0
    public Map c() {
        return this.f;
    }

    @Override // defpackage.rw0
    public Integer d() {
        return this.b;
    }

    @Override // defpackage.rw0
    public vv0 e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof rw0) {
            rw0 rw0Var = (rw0) obj;
            if (this.a.equals(rw0Var.j()) && ((num = this.b) != null ? num.equals(rw0Var.d()) : rw0Var.d() == null) && this.c.equals(rw0Var.e()) && this.d == rw0Var.f() && this.e == rw0Var.k() && this.f.equals(rw0Var.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.rw0
    public long f() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode();
    }

    @Override // defpackage.rw0
    public String j() {
        return this.a;
    }

    @Override // defpackage.rw0
    public long k() {
        return this.e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}
