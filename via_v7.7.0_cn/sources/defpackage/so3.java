package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class so3 extends j01 {
    public boolean b;

    public so3(int i) {
        super(i);
    }

    public boolean A() {
        return !b(268435456);
    }

    public boolean B() {
        return b(536870912);
    }

    public boolean C() {
        return b(4096);
    }

    public boolean D() {
        if (r() && x()) {
            return true;
        }
        return !r() && q();
    }

    public void E(boolean z) {
        c(1, z);
    }

    public void F(boolean z) {
        c(32768, z);
    }

    public void G(boolean z) {
        c(8388608, z);
    }

    public void H(int i) {
        if (i == 0 || i == 1 || i == 2) {
            c(131072, i == 2);
            c(262144, false);
        } else {
            if (i != 3) {
                return;
            }
            c(131072, false);
            c(262144, true);
        }
    }

    public void I(boolean z) {
        c(8192, z);
    }

    public void J(boolean z) {
        c(134217728, !z);
    }

    public void K(boolean z) {
        c(2048, z);
    }

    public void L(boolean z) {
        c(128, z);
    }

    public void M(boolean z) {
        c(524288, z);
    }

    public void N(boolean z) {
        c(1024, z);
    }

    public void O(boolean z) {
        c(512, z);
    }

    public void P(boolean z) {
        c(16, z);
    }

    public void Q(boolean z) {
        c(32, z);
    }

    public void R(boolean z) {
        c(64, z);
    }

    public void S(boolean z) {
        c(8, z);
    }

    public void T(boolean z) {
        c(2, z);
    }

    public void U(boolean z) {
        c(16777216, z);
    }

    public void V(boolean z) {
        c(4194304, z);
    }

    public void W(boolean z) {
        this.b = z;
    }

    public void X(int i) {
        if (i == 0 || i == 1 || i == 2) {
            c(33554432, i == 2);
            c(67108864, false);
        } else {
            if (i != 3) {
                return;
            }
            c(33554432, false);
            c(67108864, true);
        }
    }

    public void Y(boolean z) {
        c(1048576, z);
    }

    public void Z(boolean z) {
        c(65536, z);
    }

    public void a0(boolean z) {
        c(16384, z);
    }

    public void b0(boolean z) {
        c(268435456, !z);
    }

    public void c0(boolean z) {
        c(536870912, z);
    }

    public void d0(boolean z) {
        c(4096, z);
    }

    public int e() {
        if (b(262144)) {
            return 3;
        }
        return b(131072) ? 2 : 1;
    }

    public int f() {
        if (b(67108864)) {
            return 3;
        }
        return b(33554432) ? 2 : 1;
    }

    public boolean g() {
        return b(1);
    }

    public boolean h() {
        return b(32768);
    }

    public boolean i() {
        return b(8388608);
    }

    public boolean j() {
        return b(8192);
    }

    public boolean k() {
        return !b(134217728);
    }

    public boolean l() {
        return b(2048);
    }

    public boolean m() {
        return b(128);
    }

    public boolean n() {
        return b(524288);
    }

    public boolean o() {
        return b(1024);
    }

    public boolean p() {
        return b(512);
    }

    public boolean q() {
        return b(16);
    }

    public boolean r() {
        return b(32);
    }

    public boolean s() {
        return b(64);
    }

    public boolean t() {
        return b(8);
    }

    public boolean u() {
        return b(2);
    }

    public boolean v() {
        return b(16777216);
    }

    public boolean w() {
        return b(4194304);
    }

    public boolean x() {
        return this.b;
    }

    public boolean y() {
        return b(65536);
    }

    public boolean z() {
        return b(16384);
    }
}
