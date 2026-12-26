package defpackage;

import java.util.Arrays;
import kotlin.text.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ix {
    public static final ix a = new ix();

    public static /* synthetic */ boolean g(ix ixVar, int i, int i2, int[] iArr, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            iArr = null;
        }
        return ixVar.f(i, i2, iArr);
    }

    public static /* synthetic */ boolean i(ix ixVar, String str, int i, int[] iArr, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            iArr = null;
        }
        return ixVar.h(str, i, iArr);
    }

    public final boolean a(String str, int i, int[] iArr) {
        if (str != null && str.length() != 0 && (i != 0 || (iArr != null && iArr.length != 0))) {
            int[] iArrC = c(i, iArr);
            int i2 = 0;
            while (i2 < str.length()) {
                char cCharAt = str.charAt(i2);
                int i3 = i;
                if (g(this, cCharAt, i3, null, 4, null)) {
                    return true;
                }
                if (iArrC != null && c7.n(iArrC, cCharAt)) {
                    return true;
                }
                i2++;
                i = i3;
            }
        }
        return false;
    }

    public final boolean b(String str, int[] iArr) {
        return a(str, 0, iArr);
    }

    public final int[] c(int i, int[] iArr) {
        if (iArr == null || iArr.length == 0 || i == 0) {
            return iArr;
        }
        int[] iArr2 = new int[iArr.length];
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            int i5 = i;
            if (!g(this, i4, i5, null, 4, null)) {
                iArr2[i3] = i4;
                i3++;
            }
            i2++;
            i = i5;
        }
        if (i3 <= 0) {
            return null;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr2, i3);
        if (i3 > 1) {
            b7.k(iArrCopyOf);
        }
        return iArrCopyOf;
    }

    public final int d(String str, int i) {
        if (str != null && str.length() > i) {
            int length = str.length();
            while (i < length) {
                if (e(str.charAt(i))) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public final boolean e(char c) {
        return c == ' ' || c == '\n' || c == '\t' || c == 160 || a.d(c);
    }

    public final boolean f(int i, int i2, int[] iArr) {
        if (i2 != 0) {
            if ((i2 & 1) != 0 && i >= 65 && i <= 90) {
                return true;
            }
            if ((i2 & 2) != 0 && i >= 97 && i <= 122) {
                return true;
            }
            if ((i2 & 4) != 0 && i >= 48 && i <= 57) {
                return true;
            }
            if ((i2 & 8) != 0 && ((i >= 48 && i <= 57) || ((i >= 97 && i <= 102) || (i >= 65 && i <= 70)))) {
                return true;
            }
        }
        if (iArr != null) {
            if (!(iArr.length == 0) && c7.n(iArr, i)) {
                return true;
            }
        }
        return false;
    }

    public final boolean h(String str, int i, int[] iArr) {
        if (str == null || str.length() <= 0 || (i == 0 && (iArr == null || iArr.length == 0))) {
            return false;
        }
        int[] iArrC = c(i, iArr);
        int i2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            int i3 = i;
            if (!g(this, cCharAt, i3, null, 4, null) && (iArrC == null || !c7.n(iArrC, cCharAt))) {
                return false;
            }
            i2++;
            i = i3;
        }
        return true;
    }
}
