package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xh3 extends j01 {
    public static xh3 b;

    public xh3(int i) {
        super(i);
    }

    public static xh3 e() {
        xh3 xh3Var = b;
        if (xh3Var != null) {
            return xh3Var;
        }
        xh3 xh3Var2 = new xh3(0);
        b = xh3Var2;
        return xh3Var2;
    }

    public boolean f() {
        return b(4);
    }

    public boolean g() {
        return b(1);
    }

    public boolean h() {
        return b(256);
    }

    public boolean i() {
        return b(128);
    }

    public xh3 j(boolean z) {
        return m(z).l(z);
    }

    public xh3 k(boolean z) {
        return o(z).n(z);
    }

    public xh3 l(boolean z) {
        c(4, z);
        return this;
    }

    public xh3 m(boolean z) {
        c(1, z);
        return this;
    }

    public xh3 n(boolean z) {
        c(256, z);
        return this;
    }

    public xh3 o(boolean z) {
        c(128, z);
        return this;
    }
}
