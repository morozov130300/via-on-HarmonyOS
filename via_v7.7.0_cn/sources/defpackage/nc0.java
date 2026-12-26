package defpackage;

import android.util.Base64;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class nc0 {
    public static byte[] a(String str, boolean z, int[] iArr) {
        if (str == null || str.isEmpty()) {
            return new byte[0];
        }
        int length = str.length();
        int iLastIndexOf = str.lastIndexOf(37);
        if (iLastIndexOf > 0) {
            while (iLastIndexOf >= 1 && str.charAt(iLastIndexOf - 1) == '%') {
                iLastIndexOf--;
            }
            if (iLastIndexOf == 0) {
                iLastIndexOf = -1;
            }
            if (iLastIndexOf > 0) {
                length -= str.length() - iLastIndexOf;
                str = str.substring(0, iLastIndexOf);
            }
        }
        if (str.indexOf(37) >= 0) {
            str = g(str, z);
        }
        int iMin = Math.min(str.length() - 4, 12);
        byte[] bArrDecode = new byte[0];
        if (z) {
            do {
                try {
                    bArrDecode = Base64.decode(str, 0);
                    iMin = 0;
                } catch (IllegalArgumentException unused) {
                    iMin--;
                    length--;
                    str = str.substring(0, str.length() - 1);
                }
            } while (iMin > 0);
        } else {
            try {
                bArrDecode = str.getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused2) {
            }
        }
        if (iArr != null && iArr.length > 0) {
            iArr[0] = length;
        }
        return bArrDecode;
    }

    public static long b(String str) {
        int iIndexOf;
        if (!e(str) || (iIndexOf = str.indexOf(44)) < 0) {
            return 0L;
        }
        boolean z = str.indexOf(";base64") > 0;
        int length = (str.length() - iIndexOf) - 1;
        String strSubstring = str.substring(iIndexOf + 1, Math.min(iIndexOf + 257, str.length()));
        if (strSubstring.isEmpty()) {
            return 0L;
        }
        int[] iArr = new int[1];
        byte[] bArrA = a(strSubstring, z, iArr);
        int i = iArr[0];
        if (i <= 0) {
            return 0L;
        }
        return (long) (bArrA.length * (length / i));
    }

    public static String c(String str, String str2) {
        String strB = et1.b(str);
        if (strB != null || str2 == null || str2.isEmpty()) {
            str2 = strB;
        }
        String strReplace = UUID.randomUUID().toString().replace("-", "");
        if (str2 == null) {
            return strReplace;
        }
        return strReplace + "." + str2;
    }

    public static String d(String str) {
        int i;
        String strTrim;
        if (!e(str)) {
            return null;
        }
        int iIndexOf = str.indexOf(";base64,");
        boolean z = iIndexOf > 0;
        if (iIndexOf > 0) {
            strTrim = str.substring(5, iIndexOf).trim();
            i = iIndexOf + 8;
        } else {
            int iIndexOf2 = str.indexOf(44);
            if (iIndexOf2 < 0) {
                return null;
            }
            String strTrim2 = str.substring(5, iIndexOf2).trim();
            i = iIndexOf2 + 1;
            strTrim = strTrim2;
        }
        if (!strTrim.isEmpty() && !"application/octet-stream".equals(strTrim)) {
            return strTrim;
        }
        String strTrim3 = str.substring(i, Math.min(i + 144, str.length())).trim();
        String strD = et1.d(a(strTrim3, z, null));
        if (strD != null) {
            return strD;
        }
        if (strTrim3.contains("<svg ") || strTrim3.contains("<SVG ") || strTrim3.contains("%3Csvg") || strTrim3.contains("%3CSVG")) {
            return "image/svg+xml";
        }
        return null;
    }

    public static boolean e(String str) {
        return str != null && str.startsWith("data:");
    }

    public static boolean f(String str) {
        if (str != null && str.length() > 6) {
            if (str.substring(0, 7).equalsIgnoreCase("http://")) {
                return true;
            }
            if (str.length() > 7 && str.substring(0, 8).equalsIgnoreCase("https://")) {
                return true;
            }
        }
        return false;
    }

    public static String g(String str, boolean z) {
        try {
            String strDecode = URLDecoder.decode(str, "UTF-8");
            return z ? strDecode.replace(" ", "+").replace("\r\n", "").replace("\n", "") : strDecode;
        } catch (Exception unused) {
            return str;
        }
    }

    public static boolean h(String str, r01 r01Var) {
        int iIndexOf;
        if (!e(str) || r01Var == null || (iIndexOf = str.indexOf(44)) < 0) {
            return false;
        }
        int length = str.length();
        boolean z = str.indexOf(";base64") > 0;
        int i = iIndexOf + 1;
        while (i < length && str.charAt(i) == ' ') {
            i++;
        }
        while (length > 0 && str.charAt(length - 1) == ' ') {
            length--;
        }
        int[] iArr = new int[1];
        while (i < length) {
            try {
                byte[] bArrA = a(str.substring(i, Math.min(length, i + 1024)), z, iArr);
                int i2 = iArr[0];
                if (i2 == 0) {
                    break;
                }
                i += i2;
                r01Var.write(bArrA, 0, bArrA.length);
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        }
        return true;
    }

    public static boolean i(String str, OutputStream outputStream) {
        int iIndexOf;
        if (!e(str) || outputStream == null || (iIndexOf = str.indexOf(44)) < 0) {
            return false;
        }
        int length = str.length();
        boolean z = str.indexOf(";base64") > 0;
        int i = iIndexOf + 1;
        while (i < length && str.charAt(i) == ' ') {
            i++;
        }
        while (length > 0 && str.charAt(length - 1) == ' ') {
            length--;
        }
        int[] iArr = new int[1];
        while (i < length) {
            try {
                byte[] bArrA = a(str.substring(i, Math.min(length, i + 1024)), z, iArr);
                int i2 = iArr[0];
                if (i2 == 0) {
                    break;
                }
                i += i2;
                outputStream.write(bArrA);
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        }
        return true;
    }
}
