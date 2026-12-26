package defpackage;

import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.text.BreakIterator;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class w62 {
    public static final int a(String str, int i, boolean z) {
        str.getClass();
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        if (characterInstance.isBoundary(i)) {
            return i;
        }
        return z ? characterInstance.following(i) : characterInstance.preceding(i);
    }

    public static final long b() {
        return System.currentTimeMillis();
    }

    public static final String c(String str, String str2) {
        URL url;
        str.getClass();
        if (str.length() > 5 && s53.E(str, "data:", true)) {
            return str;
        }
        if (str2 != null) {
            try {
                url = new URL(str2);
            } catch (Exception unused) {
                return null;
            }
        } else {
            url = null;
        }
        return new URL(url, str).toURI().toString();
    }

    public static final String d(String str) {
        if (str != null && str.length() != 0) {
            try {
                String strDecode = URLDecoder.decode(str, "UTF-8");
                strDecode.getClass();
                if (w53.V(strDecode, (char) 65533, 0, false, 6, null) < 0) {
                    return strDecode;
                }
            } catch (Exception unused) {
            }
        }
        return str;
    }

    public static final String e(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        try {
            String strEncode = URLEncoder.encode(str, "UTF-8");
            strEncode.getClass();
            return s53.C(strEncode, "+", "%20", false, 4, null);
        } catch (Exception unused) {
            return str;
        }
    }

    public static final String f() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        return string;
    }
}
