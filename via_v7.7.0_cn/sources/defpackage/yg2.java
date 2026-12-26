package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yg2 {
    public final te1 a;
    public final String b;
    public final hb1 c;
    public final zg2 d;
    public final Map e;
    public volatile vv f;

    public yg2(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c.d();
        this.d = aVar.d;
        this.e = fl3.v(aVar.e);
    }

    public zg2 a() {
        return this.d;
    }

    public vv b() {
        vv vvVar = this.f;
        if (vvVar != null) {
            return vvVar;
        }
        vv vvVarK = vv.k(this.c);
        this.f = vvVarK;
        return vvVarK;
    }

    public String c(String str) {
        return this.c.c(str);
    }

    public hb1 d() {
        return this.c;
    }

    public boolean e() {
        return this.a.m();
    }

    public String f() {
        return this.b;
    }

    public a g() {
        return new a(this);
    }

    public te1 h() {
        return this.a;
    }

    public String toString() {
        return "Request{method=" + this.b + ", url=" + this.a + ", tags=" + this.e + '}';
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public te1 a;
        public String b;
        public hb1.a c;
        public zg2 d;
        public Map e;

        public a(yg2 yg2Var) {
            Map map = Collections.EMPTY_MAP;
            this.e = map;
            this.a = yg2Var.a;
            this.b = yg2Var.b;
            this.d = yg2Var.d;
            this.e = yg2Var.e.isEmpty() ? map : new LinkedHashMap(yg2Var.e);
            this.c = yg2Var.c.g();
        }

        public a a(String str, String str2) {
            this.c.a(str, str2);
            return this;
        }

        public yg2 b() {
            if (this.a != null) {
                return new yg2(this);
            }
            xu.a("url == null");
            return null;
        }

        public a c(String str, String str2) {
            this.c.f(str, str2);
            return this;
        }

        public a d(hb1 hb1Var) {
            this.c = hb1Var.g();
            return this;
        }

        public a e(String str, zg2 zg2Var) {
            if (str == null) {
                di2.a("method == null");
                return null;
            }
            if (str.length() == 0) {
                py1.a("method.length() == 0");
                return null;
            }
            if (zg2Var != null && !ne1.a(str)) {
                xg2.a("method ", str, " must not have a request body.");
                return null;
            }
            if (zg2Var == null && ne1.d(str)) {
                xg2.a("method ", str, " must have a request body.");
                return null;
            }
            this.b = str;
            this.d = zg2Var;
            return this;
        }

        public a f(zg2 zg2Var) {
            return e("POST", zg2Var);
        }

        public a g(String str) {
            this.c.e(str);
            return this;
        }

        public a h(te1 te1Var) {
            if (te1Var != null) {
                this.a = te1Var;
                return this;
            }
            di2.a("url == null");
            return null;
        }

        public a i(String str) {
            String strConcat;
            if (str == null) {
                di2.a("url == null");
                return null;
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                strConcat = "http:".concat(str.substring(3));
            } else {
                strConcat = str.regionMatches(true, 0, "wss:", 0, 4) ? "https:".concat(str.substring(4)) : str;
            }
            return h(te1.k(strConcat));
        }

        public a() {
            this.e = Collections.EMPTY_MAP;
            this.b = "GET";
            this.c = new hb1.a();
        }
    }
}
