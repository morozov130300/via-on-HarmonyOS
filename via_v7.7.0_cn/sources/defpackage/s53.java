package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class s53 extends r53 {
    public static String A(String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int i = 0;
        int iS = w53.S(str, str2, 0, z);
        if (iS < 0) {
            return str;
        }
        int length = str2.length();
        int iA = tc2.a(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iS);
            sb.append(str3);
            i = iS + length;
            if (iS >= str.length()) {
                break;
            }
            iS = w53.S(str, str2, iS + iA, z);
        } while (iS > 0);
        sb.append((CharSequence) str, i, str.length());
        return sb.toString();
    }

    public static /* synthetic */ String B(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return z(str, c, c2, z);
    }

    public static /* synthetic */ String C(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return A(str, str2, str3, z);
    }

    public static final boolean D(String str, String str2, int i, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2, i) : w(str, i, str2, 0, str2.length(), z);
    }

    public static boolean E(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2) : w(str, 0, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean F(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return D(str, str2, i, z);
    }

    public static /* synthetic */ boolean G(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return E(str, str2, z);
    }

    public static final String o(char[] cArr) {
        cArr.getClass();
        return new String(cArr);
    }

    public static String p(byte[] bArr) {
        bArr.getClass();
        return new String(bArr, kx.b);
    }

    public static final String q(byte[] bArr, int i, int i2, boolean z) {
        bArr.getClass();
        t.Companion.a(i, i2, bArr.length);
        if (!z) {
            return new String(bArr, i, i2 - i, kx.b);
        }
        CharsetDecoder charsetDecoderNewDecoder = kx.b.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i, i2 - i)).toString();
        string.getClass();
        return string;
    }

    public static /* synthetic */ String r(byte[] bArr, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return q(bArr, i, i2, z);
    }

    public static byte[] s(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(kx.b);
        bytes.getClass();
        return bytes;
    }

    public static final boolean t(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.endsWith(str2) : w(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean u(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return t(str, str2, z);
    }

    public static boolean v(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static boolean w(String str, int i, String str2, int i2, int i3, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static String y(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length != 1) {
            StringBuilder sb = new StringBuilder(charSequence.length() * i);
            if (1 <= i) {
                while (true) {
                    sb.append(charSequence);
                    if (i2 == i) {
                        break;
                    }
                    i2++;
                }
            }
            return sb.toString();
        }
        char cCharAt = charSequence.charAt(0);
        char[] cArr = new char[i];
        for (int i3 = 0; i3 < i; i3++) {
            cArr[i3] = cCharAt;
        }
        return new String(cArr);
    }

    public static final String z(String str, char c, char c2, boolean z) {
        str.getClass();
        if (!z) {
            String strReplace = str.replace(c, c2);
            strReplace.getClass();
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (jx.f(cCharAt, c, z)) {
                cCharAt = c2;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }
}
