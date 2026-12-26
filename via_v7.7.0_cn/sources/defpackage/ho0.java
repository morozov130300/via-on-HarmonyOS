package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ho0 extends mh3 {
    @Override // defpackage.wz1
    public boolean[] d(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + lh3.r(str);
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            if (length != 13) {
                wu.a("Requested contents should be 12 or 13 digits long, but got ", length);
                return null;
            }
            try {
                if (!lh3.i(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                py1.a("Illegal contents");
                return null;
            }
        }
        wz1.c(str);
        int i = go0.j[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iB = wz1.b(zArr, 0, lh3.d, true);
        for (int i2 = 1; i2 <= 6; i2++) {
            int iDigit = Character.digit(str.charAt(i2), 10);
            if (((i >> (6 - i2)) & 1) == 1) {
                iDigit += 10;
            }
            iB += wz1.b(zArr, iB, lh3.h[iDigit], false);
        }
        int iB2 = iB + wz1.b(zArr, iB, lh3.e, false);
        for (int i3 = 7; i3 <= 12; i3++) {
            iB2 += wz1.b(zArr, iB2, lh3.g[Character.digit(str.charAt(i3), 10)], true);
        }
        wz1.b(zArr, iB2, lh3.d, true);
        return zArr;
    }

    @Override // defpackage.wz1
    public Collection g() {
        return Collections.singleton(BarcodeFormat.EAN_13);
    }
}
