package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sj3 {
    public static final sj3 a = new sj3();

    public final String a(String str, String str2) {
        cw0 cw0Var = cw0.a;
        if (str == null) {
            str = "";
        }
        String strC = cw0Var.c(str);
        if (str2 == null || str2.length() == 0) {
            str2 = "Untitled";
        }
        String str3 = "<head><title>" + cw0Var.c(str2) + "</title><meta charset=\"utf-8\" name=\"viewport\" content=\"width=device-width, initial-scale=1, user-scalable=no, minimal-ui\"><style>body{font-family:-apple-system;text-align:center;margin-top:120px;color:black}@media(prefers-color-scheme:dark){body{color:white}}</style></head><body>" + strC + "</body>";
        String strF = cw0Var.f(str3);
        if (strF != null) {
            str3 = strF;
        }
        return "data:text/html,".concat(str3);
    }

    public final String b(String str) {
        int iV;
        if (str != null && str.length() != 0 && !s53.G(str, "https://fastly.jsdelivr.net/", false, 2, null)) {
            if (str.length() > 25 && s53.G(str, "https://cdn.jsdelivr.net/", false, 2, null)) {
                return "https://fastly.jsdelivr.net/".concat(str.substring(25));
            }
            if (str.length() > 34 && s53.G(str, "https://raw.githubusercontent.com/", false, 2, null)) {
                int iV2 = w53.V(str, '/', 34, false, 4, null);
                if (iV2 < 0 || (iV = w53.V(str, '/', iV2 + 1, false, 4, null)) <= 0) {
                    return null;
                }
                return "https://fastly.jsdelivr.net/gh/" + str.substring(34, iV) + '@' + str.substring(iV + 1);
            }
            if (str.length() > 19 && s53.G(str, "https://github.com/", false, 2, null)) {
                int iW = w53.W(str, "/blob/", 19, false, 4, null);
                if (iW == -1 || iW >= str.length() - 6) {
                    return null;
                }
                return "https://fastly.jsdelivr.net/gh/".concat(str.substring(19, iW) + '@' + str.substring(iW + 6));
            }
            if (str.length() > 18 && s53.G(str, "https://unpkg.com/", false, 2, null)) {
                return "https://fastly.jsdelivr.net/npm/".concat(str.substring(18));
            }
        }
        return null;
    }

    public final String c(String str) {
        int iC0;
        int iC1;
        String strG = g(str);
        if (strG.length() == 0) {
            return "";
        }
        if (p(strG) || (iC0 = w53.c0(strG, '.', 0, false, 6, null)) < 0 || (iC1 = w53.c0(strG, '.', iC0 - 1, false, 4, null)) < 0) {
            return strG;
        }
        String strSubstring = strG.substring(iC0 + 1);
        Locale locale = Locale.ROOT;
        String lowerCase = strSubstring.toLowerCase(locale);
        lowerCase.getClass();
        int i = iC1 + 1;
        String lowerCase2 = strG.substring(i, iC0).toLowerCase(locale);
        lowerCase2.getClass();
        if (s53.v("io", lowerCase, true) && s53.v("github", lowerCase2, true)) {
            int iC2 = w53.c0(strG, '.', iC1 - 1, false, 4, null);
            if (iC2 >= 0) {
                return strG.substring(iC2 + 1);
            }
        } else {
            String[] strArr = {"com", "net", "org", "gov", "co", "edu"};
            for (int i2 = 0; i2 < 6; i2++) {
                if (s53.v(strArr[i2], lowerCase, true)) {
                    return strG.substring(i);
                }
            }
            int iC3 = w53.c0(strG, '.', iC1 - 1, false, 4, null);
            if (iC3 >= 0) {
                return strG.substring(iC3 + 1);
            }
        }
        return strG;
    }

    public final String d(String str) {
        int[] iArrE = e(str);
        if (iArrE == null || iArrE.length != 2 || str == null) {
            return null;
        }
        String lowerCase = str.substring(iArrE[0], iArrE[1]).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public final int[] e(String str) {
        if (str != null && str.length() != 0) {
            int length = str.length();
            int i = -1;
            for (int length2 = str.length() - 1; -1 < length2; length2--) {
                char cCharAt = str.charAt(length2);
                if (cCharAt == '#' || cCharAt == '?') {
                    length = length2;
                } else if (cCharAt != '.') {
                    if (cCharAt == '/') {
                        if (i != -1 && i <= length && (length2 < 2 || str.charAt(length2 - 1) != '/' || str.charAt(length2 - 2) != ':')) {
                            break;
                            break;
                            break;
                        }
                        return null;
                    }
                } else if (i == -1 || i > length) {
                    i = length2 + 1;
                }
            }
            if (i != -1 && i < length) {
                return new int[]{i, length};
            }
        }
        return null;
    }

    public final String f(String str) {
        int iW;
        if (str == null || (iW = w53.W(str, "://", 0, false, 6, null)) == -1) {
            return "";
        }
        int i = iW + 3;
        int iV = w53.V(str, '/', i, false, 4, null);
        if (iV == -1) {
            iV = str.length();
        }
        return str.substring(i, iV);
    }

    public final String g(String str) {
        int iW;
        if (str == null || (iW = w53.W(str, "://", 0, false, 6, null)) == -1) {
            return "";
        }
        int i = iW + 3;
        int iV = w53.V(str, '/', i, false, 4, null);
        if (iV == -1) {
            iV = str.length();
        }
        String strSubstring = str.substring(i, iV);
        int iV2 = w53.V(strSubstring, ':', 0, false, 6, null);
        return iV2 != -1 ? strSubstring.substring(0, iV2) : strSubstring;
    }

    public final String h(String str, String str2, boolean z) {
        int iV;
        String str3;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || (iV = w53.V(str, '?', 0, false, 6, null)) < 0) {
            return null;
        }
        int iV2 = w53.V(str, '#', 0, false, 6, null);
        if (iV2 < 0) {
            iV2 = str.length();
        }
        int i = iV2;
        int i2 = iV + 1;
        while (i2 < i) {
            int iV3 = w53.V(str, '&', i2, false, 4, null);
            int iMin = iV3 < 0 ? i : Math.min(iV3, i);
            int i3 = iMin - i2;
            if (i3 == str2.length() - 1 && w53.O(str2, '=', false, 2, null)) {
                int i4 = i2;
                String str4 = str2;
                boolean zW = s53.w(str, i4, str4, 0, i3, (16 & 16) != 0 ? false : false);
                i2 = i4;
                str3 = str4;
                if (zW) {
                    return "";
                }
            } else {
                str3 = str2;
            }
            if (str3.length() + i2 <= iMin && s53.F(str, str3, i2, false, 4, null)) {
                String strSubstring = str.substring(i2 + str3.length(), iMin);
                return z ? cw0.a.e(strSubstring) : strSubstring;
            }
            i2 = iMin + 1;
            str2 = str3;
        }
        return null;
    }

    public final String i(String str, String str2, int i, boolean z) {
        String str3;
        char cCharAt;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || str2.length() + i >= str.length()) {
            return null;
        }
        int length = str2.length();
        int i2 = i;
        while (true) {
            str3 = str;
            String str4 = str2;
            int iW = w53.W(str3, str4, i2, false, 4, null);
            if (iW >= 0) {
                if (iW > 0 && ((cCharAt = str3.charAt(iW - 1)) == '&' || cCharAt == '?')) {
                    i2 = iW + length;
                    break;
                }
                i2 = iW + length;
                if (i2 < 0) {
                    break;
                }
                str = str3;
                str2 = str4;
            } else {
                return null;
            }
        }
        int iV = w53.V(str3, '&', i2, false, 4, null);
        int iV2 = w53.V(str3, '#', i2, false, 4, null);
        if (iV2 > 0 && (iV2 < iV || iV < 0)) {
            iV = iV2;
        }
        if (iV < 0) {
            iV = str3.length();
        }
        return z ? cw0.a.e(str3.substring(i2, iV)) : str3.substring(i2, iV);
    }

    public final boolean j(String str) {
        return str != null && str.length() > 6 && s53.v(str.substring(0, 6), "about:", true);
    }

    public final boolean k(String str) {
        if (str == null || str.length() < 2 || str.length() > 4) {
            return false;
        }
        re3 re3Var = re3.a;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (re3Var.b(lowerCase)) {
            case 28452687:
            case 64265976:
            case 81264632:
            case 126179678:
            case 165189410:
            case 332272014:
            case 349563905:
            case 386741379:
            case 389695411:
            case 401942050:
            case 549370325:
            case 689844662:
            case 763428773:
            case 796594828:
            case 800031551:
            case 819479319:
            case 932348892:
            case 985168431:
            case 994678331:
            case 1007696517:
            case 1115827628:
            case 1172229415:
            case 1173231464:
            case 1307856461:
            case 1454795260:
            case 1558932844:
            case 1592227892:
            case 1625637477:
            case 1693611228:
            case 1739555145:
            case 1760659091:
            case 1775475377:
            case 1999275047:
            case 2013460932:
            case 2015764437:
            case 2061805411:
            case 2093577775:
                return true;
            default:
                return false;
        }
    }

    public final boolean l(String str) {
        return str != null && str.length() > 4 && s53.v(str.substring(0, 5), "data:", true);
    }

    public final boolean m(String str) {
        return str != null && str.length() > 6 && s53.v(str.substring(0, 7), "file://", true);
    }

    public final boolean n(String str) {
        return str != null && str.length() > 6 && s53.v(str.substring(0, 7), "http://", true);
    }

    public final boolean o(String str) {
        return str != null && str.length() > 7 && s53.v(str.substring(0, 8), "https://", true);
    }

    public final boolean p(String str) {
        if (s53.G(str, "[", false, 2, null) || w53.L(str, ":", false, 2, null)) {
            return true;
        }
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '.') {
                i++;
            } else if (ai1.b(cCharAt, 48) < 0 || ai1.b(cCharAt, 57) > 0) {
                return false;
            }
        }
        return i == 3;
    }

    public final boolean q(String str) {
        return str != null && str.length() > 10 && s53.v(str.substring(0, 11), "javascript:", true);
    }

    public final boolean r(String str) {
        if (p(str)) {
            return true;
        }
        int length = a63.W0(str) == '.' ? str.length() - 1 : str.length();
        int iC0 = w53.c0(str, '.', length - 1, false, 4, null);
        int i = iC0 + 1;
        if (i == 0) {
            return true;
        }
        re3 re3Var = re3.a;
        String strSubstring = str.substring(i, length);
        Locale locale = Locale.ROOT;
        String lowerCase = strSubstring.toLowerCase(locale);
        lowerCase.getClass();
        switch (re3Var.b(lowerCase)) {
            case 186586613:
                String lowerCase2 = str.substring(w53.c0(str, '.', iC0 - 1, false, 4, null) + 1, iC0).toLowerCase(locale);
                lowerCase2.getClass();
                return re3Var.b(lowerCase2) == 233246255;
            case 233246255:
            case 689013009:
            case 884420632:
            case 1578185509:
                return true;
            default:
                return false;
        }
    }

    public final boolean s(String str) {
        String strC;
        int i;
        Integer numL;
        int iIntValue;
        if (!u(str)) {
            return false;
        }
        rj3.a aVar = rj3.j;
        rj3 rj3VarB = aVar.b(str);
        if (!rj3VarB.s() || (strC = rj3VarB.c()) == null) {
            return false;
        }
        String strR0 = w53.r0(aVar.a(strC), ".");
        if (s53.u(strR0, ".local", false, 2, null)) {
            return strR0.length() > 6;
        }
        if (!w53.A0(strR0, '[', false, 2, null) || !w53.O(strR0, ']', false, 2, null)) {
            List<String> listX0 = w53.x0(strR0, new char[]{'.'}, false, 0, 6, null);
            if (listX0.size() == 4) {
                if (!listX0.isEmpty()) {
                    for (String str2 : listX0) {
                        int length = str2.length();
                        if (1 <= length && length < 4 && (str2.length() == 1 || str2.charAt(0) != '0')) {
                            for (int i2 = 0; i2 < str2.length(); i2++) {
                                char cCharAt = str2.charAt(i2);
                                if ('0' <= cCharAt && cCharAt < ':') {
                                }
                            }
                            if (Integer.parseInt(str2) <= 255) {
                            }
                        }
                    }
                }
                return ai1.a(listX0.get(0), "10") || (ai1.a(listX0.get(0), "172") && 16 <= (i = Integer.parseInt((String) listX0.get(1))) && i < 32) || ((ai1.a(listX0.get(0), "192") && ai1.a(listX0.get(1), "168")) || (ai1.a(listX0.get(0), "169") && ai1.a(listX0.get(1), "254")));
            }
            return false;
        }
        String strK0 = w53.K0(strR0.substring(1, w53.Q(strR0)), '%', null, 2, null);
        String strK1 = w53.K0(strK0, ':', null, 2, null);
        if (strK1.length() != 4 || (numL = r53.l(strK1, 16)) == null || ((64512 > (iIntValue = numL.intValue()) || iIntValue >= 65024) && (65152 > iIntValue || iIntValue >= 65216))) {
            return false;
        }
        List listX1 = w53.x0(strK0, new char[]{':'}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX1) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (w53.L(strK0, "::", false, 2, null)) {
            if (arrayList.size() >= 8 || w53.W(strK0, "::", 0, false, 6, null) != w53.d0(strK0, "::", 0, false, 6, null)) {
                return false;
            }
        } else if (arrayList.size() != 8) {
            return false;
        }
        if (w53.O(strK0, ':', false, 2, null) && !s53.u(strK0, "::", false, 2, null)) {
            return false;
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            String str3 = (String) obj2;
            if (str3.length() <= 4) {
                for (int i4 = 0; i4 < str3.length(); i4++) {
                    char cCharAt2 = str3.charAt(i4);
                    if (('0' <= cCharAt2 && cCharAt2 < ':') || ('a' <= cCharAt2 && cCharAt2 < 'g')) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean t(String str) {
        if (str == null || str.length() < 2 || str.length() > 5) {
            return false;
        }
        re3 re3Var = re3.a;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (re3Var.b(lowerCase)) {
            case 3847354:
            case 9568862:
            case 81264632:
            case 81930561:
            case 107123353:
            case 126179678:
            case 140994747:
            case 172819050:
            case 190100404:
            case 313906034:
            case 324664358:
            case 349563905:
            case 394057630:
            case 401942050:
            case 414455207:
            case 415430052:
            case 428139183:
            case 479113676:
            case 512218191:
            case 521295666:
            case 560628411:
            case 608526472:
            case 622106444:
            case 687482999:
            case 718140131:
            case 733429268:
            case 807282548:
            case 831243175:
            case 838714884:
            case 843086363:
            case 846958475:
            case 851561760:
            case 855761738:
            case 912646323:
            case 917017690:
            case 930611925:
            case 937672157:
            case 957034884:
            case 985168431:
            case 994678331:
            case 1000779705:
            case 1014739318:
            case 1103121146:
            case 1108586424:
            case 1123614135:
            case 1155674324:
            case 1161994020:
            case 1215239210:
            case 1234200878:
            case 1319876930:
            case 1321096783:
            case 1387028997:
            case 1413036331:
            case 1458270773:
            case 1558932844:
            case 1583569252:
            case 1625637477:
            case 1734170793:
            case 1739555145:
            case 1740189627:
            case 1768878331:
            case 1778226052:
            case 1792002250:
            case 1809528708:
            case 1810343100:
            case 1876522621:
            case 1944662444:
            case 1990761014:
            case 1999275047:
            case 2015764437:
            case 2022745637:
            case 2061805411:
            case 2072937858:
            case 2075848807:
            case 2093577775:
                return true;
            default:
                return false;
        }
    }

    public final boolean u(String str) {
        if (str == null || str.length() <= 6) {
            return false;
        }
        return n(str) || o(str);
    }

    public final boolean v(String str) {
        return rj3.j.b(str).s();
    }

    public final boolean w(String str) {
        return str != null && str.length() > 12 && s53.v(str.substring(0, 12), "view-source:", true);
    }

    public final String x(String str, String str2) {
        rj3.a aVar = rj3.j;
        rj3 rj3VarB = aVar.b(str);
        if (str == null || str.length() == 0 || !rj3VarB.s()) {
            return pi3.a.i(str2, str);
        }
        String string = w53.M0(str).toString();
        StringBuilder sb = new StringBuilder();
        int[] iArrD = rj3VarB.d();
        if (!rj3VarB.n()) {
            if (iArrD != null) {
                String strC = rj3VarB.c();
                if (strC == null) {
                    strC = string.substring(iArrD[0], iArrD[1]);
                }
                sb.append(r(aVar.a(strC)) ? "http://" : "https://");
            } else {
                sb.append("http://");
            }
        }
        if (iArrD != null) {
            sb.append(string.substring(0, iArrD[0]));
            if (u(string)) {
                sb.append(ha2.a.e(aVar.a(string.substring(iArrD[0], iArrD[1]))));
            } else {
                sb.append(string.substring(iArrD[0], iArrD[1]));
            }
            if (iArrD[1] < string.length()) {
                sb.append(string.substring(iArrD[1]));
            }
            uh3 uh3Var = uh3.a;
        } else if (q(string)) {
            sb.append("javascript:");
            sb.append(string.substring(11));
        } else {
            sb.append(string);
        }
        return sb.toString();
    }
}
