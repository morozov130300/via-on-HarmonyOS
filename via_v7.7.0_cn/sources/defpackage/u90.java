package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class u90 {
    public int a;

    public u90(int i) {
        this.a = i;
    }

    public int a() {
        return (this.a >> 2) & 127;
    }

    public int b() {
        return this.a;
    }

    public boolean c() {
        return (this.a & 1) == 1;
    }

    public boolean d() {
        return (this.a & 512) != 0;
    }

    public boolean e() {
        return ((this.a >> 1) & 1) == 1;
    }

    public void f(boolean z) {
        int i = this.a;
        if (z) {
            this.a = i | 1;
        } else {
            this.a = i & (-2);
        }
    }

    public void g(int i) {
        this.a = i;
    }

    public void h(boolean z) {
        int i = this.a;
        if (z) {
            this.a = i | 512;
        } else {
            this.a = i & (-513);
        }
    }

    public void i(boolean z) {
        int i = this.a;
        if (z) {
            this.a = i | 2;
        } else {
            this.a = i & (-3);
        }
    }

    public String toString() {
        return "LogoDesignInfo{blur=" + c() + ", isSearchPartHidden=" + e() + ", backgroundOpacity=" + a() + ", flag=0x" + Integer.toHexString(this.a) + '}';
    }
}
