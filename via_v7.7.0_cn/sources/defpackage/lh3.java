package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class lh3 extends vz1 {
    public static final int[] d = {1, 1, 1};
    public static final int[] e = {1, 1, 1, 1, 1};
    public static final int[] f = {1, 1, 1, 1, 1, 1};
    public static final int[][] g;
    public static final int[][] h;
    public final StringBuilder a = new StringBuilder(20);
    public final kh3 b = new kh3();
    public final ko0 c = new ko0();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        g = iArr;
        int[][] iArr2 = new int[20][];
        h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = g[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            h[i] = iArr4;
        }
    }

    public static boolean i(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return r(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    public static int j(tc tcVar, int[] iArr, int i, int[][] iArr2) throws NotFoundException {
        vz1.f(tcVar, i, iArr);
        int length = iArr2.length;
        float f2 = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float fE = vz1.e(iArr, iArr2[i3], 0.7f);
            if (fE < f2) {
                i2 = i3;
                f2 = fE;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] n(tc tcVar, int i, boolean z, int[] iArr) {
        return o(tcVar, i, z, iArr, new int[iArr.length]);
    }

    public static int[] o(tc tcVar, int i, boolean z, int[] iArr, int[] iArr2) throws NotFoundException {
        int iN = tcVar.n();
        int iM = z ? tcVar.m(i) : tcVar.l(i);
        int length = iArr.length;
        boolean z2 = z;
        int i2 = 0;
        int i3 = iM;
        while (iM < iN) {
            if (tcVar.k(iM) != z2) {
                iArr2[i2] = iArr2[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else {
                    if (vz1.e(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i3, iM};
                    }
                    i3 += iArr2[0] + iArr2[1];
                    int i4 = i2 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i2] = 0;
                    i2--;
                }
                iArr2[i2] = 1;
                z2 = !z2;
            }
            iM++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] p(tc tcVar) throws NotFoundException {
        int[] iArr = new int[d.length];
        int[] iArrO = null;
        boolean zP = false;
        int i = 0;
        while (!zP) {
            int[] iArr2 = d;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrO = o(tcVar, i, false, iArr2, iArr);
            int i2 = iArrO[0];
            int i3 = iArrO[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                zP = tcVar.p(i4, i2, false);
            }
            i = i3;
        }
        return iArrO;
    }

    public static int r(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int iCharAt = charSequence.charAt(i2) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i += iCharAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int iCharAt2 = charSequence.charAt(i4) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i3 += iCharAt2;
        }
        return (1000 - i3) % 10;
    }

    @Override // defpackage.vz1
    public sh2 c(int i, tc tcVar, Map map) {
        return m(i, tcVar, p(tcVar), map);
    }

    public boolean h(String str) {
        return i(str);
    }

    public int[] k(tc tcVar, int i) {
        return n(tcVar, i, false, d);
    }

    public abstract int l(tc tcVar, int[] iArr, StringBuilder sb);

    public sh2 m(int i, tc tcVar, int[] iArr, Map map) throws NotFoundException, ChecksumException, FormatException {
        int length;
        String strC;
        uh2 uh2Var = map == null ? null : (uh2) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        if (uh2Var != null) {
            uh2Var.a(new th2((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.a;
        sb.setLength(0);
        int iL = l(tcVar, iArr, sb);
        if (uh2Var != null) {
            uh2Var.a(new th2(iL, i));
        }
        int[] iArrK = k(tcVar, iL);
        if (uh2Var != null) {
            uh2Var.a(new th2((iArrK[0] + iArrK[1]) / 2.0f, i));
        }
        int i2 = iArrK[1];
        int i3 = (i2 - iArrK[0]) + i2;
        if (i3 >= tcVar.n() || !tcVar.p(i2, i3, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String string = sb.toString();
        if (string.length() < 8) {
            throw FormatException.getFormatInstance();
        }
        if (!h(string)) {
            throw ChecksumException.getChecksumInstance();
        }
        float f2 = (iArr[1] + iArr[0]) / 2.0f;
        float f3 = (iArrK[1] + iArrK[0]) / 2.0f;
        BarcodeFormat barcodeFormatQ = q();
        float f4 = i;
        sh2 sh2Var = new sh2(string, null, new th2[]{new th2(f2, f4), new th2(f3, f4)}, barcodeFormatQ);
        try {
            sh2 sh2VarA = this.b.a(i, tcVar, iArrK[1]);
            sh2Var.h(ResultMetadataType.UPC_EAN_EXTENSION, sh2VarA.f());
            sh2Var.g(sh2VarA.d());
            sh2Var.a(sh2VarA.e());
            length = sh2VarA.f().length();
        } catch (ReaderException unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length2) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (length == iArr2[i4]) {
                    break;
                }
                i4++;
            }
        }
        if ((barcodeFormatQ == BarcodeFormat.EAN_13 || barcodeFormatQ == BarcodeFormat.UPC_A) && (strC = this.c.c(string)) != null) {
            sh2Var.h(ResultMetadataType.POSSIBLE_COUNTRY, strC);
        }
        int i5 = barcodeFormatQ == BarcodeFormat.EAN_8 ? 4 : 0;
        sh2Var.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]E" + i5);
        return sh2Var;
    }

    public abstract BarcodeFormat q();
}
