package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vc implements Cloneable {
    public int c;
    public int e;
    public int m;
    public int[] n;

    public vc(int i, int i2) {
        if (i < 1 || i2 < 1) {
            py1.a("Both dimensions must be greater than 0");
            throw null;
        }
        this.c = i;
        this.e = i2;
        int i3 = (i + 31) / 32;
        this.m = i3;
        this.n = new int[i3 * i2];
    }

    public final String c(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.e * (this.c + 1));
        for (int i = 0; i < this.e; i++) {
            for (int i2 = 0; i2 < this.c; i2++) {
                sb.append(i(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof vc)) {
            return false;
        }
        vc vcVar = (vc) obj;
        return this.c == vcVar.c && this.e == vcVar.e && this.m == vcVar.m && Arrays.equals(this.n, vcVar.n);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public vc clone() {
        return new vc(this.c, this.e, this.m, (int[]) this.n.clone());
    }

    public void g() {
        int length = this.n.length;
        for (int i = 0; i < length; i++) {
            int[] iArr = this.n;
            iArr[i] = ~iArr[i];
        }
    }

    public void h(int i, int i2) {
        int i3 = (i2 * this.m) + (i / 32);
        int[] iArr = this.n;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    public int hashCode() {
        int i = this.c;
        return (((((((i * 31) + i) * 31) + this.e) * 31) + this.m) * 31) + Arrays.hashCode(this.n);
    }

    public boolean i(int i, int i2) {
        return ((this.n[(i2 * this.m) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    public int[] j() {
        int length = this.n.length - 1;
        while (length >= 0 && this.n[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i = this.m;
        int i2 = length / i;
        int i3 = (length % i) * 32;
        int i4 = 31;
        while ((this.n[length] >>> i4) == 0) {
            i4--;
        }
        return new int[]{i3 + i4, i2};
    }

    public int k() {
        return this.e;
    }

    public int[] l() {
        int[] iArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            iArr = this.n;
            if (i2 >= iArr.length || iArr[i2] != 0) {
                break;
            }
            i2++;
        }
        if (i2 == iArr.length) {
            return null;
        }
        int i3 = this.m;
        int i4 = i2 / i3;
        int i5 = (i2 % i3) * 32;
        while ((iArr[i2] << (31 - i)) == 0) {
            i++;
        }
        return new int[]{i5 + i, i4};
    }

    public int m() {
        return this.c;
    }

    public void n(int i, int i2) {
        int i3 = (i2 * this.m) + (i / 32);
        int[] iArr = this.n;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public void o(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            py1.a("Left and top must be nonnegative");
            return;
        }
        if (i4 < 1 || i3 < 1) {
            py1.a("Height and width must be at least 1");
            return;
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.e || i5 > this.c) {
            py1.a("The region must fit inside the matrix");
            return;
        }
        while (i2 < i6) {
            int i7 = this.m * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.n;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    public String p(String str, String str2) {
        return c(str, str2, "\n");
    }

    public String toString() {
        return p("X ", "  ");
    }

    public vc(int i) {
        this(i, i);
    }

    public vc(int i, int i2, int i3, int[] iArr) {
        this.c = i;
        this.e = i2;
        this.m = i3;
        this.n = iArr;
    }
}
