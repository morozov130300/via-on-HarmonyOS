package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class iz0 {
    public int a;

    public iz0(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return (this.a >> 7) & 127;
    }

    public int c() {
        return (this.a >> 14) & 127;
    }

    public int d() {
        return this.a & 127;
    }

    public boolean e() {
        return ((this.a >> 22) & 1) == 1;
    }

    public boolean f() {
        return ((this.a >> 21) & 1) == 1;
    }

    public void g(int i) {
        this.a = i;
    }

    public void h(int i) {
        if (i > 127) {
            py1.a("value can not greater than 0x7f");
        } else {
            this.a = (i << 7) | (this.a & (-16257));
        }
    }

    public void i(boolean z) {
        int i = this.a;
        if (z) {
            this.a = 4194304 | i;
        } else {
            this.a = (-4194305) & i;
        }
    }

    public void j(boolean z) {
        int i = this.a;
        if (z) {
            this.a = 2097152 | i;
        } else {
            this.a = (-2097153) & i;
        }
    }

    public void k(int i) {
        if (i > 127) {
            py1.a("value can not greater than 0x7f");
        } else {
            this.a = (i << 14) | (this.a & (-2080769));
        }
    }

    public void l(int i) {
        if (i <= 127) {
            this.a = i | (this.a & (-128));
        } else {
            py1.a("value can not greater than 0x7f");
        }
    }

    public String toString() {
        return "FavoritesDesignInfo{width=" + d() + ", height=" + b() + ", radius=" + c() + ", isIconDisabled=" + f() + ", flag=0x" + Integer.toHexString(this.a) + '}';
    }
}
