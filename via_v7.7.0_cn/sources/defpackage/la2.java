package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class la2 implements de2 {
    public static final th2[] b = new th2[0];
    public final vd0 a = new vd0();

    public static vc c(vc vcVar) throws NotFoundException {
        int[] iArrL = vcVar.l();
        int[] iArrJ = vcVar.j();
        if (iArrL == null || iArrJ == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float fD = d(iArrL, vcVar);
        int i = iArrL[1];
        int i2 = iArrJ[1];
        int i3 = iArrL[0];
        int i4 = iArrJ[0];
        if (i3 >= i4 || i >= i2) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = i2 - i;
        if (i5 != i4 - i3 && (i4 = i3 + i5) >= vcVar.m()) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iRound = Math.round(((i4 - i3) + 1) / fD);
        int iRound2 = Math.round((i5 + 1) / fD);
        if (iRound <= 0 || iRound2 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (iRound2 != iRound) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i6 = (int) (fD / 2.0f);
        int i7 = i + i6;
        int i8 = i3 + i6;
        int i9 = (((int) ((iRound - 1) * fD)) + i8) - i4;
        if (i9 > 0) {
            if (i9 > i6) {
                throw NotFoundException.getNotFoundInstance();
            }
            i8 -= i9;
        }
        int i10 = (((int) ((iRound2 - 1) * fD)) + i7) - i2;
        if (i10 > 0) {
            if (i10 > i6) {
                throw NotFoundException.getNotFoundInstance();
            }
            i7 -= i10;
        }
        vc vcVar2 = new vc(iRound, iRound2);
        for (int i11 = 0; i11 < iRound2; i11++) {
            int i12 = ((int) (i11 * fD)) + i7;
            for (int i13 = 0; i13 < iRound; i13++) {
                if (vcVar.i(((int) (i13 * fD)) + i8, i12)) {
                    vcVar2.n(i13, i11);
                }
            }
        }
        return vcVar2;
    }

    public static float d(int[] iArr, vc vcVar) throws NotFoundException {
        int iK = vcVar.k();
        int iM = vcVar.m();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < iM && i2 < iK) {
            if (z != vcVar.i(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i == iM || i2 == iK) {
            throw NotFoundException.getNotFoundInstance();
        }
        return (i - iArr[0]) / 7.0f;
    }

    @Override // defpackage.de2
    public final sh2 a(pc pcVar, Map map) throws ReaderException {
        xd0 xd0VarB;
        aj0 aj0VarE;
        th2[] th2VarArrB;
        xd0 xd0VarB2;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            zi0 zi0Var = new zi0(pcVar.a());
            try {
                aj0VarE = zi0Var.e(map);
                xd0VarB = this.a.b(aj0VarE.a(), map);
            } catch (ReaderException e) {
                try {
                    aj0 aj0VarF = zi0Var.f(map);
                    xd0VarB = this.a.b(aj0VarF.a(), map);
                    aj0VarE = aj0VarF;
                } catch (ReaderException unused) {
                    throw e;
                }
            }
            xd0 xd0Var = xd0VarB;
            th2VarArrB = aj0VarE.b();
            xd0VarB2 = xd0Var;
        } else {
            xd0VarB2 = this.a.b(c(pcVar.a()), map);
            th2VarArrB = b;
        }
        if (xd0VarB2.c() instanceof ka2) {
            ((ka2) xd0VarB2.c()).a(th2VarArrB);
        }
        sh2 sh2Var = new sh2(xd0VarB2.h(), xd0VarB2.d(), th2VarArrB, BarcodeFormat.QR_CODE);
        List listA = xd0VarB2.a();
        if (listA != null) {
            sh2Var.h(ResultMetadataType.BYTE_SEGMENTS, listA);
        }
        String strB = xd0VarB2.b();
        if (strB != null) {
            sh2Var.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
        }
        if (xd0VarB2.i()) {
            sh2Var.h(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(xd0VarB2.f()));
            sh2Var.h(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(xd0VarB2.e()));
        }
        sh2Var.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]Q" + xd0VarB2.g());
        return sh2Var;
    }

    @Override // defpackage.de2
    public sh2 b(pc pcVar) {
        return a(pcVar, null);
    }

    @Override // defpackage.de2
    public void reset() {
    }
}
