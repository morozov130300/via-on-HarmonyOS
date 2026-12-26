package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class lw2 {
    public int a;
    public final int[] b = new int[10];

    public void a() {
        this.a = 0;
        Arrays.fill(this.b, 0);
    }

    public int b(int i) {
        return this.b[i];
    }

    public int c() {
        if ((this.a & 2) != 0) {
            return this.b[1];
        }
        return -1;
    }

    public int d() {
        if ((this.a & 128) != 0) {
            return this.b[7];
        }
        return 65535;
    }

    public int e(int i) {
        return (this.a & 16) != 0 ? this.b[4] : i;
    }

    public int f(int i) {
        return (this.a & 32) != 0 ? this.b[5] : i;
    }

    public boolean g(int i) {
        return ((1 << i) & this.a) != 0;
    }

    public void h(lw2 lw2Var) {
        for (int i = 0; i < 10; i++) {
            if (lw2Var.g(i)) {
                i(i, lw2Var.b(i));
            }
        }
    }

    public lw2 i(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                this.a = (1 << i) | this.a;
                iArr[i] = i2;
            }
        }
        return this;
    }

    public int j() {
        return Integer.bitCount(this.a);
    }
}
