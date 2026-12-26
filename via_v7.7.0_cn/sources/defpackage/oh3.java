package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class oh3 extends mh3 {
    @Override // defpackage.wz1
    public boolean[] d(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + lh3.r(nh3.s(str));
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            if (length != 8) {
                wu.a("Requested contents should be 7 or 8 digits long, but got ", length);
                return null;
            }
            try {
                if (!lh3.i(nh3.s(str))) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                py1.a("Illegal contents");
                return null;
            }
        }
        wz1.c(str);
        int iDigit = Character.digit(str.charAt(0), 10);
        if (iDigit != 0 && iDigit != 1) {
            py1.a("Number system must be 0 or 1");
            return null;
        }
        int i = nh3.k[iDigit][Character.digit(str.charAt(7), 10)];
        boolean[] zArr = new boolean[51];
        int iB = wz1.b(zArr, 0, lh3.d, true);
        for (int i2 = 1; i2 <= 6; i2++) {
            int iDigit2 = Character.digit(str.charAt(i2), 10);
            if (((i >> (6 - i2)) & 1) == 1) {
                iDigit2 += 10;
            }
            iB += wz1.b(zArr, iB, lh3.h[iDigit2], false);
        }
        wz1.b(zArr, iB, lh3.f, false);
        return zArr;
    }

    @Override // defpackage.wz1
    public Collection g() {
        return Collections.singleton(BarcodeFormat.UPC_E);
    }
}
