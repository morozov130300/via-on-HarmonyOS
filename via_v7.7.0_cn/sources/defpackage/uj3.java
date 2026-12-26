package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class uj3 {
    public static final Set k = Collections.unmodifiableSet(new HashSet(Arrays.asList("Desktop", "Automotive", "Mobile", "Tablet", "XR", "EInk", "Watch")));
    public final List a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public boolean g;
    public int h;
    public boolean i;
    public final List j;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public final String a;
        public final String b;
        public final String c;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class a {
            public String a;
            public String b;
            public String c;

            public b a() {
                String str;
                String str2;
                String str3 = this.a;
                if (str3 != null && !str3.trim().isEmpty() && (str = this.b) != null && !str.trim().isEmpty() && (str2 = this.c) != null && !str2.trim().isEmpty()) {
                    return new b(this.a, this.b, this.c);
                }
                xu.a("Brand name, major version and full version should not be null or blank.");
                return null;
            }

            public a b(String str) {
                if (str.trim().isEmpty()) {
                    py1.a("Brand should not be blank.");
                    return null;
                }
                this.a = str;
                return this;
            }

            public a c(String str) {
                if (str.trim().isEmpty()) {
                    py1.a("FullVersion should not be blank.");
                    return null;
                }
                this.c = str;
                return this;
            }

            public a d(String str) {
                if (str.trim().isEmpty()) {
                    py1.a("MajorVersion should not be blank.");
                    return null;
                }
                this.b = str;
                return this;
            }
        }

        public b(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.c;
        }

        public String c() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Objects.equals(this.a, bVar.a) && Objects.equals(this.b, bVar.b) && Objects.equals(this.c, bVar.c);
        }

        public int hashCode() {
            return Objects.hash(this.a, this.b, this.c);
        }

        public String toString() {
            return this.a + "," + this.b + "," + this.c;
        }
    }

    public uj3(List list, String str, String str2, String str3, String str4, String str5, boolean z, int i, boolean z2, List list2) {
        this.a = list;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = z;
        this.h = i;
        this.i = z2;
        this.j = list2;
    }

    public String b() {
        return this.e;
    }

    public int c() {
        return this.h;
    }

    public List d() {
        return this.a;
    }

    public List e() {
        return this.j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uj3)) {
            return false;
        }
        uj3 uj3Var = (uj3) obj;
        return this.g == uj3Var.g && this.h == uj3Var.h && this.i == uj3Var.i && Objects.equals(this.a, uj3Var.a) && Objects.equals(this.b, uj3Var.b) && Objects.equals(this.c, uj3Var.c) && Objects.equals(this.d, uj3Var.d) && Objects.equals(this.e, uj3Var.e) && Objects.equals(this.f, uj3Var.f) && Objects.equals(this.j, uj3Var.j);
    }

    public String f() {
        return this.b;
    }

    public String g() {
        return this.f;
    }

    public String h() {
        return this.c;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, Boolean.valueOf(this.g), Integer.valueOf(this.h), Boolean.valueOf(this.i), this.j);
    }

    public String i() {
        return this.d;
    }

    public boolean j() {
        return this.g;
    }

    public boolean k() {
        return this.i;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c {
        public List a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public boolean g;
        public int h;
        public boolean i;
        public List j;

        public c(uj3 uj3Var) {
            this.a = new ArrayList();
            this.g = true;
            this.h = 0;
            this.i = false;
            this.j = new ArrayList();
            this.a = uj3Var.d();
            this.b = uj3Var.f();
            this.c = uj3Var.h();
            this.d = uj3Var.i();
            this.e = uj3Var.b();
            this.f = uj3Var.g();
            this.g = uj3Var.j();
            this.h = uj3Var.c();
            this.i = uj3Var.k();
            this.j = uj3Var.e();
        }

        public uj3 a() {
            return new uj3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
        }

        public c b(String str) {
            this.e = str;
            return this;
        }

        public c c(int i) {
            this.h = i;
            return this;
        }

        public c d(List list) {
            this.a = list;
            return this;
        }

        public c e(List list) {
            if (!op3.d0.d()) {
                throw op3.a();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!uj3.k.contains(str)) {
                    gh3.a("Invalid form factor: ", str);
                    return null;
                }
            }
            this.j = list;
            return this;
        }

        public c f(String str) {
            if (str == null) {
                this.b = null;
                return this;
            }
            if (str.trim().isEmpty()) {
                py1.a("Full version should not be blank.");
                return null;
            }
            this.b = str;
            return this;
        }

        public c g(boolean z) {
            this.g = z;
            return this;
        }

        public c h(String str) {
            this.f = str;
            return this;
        }

        public c i(String str) {
            if (str == null) {
                this.c = null;
                return this;
            }
            if (str.trim().isEmpty()) {
                py1.a("Platform should not be blank.");
                return null;
            }
            this.c = str;
            return this;
        }

        public c j(String str) {
            this.d = str;
            return this;
        }

        public c k(boolean z) {
            this.i = z;
            return this;
        }

        public c() {
            this.a = new ArrayList();
            this.g = true;
            this.h = 0;
            this.i = false;
            this.j = new ArrayList();
        }
    }
}
