package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gf1 extends vz1 {
    public static final int[] b = {6, 8, 10, 12, 14};
    public static final int[] c = {1, 1, 1, 1};
    public static final int[][] d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};
    public static final int[][] e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};
    public int a = -1;

    public static int h(int[] iArr) throws NotFoundException {
        int length = e.length;
        float f = 0.38f;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            float fE = vz1.e(iArr, e[i2], 0.5f);
            if (fE < f) {
                i = i2;
                f = fE;
            } else if (fE == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static void j(tc tcVar, int i, int i2, StringBuilder sb) throws NotFoundException {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            vz1.f(tcVar, i, iArr);
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                iArr2[i3] = iArr[i4];
                iArr3[i3] = iArr[i4 + 1];
            }
            sb.append((char) (h(iArr2) + 48));
            sb.append((char) (h(iArr3) + 48));
            for (int i5 = 0; i5 < 10; i5++) {
                i += iArr[i5];
            }
        }
    }

    public static int[] l(tc tcVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iN = tcVar.n();
        int i2 = i;
        boolean z = false;
        int i3 = 0;
        while (i < iN) {
            if (tcVar.k(i) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else {
                    if (vz1.e(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i2, i};
                    }
                    i2 += iArr2[0] + iArr2[1];
                    int i4 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i3] = 0;
                    i3--;
                }
                iArr2[i3] = 1;
                z = !z;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int m(tc tcVar) throws NotFoundException {
        int iN = tcVar.n();
        int iL = tcVar.l(0);
        if (iL != iN) {
            return iL;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // defpackage.vz1
    public sh2 c(int i, tc tcVar, Map map) throws NotFoundException, FormatException {
        boolean z;
        int[] iArrK = k(tcVar);
        int[] iArrI = i(tcVar);
        StringBuilder sb = new StringBuilder(20);
        j(tcVar, iArrK[1], iArrI[0], sb);
        String string = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = b;
        }
        int length = string.length();
        int length2 = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length2) {
                z = false;
                break;
            }
            int i4 = iArr[i2];
            if (length == i4) {
                z = true;
                break;
            }
            if (i4 > i3) {
                i3 = i4;
            }
            i2++;
        }
        if (!z && length > i3) {
            z = true;
        }
        if (!z) {
            throw FormatException.getFormatInstance();
        }
        float f = i;
        sh2 sh2Var = new sh2(string, null, new th2[]{new th2(iArrK[1], f), new th2(iArrI[0], f)}, BarcodeFormat.ITF);
        sh2Var.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]I0");
        return sh2Var;
    }

    public final int[] i(tc tcVar) {
        int[] iArrL;
        tcVar.r();
        try {
            int iM = m(tcVar);
            try {
                iArrL = l(tcVar, iM, d[0]);
            } catch (NotFoundException unused) {
                iArrL = l(tcVar, iM, d[1]);
            }
            n(tcVar, iArrL[0]);
            int i = iArrL[0];
            iArrL[0] = tcVar.n() - iArrL[1];
            iArrL[1] = tcVar.n() - i;
            tcVar.r();
            return iArrL;
        } catch (Throwable th) {
            tcVar.r();
            throw th;
        }
    }

    public final int[] k(tc tcVar) throws NotFoundException {
        int[] iArrL = l(tcVar, m(tcVar), c);
        int i = iArrL[1];
        int i2 = iArrL[0];
        this.a = (i - i2) / 4;
        n(tcVar, i2);
        return iArrL;
    }

    public final void n(tc tcVar, int i) throws NotFoundException {
        int iMin = Math.min(this.a * 10, i);
        for (int i2 = i - 1; iMin > 0 && i2 >= 0 && !tcVar.k(i2); i2--) {
            iMin--;
        }
        if (iMin != 0) {
            throw NotFoundException.getNotFoundInstance();
        }
    }
}
