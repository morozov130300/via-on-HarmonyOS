package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tc implements Cloneable {
    public static final int[] m = new int[0];
    public int[] c;
    public int e;

    public tc(int i) {
        this.e = i;
        this.c = q(i);
    }

    public static int[] q(int i) {
        return new int[(i + 31) / 32];
    }

    public void c(boolean z) {
        j(this.e + 1);
        if (z) {
            int[] iArr = this.c;
            int i = this.e;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.e++;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof tc)) {
            return false;
        }
        tc tcVar = (tc) obj;
        return this.e == tcVar.e && Arrays.equals(this.c, tcVar.c);
    }

    public void f(tc tcVar) {
        int i = tcVar.e;
        j(this.e + i);
        for (int i2 = 0; i2 < i; i2++) {
            c(tcVar.k(i2));
        }
    }

    public void g(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            py1.a("Num bits must be between 0 and 32");
            return;
        }
        int i3 = this.e;
        j(i3 + i2);
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            if (((1 << i4) & i) != 0) {
                int[] iArr = this.c;
                int i5 = i3 / 32;
                iArr[i5] = iArr[i5] | (1 << (i3 & 31));
            }
            i3++;
        }
        this.e = i3;
    }

    public void h() {
        int length = this.c.length;
        for (int i = 0; i < length; i++) {
            this.c[i] = 0;
        }
    }

    public int hashCode() {
        return (this.e * 31) + Arrays.hashCode(this.c);
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public tc clone() {
        return new tc((int[]) this.c.clone(), this.e);
    }

    public final void j(int i) {
        if (i > this.c.length * 32) {
            int[] iArrQ = q((int) Math.ceil(i / 0.75f));
            int[] iArr = this.c;
            System.arraycopy(iArr, 0, iArrQ, 0, iArr.length);
            this.c = iArrQ;
        }
    }

    public boolean k(int i) {
        return ((1 << (i & 31)) & this.c[i / 32]) != 0;
    }

    public int l(int i) {
        int i2 = this.e;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & this.c[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.c;
            if (i3 == iArr.length) {
                return this.e;
            }
            i4 = iArr[i3];
        }
        return Math.min((i3 * 32) + Integer.numberOfTrailingZeros(i4), this.e);
    }

    public int m(int i) {
        int i2 = this.e;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & (~this.c[i3]);
        while (i4 == 0) {
            i3++;
            int[] iArr = this.c;
            if (i3 == iArr.length) {
                return this.e;
            }
            i4 = ~iArr[i3];
        }
        return Math.min((i3 * 32) + Integer.numberOfTrailingZeros(i4), this.e);
    }

    public int n() {
        return this.e;
    }

    public int o() {
        return (this.e + 7) / 8;
    }

    public boolean p(int i, int i2, boolean z) {
        if (i2 < i || i < 0 || i2 > this.e) {
            throw new IllegalArgumentException();
        }
        if (i2 == i) {
            return true;
        }
        int i3 = i2 - 1;
        int i4 = i / 32;
        int i5 = i3 / 32;
        int i6 = i4;
        while (i6 <= i5) {
            int i7 = (2 << (i6 >= i5 ? 31 & i3 : 31)) - (1 << (i6 > i4 ? 0 : i & 31));
            int i8 = this.c[i6] & i7;
            if (!z) {
                i7 = 0;
            }
            if (i8 != i7) {
                return false;
            }
            i6++;
        }
        return true;
    }

    public void r() {
        int[] iArr = new int[this.c.length];
        int i = (this.e - 1) / 32;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i - i3] = Integer.reverse(this.c[i3]);
        }
        int i4 = this.e;
        int i5 = i2 * 32;
        if (i4 != i5) {
            int i6 = i5 - i4;
            int i7 = iArr[0] >>> i6;
            for (int i8 = 1; i8 < i2; i8++) {
                int i9 = iArr[i8];
                iArr[i8 - 1] = i7 | (i9 << (32 - i6));
                i7 = i9 >>> i6;
            }
            iArr[i] = i7;
        }
        this.c = iArr;
    }

    public void s(int i) {
        int[] iArr = this.c;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    public void t(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < 8; i6++) {
                if (k(i)) {
                    i5 |= 1 << (7 - i6);
                }
                i++;
            }
            bArr[i2 + i4] = (byte) i5;
        }
    }

    public String toString() {
        int i = this.e;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.e; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(k(i2) ? 'X' : '.');
        }
        return sb.toString();
    }

    public void u(tc tcVar) {
        if (this.e != tcVar.e) {
            py1.a("Sizes don't match");
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr = this.c;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = iArr[i] ^ tcVar.c[i];
            i++;
        }
    }

    public tc() {
        this.e = 0;
        this.c = m;
    }

    public tc(int[] iArr, int i) {
        this.c = iArr;
        this.e = i;
    }
}
