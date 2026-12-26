package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ur2 {
    public int a;

    public ur2(int i) {
        this.a = i;
    }

    public int a() {
        return (this.a >> 7) & 127;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.a & 127;
    }

    public int d() {
        return (this.a >> 14) & 127;
    }

    public int e() {
        return (this.a >> 21) & 7;
    }

    public void f(int i) {
        if (i > 127) {
            py1.a("value can not greater than 0x7f");
        } else {
            this.a = (i << 7) | (this.a & (-16257));
        }
    }

    public void g(int i) {
        this.a = i;
    }

    public void h(int i) {
        if (i <= 127) {
            this.a = i | (this.a & (-128));
        } else {
            py1.a("value can not greater than 0x7f");
        }
    }

    public void i(int i) {
        if (i > 127) {
            py1.a("value can not greater than 0x7f");
        } else {
            this.a = (i << 14) | (this.a & (-2080769));
        }
    }

    public void j(int i) {
        if (i > 7) {
            py1.a("value can not greater than 0x7");
        } else {
            this.a = (i << 21) | (this.a & (-14680065));
        }
    }

    public void k(boolean z) {
        int i = this.a;
        if (z) {
            this.a = 16777216 | i;
        } else {
            this.a = (-16777217) & i;
        }
    }

    public boolean l() {
        return ((this.a >> 24) & 1) == 1;
    }

    public String toString() {
        return "LogoDesignInfo{opacity=" + a() + ", radius=" + c() + ", strokeOpacity=" + d() + ", strokeWidth=" + e() + ", usingLine=" + l() + ", flag=0x" + Integer.toHexString(this.a) + '}';
    }
}
