package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ih3 {
    public final int[] a = new int[4];
    public final StringBuilder b = new StringBuilder();

    public static Map c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put(ResultMetadataType.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }

    public final int a(tc tcVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iN = tcVar.n();
        int iM = iArr[1];
        int i = 0;
        for (int i2 = 0; i2 < 2 && iM < iN; i2++) {
            int iJ = lh3.j(tcVar, iArr2, iM, lh3.h);
            sb.append((char) ((iJ % 10) + 48));
            for (int i3 : iArr2) {
                iM += i3;
            }
            if (iJ >= 10) {
                i |= 1 << (1 - i2);
            }
            if (i2 != 1) {
                iM = tcVar.m(tcVar.l(iM));
            }
        }
        if (sb.length() != 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (Integer.parseInt(sb.toString()) % 4 == i) {
            return iM;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public sh2 b(int i, tc tcVar, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.b;
        sb.setLength(0);
        int iA = a(tcVar, iArr, sb);
        String string = sb.toString();
        Map mapC = c(string);
        float f = i;
        sh2 sh2Var = new sh2(string, null, new th2[]{new th2((iArr[0] + iArr[1]) / 2.0f, f), new th2(iA, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (mapC != null) {
            sh2Var.g(mapC);
        }
        return sh2Var;
    }
}
