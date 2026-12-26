package defpackage;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class vz1 implements de2 {
    public static float e(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            float f6 = iArr2[i4] * f3;
            float f7 = i5;
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }

    public static void f(tc tcVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iN = tcVar.n();
        if (i >= iN) {
            throw NotFoundException.getNotFoundInstance();
        }
        boolean z = !tcVar.k(i);
        while (i < iN) {
            if (tcVar.k(i) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                i2++;
                if (i2 == length) {
                    break;
                }
                iArr[i2] = 1;
                z = !z;
            }
            i++;
        }
        if (i2 != length) {
            if (i2 != length - 1 || i != iN) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public static void g(tc tcVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean zK = tcVar.k(i);
        while (i > 0 && length >= 0) {
            i--;
            if (tcVar.k(i) != zK) {
                length--;
                zK = !zK;
            }
        }
        if (length >= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        f(tcVar, i + 1, iArr);
    }

    @Override // defpackage.de2
    public sh2 a(pc pcVar, Map map) throws NotFoundException {
        try {
            return d(pcVar, map);
        } catch (NotFoundException e) {
            if (map == null || !map.containsKey(DecodeHintType.TRY_HARDER) || !pcVar.e()) {
                throw e;
            }
            pc pcVarF = pcVar.f();
            sh2 sh2VarD = d(pcVarF, map);
            Map mapD = sh2VarD.d();
            int iIntValue = 270;
            if (mapD != null) {
                ResultMetadataType resultMetadataType = ResultMetadataType.ORIENTATION;
                if (mapD.containsKey(resultMetadataType)) {
                    iIntValue = (((Integer) mapD.get(resultMetadataType)).intValue() + 270) % 360;
                }
            }
            sh2VarD.h(ResultMetadataType.ORIENTATION, Integer.valueOf(iIntValue));
            th2[] th2VarArrE = sh2VarD.e();
            if (th2VarArrE != null) {
                int iC = pcVarF.c();
                for (int i = 0; i < th2VarArrE.length; i++) {
                    th2VarArrE[i] = new th2((iC - th2VarArrE[i].d()) - 1.0f, th2VarArrE[i].c());
                }
            }
            return sh2VarD;
        }
    }

    @Override // defpackage.de2
    public sh2 b(pc pcVar) {
        return a(pcVar, null);
    }

    public abstract sh2 c(int i, tc tcVar, Map map);

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0047, code lost:
    
        r3 = r22.b(r11, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f0, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.sh2 d(defpackage.pc r22, java.util.Map r23) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz1.d(pc, java.util.Map):sh2");
    }

    @Override // defpackage.de2
    public void reset() {
    }
}
