package defpackage;

import android.util.Base64;
import java.net.IDN;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class yv0 {
    public static String a(String str) {
        if (str == null) {
            str = "";
        }
        try {
            Charset charset = j20.a;
            return new String(Base64.decode(str.getBytes(charset), 0), charset).trim();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String b(String str) {
        if (str == null) {
            str = "";
        }
        return Base64.encodeToString(str.getBytes(j20.a), 0);
    }

    public static String c(String... strArr) {
        String string;
        String strD = "";
        if (strArr != null && strArr.length != 0) {
            if (strArr.length == 1) {
                string = strArr[0];
            } else {
                StringBuilder sb = new StringBuilder();
                for (String str : strArr) {
                    if (str == null) {
                        str = "__NULL__";
                    }
                    sb.append(str);
                }
                string = sb.toString();
            }
            if (string != null && !string.isEmpty()) {
                strD = d(string);
                if (strD.isEmpty()) {
                    return Integer.toHexString(string.hashCode());
                }
            }
        }
        return strD;
    }

    public static String d(String str) {
        return (str == null || str.isEmpty()) ? "" : e(str.getBytes(j20.a));
    }

    public static String e(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(String.format("%02X", Byte.valueOf(b)));
                }
                return sb.toString();
            } catch (NoSuchAlgorithmException e) {
                he3.b(e);
            }
        }
        return "";
    }

    public static String f(String str) {
        byte[] bArrDigest;
        boolean z;
        try {
            bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            z = true;
        } catch (Exception e) {
            e.printStackTrace();
            bArrDigest = null;
            z = false;
        }
        if (!z || bArrDigest == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
        for (byte b : bArrDigest) {
            int i = b & 255;
            if (i < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString();
    }

    public static String g(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return IDN.toUnicode(str);
            } catch (Exception e) {
                he3.b(e);
            }
        }
        return str;
    }

    public static String h(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        try {
            return URLDecoder.decode(str, j20.b);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String i(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        try {
            return URLEncoder.encode(str, j20.b).replace("+", "%20");
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }
}
