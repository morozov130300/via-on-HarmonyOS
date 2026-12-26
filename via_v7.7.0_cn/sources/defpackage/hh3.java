package defpackage;

import com.google.zxing.BarcodeFormat;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hh3 implements mr3 {
    public final ho0 a = new ho0();

    @Override // defpackage.mr3
    public vc a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (barcodeFormat != BarcodeFormat.UPC_A) {
            gh3.a("Can only encode UPC-A, but got ", barcodeFormat);
            return null;
        }
        return this.a.a("0" + str, BarcodeFormat.EAN_13, i, i2, map);
    }
}
