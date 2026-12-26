package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class sj {
    public static CharSequence a(byte[] bArr, int i) {
        return String.valueOf(c(bArr, i));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (c(r18, 11) == 255) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String b(final byte[] r18) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj.b(byte[]):java.lang.String");
    }

    public static final int c(byte[] bArr, int i) {
        return bArr[i] & 255;
    }

    public static final String d(String str, String str2, boolean z) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (!w53.K("\t\n\f\r", cCharAt, false, 2, null)) {
                if (cCharAt < ' ' || cCharAt == 127 || w53.K(str2, cCharAt, false, 2, null) || (z && cCharAt >= 128)) {
                    if (Character.isHighSurrogate(cCharAt) && i2 < str.length() && Character.isLowSurrogate(str.charAt(i2))) {
                        i2 = i + 2;
                    }
                    for (byte b : s53.s(str.substring(i, i2))) {
                        sb.append('%');
                        sb.append("0123456789ABCDEF".charAt((b & 255) >>> 4));
                        sb.append("0123456789ABCDEF".charAt(b & 15));
                    }
                } else {
                    sb.append(cCharAt);
                }
            }
            i = i2;
        }
        return sb.toString();
    }

    public static /* synthetic */ String e(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return d(str, str2, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:131:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x019f  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:90:0x01be  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String f(String str) {
        int iIntValue;
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zK = w53.K(" \t\r\n\f", str.charAt(!z ? i : length), false, 2, null);
            if (z) {
                if (!zK) {
                    break;
                }
                length--;
            } else if (zK) {
                i++;
            } else {
                z = true;
            }
        }
        String string = str.subSequence(i, length + 1).toString();
        int iV = w53.V(string, ':', 0, false, 6, null);
        if (iV < 0) {
            return str;
        }
        String lowerCase = string.substring(0, iV).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (!ai1.a(lowerCase, "http") && !ai1.a(lowerCase, "https")) {
            return str;
        }
        int i2 = iV + 1;
        while (i2 < string.length() && w53.K("/\\", string.charAt(i2), false, 2, null)) {
            i2++;
        }
        int iY = w53.Y(string, new char[]{'/', '\\', '?', '#'}, i2, false, 4, null);
        if (iY < 0) {
            iY = string.length();
        }
        String strSubstring = string.substring(i2, iY);
        int iC0 = w53.c0(strSubstring, '@', 0, false, 6, null);
        String strSubstring2 = strSubstring.substring(iC0 + 1);
        int iV2 = w53.V(strSubstring2, ':', w53.V(strSubstring2, ']', 0, false, 6, null) + 1, false, 4, null);
        String strB = w3.b(strSubstring2.substring(0, iV2 < 0 ? strSubstring2.length() : iV2));
        if (strB == null) {
            return str;
        }
        int i3 = ai1.a(lowerCase, "https") ? 443 : 80;
        String strSubstring3 = iV2 < 0 ? "" : strSubstring2.substring(iV2 + 1);
        if (strSubstring3.length() == 0) {
            iIntValue = i3;
        } else {
            Integer numK = r53.k(strSubstring3);
            if (numK == null) {
                return str;
            }
            int iIntValue2 = numK.intValue();
            if (1 > iIntValue2 || iIntValue2 >= 65536) {
                numK = null;
            }
            if (numK == null) {
                return str;
            }
            iIntValue = numK.intValue();
        }
        String strSubstring4 = string.substring(iY);
        String strK0 = w53.K0(strSubstring4, '#', null, 2, null);
        String strP0 = w53.p0(s53.B(w53.K0(strK0, '?', null, 2, null), '\\', '/', false, 4, null), "/");
        ArrayList arrayList = new ArrayList();
        List listX0 = w53.x0(strP0, new char[]{'/'}, false, 0, 6, null);
        Iterator it = listX0.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            int i5 = i4 + 1;
            List list = listX0;
            String strE = e((String) it.next(), " \"<>^`{}|/\\?#", false, 4, null);
            String lowerCase2 = strE.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            switch (lowerCase2.hashCode()) {
                case 46:
                    if (!lowerCase2.equals(".")) {
                        arrayList.add(strE);
                    } else if (i4 == lz.j(list)) {
                        arrayList.add("");
                    }
                    break;
                case 1472:
                    if (!lowerCase2.equals("..")) {
                        arrayList.add(strE);
                    } else {
                        qz.u(arrayList);
                        if (i4 == lz.j(list)) {
                            arrayList.add("");
                        }
                    }
                    break;
                case 37208:
                    if (!lowerCase2.equals("%2e")) {
                        arrayList.add(strE);
                    } else if (i4 == lz.j(list)) {
                        arrayList.add("");
                    }
                    break;
                case 1153494:
                    if (!lowerCase2.equals("%2e.")) {
                        arrayList.add(strE);
                    } else {
                        qz.u(arrayList);
                        if (i4 == lz.j(list)) {
                            arrayList.add("");
                        }
                    }
                    break;
                case 1407594:
                    if (!lowerCase2.equals(".%2e")) {
                        arrayList.add(strE);
                    } else {
                        qz.u(arrayList);
                        if (i4 == lz.j(list)) {
                            arrayList.add("");
                        }
                    }
                    break;
                case 1108500736:
                    if (!lowerCase2.equals("%2e%2e")) {
                        arrayList.add(strE);
                    } else {
                        qz.u(arrayList);
                        if (i4 == lz.j(list)) {
                            arrayList.add("");
                        }
                    }
                    break;
                default:
                    arrayList.add(strE);
                    break;
            }
            i4 = i5;
            listX0 = list;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(lowerCase);
        sb.append("://");
        if (iC0 >= 0) {
            String strSubstring5 = strSubstring.substring(0, iC0);
            String strE2 = e(w53.K0(strSubstring5, ':', null, 2, null), " \"':;<=>@[]^`{}|/\\?#", false, 4, null);
            String strE3 = e(w53.D0(strSubstring5, ':', ""), " \"':;<=>@[]^`{}|/\\?#", false, 4, null);
            if (strE2.length() > 0 || strE3.length() > 0) {
                sb.append(strE2);
                if (strE3.length() > 0) {
                    sb.append(':');
                    sb.append(strE3);
                }
                sb.append('@');
            }
        }
        if (w53.K(strB, ':', false, 2, null)) {
            sb.append('[');
            sb.append(strB);
            sb.append(']');
        } else {
            sb.append(strB);
        }
        if (iIntValue != i3) {
            sb.append(':');
            sb.append(iIntValue);
        }
        sb.append('/');
        sb.append(tz.P(arrayList, "/", null, null, 0, null, null, 62, null));
        if (w53.K(strK0, '?', false, 2, null)) {
            sb.append('?');
            sb.append(e(w53.F0(strK0, '?', null, 2, null), " \"'<>#", false, 4, null));
        }
        if (w53.K(strSubstring4, '#', false, 2, null)) {
            sb.append('#');
            sb.append(d(w53.F0(strSubstring4, '#', null, 2, null), "", false));
        }
        return sb.toString();
    }
}
