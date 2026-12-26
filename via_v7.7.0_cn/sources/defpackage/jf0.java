package defpackage;

import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jf0 extends sa1 {
    @Override // defpackage.sa1
    public vc c(vc vcVar, int i, int i2, t52 t52Var) throws NotFoundException {
        if (i <= 0 || i2 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        vc vcVar2 = new vc(i, i2);
        int i3 = i * 2;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i2; i4++) {
            float f = i4 + 0.5f;
            for (int i5 = 0; i5 < i3; i5 += 2) {
                fArr[i5] = (i5 / 2) + 0.5f;
                fArr[i5 + 1] = f;
            }
            t52Var.f(fArr);
            sa1.a(vcVar, fArr);
            for (int i6 = 0; i6 < i3; i6 += 2) {
                try {
                    if (vcVar.i((int) fArr[i6], (int) fArr[i6 + 1])) {
                        vcVar2.n(i6 / 2, i4);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
        }
        return vcVar2;
    }
}
