package defpackage;

import com.tuyafeng.blocker.utils.FilterUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ah2 implements x11 {
    public String a;
    public String[] b;
    public int c;

    public ah2(String str, String[] strArr, int i) {
        this.a = str;
        this.b = strArr;
        this.c = i;
    }

    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i &= i - 1;
            i2++;
        }
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:152:0x0213  */
    /* JADX WARN: Code duplicated, block: B:154:0x021b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0229  */
    /* JADX WARN: Code duplicated, block: B:159:0x0234  */
    /* JADX WARN: Code duplicated, block: B:160:0x0237  */
    /* JADX WARN: Code duplicated, block: B:161:0x023a  */
    /* JADX WARN: Code duplicated, block: B:162:0x023d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0240  */
    /* JADX WARN: Code duplicated, block: B:164:0x0243  */
    /* JADX WARN: Code duplicated, block: B:165:0x0246  */
    /* JADX WARN: Code duplicated, block: B:166:0x0249  */
    /* JADX WARN: Code duplicated, block: B:167:0x024c  */
    /* JADX WARN: Code duplicated, block: B:168:0x024f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0252  */
    /* JADX WARN: Code duplicated, block: B:172:0x0258  */
    /* JADX WARN: Code duplicated, block: B:173:0x025a  */
    /* JADX WARN: Code duplicated, block: B:174:0x025d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0261 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x0263  */
    /* JADX WARN: Code duplicated, block: B:179:0x0267  */
    /* JADX WARN: Code duplicated, block: B:181:0x026c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x026d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static ah2 i(String str) {
        String strTrim;
        int length;
        int i;
        int i2;
        ah2 ah2Var;
        int i3;
        if (str == null || (length = (strTrim = str.trim()).length()) < 5 || strTrim.charAt(0) == '!' || strTrim.indexOf(92) >= 0) {
            return null;
        }
        ah2 ah2Var2 = new ah2();
        int iIndexOf = strTrim.indexOf(32);
        if (iIndexOf > 0) {
            if (!strTrim.startsWith("127.0.0.1")) {
                return null;
            }
            ah2Var2.j("|" + strTrim.substring(iIndexOf + 1).trim() + '^');
            return ah2Var2;
        }
        if (strTrim.charAt(0) == '@' && strTrim.charAt(1) == '@') {
            i = 2;
            i2 = 1;
        } else {
            i = 0;
            i2 = 0;
        }
        int iIndexOf2 = strTrim.indexOf(36, i);
        int i4 = iIndexOf2 < 0 ? length : iIndexOf2;
        if (i4 - i > 1) {
            ah2Var = null;
            if (strTrim.charAt(i) == '|' || strTrim.charAt(i) == '*') {
                i++;
            }
            if (strTrim.charAt(i4 - 1) == '*') {
                i4--;
            }
        } else {
            ah2Var = null;
        }
        ah2Var2.j(i == i4 ? ah2Var : strTrim.substring(i, i4));
        if (iIndexOf2 >= 0) {
            int i5 = iIndexOf2 + 1;
            boolean z = false;
            int i6 = 0;
            int i7 = 0;
            while (i5 < length) {
                int iIndexOf3 = strTrim.indexOf(44, i5);
                if (iIndexOf3 < 0) {
                    iIndexOf3 = length;
                }
                boolean z2 = strTrim.charAt(i5) == '~';
                if (z2) {
                    i5++;
                }
                byte b = -1;
                switch (strTrim.substring(i5, iIndexOf3)) {
                    case "background":
                        b = 0;
                    case "xmlhttprequest":
                        b = 1;
                    case "object":
                        b = 2;
                    case "third-party":
                        b = 3;
                    case "script":
                        b = 4;
                    case "webrtc":
                        b = 5;
                    case "genericblock":
                        b = 6;
                    case "websocket":
                        b = 7;
                    case "elemhide":
                        b = 8;
                    case "csp":
                        b = 9;
                    case "dtd":
                        b = 10;
                    case "xbl":
                        b = 11;
                    case "font":
                        b = 12;
                    case "ping":
                        b = 13;
                    case "image":
                        b = 14;
                    case "media":
                        b = 15;
                    case "other":
                        b = 16;
                    case "popup":
                        b = 17;
                    case "stylesheet":
                        b = 18;
                    case "object-subrequest":
                        b = 19;
                    case "document":
                        b = 20;
                    case "generichide":
                        b = 21;
                    case "subdocument":
                        b = 22;
                    default:
                        switch (b) {
                            case 0:
                            case 14:
                                i7 = 64;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 1:
                                i7 = 16384;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 2:
                            case 5:
                            case 6:
                            case 8:
                            case 9:
                            case 13:
                            case 19:
                            case 21:
                                z = true;
                                i7 = 0;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 3:
                                i2 |= z2 ? 4 : 2;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 4:
                                i7 = 32;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 7:
                                i7 = 8192;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 10:
                            case 11:
                            case 16:
                                i7 = 16;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 12:
                                i7 = 2048;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 15:
                                i7 = 1024;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 17:
                                i7 = 4096;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 18:
                                i7 = 128;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 20:
                                i7 = 512;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            case 22:
                                i7 = 256;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                            default:
                                if (strTrim.startsWith("domain=", i5)) {
                                    ah2Var2.k(FilterUtils.e(strTrim.substring(i5 + 7, iIndexOf3), '|'));
                                } else {
                                    if (strTrim.indexOf(61, i5) > 0) {
                                        return ah2Var;
                                    }
                                    z = true;
                                }
                                i7 = 0;
                                if (i7 <= 0) {
                                    if (z2) {
                                        if ((i6 & 32752) == 0) {
                                            i6 = 32752;
                                        }
                                        i6 &= ~i7;
                                    } else {
                                        i6 |= i7;
                                    }
                                }
                                i5 = iIndexOf3 + 1;
                                break;
                        }
                }
            }
            if (z && i6 == 0) {
                return ah2Var;
            }
            i3 = i6;
        } else {
            i3 = 0;
        }
        ah2Var2.l(i3 | i2);
        return ah2Var2;
    }

    public String b() {
        return this.a;
    }

    public String[] c() {
        return this.b;
    }

    public int d() {
        return this.c;
    }

    public int e() {
        return this.c & 32752;
    }

    public boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj != null && ah2.class == obj.getClass()) {
            ah2 ah2Var = (ah2) obj;
            if (this.c == ah2Var.c && ((((str = this.a) == null && ah2Var.a == null) || (str != null && str.equals(ah2Var.a))) && Arrays.equals(this.b, ah2Var.b))) {
                return true;
            }
        }
        return false;
    }

    public int f() {
        return this.c & 6;
    }

    public boolean g() {
        return (this.c & 1) != 0;
    }

    public boolean h(String str, String str2, int i, boolean z) {
        if (e() != 0 && (i & e()) == 0) {
            return false;
        }
        boolean z2 = true;
        if (f() != 0) {
            if (((f() & 2) == 0) == z) {
                return false;
            }
        }
        String[] strArr = this.b;
        if (strArr != null && strArr.length > 0) {
            if (str2 != null && !str2.isEmpty()) {
                String[] strArr2 = this.b;
                int length = strArr2.length;
                int i2 = 0;
                boolean z3 = false;
                while (true) {
                    if (i2 >= length) {
                        z2 = z3;
                        break;
                    }
                    String str3 = strArr2[i2];
                    if (!str3.isEmpty()) {
                        if (str3.charAt(0) == '~') {
                            if (str2.contains(str3.substring(1))) {
                                return false;
                            }
                            z3 = true;
                        } else if (str2.contains(str3)) {
                            break;
                        }
                    }
                    i2++;
                }
                if (!z2) {
                    return false;
                }
            } else if (this.b[0].charAt(0) != '~') {
                return false;
            }
        }
        return FilterUtils.t(this.a, str);
    }

    public int hashCode() {
        String str = this.a;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.c) * 31) + Arrays.hashCode(this.b);
    }

    public void j(String str) {
        this.a = str;
    }

    public void k(String[] strArr) {
        this.b = strArr;
    }

    public void l(int i) {
        this.c = i;
    }

    public String m() {
        String[] strArr;
        StringBuilder sb = new StringBuilder();
        if (g()) {
            sb.append("@@");
        }
        if (b() != null) {
            if (b().startsWith("|") || b().startsWith("http://") || b().startsWith("https://")) {
                sb.append('|');
                sb.append(b());
            } else {
                sb.append(b());
            }
        }
        if ((this.c & (-2)) != 0 || ((strArr = this.b) != null && strArr.length > 0)) {
            sb.append('$');
        }
        int iE = e();
        boolean z = a(iE) > 5;
        if (iE != 0) {
            int[] iArr = {32, 16, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384};
            String[] strArr2 = {"script", "other", "image", "stylesheet", "subdocument", "document", "media", "font", "popup", "websocket", "xmlhttprequest"};
            for (int i = 0; i < 11; i++) {
                if (z && (iArr[i] & iE) == 0) {
                    sb.append('~');
                    sb.append(strArr2[i]);
                    sb.append(',');
                }
                if (!z) {
                    int i2 = iArr[i];
                    if ((iE & i2) == i2) {
                        sb.append(strArr2[i]);
                        sb.append(',');
                    }
                }
            }
        }
        if ((this.c & 2) == 2) {
            sb.append("third-party,");
        }
        if ((this.c & 4) == 4) {
            sb.append("~third-party,");
        }
        if (this.b != null) {
            sb.append("domain=");
            for (int i3 = 0; i3 < this.b.length; i3++) {
                if (i3 != 0) {
                    sb.append('|');
                }
                sb.append(this.b[i3]);
            }
        }
        return sb.toString();
    }

    public String toString() {
        return "Filter{content='" + this.a + "', domains=" + Arrays.toString(this.b) + ", flags=0x" + Integer.toHexString(this.c) + ", isException=" + g() + '}';
    }

    public ah2(String str) {
        this(str, 0);
    }

    public ah2(String str, int i) {
        this(str, null, i);
    }

    public ah2() {
        this(null);
    }
}
