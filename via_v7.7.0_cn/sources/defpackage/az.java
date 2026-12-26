package defpackage;

import com.google.zxing.BarcodeFormat;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class az extends wz1 {
    public static void i(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) != 0) {
                i3 = 2;
            }
            iArr[i2] = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    public static String j(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == 0) {
                sb.append("%U");
            } else if (cCharAt == ' ') {
                sb.append(cCharAt);
            } else if (cCharAt == '@') {
                sb.append("%V");
            } else if (cCharAt == '`') {
                sb.append("%W");
            } else if (cCharAt == '-' || cCharAt == '.') {
                sb.append(cCharAt);
            } else if (cCharAt <= 26) {
                sb.append('$');
                sb.append((char) (cCharAt + '@'));
            } else if (cCharAt < ' ') {
                sb.append('%');
                sb.append((char) (cCharAt + '&'));
            } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                sb.append('/');
                sb.append((char) (cCharAt + ' '));
            } else if (cCharAt <= '9') {
                sb.append(cCharAt);
            } else if (cCharAt <= '?') {
                sb.append('%');
                sb.append((char) (cCharAt + 11));
            } else if (cCharAt <= 'Z') {
                sb.append(cCharAt);
            } else if (cCharAt <= '_') {
                sb.append('%');
                sb.append((char) (cCharAt - 16));
            } else if (cCharAt <= 'z') {
                sb.append('+');
                sb.append((char) (cCharAt - ' '));
            } else {
                if (cCharAt > 127) {
                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i) + "'");
                }
                sb.append('%');
                sb.append((char) (cCharAt - '+'));
            }
        }
        return sb.toString();
    }

    @Override // defpackage.wz1
    public boolean[] d(String str) {
        int length = str.length();
        if (length > 80) {
            wu.a("Requested contents should be less than 80 digits long, but got ", length);
            return null;
        }
        for (int i = 0; i < length; i++) {
            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i)) < 0) {
                str = j(str);
                length = str.length();
                if (length <= 80) {
                    break;
                }
                u53.a("Requested contents should be less than 80 digits long, but got ", length, " (extended full ASCII mode)");
                return null;
            }
        }
        int[] iArr = new int[9];
        boolean[] zArr = new boolean[(length * 13) + 25];
        i(148, iArr);
        int iB = wz1.b(zArr, 0, iArr, true);
        int[] iArr2 = {1};
        int iB2 = iB + wz1.b(zArr, iB, iArr2, false);
        for (int i2 = 0; i2 < length; i2++) {
            i(zy.e["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i2))], iArr);
            int iB3 = iB2 + wz1.b(zArr, iB2, iArr, true);
            iB2 = iB3 + wz1.b(zArr, iB3, iArr2, false);
        }
        i(148, iArr);
        wz1.b(zArr, iB2, iArr, true);
        return zArr;
    }

    @Override // defpackage.wz1
    public Collection g() {
        return Collections.singleton(BarcodeFormat.CODE_39);
    }
}
