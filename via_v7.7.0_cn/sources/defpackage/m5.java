package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class m5 extends j01 {
    public static final int b;

    static {
        b = ((gx.d() || m6.f()) ? 1024 : 0) | 226 | ((gx.g() || gx.f()) ? 32768 : 0);
    }

    public m5(int i) {
        super(i);
    }

    public void A(boolean z) {
        c(2, z);
    }

    public void B(boolean z) {
        c(262144, !z);
    }

    public void C(boolean z) {
        c(2048, !z);
    }

    public void D(boolean z) {
        c(1, z);
    }

    public void E(boolean z) {
        c(524288, !z);
    }

    public void F(boolean z) {
        c(16, z);
    }

    public void G(boolean z) {
        c(8192, z);
    }

    public void H(boolean z) {
        c(16384, z);
    }

    public void I(boolean z) {
        c(131072, !z);
    }

    public void J(boolean z) {
        c(32768, !z);
    }

    public void K(boolean z) {
        c(512, z);
    }

    public void L(boolean z) {
        c(256, z);
    }

    public void M(boolean z) {
        c(128, z);
    }

    public void N(boolean z) {
        c(8, z);
    }

    public boolean e() {
        return b(1024);
    }

    public boolean f() {
        return b(4);
    }

    public boolean g() {
        return b(32);
    }

    public boolean h() {
        return b(64);
    }

    public boolean i() {
        return b(2);
    }

    public boolean j() {
        return !b(262144);
    }

    public boolean k() {
        return !b(2048);
    }

    public boolean l() {
        return b(1);
    }

    public boolean m() {
        return !b(524288);
    }

    public boolean n() {
        return b(16);
    }

    public boolean o() {
        return b(8192);
    }

    public boolean p() {
        return b(16384);
    }

    public boolean q() {
        return !b(131072);
    }

    public boolean r() {
        return !b(32768);
    }

    public boolean s() {
        return b(512);
    }

    public boolean t() {
        return b(256);
    }

    public boolean u() {
        return b(128);
    }

    public boolean v() {
        return b(8);
    }

    public void w(boolean z) {
        c(1024, z);
    }

    public void x(boolean z) {
        c(4, z);
    }

    public void y(boolean z) {
        c(32, z);
    }

    public void z(boolean z) {
        c(64, z);
    }
}
