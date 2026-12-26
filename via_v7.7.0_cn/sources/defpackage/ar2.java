package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.text.CharCategory;
import kotlin.text.Regex;
import kotlin.text.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ar2 {
    public static final ar2 a = new ar2();

    public final String a(String str) {
        Integer numE;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '%') {
                if (cCharAt != '+') {
                    sb.append(cCharAt);
                } else {
                    sb.append(' ');
                }
                i++;
            } else {
                ArrayList arrayList = new ArrayList();
                while (i < str.length() && str.charAt(i) == '%') {
                    int i2 = i + 2;
                    if (i2 < str.length() && (numE = jx.e(str.charAt(i + 1), 16)) != null) {
                        int iIntValue = numE.intValue();
                        Integer numE2 = jx.e(str.charAt(i2), 16);
                        if (numE2 != null) {
                            arrayList.add(Byte.valueOf((byte) (numE2.intValue() | (iIntValue << 4))));
                            i += 3;
                        }
                    }
                    return str;
                }
                sb.append(s53.p(tz.Z(arrayList)));
            }
        }
        return sb.toString();
    }

    public final int b(String str) {
        switch (str.hashCode()) {
            case -2139978370:
                return !str.equals("GM.deleteValue") ? 0 : 1048576;
            case -2137539383:
                return !str.equals("GM_addStyle") ? 0 : 64;
            case -2133519533:
                return !str.equals("GM.getResourceUrl") ? 0 : 67108864;
            case -2119561308:
                return !str.equals("GM_notification") ? 0 : 262144;
            case -2033228435:
                return !str.equals("GM_addValueChangeListener") ? 0 : 8192;
            case -1319624471:
                return !str.equals("GM_xmlhttpRequest") ? 0 : 256;
            case -1283958948:
                return !str.equals("GM.setClipboard") ? 0 : 1073741824;
            case -1277925948:
                return !str.equals("GM_getResourceURL") ? 0 : 16;
            case -1193887625:
                return !str.equals("GM_unregisterMenuCommand") ? 0 : 131072;
            case -1113006537:
                return !str.equals("GM.setValue") ? 0 : 8388608;
            case -968599532:
                return !str.equals("GM_addElement") ? 0 : 128;
            case -961008776:
                return !str.equals("GM_getResourceText") ? 0 : 32;
            case -780817319:
                return !str.equals("GM_listValues") ? 0 : 4;
            case -627715853:
                return !str.equals("GM.notification") ? 0 : 134217728;
            case -551894077:
                return !str.equals("GM.getValue") ? 0 : 2097152;
            case -507350440:
                return !str.equals("GM.xmlHttpRequest") ? 0 : Integer.MIN_VALUE;
            case -314454035:
                return !str.equals("GM_openInTab") ? 0 : 32768;
            case -109892435:
                return !str.equals("GM_deleteValue") ? 0 : 8;
            case 110595393:
                return !str.equals("GM.registerMenuCommand") ? 0 : 536870912;
            case 516037992:
                return !str.equals("GM_setValue") ? 0 : 1;
            case 528383384:
                return !str.equals("GM.addStyle") ? 0 : 16777216;
            case 537170881:
                return !str.equals("GM_download") ? 0 : 2048;
            case 724773118:
                return !str.equals("GM.openInTab") ? 0 : 268435456;
            case 838415542:
                return !str.equals("GM.info") ? 0 : 524288;
            case 883668071:
                return !str.equals("GM_info") ? 0 : 4096;
            case 1077150452:
                return !str.equals("GM_getValue") ? 0 : 2;
            case 1182553880:
                return !str.equals("GM_removeValueChangeListener") ? 0 : 16384;
            case 1182671139:
                return !str.equals("GM.addElement") ? 0 : 33554432;
            case 1370453352:
                return !str.equals("GM.listValues") ? 0 : 4194304;
            case 1519162893:
                return !str.equals("GM_setClipboard") ? 0 : 1024;
            case 1553044848:
                return !str.equals("GM_registerMenuCommand") ? 0 : 65536;
            case 2106718315:
                return !str.equals("GM_log") ? 0 : 512;
            default:
                return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:102:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:115:0x0203  */
    /* JADX WARN: Code duplicated, block: B:116:0x0211  */
    /* JADX WARN: Code duplicated, block: B:119:0x021b  */
    /* JADX WARN: Code duplicated, block: B:120:0x021d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0227  */
    /* JADX WARN: Code duplicated, block: B:124:0x022c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0236  */
    /* JADX WARN: Code duplicated, block: B:129:0x0243  */
    /* JADX WARN: Code duplicated, block: B:132:0x0266  */
    /* JADX WARN: Code duplicated, block: B:135:0x0271  */
    /* JADX WARN: Code duplicated, block: B:137:0x027b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0284  */
    /* JADX WARN: Code duplicated, block: B:141:0x028e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0293  */
    /* JADX WARN: Code duplicated, block: B:145:0x029d  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:161:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:162:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:164:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:167:0x02df  */
    /* JADX WARN: Code duplicated, block: B:168:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:172:0x0305  */
    /* JADX WARN: Code duplicated, block: B:173:0x0307  */
    /* JADX WARN: Code duplicated, block: B:178:0x031a  */
    /* JADX WARN: Code duplicated, block: B:180:0x031f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0323  */
    /* JADX WARN: Code duplicated, block: B:183:0x0332  */
    /* JADX WARN: Code duplicated, block: B:199:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0122  */
    /* JADX WARN: Code duplicated, block: B:65:0x012d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Code duplicated, block: B:68:0x013e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x0159  */
    /* JADX WARN: Code duplicated, block: B:74:0x0168 A[LOOP:3: B:70:0x0157->B:74:0x0168, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x0176  */
    /* JADX WARN: Code duplicated, block: B:80:0x017d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0180  */
    /* JADX WARN: Code duplicated, block: B:84:0x0189  */
    /* JADX WARN: Code duplicated, block: B:86:0x0193  */
    /* JADX WARN: Code duplicated, block: B:87:0x019b  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c0  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:170:0x02ed, please report this as an issue */
    public final yq2 c(String str, String str2, String str3, String str4) {
        String str5;
        String strK0;
        String strA;
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        int length;
        int i;
        String strE;
        int i2;
        gr1 gr1VarMatchEntire;
        String strC;
        String strC2;
        String str6;
        str3.getClass();
        str4.getClass();
        yq2 yq2Var = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        yq2 yq2Var2 = new yq2();
        int i3 = 2;
        if (str2 == null || str2.length() == 0) {
            str5 = str2;
            strK0 = null;
            strA = null;
        } else {
            str5 = str2;
            int iC0 = w53.c0(str5, '/', 0, false, 6, null) + 1;
            strA = (iC0 == 0 || iC0 == str5.length()) ? null : a(s53.C(str5.substring(iC0), ".user.js", "", false, 4, null));
            int iW = w53.W(str5, "://", 0, false, 6, null);
            strK0 = iW != -1 ? w53.K0(str5.substring(iW + 3), '/', null, 2, null) : null;
            yq2Var2.s(str5);
        }
        Iterator<String> it = new Regex("\r\n|[\n\r\u0085\u2028\u2029]").split(str, 0).iterator();
        String str7 = null;
        boolean z = false;
        while (it.hasNext()) {
            String strE2 = e(it.next());
            if (z) {
                if (s53.G(strE2, "// ==/UserScript==", false, i3, yq2Var)) {
                    if (strA != null && strK0 != null) {
                        yq2Var2.r(strA);
                        if (str7 != null) {
                            strA = str7;
                        }
                        yq2Var2.x(strA);
                        yq2Var2.y(strK0);
                        return yq2Var2;
                    }
                    return yq2Var;
                }
                if (s53.G(strE2, "//", false, i3, yq2Var)) {
                    String strSubstring4 = strE2.substring(i3);
                    int length2 = strSubstring4.length();
                    int i4 = 0;
                    while (true) {
                        strSubstring = "";
                        if (i4 >= length2) {
                            strSubstring2 = "";
                        } else if (d(strSubstring4.charAt(i4))) {
                            i4++;
                        } else {
                            strSubstring2 = strSubstring4.substring(i4);
                        }
                    }
                    if (w53.A0(strSubstring2, '@', false, i3, yq2Var)) {
                        String strSubstring5 = strSubstring2.substring(1);
                        int length3 = strSubstring5.length();
                        for (int i5 = 0; i5 < length3; i5++) {
                            if (a.d(strSubstring5.charAt(i5))) {
                                strSubstring5 = strSubstring5.substring(0, i5);
                                if (ai1.a(strSubstring5, "unwrap")) {
                                    yq2Var2.t(yq2Var2.e() | 1);
                                } else if (ai1.a(strSubstring5, "noframes")) {
                                    strSubstring3 = strSubstring2.substring(strSubstring5.length() + 1);
                                    length = strSubstring3.length();
                                    for (i = 0; i < length; i++) {
                                        if (!d(strSubstring3.charAt(i))) {
                                            strSubstring = strSubstring3.substring(i);
                                            strE = e(strSubstring);
                                            if (strE.length() == 0) {
                                                switch (strSubstring5.hashCode()) {
                                                    case -1321148966:
                                                        if (!strSubstring5.equals("exclude")) {
                                                            str6 = "name:" + str3;
                                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                                if (str7 == null && strSubstring5.length() != str6.length()) {
                                                                    if (s53.u(strSubstring5, str4, false, 2, null)) {
                                                                    }
                                                                }
                                                                str7 = strE;
                                                            }
                                                        } else if (!yq2Var2.d().contains(strE)) {
                                                            yq2Var2.d().add(strE);
                                                        }
                                                        break;
                                                    case -1211149369:
                                                        if (strSubstring5.equals("downloadURL")) {
                                                            yq2Var2.s(strE);
                                                        } else {
                                                            str6 = "name:" + str3;
                                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                                if (str7 == null) {
                                                                    str7 = strE;
                                                                } else {
                                                                    str7 = strE;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case -919868747:
                                                        if (strSubstring5.equals("run-at")) {
                                                            switch (strE) {
                                                                case "document-end":
                                                                    i2 = 2;
                                                                    break;
                                                                case "document-start":
                                                                    i2 = 1;
                                                                    break;
                                                                case "context-menu":
                                                                    i2 = 8;
                                                                    break;
                                                                case "document-body":
                                                                    i2 = 2;
                                                                    break;
                                                                default:
                                                                    i2 = 4;
                                                                    break;
                                                            }
                                                            yq2Var2.z(i2);
                                                        } else {
                                                            str6 = "name:" + str3;
                                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                                if (str7 == null) {
                                                                    str7 = strE;
                                                                } else {
                                                                    str7 = strE;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case -613907680:
                                                        if (strSubstring5.equals("supportURL")) {
                                                            yq2Var2.A(strE);
                                                        } else {
                                                            str6 = "name:" + str3;
                                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                                if (str7 == null) {
                                                                    str7 = strE;
                                                                } else {
                                                                    str7 = strE;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case -512917486:
                                                        if (!strSubstring5.equals("exclude-match")) {
                                                            str6 = "name:" + str3;
                                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                                if (str7 == null) {
                                                                    str7 = strE;
                                                                } else {
                                                                    str7 = strE;
                                                                }
                                                            }
                                                        } else if (!yq2Var2.c().contains(strE)) {
                                                            yq2Var2.c().add(strE);
                                                        }
                                                        break;
                                                    case -341064690:
                                                        if (strSubstring5.equals("resource")) {
                                                            gr1VarMatchEntire = new Regex("(\\S+)\\s+(.*)").matchEntire(strE);
                                                            if (gr1VarMatchEntire != null && (strC = w62.c((String) gr1VarMatchEntire.a().get(2), str5)) != null) {
                                                                yq2Var2.n().put(gr1VarMatchEntire.a().get(1), strC);
                                                            }
                                                        }
                                                        str6 = "name:" + str3;
                                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                            if (str7 == null) {
                                                                str7 = strE;
                                                            } else {
                                                                str7 = strE;
                                                            }
                                                        }
                                                        break;
                                                    case 3226745:
                                                        if (strSubstring5.equals("icon")) {
                                                            yq2Var2.w(strE);
                                                        }
                                                        str6 = "name:" + str3;
                                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                            if (str7 == null) {
                                                                str7 = strE;
                                                            } else {
                                                                str7 = strE;
                                                            }
                                                        }
                                                        break;
                                                    case 3373707:
                                                        if (strSubstring5.equals("name")) {
                                                            strA = strE;
                                                        } else {
                                                            str6 = "name:" + str3;
                                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                                if (str7 == null) {
                                                                    str7 = strE;
                                                                } else {
                                                                    str7 = strE;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 98615580:
                                                        if (strSubstring5.equals("grant")) {
                                                            yq2Var2.u(b(strE) | yq2Var2.f());
                                                        }
                                                        str6 = "name:" + str3;
                                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                            if (str7 == null) {
                                                                str7 = strE;
                                                            } else {
                                                                str7 = strE;
                                                            }
                                                        }
                                                        break;
                                                    case 103668165:
                                                        if (strSubstring5.equals("match")) {
                                                            if (!yq2Var2.j().contains(strE)) {
                                                                yq2Var2.j().add(strE);
                                                            }
                                                        }
                                                        str6 = "name:" + str3;
                                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                            if (str7 == null) {
                                                                str7 = strE;
                                                            } else {
                                                                str7 = strE;
                                                            }
                                                        }
                                                        break;
                                                    case 351608024:
                                                        if (strSubstring5.equals("version")) {
                                                            yq2Var2.B(strE);
                                                        }
                                                        str6 = "name:" + str3;
                                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                            if (str7 == null) {
                                                                str7 = strE;
                                                            } else {
                                                                str7 = strE;
                                                            }
                                                        }
                                                        break;
                                                    case 1095696741:
                                                        if (strSubstring5.equals("require")) {
                                                            strC2 = w62.c(strE, str5);
                                                            if (strC2 != null) {
                                                                yq2Var2.m().add(strC2);
                                                            }
                                                        }
                                                        str6 = "name:" + str3;
                                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                            if (str7 == null) {
                                                                str7 = strE;
                                                            } else {
                                                                str7 = strE;
                                                            }
                                                        }
                                                        break;
                                                    case 1252218203:
                                                        if (strSubstring5.equals("namespace")) {
                                                            strK0 = strE;
                                                        } else {
                                                            str6 = "name:" + str3;
                                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                                if (str7 == null) {
                                                                    str7 = strE;
                                                                } else {
                                                                    str7 = strE;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 1440041633:
                                                        if (strSubstring5.equals("homepageURL")) {
                                                            yq2Var2.v(strE);
                                                        }
                                                        str6 = "name:" + str3;
                                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                            if (str7 == null) {
                                                                str7 = strE;
                                                            } else {
                                                                str7 = strE;
                                                            }
                                                        }
                                                        break;
                                                    case 1942574248:
                                                        if (strSubstring5.equals("include")) {
                                                            if (!yq2Var2.i().contains(strE)) {
                                                                yq2Var2.i().add(strE);
                                                            }
                                                        }
                                                        str6 = "name:" + str3;
                                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                            if (str7 == null) {
                                                                str7 = strE;
                                                            } else {
                                                                str7 = strE;
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        str6 = "name:" + str3;
                                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                            if (str7 == null) {
                                                                str7 = strE;
                                                            } else {
                                                                str7 = strE;
                                                            }
                                                        }
                                                        break;
                                                }
                                            }
                                        }
                                    }
                                    strE = e(strSubstring);
                                    if (strE.length() == 0) {
                                        switch (strSubstring5.hashCode()) {
                                            case -1321148966:
                                                if (!strSubstring5.equals("exclude")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else if (!yq2Var2.d().contains(strE)) {
                                                    yq2Var2.d().add(strE);
                                                }
                                                break;
                                            case -1211149369:
                                                if (strSubstring5.equals("downloadURL")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else {
                                                    yq2Var2.s(strE);
                                                }
                                                break;
                                            case -919868747:
                                                if (strSubstring5.equals("run-at")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else {
                                                    switch (strE) {
                                                        case -1474377431:
                                                            if (!strE.equals("document-end")) {
                                                                i2 = 4;
                                                            } else {
                                                                i2 = 2;
                                                            }
                                                            break;
                                                        case 475605296:
                                                            if (!strE.equals("document-start")) {
                                                                i2 = 4;
                                                            } else {
                                                                i2 = 1;
                                                            }
                                                            break;
                                                        case 1070544573:
                                                            if (!strE.equals("context-menu")) {
                                                                i2 = 4;
                                                            } else {
                                                                i2 = 8;
                                                            }
                                                            break;
                                                        case 1538851604:
                                                            if (!strE.equals("document-body")) {
                                                                i2 = 4;
                                                            } else {
                                                                i2 = 2;
                                                            }
                                                            break;
                                                        default:
                                                            i2 = 4;
                                                            break;
                                                    }
                                                    yq2Var2.z(i2);
                                                }
                                                break;
                                            case -613907680:
                                                if (strSubstring5.equals("supportURL")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else {
                                                    yq2Var2.A(strE);
                                                }
                                                break;
                                            case -512917486:
                                                if (!strSubstring5.equals("exclude-match")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else if (!yq2Var2.c().contains(strE)) {
                                                    yq2Var2.c().add(strE);
                                                }
                                                break;
                                            case -341064690:
                                                if (strSubstring5.equals("resource")) {
                                                    gr1VarMatchEntire = new Regex("(\\S+)\\s+(.*)").matchEntire(strE);
                                                    if (gr1VarMatchEntire != null) {
                                                        yq2Var2.n().put(gr1VarMatchEntire.a().get(1), strC);
                                                    }
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 3226745:
                                                if (strSubstring5.equals("icon")) {
                                                    yq2Var2.w(strE);
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 3373707:
                                                if (strSubstring5.equals("name")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else {
                                                    strA = strE;
                                                }
                                                break;
                                            case 98615580:
                                                if (strSubstring5.equals("grant")) {
                                                    yq2Var2.u(b(strE) | yq2Var2.f());
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 103668165:
                                                if (strSubstring5.equals("match")) {
                                                    if (!yq2Var2.j().contains(strE)) {
                                                        yq2Var2.j().add(strE);
                                                    }
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 351608024:
                                                if (strSubstring5.equals("version")) {
                                                    yq2Var2.B(strE);
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 1095696741:
                                                if (strSubstring5.equals("require")) {
                                                    strC2 = w62.c(strE, str5);
                                                    if (strC2 != null) {
                                                        yq2Var2.m().add(strC2);
                                                    }
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 1252218203:
                                                if (strSubstring5.equals("namespace")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else {
                                                    strK0 = strE;
                                                }
                                                break;
                                            case 1440041633:
                                                if (strSubstring5.equals("homepageURL")) {
                                                    yq2Var2.v(strE);
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 1942574248:
                                                if (strSubstring5.equals("include")) {
                                                    if (!yq2Var2.i().contains(strE)) {
                                                        yq2Var2.i().add(strE);
                                                    }
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            default:
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                } else {
                                    yq2Var2.t(yq2Var2.e() | 2);
                                }
                            }
                        }
                        if (ai1.a(strSubstring5, "unwrap")) {
                            yq2Var2.t(yq2Var2.e() | 1);
                        } else if (ai1.a(strSubstring5, "noframes")) {
                            strSubstring3 = strSubstring2.substring(strSubstring5.length() + 1);
                            length = strSubstring3.length();
                            while (i < length) {
                                if (!d(strSubstring3.charAt(i))) {
                                    strSubstring = strSubstring3.substring(i);
                                    strE = e(strSubstring);
                                    if (strE.length() == 0) {
                                        switch (strSubstring5.hashCode()) {
                                            case -1321148966:
                                                if (!strSubstring5.equals("exclude")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else if (!yq2Var2.d().contains(strE)) {
                                                    yq2Var2.d().add(strE);
                                                }
                                                break;
                                            case -1211149369:
                                                if (strSubstring5.equals("downloadURL")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else {
                                                    yq2Var2.s(strE);
                                                }
                                                break;
                                            case -919868747:
                                                if (strSubstring5.equals("run-at")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else {
                                                    switch (strE) {
                                                        case -1474377431:
                                                            if (!strE.equals("document-end")) {
                                                                i2 = 4;
                                                            } else {
                                                                i2 = 2;
                                                            }
                                                            break;
                                                        case 475605296:
                                                            if (!strE.equals("document-start")) {
                                                                i2 = 4;
                                                            } else {
                                                                i2 = 1;
                                                            }
                                                            break;
                                                        case 1070544573:
                                                            if (!strE.equals("context-menu")) {
                                                                i2 = 4;
                                                            } else {
                                                                i2 = 8;
                                                            }
                                                            break;
                                                        case 1538851604:
                                                            if (!strE.equals("document-body")) {
                                                                i2 = 4;
                                                            } else {
                                                                i2 = 2;
                                                            }
                                                            break;
                                                        default:
                                                            i2 = 4;
                                                            break;
                                                    }
                                                    yq2Var2.z(i2);
                                                }
                                                break;
                                            case -613907680:
                                                if (strSubstring5.equals("supportURL")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else {
                                                    yq2Var2.A(strE);
                                                }
                                                break;
                                            case -512917486:
                                                if (!strSubstring5.equals("exclude-match")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else if (!yq2Var2.c().contains(strE)) {
                                                    yq2Var2.c().add(strE);
                                                }
                                                break;
                                            case -341064690:
                                                if (strSubstring5.equals("resource")) {
                                                    gr1VarMatchEntire = new Regex("(\\S+)\\s+(.*)").matchEntire(strE);
                                                    if (gr1VarMatchEntire != null) {
                                                        yq2Var2.n().put(gr1VarMatchEntire.a().get(1), strC);
                                                    }
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 3226745:
                                                if (strSubstring5.equals("icon")) {
                                                    yq2Var2.w(strE);
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 3373707:
                                                if (strSubstring5.equals("name")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else {
                                                    strA = strE;
                                                }
                                                break;
                                            case 98615580:
                                                if (strSubstring5.equals("grant")) {
                                                    yq2Var2.u(b(strE) | yq2Var2.f());
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 103668165:
                                                if (strSubstring5.equals("match")) {
                                                    if (!yq2Var2.j().contains(strE)) {
                                                        yq2Var2.j().add(strE);
                                                    }
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 351608024:
                                                if (strSubstring5.equals("version")) {
                                                    yq2Var2.B(strE);
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 1095696741:
                                                if (strSubstring5.equals("require")) {
                                                    strC2 = w62.c(strE, str5);
                                                    if (strC2 != null) {
                                                        yq2Var2.m().add(strC2);
                                                    }
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 1252218203:
                                                if (strSubstring5.equals("namespace")) {
                                                    str6 = "name:" + str3;
                                                    if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                        if (str7 == null) {
                                                            str7 = strE;
                                                        } else {
                                                            str7 = strE;
                                                        }
                                                    }
                                                } else {
                                                    strK0 = strE;
                                                }
                                                break;
                                            case 1440041633:
                                                if (strSubstring5.equals("homepageURL")) {
                                                    yq2Var2.v(strE);
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            case 1942574248:
                                                if (strSubstring5.equals("include")) {
                                                    if (!yq2Var2.i().contains(strE)) {
                                                        yq2Var2.i().add(strE);
                                                    }
                                                }
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                            default:
                                                str6 = "name:" + str3;
                                                if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                    if (str7 == null) {
                                                        str7 = strE;
                                                    } else {
                                                        str7 = strE;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }
                            }
                            strE = e(strSubstring);
                            if (strE.length() == 0) {
                                switch (strSubstring5.hashCode()) {
                                    case -1321148966:
                                        if (!strSubstring5.equals("exclude")) {
                                            str6 = "name:" + str3;
                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                if (str7 == null) {
                                                    str7 = strE;
                                                } else {
                                                    str7 = strE;
                                                }
                                            }
                                        } else if (!yq2Var2.d().contains(strE)) {
                                            yq2Var2.d().add(strE);
                                        }
                                        break;
                                    case -1211149369:
                                        if (strSubstring5.equals("downloadURL")) {
                                            str6 = "name:" + str3;
                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                if (str7 == null) {
                                                    str7 = strE;
                                                } else {
                                                    str7 = strE;
                                                }
                                            }
                                        } else {
                                            yq2Var2.s(strE);
                                        }
                                        break;
                                    case -919868747:
                                        if (strSubstring5.equals("run-at")) {
                                            str6 = "name:" + str3;
                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                if (str7 == null) {
                                                    str7 = strE;
                                                } else {
                                                    str7 = strE;
                                                }
                                            }
                                        } else {
                                            switch (strE) {
                                                case -1474377431:
                                                    if (!strE.equals("document-end")) {
                                                        i2 = 4;
                                                    } else {
                                                        i2 = 2;
                                                    }
                                                    break;
                                                case 475605296:
                                                    if (!strE.equals("document-start")) {
                                                        i2 = 4;
                                                    } else {
                                                        i2 = 1;
                                                    }
                                                    break;
                                                case 1070544573:
                                                    if (!strE.equals("context-menu")) {
                                                        i2 = 4;
                                                    } else {
                                                        i2 = 8;
                                                    }
                                                    break;
                                                case 1538851604:
                                                    if (!strE.equals("document-body")) {
                                                        i2 = 4;
                                                    } else {
                                                        i2 = 2;
                                                    }
                                                    break;
                                                default:
                                                    i2 = 4;
                                                    break;
                                            }
                                            yq2Var2.z(i2);
                                        }
                                        break;
                                    case -613907680:
                                        if (strSubstring5.equals("supportURL")) {
                                            str6 = "name:" + str3;
                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                if (str7 == null) {
                                                    str7 = strE;
                                                } else {
                                                    str7 = strE;
                                                }
                                            }
                                        } else {
                                            yq2Var2.A(strE);
                                        }
                                        break;
                                    case -512917486:
                                        if (!strSubstring5.equals("exclude-match")) {
                                            str6 = "name:" + str3;
                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                if (str7 == null) {
                                                    str7 = strE;
                                                } else {
                                                    str7 = strE;
                                                }
                                            }
                                        } else if (!yq2Var2.c().contains(strE)) {
                                            yq2Var2.c().add(strE);
                                        }
                                        break;
                                    case -341064690:
                                        if (strSubstring5.equals("resource")) {
                                            gr1VarMatchEntire = new Regex("(\\S+)\\s+(.*)").matchEntire(strE);
                                            if (gr1VarMatchEntire != null) {
                                                yq2Var2.n().put(gr1VarMatchEntire.a().get(1), strC);
                                            }
                                        }
                                        str6 = "name:" + str3;
                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                            if (str7 == null) {
                                                str7 = strE;
                                            } else {
                                                str7 = strE;
                                            }
                                        }
                                        break;
                                    case 3226745:
                                        if (strSubstring5.equals("icon")) {
                                            yq2Var2.w(strE);
                                        }
                                        str6 = "name:" + str3;
                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                            if (str7 == null) {
                                                str7 = strE;
                                            } else {
                                                str7 = strE;
                                            }
                                        }
                                        break;
                                    case 3373707:
                                        if (strSubstring5.equals("name")) {
                                            str6 = "name:" + str3;
                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                if (str7 == null) {
                                                    str7 = strE;
                                                } else {
                                                    str7 = strE;
                                                }
                                            }
                                        } else {
                                            strA = strE;
                                        }
                                        break;
                                    case 98615580:
                                        if (strSubstring5.equals("grant")) {
                                            yq2Var2.u(b(strE) | yq2Var2.f());
                                        }
                                        str6 = "name:" + str3;
                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                            if (str7 == null) {
                                                str7 = strE;
                                            } else {
                                                str7 = strE;
                                            }
                                        }
                                        break;
                                    case 103668165:
                                        if (strSubstring5.equals("match")) {
                                            if (!yq2Var2.j().contains(strE)) {
                                                yq2Var2.j().add(strE);
                                            }
                                        }
                                        str6 = "name:" + str3;
                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                            if (str7 == null) {
                                                str7 = strE;
                                            } else {
                                                str7 = strE;
                                            }
                                        }
                                        break;
                                    case 351608024:
                                        if (strSubstring5.equals("version")) {
                                            yq2Var2.B(strE);
                                        }
                                        str6 = "name:" + str3;
                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                            if (str7 == null) {
                                                str7 = strE;
                                            } else {
                                                str7 = strE;
                                            }
                                        }
                                        break;
                                    case 1095696741:
                                        if (strSubstring5.equals("require")) {
                                            strC2 = w62.c(strE, str5);
                                            if (strC2 != null) {
                                                yq2Var2.m().add(strC2);
                                            }
                                        }
                                        str6 = "name:" + str3;
                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                            if (str7 == null) {
                                                str7 = strE;
                                            } else {
                                                str7 = strE;
                                            }
                                        }
                                        break;
                                    case 1252218203:
                                        if (strSubstring5.equals("namespace")) {
                                            str6 = "name:" + str3;
                                            if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                                if (str7 == null) {
                                                    str7 = strE;
                                                } else {
                                                    str7 = strE;
                                                }
                                            }
                                        } else {
                                            strK0 = strE;
                                        }
                                        break;
                                    case 1440041633:
                                        if (strSubstring5.equals("homepageURL")) {
                                            yq2Var2.v(strE);
                                        }
                                        str6 = "name:" + str3;
                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                            if (str7 == null) {
                                                str7 = strE;
                                            } else {
                                                str7 = strE;
                                            }
                                        }
                                        break;
                                    case 1942574248:
                                        if (strSubstring5.equals("include")) {
                                            if (!yq2Var2.i().contains(strE)) {
                                                yq2Var2.i().add(strE);
                                            }
                                        }
                                        str6 = "name:" + str3;
                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                            if (str7 == null) {
                                                str7 = strE;
                                            } else {
                                                str7 = strE;
                                            }
                                        }
                                        break;
                                    default:
                                        str6 = "name:" + str3;
                                        if (!s53.G(strSubstring5, str6, false, 2, null)) {
                                            if (str7 == null) {
                                                str7 = strE;
                                            } else {
                                                str7 = strE;
                                            }
                                        }
                                        break;
                                }
                            }
                        } else {
                            yq2Var2.t(yq2Var2.e() | 2);
                        }
                    }
                }
                yq2Var = null;
                i3 = 2;
            } else if (s53.G(strE2, "// ==UserScript==", false, i3, yq2Var)) {
                z = true;
            }
        }
        return yq2Var;
    }

    public final boolean d(char c) {
        return w53.K(" \t\n\u000b\f\r\u200b", c, false, 2, null) || a.c(c) == CharCategory.SPACE_SEPARATOR;
    }

    public final String e(String str) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = ai1.b(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }
}
