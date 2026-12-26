package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class g03 {
    public int a;
    public String b;
    public final j01 c;
    public final j01 d;
    public int e;

    public g03(int i, String str, int i2, int i3) {
        this.a = i;
        this.b = str;
        this.c = new j01(i2);
        this.d = new j01(i3);
    }

    public boolean A() {
        return t(2);
    }

    public void B() {
        F(16);
    }

    public void C() {
        this.a = -1000;
        this.b = null;
        this.e = 0;
        this.c.d(0);
        this.d.d(0);
    }

    public void D() {
        F(1024);
    }

    public void E() {
        F(8);
    }

    public final void F(int i) {
        R(i, false, false);
    }

    public void G() {
        F(131072);
    }

    public void H() {
        F(4);
    }

    public void I() {
        F(2);
    }

    public void J(boolean z) {
        R(16, true, z);
    }

    public void K(int i) {
        if (i == 0) {
            F(24576);
            return;
        }
        if (i == 1 || i == 2) {
            R(16384, false, false);
            R(8192, true, i == 2);
        } else {
            if (i != 3) {
                return;
            }
            R(16384, true, true);
            R(8192, false, false);
        }
    }

    public void L(int i) {
        if (i == 0) {
            F(192);
            return;
        }
        if (i == 1 || i == 2) {
            R(128, false, false);
            R(64, true, i == 2);
        } else {
            if (i != 3) {
                return;
            }
            R(128, true, true);
            R(64, false, false);
        }
    }

    public void M(boolean z) {
        R(1024, true, !z);
    }

    public void N(String str) {
        if (str == null || str.isEmpty()) {
            this.b = null;
        } else {
            this.b = tk3.h(str);
        }
    }

    public void O(boolean z) {
        R(8, true, z);
    }

    public void P(boolean z) {
        R(1, true, z);
    }

    public void Q(int i) {
        this.c.d(i);
    }

    public final void R(int i, boolean z, boolean z2) {
        this.c.c(i, z);
        this.d.c(i, z2);
    }

    public void S(int i) {
        this.d.d(i);
    }

    public void T(boolean z) {
        R(131072, true, z);
    }

    public void U(boolean z) {
        R(4, true, z);
    }

    public void V(boolean z) {
        R(2, true, z);
    }

    public void W(int i) {
        if (i == 0) {
            F(98304);
            return;
        }
        if (i == 1 || i == 2) {
            R(32768, false, false);
            R(65536, true, i == 2);
        } else {
            if (i != 3) {
                return;
            }
            R(32768, true, true);
            R(65536, false, false);
        }
    }

    public void X(int i) {
        if (i == 0) {
            F(6144);
            return;
        }
        if (i == 1 || i == 2) {
            R(4096, false, false);
            R(2048, true, i == 2);
        } else {
            if (i != 3) {
                return;
            }
            R(4096, true, true);
            R(2048, false, false);
        }
    }

    public void Y(int i) {
        if (i == 0) {
            F(768);
            return;
        }
        if (i == 1 || i == 2) {
            R(512, false, false);
            R(256, true, i == 2);
        } else {
            if (i != 3) {
                return;
            }
            R(512, true, true);
            R(256, false, false);
        }
    }

    public void Z(int i) {
        this.e = i;
    }

    public int a() {
        if (u(16384, false)) {
            return 3;
        }
        if (u(8192, false)) {
            return 2;
        }
        return !u(8192, true) ? 1 : 0;
    }

    public void a0(int i) {
        this.a = i;
    }

    public int b() {
        if (u(128, false)) {
            return 3;
        }
        if (u(64, false)) {
            return 2;
        }
        return !u(64, true) ? 1 : 0;
    }

    public String c(String str) {
        String str2 = this.b;
        return (str2 == null || str2.isEmpty()) ? str : this.b;
    }

    public int d() {
        return this.c.a();
    }

    public int e() {
        return this.d.a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            g03 g03Var = (g03) obj;
            if (this.a == g03Var.a && dw1.a(this.b, g03Var.b) && this.c.equals(g03Var.c) && this.d.equals(g03Var.d) && this.e == g03Var.e) {
                return true;
            }
        }
        return false;
    }

    public int f() {
        if (u(32768, false)) {
            return 3;
        }
        if (u(65536, false)) {
            return 2;
        }
        return !u(65536, true) ? 1 : 0;
    }

    public int g() {
        if (u(4096, false)) {
            return 3;
        }
        if (u(2048, false)) {
            return 2;
        }
        return !u(2048, true) ? 1 : 0;
    }

    public int h() {
        if (u(512, false)) {
            return 3;
        }
        if (u(256, false)) {
            return 2;
        }
        return !u(256, true) ? 1 : 0;
    }

    public int hashCode() {
        return dw1.b(Integer.valueOf(this.a), this.b, this.c, this.d);
    }

    public int i(int i) {
        int i2 = this.e;
        return i2 <= 0 ? i : i2;
    }

    public int j() {
        return this.a;
    }

    public boolean k() {
        if (this.a != -1000) {
            return true;
        }
        String str = this.b;
        return !(str == null || str.isEmpty()) || q();
    }

    public boolean l(boolean z) {
        return u(16, z);
    }

    public boolean m() {
        return t(16);
    }

    public boolean n(boolean z) {
        return !u(1024, !z);
    }

    public boolean o() {
        return t(1024);
    }

    public boolean p(boolean z) {
        return u(8, z);
    }

    public boolean q() {
        return t(8);
    }

    public boolean r() {
        String str = this.b;
        return (str == null || str.isEmpty()) && this.a == -1000 && (this.c.a() >> 1) == 0 && (this.d.a() >> 1) == 0 && this.e == 0;
    }

    public boolean s() {
        return u(1, false);
    }

    public final boolean t(int i) {
        return this.c.b(i);
    }

    public String toString() {
        return "SiteConf{userAgentChoice=" + this.a + ", customUserAgent='" + this.b + "', enabledFlags=" + Integer.toHexString(this.c.a()) + ", flags=" + Integer.toHexString(this.d.a()) + '}';
    }

    public final boolean u(int i, boolean z) {
        return this.c.b(i) ? this.d.b(i) : z;
    }

    public boolean v(boolean z) {
        return u(131072, z);
    }

    public boolean w() {
        return t(131072);
    }

    public boolean x(boolean z) {
        return u(4, z);
    }

    public boolean y() {
        return t(4);
    }

    public boolean z(boolean z) {
        return u(2, z);
    }

    public g03() {
        this(-1000, null, 0, 0);
    }
}
