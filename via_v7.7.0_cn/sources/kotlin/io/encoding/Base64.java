package kotlin.io.encoding;

import defpackage.eb;
import defpackage.fb;
import defpackage.hb;
import defpackage.iw0;
import defpackage.kx;
import defpackage.py1;
import defpackage.t;
import defpackage.wu;
import defpackage.xe0;
import defpackage.xu;
import defpackage.zu;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class Base64 {
    public static final a d = new a(null);
    public static final byte[] e = {13, 10};
    public static final Base64 f;
    public static final Base64 g;
    public final boolean a;
    public final boolean b;
    public final PaddingOption c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum PaddingOption {
        PRESENT,
        ABSENT,
        PRESENT_OPTIONAL,
        ABSENT_OPTIONAL;

        public static final /* synthetic */ iw0 e = kotlin.enums.a.a(a());

        public static iw0 getEntries() {
            return e;
        }
    }

    static {
        PaddingOption paddingOption = PaddingOption.PRESENT;
        f = new Base64(true, false, paddingOption);
        g = new Base64(false, true, paddingOption);
    }

    public Base64(boolean z, boolean z2, PaddingOption paddingOption) {
        this.a = z;
        this.b = z2;
        this.c = paddingOption;
        if (z && z2) {
            py1.a("Failed requirement.");
            throw null;
        }
    }

    public static /* synthetic */ byte[] g(Base64 base64, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        return base64.e(charSequence, i, i2);
    }

    public static /* synthetic */ byte[] h(Base64 base64, byte[] bArr, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return base64.f(bArr, i, i2);
    }

    public static /* synthetic */ String l(Base64 base64, byte[] bArr, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encode");
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return base64.k(bArr, i, i2);
    }

    public final byte[] a(CharSequence charSequence, int i, int i2) {
        charSequence.getClass();
        d(charSequence.length(), i, i2);
        byte[] bArr = new byte[i2 - i];
        int i3 = 0;
        while (i < i2) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt <= 255) {
                bArr[i3] = (byte) cCharAt;
                i3++;
            } else {
                bArr[i3] = 63;
                i3++;
            }
            i++;
        }
        return bArr;
    }

    public final void b(int i, int i2, int i3) {
        if (i2 < 0 || i2 > i) {
            fb.a("destination offset: ", i2, ", destination size: ", i);
            return;
        }
        int i4 = i2 + i3;
        if (i4 < 0 || i4 > i) {
            eb.a("The destination array does not have enough capacity, destination offset: ", i2, ", destination size: ", i, ", capacity needed: ", i3);
        }
    }

    public final void c(int i) {
        if (this.c != PaddingOption.ABSENT) {
            return;
        }
        wu.a("The padding option is set to ABSENT, but the input has a pad character at index ", i);
    }

    public final void d(int i, int i2, int i3) {
        t.Companion.a(i2, i3, i);
    }

    public final byte[] e(CharSequence charSequence, int i, int i2) {
        byte[] bArrA;
        charSequence.getClass();
        if (charSequence instanceof String) {
            String str = (String) charSequence;
            d(str.length(), i, i2);
            bArrA = str.substring(i, i2).getBytes(kx.g);
            bArrA.getClass();
        } else {
            bArrA = a(charSequence, i, i2);
        }
        return h(this, bArrA, 0, 0, 6, null);
    }

    public final byte[] f(byte[] bArr, int i, int i2) {
        bArr.getClass();
        d(bArr.length, i, i2);
        int iJ = j(bArr, i, i2);
        byte[] bArr2 = new byte[iJ];
        if (i(bArr, bArr2, 0, i, i2) == iJ) {
            return bArr2;
        }
        xu.a("Check failed.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1 A[SYNTHETIC] */
    public final int i(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr = this.a ? hb.d : hb.b;
        int i10 = i;
        int iP = i2;
        int i11 = -8;
        int i12 = 0;
        while (true) {
            if (iP >= i3) {
                i4 = 8;
                i5 = 0;
                z = false;
                break;
            }
            if (i11 != -8 || iP + 3 >= i3) {
                i4 = 8;
                i5 = 0;
                i6 = 1;
                i7 = bArr[iP] & 255;
                i8 = iArr[i7];
                if (i8 < 0) {
                    iP++;
                    i12 = (i12 << 6) | i8;
                    i9 = i11 + 6;
                    if (i9 >= 0) {
                        bArr2[i10] = (byte) (i12 >>> i9);
                        i12 &= (i6 << i9) - 1;
                        i11 -= 2;
                        i10++;
                    } else {
                        i11 = i9;
                    }
                } else {
                    if (i8 == -2) {
                        iP = p(bArr, iP, i3, i11);
                        z = true;
                        break;
                    }
                    if (this.b) {
                        char c = (char) i7;
                        String string = Integer.toString(i7, kotlin.text.a.a(i4));
                        string.getClass();
                        throw new IllegalArgumentException("Invalid symbol '" + c + "'(" + string + ") at index " + iP);
                    }
                    iP++;
                }
            } else {
                i5 = 0;
                i4 = 8;
                int i13 = iP + 4;
                i6 = 1;
                int i14 = (iArr[bArr[iP] & 255] << 18) | (iArr[bArr[iP + 1] & 255] << 12) | (iArr[bArr[iP + 2] & 255] << 6) | iArr[bArr[iP + 3] & 255];
                if (i14 >= 0) {
                    bArr2[i10] = (byte) (i14 >> 16);
                    int i15 = i10 + 2;
                    bArr2[i10 + 1] = (byte) (i14 >> 8);
                    i10 += 3;
                    bArr2[i15] = (byte) i14;
                    iP = i13;
                } else {
                    i7 = bArr[iP] & 255;
                    i8 = iArr[i7];
                    if (i8 < 0) {
                        iP++;
                        i12 = (i12 << 6) | i8;
                        i9 = i11 + 6;
                        if (i9 >= 0) {
                            bArr2[i10] = (byte) (i12 >>> i9);
                            i12 &= (i6 << i9) - 1;
                            i11 -= 2;
                            i10++;
                        } else {
                            i11 = i9;
                        }
                    } else {
                        if (i8 == -2) {
                            iP = p(bArr, iP, i3, i11);
                            z = true;
                            break;
                        }
                        if (this.b) {
                            char c2 = (char) i7;
                            String string2 = Integer.toString(i7, kotlin.text.a.a(i4));
                            string2.getClass();
                            throw new IllegalArgumentException("Invalid symbol '" + c2 + "'(" + string2 + ") at index " + iP);
                        }
                        iP++;
                    }
                }
            }
        }
        if (i11 == -2) {
            py1.a("The last unit of input does not have enough bits");
            return i5;
        }
        if (i11 != -8 && !z && this.c == PaddingOption.PRESENT) {
            py1.a("The padding option is set to PRESENT, but the input is not properly padded");
            return i5;
        }
        if (i12 != 0) {
            py1.a("The pad bits must be zeros");
            return i5;
        }
        int iR = r(bArr, iP, i3);
        if (iR >= i3) {
            return i10 - i;
        }
        int i16 = bArr[iR] & 255;
        char c3 = (char) i16;
        String string3 = Integer.toString(i16, kotlin.text.a.a(i4));
        string3.getClass();
        StringBuilder sb = new StringBuilder("Symbol '");
        sb.append(c3);
        sb.append("'(");
        sb.append(string3);
        sb.append(") at index ");
        sb.append(iR - 1);
        sb.append(" is prohibited after the pad character");
        throw new IllegalArgumentException(sb.toString());
    }

    public final int j(byte[] bArr, int i, int i2) {
        bArr.getClass();
        int i3 = i2 - i;
        if (i3 == 0) {
            return 0;
        }
        if (i3 == 1) {
            zu.a("Input should have at least 2 symbols for Base64 decoding, startIndex: ", i, ", endIndex: ", i2);
            return 0;
        }
        if (this.b) {
            while (i < i2) {
                int i4 = hb.b[bArr[i] & 255];
                if (i4 < 0) {
                    if (i4 == -2) {
                        i3 -= i2 - i;
                        break;
                    }
                    i3--;
                }
                i++;
            }
        } else if (bArr[i2 - 1] == 61) {
            i3 = bArr[i2 + (-2)] == 61 ? i3 - 2 : i3 - 1;
        }
        return (int) ((((long) i3) * 6) / 8);
    }

    public final String k(byte[] bArr, int i, int i2) {
        bArr.getClass();
        return new String(o(bArr, i, i2), kx.g);
    }

    public final int m(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        int i4 = i2;
        bArr.getClass();
        bArr2.getClass();
        d(bArr.length, i4, i3);
        b(bArr2.length, i, n(i3 - i4));
        byte[] bArr3 = this.a ? hb.c : hb.a;
        int i5 = this.b ? 19 : Integer.MAX_VALUE;
        int i6 = i;
        while (i4 + 2 < i3) {
            int iMin = Math.min((i3 - i4) / 3, i5);
            for (int i7 = 0; i7 < iMin; i7++) {
                int i8 = bArr[i4] & 255;
                int i9 = i4 + 2;
                int i10 = bArr[i4 + 1] & 255;
                i4 += 3;
                int i11 = (i10 << 8) | (i8 << 16) | (bArr[i9] & 255);
                bArr2[i6] = bArr3[i11 >>> 18];
                bArr2[i6 + 1] = bArr3[(i11 >>> 12) & 63];
                int i12 = i6 + 3;
                bArr2[i6 + 2] = bArr3[(i11 >>> 6) & 63];
                i6 += 4;
                bArr2[i12] = bArr3[i11 & 63];
            }
            if (iMin == i5 && i4 != i3) {
                int i13 = i6 + 1;
                byte[] bArr4 = e;
                bArr2[i6] = bArr4[0];
                i6 += 2;
                bArr2[i13] = bArr4[1];
            }
        }
        int i14 = i3 - i4;
        if (i14 == 1) {
            int i15 = i4 + 1;
            int i16 = (bArr[i4] & 255) << 4;
            bArr2[i6] = bArr3[i16 >>> 6];
            int i17 = i6 + 2;
            bArr2[i6 + 1] = bArr3[i16 & 63];
            if (q()) {
                int i18 = i6 + 3;
                bArr2[i17] = 61;
                i6 += 4;
                bArr2[i18] = 61;
                i4 = i15;
            } else {
                i4 = i15;
                i6 = i17;
            }
        } else if (i14 == 2) {
            int i19 = i4 + 1;
            int i20 = bArr[i4] & 255;
            i4 += 2;
            int i21 = ((bArr[i19] & 255) << 2) | (i20 << 10);
            bArr2[i6] = bArr3[i21 >>> 12];
            bArr2[i6 + 1] = bArr3[(i21 >>> 6) & 63];
            int i22 = i6 + 3;
            bArr2[i6 + 2] = bArr3[i21 & 63];
            if (q()) {
                i6 += 4;
                bArr2[i22] = 61;
            } else {
                i6 = i22;
            }
        }
        if (i4 == i3) {
            return i6 - i;
        }
        xu.a("Check failed.");
        return 0;
    }

    public final int n(int i) {
        int i2 = i / 3;
        int i3 = i % 3;
        int i4 = i2 * 4;
        if (i3 != 0) {
            i4 += q() ? 4 : i3 + 1;
        }
        if (this.b) {
            i4 += ((i4 - 1) / 76) * 2;
        }
        if (i4 >= 0) {
            return i4;
        }
        py1.a("Input is too big");
        return 0;
    }

    public final byte[] o(byte[] bArr, int i, int i2) {
        bArr.getClass();
        d(bArr.length, i, i2);
        byte[] bArr2 = new byte[n(i2 - i)];
        m(bArr, bArr2, 0, i, i2);
        return bArr2;
    }

    public final int p(byte[] bArr, int i, int i2, int i3) {
        if (i3 == -8) {
            wu.a("Redundant pad character at index ", i);
            return 0;
        }
        if (i3 == -6) {
            c(i);
            return i + 1;
        }
        if (i3 != -4) {
            if (i3 == -2) {
                return i + 1;
            }
            xu.a("Unreachable");
            return 0;
        }
        c(i);
        int iR = r(bArr, i + 1, i2);
        if (iR != i2 && bArr[iR] == 61) {
            return iR + 1;
        }
        wu.a("Missing one pad character at index ", iR);
        return 0;
    }

    public final boolean q() {
        PaddingOption paddingOption = this.c;
        return paddingOption == PaddingOption.PRESENT || paddingOption == PaddingOption.PRESENT_OPTIONAL;
    }

    public final int r(byte[] bArr, int i, int i2) {
        if (!this.b) {
            return i;
        }
        while (i < i2) {
            if (hb.b[bArr[i] & 255] != -1) {
                break;
            }
            i++;
        }
        return i;
    }

    public final Base64 s(PaddingOption paddingOption) {
        paddingOption.getClass();
        return this.c == paddingOption ? this : new Base64(this.a, this.b, paddingOption);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends Base64 {
        /* JADX WARN: Illegal instructions before constructor call */
        public a() {
            boolean z = false;
            super(z, z, PaddingOption.PRESENT, null);
        }

        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }
    }

    public /* synthetic */ Base64(boolean z, boolean z2, PaddingOption paddingOption, xe0 xe0Var) {
        this(z, z2, paddingOption);
    }
}
