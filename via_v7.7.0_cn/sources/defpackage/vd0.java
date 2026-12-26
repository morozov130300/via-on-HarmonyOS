package defpackage;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.a;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vd0 {
    public final cg2 a = new cg2(w91.l);

    public final void a(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    public xd0 b(vc vcVar, Map map) {
        ChecksumException e;
        a aVar = new a(vcVar);
        FormatException formatException = null;
        try {
            return c(aVar, map);
        } catch (ChecksumException e2) {
            e = e2;
            try {
                aVar.f();
                aVar.g(true);
                aVar.e();
                aVar.d();
                aVar.b();
                xd0 xd0VarC = c(aVar, map);
                xd0VarC.j(new ka2(true));
                return xd0VarC;
            } catch (ChecksumException | FormatException unused) {
                if (formatException != null) {
                    throw formatException;
                }
                throw e;
            }
        } catch (FormatException e3) {
            e = null;
            formatException = e3;
            aVar.f();
            aVar.g(true);
            aVar.e();
            aVar.d();
            aVar.b();
            xd0 xd0VarC2 = c(aVar, map);
            xd0VarC2.j(new ka2(true));
            return xd0VarC2;
        }
    }

    public final xd0 c(a aVar, Map map) throws ChecksumException, FormatException {
        xl3 xl3VarE = aVar.e();
        ErrorCorrectionLevel errorCorrectionLevelD = aVar.d().d();
        rb0[] rb0VarArrB = rb0.b(aVar.c(), xl3VarE, errorCorrectionLevelD);
        int iC = 0;
        for (rb0 rb0Var : rb0VarArrB) {
            iC += rb0Var.c();
        }
        byte[] bArr = new byte[iC];
        int i = 0;
        for (rb0 rb0Var2 : rb0VarArrB) {
            byte[] bArrA = rb0Var2.a();
            int iC2 = rb0Var2.c();
            a(bArrA, iC2);
            int i2 = 0;
            while (i2 < iC2) {
                bArr[i] = bArrA[i2];
                i2++;
                i++;
            }
        }
        return pd0.a(bArr, xl3VarE, errorCorrectionLevelD, map);
    }
}
