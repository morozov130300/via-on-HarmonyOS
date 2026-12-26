package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class zb1 {
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final long[] d;

    static {
        int[] iArr = new int[256];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = "0123456789abcdef".charAt(i2 & 15) | ("0123456789abcdef".charAt(i2 >> 4) << '\b');
        }
        a = iArr;
        int[] iArr2 = new int[256];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr2[i3] = "0123456789ABCDEF".charAt(i3 & 15) | ("0123456789ABCDEF".charAt(i3 >> 4) << '\b');
        }
        b = iArr2;
        int[] iArr3 = new int[256];
        for (int i4 = 0; i4 < 256; i4++) {
            iArr3[i4] = -1;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i5)] = i6;
            i5++;
            i6++;
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i7)] = i8;
            i7++;
            i8++;
        }
        c = iArr3;
        long[] jArr = new long[256];
        for (int i9 = 0; i9 < 256; i9++) {
            jArr[i9] = -1;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i10)] = i11;
            i10++;
            i11++;
        }
        int i12 = 0;
        while (i < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i)] = i12;
            i++;
            i12++;
        }
        d = jArr;
    }

    public static final int a(long j) {
        if (0 <= j && j <= 2147483647L) {
            return (int) j;
        }
        av.a("The resulting string length is too big: ", dh3.d(dh3.a(j)));
        return 0;
    }

    public static final int b(byte[] bArr, int i, String str, String str2, int[] iArr, char[] cArr, int i2) {
        return f(str2, cArr, c(bArr, i, iArr, cArr, f(str, cArr, i2)));
    }

    public static final int c(byte[] bArr, int i, int[] iArr, char[] cArr, int i2) {
        int i3 = iArr[bArr[i] & 255];
        cArr[i2] = (char) (i3 >> 8);
        cArr[i2 + 1] = (char) (i3 & 255);
        return i2 + 2;
    }

    public static final int d(int i, int i2, int i3, int i4) {
        if (i <= 0) {
            py1.a("Failed requirement.");
            return 0;
        }
        long j = i2;
        return a((((long) i) * (((((long) i3) + 2) + ((long) i4)) + j)) - j);
    }

    public static final int e(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        if (i <= 0) {
            py1.a("Failed requirement.");
            return 0;
        }
        int i8 = i - 1;
        int i9 = i8 / i2;
        int i10 = (i2 - 1) / i3;
        int i11 = i % i2;
        if (i11 != 0) {
            i2 = i11;
        }
        int i12 = (i10 * i9) + ((i2 - 1) / i3);
        return a(((long) i9) + (((long) i12) * ((long) i4)) + (((long) ((i8 - i9) - i12)) * ((long) i5)) + (((long) i) * (((long) i6) + 2 + ((long) i7))));
    }

    public static final int f(String str, char[] cArr, int i) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                str.getChars(0, str.length(), cArr, i);
            } else {
                cArr[i] = str.charAt(0);
            }
        }
        return i + str.length();
    }

    public static final String g(byte[] bArr, int i, int i2, ac1 ac1Var) {
        bArr.getClass();
        ac1Var.getClass();
        t.Companion.a(i, i2, bArr.length);
        if (i == i2) {
            return "";
        }
        int[] iArr = ac1Var.c() ? b : a;
        ac1.a aVarB = ac1Var.b();
        return aVarB.i() ? j(bArr, i, i2, aVarB, iArr) : m(bArr, i, i2, aVarB, iArr);
    }

    public static final String h(byte[] bArr, ac1 ac1Var) {
        bArr.getClass();
        ac1Var.getClass();
        return g(bArr, 0, bArr.length, ac1Var);
    }

    public static /* synthetic */ String i(byte[] bArr, ac1 ac1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            ac1Var = ac1.d.a();
        }
        return h(bArr, ac1Var);
    }

    public static final String j(byte[] bArr, int i, int i2, ac1.a aVar, int[] iArr) {
        return aVar.j() ? l(bArr, i, i2, aVar, iArr) : k(bArr, i, i2, aVar, iArr);
    }

    public static final String k(byte[] bArr, int i, int i2, ac1.a aVar, int[] iArr) {
        String strC = aVar.c();
        String strE = aVar.e();
        String strD = aVar.d();
        char[] cArr = new char[d(i2 - i, strD.length(), strC.length(), strE.length())];
        int iB = b(bArr, i, strC, strE, iArr, cArr, 0);
        for (int i3 = i + 1; i3 < i2; i3++) {
            iB = b(bArr, i3, strC, strE, iArr, cArr, f(strD, cArr, iB));
        }
        return s53.o(cArr);
    }

    public static final String l(byte[] bArr, int i, int i2, ac1.a aVar, int[] iArr) {
        int length = aVar.d().length();
        if (length > 1) {
            py1.a("Failed requirement.");
            return null;
        }
        int i3 = i2 - i;
        int iC = 0;
        if (length == 0) {
            char[] cArr = new char[a(((long) i3) * 2)];
            while (i < i2) {
                iC = c(bArr, i, iArr, cArr, iC);
                i++;
            }
            return s53.o(cArr);
        }
        char[] cArr2 = new char[a((((long) i3) * 3) - 1)];
        char cCharAt = aVar.d().charAt(0);
        int iC2 = c(bArr, i, iArr, cArr2, 0);
        for (int i4 = i + 1; i4 < i2; i4++) {
            cArr2[iC2] = cCharAt;
            iC2 = c(bArr, i4, iArr, cArr2, iC2 + 1);
        }
        return s53.o(cArr2);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0053  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[SYNTHETIC] */
    public static final String m(byte[] bArr, int i, int i2, ac1.a aVar, int[] iArr) {
        int i3;
        int i4;
        int iG = aVar.g();
        int iF = aVar.f();
        String strC = aVar.c();
        String strE = aVar.e();
        String strD = aVar.d();
        String strH = aVar.h();
        int iE = e(i2 - i, iG, iF, strH.length(), strD.length(), strC.length(), strE.length());
        char[] cArr = new char[iE];
        int i5 = i;
        int iF2 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < i2) {
            if (i6 == iG) {
                cArr[iF2] = '\n';
                iF2++;
                i3 = 0;
            } else {
                if (i7 == iF) {
                    iF2 = f(strH, cArr, iF2);
                    i3 = i6;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i4 != 0) {
                    iF2 = f(strD, cArr, iF2);
                }
                String str = strC;
                int iB = b(bArr, i5, str, strE, iArr, cArr, iF2);
                i5++;
                i7 = i4 + 1;
                iF2 = iB;
                strC = str;
                i6 = i3 + 1;
            }
            i4 = 0;
            if (i4 != 0) {
                iF2 = f(strD, cArr, iF2);
            }
            String str2 = strC;
            int iB2 = b(bArr, i5, str2, strE, iArr, cArr, iF2);
            i5++;
            i7 = i4 + 1;
            iF2 = iB2;
            strC = str2;
            i6 = i3 + 1;
        }
        if (iF2 == iE) {
            return s53.o(cArr);
        }
        xu.a("Check failed.");
        return null;
    }
}
