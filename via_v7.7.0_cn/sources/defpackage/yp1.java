package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yp1 {
    public int a;

    public yp1(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return (this.a >> 21) & 63;
    }

    public int c() {
        return (this.a >> 7) & 127;
    }

    public int d() {
        return (this.a >> 14) & 127;
    }

    public int e() {
        return this.a & 127;
    }

    public boolean f() {
        return ((this.a >> 27) & 1) == 1;
    }

    public boolean g() {
        return ((this.a >> 28) & 1) == 1;
    }

    public void h(boolean z) {
        int i = this.a;
        if (z) {
            this.a = 134217728 | i;
        } else {
            this.a = (-134217729) & i;
        }
    }

    public void i(int i) {
        this.a = i;
    }

    public void j(int i) {
        if (i > 63) {
            py1.a("value can not greater than 0x3f");
        } else {
            this.a = (i << 21) | (this.a & (-132120577));
        }
    }

    public void k(int i) {
        if (i > 127) {
            py1.a("value can not greater than 0x7f");
        } else {
            this.a = (i << 7) | (this.a & (-16257));
        }
    }

    public void l(boolean z) {
        int i = this.a;
        if (z) {
            this.a = 268435456 | i;
        } else {
            this.a = (-268435457) & i;
        }
    }

    public void m(int i) {
        if (i > 127) {
            py1.a("value can not greater than 0x7f");
        } else {
            this.a = (i << 14) | (this.a & (-2080769));
        }
    }

    public void n(int i) {
        if (i <= 127) {
            this.a = i | (this.a & (-128));
        } else {
            py1.a("value can not greater than 0x7f");
        }
    }

    public String toString() {
        return "LogoDesignInfo{width=" + e() + ", height=" + c() + ", radius=" + d() + ", fontSize=" + b() + ", isBold=" + f() + ", isItalic=" + g() + ", flag=0x" + Integer.toHexString(this.a) + '}';
    }
}
