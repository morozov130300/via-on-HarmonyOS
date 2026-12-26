package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ka {
    public int a;

    public ka(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.a & 127;
    }

    public boolean c() {
        return ((this.a >> 7) & 1) == 1;
    }

    public boolean d() {
        return ((this.a >> 8) & 1) == 1;
    }

    public void e(boolean z) {
        int i = this.a;
        if (z) {
            this.a = i | 128;
        } else {
            this.a = i & (-129);
        }
    }

    public void f(int i) {
        this.a = i;
    }

    public void g(boolean z) {
        int i = this.a;
        if (z) {
            this.a = i | 256;
        } else {
            this.a = i & (-257);
        }
    }

    public void h(int i) {
        if (i <= 127) {
            this.a = i | (this.a & (-128));
        } else {
            py1.a("value can not greater than 0x7f");
        }
    }

    public String toString() {
        return "BackgroundDesignInfo{flag=" + Integer.toHexString(this.a) + '}';
    }
}
