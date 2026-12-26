package defpackage;

import android.graphics.Bitmap;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ab {
    public Bitmap a(vc vcVar) {
        int iM = vcVar.m();
        int iK = vcVar.k();
        int[] iArr = new int[iM * iK];
        for (int i = 0; i < iK; i++) {
            int i2 = i * iM;
            for (int i3 = 0; i3 < iM; i3++) {
                iArr[i2 + i3] = vcVar.i(i3, i) ? -16777216 : -1;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM, iK, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, iM, 0, 0, iM, iK);
        return bitmapCreateBitmap;
    }

    public vc b(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) throws WriterException {
        try {
            return new rt1().a(str, barcodeFormat, i, i2, map);
        } catch (WriterException e) {
            throw e;
        } catch (Exception e2) {
            throw new WriterException(e2);
        }
    }

    public Bitmap c(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        return a(b(str, barcodeFormat, i, i2, map));
    }
}
