package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ha2 {
    public static final ha2 a = new ha2();

    public final int a(int i, int i2, boolean z) {
        int i3 = z ? i / 700 : i / 2;
        int i4 = i3 + (i3 / i2);
        int i5 = 0;
        while (i4 > 455) {
            i4 /= 35;
            i5 += 36;
        }
        return i5 + ((i4 * 36) / (i4 + 38));
    }

    public final String b(String str) {
        int i;
        if (str == null || str.length() == 0 || !s53.G(str, "xn--", false, 2, null)) {
            return str;
        }
        String strS0 = a63.S0(str, 4);
        ArrayList arrayList = new ArrayList();
        int iC0 = w53.c0(strS0, '-', 0, false, 6, null);
        if (iC0 > -1) {
            arrayList.addAll(a63.a1(strS0.substring(0, iC0)));
        }
        int length = iC0 + 1;
        if (length >= strS0.length()) {
            length = strS0.length();
        }
        int size = 128;
        int iA = 72;
        int i2 = 0;
        while (length < strS0.length()) {
            int i3 = 36;
            int i4 = i2;
            int i5 = 1;
            while (length < strS0.length()) {
                int i6 = length + 1;
                Integer numF = f(strS0.charAt(length));
                if (numF == null) {
                    return null;
                }
                int iIntValue = numF.intValue();
                i4 += iIntValue * i5;
                if (i3 <= iA) {
                    i = 1;
                } else {
                    i = i3 >= iA + 26 ? 26 : i3 - iA;
                }
                if (iIntValue >= i) {
                    i5 *= 36 - i;
                    i3 += 36;
                    length = i6;
                } else {
                    iA = a(i4 - i2, arrayList.size() + 1, i2 == 0);
                    size += i4 / (arrayList.size() + 1);
                    int size2 = i4 % (arrayList.size() + 1);
                    arrayList.add(size2, Character.valueOf((char) size));
                    i2 = size2 + 1;
                    length = i6;
                }
            }
            return null;
        }
        return tz.P(arrayList, "", null, null, 0, null, null, 62, null);
    }

    public final String c(String str) {
        int i;
        if (str == null || str.length() == 0) {
            return str;
        }
        int iW = w53.W(str, "xn--", 0, false, 6, null);
        if (iW < 0) {
            return str;
        }
        int iV = w53.V(str, '/', iW, false, 4, null);
        if (iV < 0) {
            iV = str.length();
        }
        StringBuilder sb = new StringBuilder();
        if (iW > 0) {
            sb.append(str.substring(0, iW));
        }
        while (true) {
            int i2 = iW + 4;
            int iMin = Math.min(w53.V(str, '.', i2, false, 4, null), iV);
            if (iMin < 0) {
                iMin = Math.min(w53.V(str, ':', i2, false, 4, null), iV);
            }
            i = iMin < 0 ? iV : iMin;
            sb.append(b(str.substring(iW, i)));
            iW = w53.W(str, "xn--", i2, false, 4, null);
            if (iW < 0 || iW >= iV) {
                break;
            }
            sb.append(str.substring(i, iW));
        }
        sb.append(str.substring(i));
        return sb.toString();
    }

    public final String d(String str) throws IOException {
        int i;
        if (str == null || str.length() == 0) {
            return str;
        }
        String strC = s53.C(str, "\u200b", "", false, 4, null);
        StringBuilder sb = new StringBuilder();
        int length = strC.length();
        int i2 = 0;
        while (true) {
            i = 128;
            if (i2 >= length) {
                break;
            }
            char cCharAt = strC.charAt(i2);
            if (cCharAt < 128) {
                sb.append(cCharAt);
            }
            i2++;
        }
        String string = sb.toString();
        int length2 = string.length();
        if (length2 == strC.length()) {
            return strC;
        }
        StringBuilder sb2 = new StringBuilder(string);
        if (length2 > 0) {
            sb2.append('-');
        }
        ArrayList arrayList = new ArrayList(strC.length());
        for (int i3 = 0; i3 < strC.length(); i3++) {
            arrayList.add(Integer.valueOf(strC.charAt(i3)));
        }
        int iA = 72;
        int i4 = length2;
        int i5 = 0;
        while (i4 < arrayList.size()) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                if (((Number) obj).intValue() >= i) {
                    arrayList2.add(obj);
                }
            }
            Integer num = (Integer) tz.T(arrayList2);
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue();
            int i7 = i5 + ((iIntValue - i) * (i4 + 1));
            int size2 = arrayList.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj2 = arrayList.get(i8);
                i8++;
                int iIntValue2 = ((Number) obj2).intValue();
                if (iIntValue2 < iIntValue) {
                    i7++;
                } else if (iIntValue2 == iIntValue) {
                    int i9 = 36;
                    int i10 = i7;
                    while (true) {
                        int i11 = i9 <= iA ? 1 : i9 >= iA + 26 ? 26 : i9 - iA;
                        if (i10 < i11) {
                            Character chG = g(i10);
                            if (chG == null) {
                                return null;
                            }
                            sb2.append(chG.charValue());
                            int i12 = i4 + 1;
                            boolean z = i4 == length2;
                            i4 = i12;
                            iA = a(i7, i12, z);
                            i7 = 0;
                            break;
                        }
                        int i13 = i10 - i11;
                        int i14 = 36 - i11;
                        Character chG2 = g(i11 + (i13 % i14));
                        if (chG2 == null) {
                            return null;
                        }
                        sb2.append(chG2.charValue());
                        i10 = i13 / i14;
                        i9 += 36;
                    }
                } else {
                    continue;
                }
            }
            i5 = i7 + 1;
            i = iIntValue + 1;
        }
        return "xn--" + ((Object) sb2);
    }

    public final String e(String str) {
        int i;
        if (str == null || str.length() == 0) {
            return str;
        }
        int iW = w53.W(str, "://", 0, false, 6, null);
        int i2 = iW < 0 ? 0 : iW + 3;
        int iV = w53.V(str, '/', i2, false, 4, null);
        if (iV < 0) {
            iV = w53.V(str, ':', i2, false, 4, null);
        }
        if (iV < 0) {
            iV = str.length();
        }
        StringBuilder sb = new StringBuilder();
        if (i2 > 0) {
            sb.append(str.substring(0, i2));
        }
        while (true) {
            int iMin = Math.min(w53.V(str, '.', i2, false, 4, null), iV);
            if (iMin < 0) {
                iMin = Math.min(w53.V(str, ':', i2, false, 4, null), iV);
            }
            i = iMin < 0 ? iV : iMin;
            sb.append(d(str.substring(i2, i)));
            int iV2 = w53.V(str, '.', i2, false, 4, null);
            if (iV2 < 0 || iV2 >= iV) {
                break;
            }
            i2 = iV2 + 1;
            sb.append(str.substring(i, i2));
        }
        sb.append(str.substring(i));
        return sb.toString();
    }

    public final Integer f(char c) {
        if ('a' <= c && c < '{') {
            return Integer.valueOf(c - 'a');
        }
        if ('A' <= c && c < '[') {
            return Integer.valueOf(c - 'A');
        }
        if ('0' > c || c >= ':') {
            return null;
        }
        return Integer.valueOf(c - 22);
    }

    public final Character g(int i) {
        if (i >= 0 && i < 26) {
            return Character.valueOf((char) (i + 97));
        }
        if (26 > i || i >= 36) {
            return null;
        }
        return Character.valueOf((char) (i + 22));
    }
}
