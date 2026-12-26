package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class w91 {
    public static final w91 h = new w91(4201, 4096, 1);
    public static final w91 i = new w91(1033, 1024, 1);
    public static final w91 j;
    public static final w91 k;
    public static final w91 l;
    public static final w91 m;
    public static final w91 n;
    public static final w91 o;
    public final int[] a;
    public final int[] b;
    public final x91 c;
    public final x91 d;
    public final int e;
    public final int f;
    public final int g;

    static {
        w91 w91Var = new w91(67, 64, 1);
        j = w91Var;
        k = new w91(19, 16, 1);
        l = new w91(285, 256, 0);
        w91 w91Var2 = new w91(301, 256, 1);
        m = w91Var2;
        n = w91Var2;
        o = w91Var;
    }

    public w91(int i2, int i3, int i4) {
        this.f = i2;
        this.e = i3;
        this.g = i4;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.a[i6] = i5;
            i5 *= 2;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.b[this.a[i7]] = i7;
        }
        this.c = new x91(this, new int[]{0});
        this.d = new x91(this, new int[]{1});
    }

    public static int a(int i2, int i3) {
        return i2 ^ i3;
    }

    public x91 b(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        if (i3 == 0) {
            return this.c;
        }
        int[] iArr = new int[i2 + 1];
        iArr[0] = i3;
        return new x91(this, iArr);
    }

    public int c(int i2) {
        return this.a[i2];
    }

    public int d() {
        return this.g;
    }

    public x91 e() {
        return this.d;
    }

    public int f() {
        return this.e;
    }

    public x91 g() {
        return this.c;
    }

    public int h(int i2) {
        if (i2 != 0) {
            return this.a[(this.e - this.b[i2]) - 1];
        }
        throw new ArithmeticException();
    }

    public int i(int i2) {
        if (i2 != 0) {
            return this.b[i2];
        }
        throw new IllegalArgumentException();
    }

    public int j(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.a;
        int[] iArr2 = this.b;
        return iArr[(iArr2[i2] + iArr2[i3]) % (this.e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + ',' + this.e + ')';
    }
}
