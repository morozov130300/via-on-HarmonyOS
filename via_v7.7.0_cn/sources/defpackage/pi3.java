package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pi3 {
    public static final pi3 a = new pi3();

    public final String a(String str, Integer num) {
        String str2;
        int iW;
        if (str == null || str.length() == 0) {
            return "";
        }
        int length = str.length();
        if (sj3.a.u(str)) {
            str2 = str;
            iW = w53.W(str2, "://", 0, false, 6, null) + 3;
            length -= w53.V(str2, '/', iW, false, 4, null) == length + (-1) ? 1 : 0;
        } else {
            str2 = str;
            iW = 0;
        }
        if (num == null) {
            return str2.substring(iW, Math.min(iW + 256, length));
        }
        if (length - iW <= num.intValue()) {
            return str2.substring(iW, length);
        }
        if (num.intValue() <= 3) {
            return s53.y(".", num.intValue());
        }
        int iIntValue = num.intValue() - 3;
        int i = iIntValue / 2;
        return str2.substring(iW, tc2.a(w62.a(str2, (iIntValue + iW) - i, false), iW)) + "..." + str2.substring(tc2.b(w62.a(str2, length - i, true), length), length);
    }

    public final int b(String str, char c, int i) {
        if (str != null && i < str.length()) {
            int iV = w53.V("''\"\"{}()[]<>「」『』【】〔〕〖〗〘〙〚〛（）［］｛｝＜＞〈〉《》‘’“”", c, 0, false, 6, null);
            char cCharAt = (iV < 0 || iV % 2 != 0) ? ' ' : "''\"\"{}()[]<>「」『』【】〔〕〖〗〘〙〚〛（）［］｛｝＜＞〈〉《》‘’“”".charAt(iV + 1);
            int length = str.length();
            while (i < length) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == cCharAt || ix.a.e(cCharAt2)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public final String c(String str) {
        String strG = sj3.a.g(str);
        if (strG.length() >= 2) {
            int iV = w53.V(strG, '.', 0, false, 6, null);
            if (iV == 1 && strG.charAt(0) == 'm' && w53.V(strG, '.', iV + 1, false, 4, null) != -1) {
                return strG.substring(2);
            }
            if (iV == 3 && s53.G(strG, "www", false, 2, null) && w53.V(strG, '.', iV + 1, false, 4, null) != -1) {
                return strG.substring(4);
            }
        }
        return strG;
    }

    public final String d(String str, String str2, String str3, int i) {
        str3.getClass();
        if (str == null || str.length() == 0) {
            return (str2 == null || str2.length() == 0) ? str3 : a63.Y0(c(str2), i);
        }
        return a63.Y0(str, i);
    }

    public final String e(String str) {
        return a(str, null);
    }

    public final List f(String str) {
        int iW;
        int i;
        if (str == null || str.length() < 8) {
            return lz.h();
        }
        String string = w53.M0(str).toString();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < string.length() && (iW = w53.W(string, "://", i2, false, 4, null)) >= 0) {
            if (iW >= 5 && s53.v(string.substring(iW - 5, iW), "https", true)) {
                i = -5;
            } else if (iW < 4 || !s53.v(string.substring(iW - 4, iW), "http", true)) {
                i2 = iW + 3;
            } else {
                i = -4;
            }
            int i3 = i + iW;
            int i4 = iW + 3;
            int iB = b(string, i3 > 0 ? string.charAt(i3 - 1) : ' ', i4);
            if (iB < 0) {
                if (i3 == 0) {
                    return lz.h();
                }
                iB = string.length();
            }
            if (iB > i4) {
                String strSubstring = string.substring(i3, iB);
                if (sj3.a.v(strSubstring)) {
                    arrayList.add(strSubstring);
                }
            }
            i2 = iB + 1;
        }
        return arrayList;
    }

    public final String g(String str) {
        if (str == null || str.length() < 8) {
            return str;
        }
        int iW = w53.W(str, "://", 0, false, 6, null);
        if (iW < 4) {
            return str;
        }
        if (iW >= 5 && !s53.v("https", str.substring(iW - 5, iW), true) && !s53.v("http", str.substring(iW - 4, iW), true)) {
            return str;
        }
        int i = iW + 3;
        int iV = w53.V(str, '/', i, false, 4, null);
        int iW2 = w53.W(str, "xn--", i, false, 4, null);
        int i2 = (iW2 <= 0 || iW2 < iV) ? iW2 : -1;
        if (iV < 0) {
            if (i2 < 0) {
                return str;
            }
            return str.substring(0, i) + ha2.a.c(str.substring(i));
        }
        int iV2 = w53.V(str, '%', iV + 1, false, 4, null);
        if (i2 < 0 && iV2 < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (i2 > 0) {
            sb.append(str.substring(0, i));
            sb.append(ha2.a.c(str.substring(i, iV)));
        } else {
            sb.append(str.substring(0, iV));
        }
        if (iV2 > 0) {
            sb.append(str.substring(iV, iV2));
            sb.append(cw0.a.e(str.substring(iV2)));
        } else {
            sb.append(str.substring(iV));
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    public final String h(String str, String str2) {
        String str3;
        String str4;
        String str5;
        int i;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return null;
        }
        int iV = w53.V(str2, '/', 8, false, 4, null);
        String str6 = str2;
        int iW = -1;
        if (iV > 0) {
            int iV2 = w53.V(str, '/', 8, false, 4, null);
            String str7 = str;
            if (iV2 < 0) {
                return null;
            }
            if (iV2 == iV && s53.G(str7, str6.substring(0, iV - 1), false, 2, null)) {
                i = iV2;
            } else {
                String[] strArr = {".baidu.com", ".bing.com", "/www.google.com", ".sogou.com"};
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        i = iV2;
                        i2 = -1;
                        break;
                    }
                    String str8 = strArr[i2];
                    if (w53.d0(str6, str8, iV, false, 4, null) > 0) {
                        i = iV2;
                        if (w53.d0(str7, str8, i, false, 4, null) > 0) {
                            break;
                        }
                    } else {
                        i = iV2;
                    }
                    i2++;
                    str7 = str;
                    str6 = str2;
                    iV2 = i;
                }
                if (i2 < 0) {
                    return null;
                }
            }
            int i3 = i;
            if (w53.d0(str, ".baidu.com", i, false, 4, null) <= 0 || w53.W(str2, "/s?", iV, false, 4, null) <= 0) {
                str3 = str;
            } else {
                str3 = str;
                if (w53.W(str, "/s?", i3, false, 4, null) < 0) {
                    return null;
                }
            }
        } else {
            str3 = str;
        }
        int iW2 = w53.W(str2, "%s", 0, false, 6, null);
        if (iW2 < 0) {
            iW2 = w53.W(str2, "%S", 0, false, 6, null);
        }
        if (iW2 < 0) {
            iW2 = w53.W(str2, "%@", 0, false, 6, null);
        }
        if (iW2 < 0) {
            iW2 = str2.length();
        }
        int i4 = iW2;
        if (i4 == 0 && str2.length() == 2) {
            return str3;
        }
        int iV3 = w53.V(str2, '?', 0, false, 6, null);
        if (iV < 0) {
            if (!s53.G(str3, str2.substring(0, (iV3 <= 0 || i4 <= iV3) ? i4 : iV3), false, 2, null)) {
                return null;
            }
        }
        if (iV3 < 0 || i4 < iV3) {
            if (!s53.G(str3, str2.substring(0, i4), false, 2, null)) {
                return null;
            }
            if (i4 != str2.length() && i4 != str2.length() - 2) {
                String str9 = str3;
                int iW3 = w53.W(str9, str2.substring(i4 + 2), i4, false, 4, null);
                if (iW3 < 0) {
                    return null;
                }
                return cw0.a.e(str9.substring(i4, iW3));
            }
            int iV4 = w53.V(str3, '?', i4, false, 4, null);
            if (iV4 < 0) {
                str4 = str;
                iV4 = w53.V(str4, '#', i4, false, 4, null);
            } else {
                str4 = str;
            }
            if (iV4 < 0) {
                iV4 = str4.length();
            }
            return cw0.a.e(str4.substring(i4, iV4));
        }
        int iC0 = w53.c0(str2, '&', i4, false, 4, null);
        if (iC0 >= 0) {
            iV3 = Math.max(iV3, iC0);
        }
        int i5 = iV3 + 1;
        if (i5 >= i4) {
            return null;
        }
        String strSubstring = str2.substring(i5, i4);
        sj3 sj3Var = sj3.a;
        String strI = sj3Var.i(str3, strSubstring, 0, false);
        if (strI == null && w53.d0(str2, ".baidu.com", iV, false, 4, null) > 0) {
            strSubstring = "wd=";
            strI = sj3Var.i(str3, "wd=", 0, false);
        }
        String str10 = strI;
        if (str10 == null || i4 == str2.length() || i4 == str2.length() - 2) {
            if (str10 == null) {
                return null;
            }
            return cw0.a.e(str10);
        }
        String strI2 = sj3Var.i(str2, strSubstring, iV3, false);
        if (strI2 == null || str10.length() < strI2.length() - 2) {
            return null;
        }
        if (strI2.length() == 2) {
            return cw0.a.e(str10);
        }
        int iW4 = w53.W(strI2, "%s", 0, false, 6, null);
        if (iW4 < 0) {
            iW4 = w53.W(strI2, "%S", 0, false, 6, null);
        }
        if (iW4 < 0) {
            iW4 = w53.W(strI2, "%@", 0, false, 6, null);
        }
        int i6 = iW4;
        if (i6 < 0) {
            str5 = str10;
        } else {
            str5 = str10;
            iW = w53.W(str5, strI2.substring(i6 + 2), 0, false, 6, null);
        }
        if (iW < 0) {
            return null;
        }
        return cw0.a.e(str5.substring(i6, iW));
    }

    public final String i(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return str2;
        }
        String strF = cw0.a.f(w53.M0(str2).toString());
        if (strF == null) {
            strF = "";
        }
        StringBuilder sb = new StringBuilder();
        int iW = w53.W(str, "%@", 0, false, 6, null);
        if (iW < 0) {
            iW = w53.W(str, "%s", 0, false, 6, null);
        }
        if (iW < 0) {
            iW = w53.W(str, "%S", 0, false, 6, null);
        }
        if (iW == 0 && str.length() == 2) {
            return str2;
        }
        if (iW >= 0) {
            sb.append(str.substring(0, iW));
            sb.append(strF);
            sb.append(str.substring(iW + 2));
        } else {
            sb.append(str);
            sb.append(strF);
        }
        return sb.toString();
    }
}
