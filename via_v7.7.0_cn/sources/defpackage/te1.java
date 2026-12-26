package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class te1 {
    public static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List f;
    public final List g;
    public final String h;
    public final String i;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public String a;
        public String d;
        public final List f;
        public List g;
        public String h;
        public String b = "";
        public String c = "";
        public int e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add("");
        }

        public static String c(String str, int i, int i2) {
            return fl3.d(te1.t(str, i, i2, false));
        }

        public static int l(String str, int i, int i2) {
            try {
                int i3 = Integer.parseInt(te1.a(str, i, i2, "", false, false, false, true, null));
                if (i3 <= 0 || i3 > 65535) {
                    return -1;
                }
                return i3;
            } catch (NumberFormatException unused) {
            }
        }

        public static int o(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i >= i2) {
                            break;
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        public static int v(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public static int x(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        public a a(String str, String str2) {
            if (str == null) {
                di2.a("name == null");
                return null;
            }
            List arrayList = this.g;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.g = arrayList;
            }
            arrayList.add(te1.b(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
            this.g.add(str2 != null ? te1.b(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true) : null);
            return this;
        }

        public te1 b() {
            if (this.a == null) {
                xu.a("scheme == null");
                return null;
            }
            if (this.d != null) {
                return new te1(this);
            }
            xu.a("host == null");
            return null;
        }

        public int d() {
            int i = this.e;
            return i != -1 ? i : te1.d(this.a);
        }

        public a e(String str) {
            if (str == null) {
                di2.a("encodedPath == null");
                return null;
            }
            if (str.startsWith("/")) {
                t(str, 0, str.length());
                return this;
            }
            py1.a("unexpected encodedPath: ".concat(str));
            return null;
        }

        public a f(String str) {
            this.g = str != null ? te1.A(te1.b(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public a g(String str) {
            this.h = str != null ? te1.b(str, "", false, false, false, false) : null;
            return this;
        }

        public a h(String str) {
            if (str == null) {
                di2.a("host == null");
                return null;
            }
            String strC = c(str, 0, str.length());
            if (strC != null) {
                this.d = strC;
                return this;
            }
            py1.a("unexpected host: ".concat(str));
            return null;
        }

        public final boolean i(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        public final boolean j(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        public a k(te1 te1Var, String str) {
            int iO;
            String str2;
            int i;
            String str3;
            String str4 = str;
            int iE = fl3.E(str4, 0, str4.length());
            int iF = fl3.F(str4, iE, str4.length());
            int iV = v(str4, iE, iF);
            if (iV != -1) {
                if (str4.regionMatches(true, iE, "https:", 0, 6)) {
                    this.a = "https";
                    iE += 6;
                    str4 = str;
                } else {
                    str4 = str;
                    if (!str4.regionMatches(true, iE, "http:", 0, 5)) {
                        se1.a("Expected URL scheme 'http' or 'https' but was '", str4.substring(0, iV), "'");
                        return null;
                    }
                    this.a = "http";
                    iE += 5;
                }
            } else {
                if (te1Var == null) {
                    py1.a("Expected URL scheme 'http' or 'https' but no colon was found");
                    return null;
                }
                this.a = te1Var.a;
            }
            int iX = x(str4, iE, iF);
            char c = '#';
            if (iX >= 2 || te1Var == null || !te1Var.a.equals(this.a)) {
                int i2 = iE + iX;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    iO = fl3.o(str4, i2, iF, "@/\\?#");
                    byte bCharAt = iO != iF ? str4.charAt(iO) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                        break;
                    }
                    if (bCharAt != 64) {
                        str3 = str4;
                    } else {
                        if (z) {
                            i = iO;
                            StringBuilder sb = new StringBuilder();
                            sb.append(this.c);
                            sb.append("%40");
                            str3 = str;
                            sb.append(te1.a(str3, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null));
                            this.c = sb.toString();
                        } else {
                            int iN = fl3.n(str4, i2, iO, ':');
                            String strA = te1.a(str, i2, iN, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strA = this.b + "%40" + strA;
                            }
                            this.b = strA;
                            if (iN != iO) {
                                i = iO;
                                this.c = te1.a(str, iN + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            } else {
                                i = iO;
                            }
                            str3 = str;
                            z2 = true;
                        }
                        i2 = i + 1;
                    }
                    str4 = str3;
                    c = '#';
                }
                str2 = str4;
                int i3 = i2;
                int iO2 = o(str2, i3, iO);
                int i4 = iO2 + 1;
                if (i4 < iO) {
                    this.d = c(str2, i3, iO2);
                    int iL = l(str2, i4, iO);
                    this.e = iL;
                    if (iL == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str2.substring(i4, iO) + '\"');
                    }
                } else {
                    this.d = c(str2, i3, iO2);
                    this.e = te1.d(this.a);
                }
                if (this.d == null) {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str2.substring(i3, iO2) + '\"');
                }
                iE = iO;
            } else {
                this.b = te1Var.j();
                this.c = te1Var.f();
                this.d = te1Var.d;
                this.e = te1Var.e;
                this.f.clear();
                this.f.addAll(te1Var.h());
                if (iE == iF || str4.charAt(iE) == '#') {
                    f(te1Var.i());
                }
                str2 = str4;
            }
            int iO3 = fl3.o(str2, iE, iF, "?#");
            t(str2, iE, iO3);
            if (iO3 < iF && str2.charAt(iO3) == '?') {
                int iN2 = fl3.n(str2, iO3, iF, '#');
                this.g = te1.A(te1.a(str2, iO3 + 1, iN2, " \"'<>#", true, false, true, true, null));
                iO3 = iN2;
            }
            if (iO3 < iF && str2.charAt(iO3) == '#') {
                this.h = te1.a(str2, iO3 + 1, iF, "", true, false, false, false, null);
            }
            return this;
        }

        public final void m() {
            List list = this.f;
            if (!((String) list.remove(list.size() - 1)).isEmpty() || this.f.isEmpty()) {
                this.f.add("");
            } else {
                List list2 = this.f;
                list2.set(list2.size() - 1, "");
            }
        }

        public a n(int i) {
            if (i <= 0 || i > 65535) {
                wu.a("unexpected port: ", i);
                return null;
            }
            this.e = i;
            return this;
        }

        public final void p(String str, int i, int i2, boolean z, boolean z2) {
            String strA = te1.a(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (i(strA)) {
                return;
            }
            if (j(strA)) {
                m();
                return;
            }
            List list = this.f;
            boolean zIsEmpty = ((String) list.get(list.size() - 1)).isEmpty();
            List list2 = this.f;
            if (zIsEmpty) {
                list2.set(list2.size() - 1, strA);
            } else {
                list2.add(strA);
            }
            if (z) {
                this.f.add("");
            }
        }

        public a q() {
            int size = this.f.size();
            for (int i = 0; i < size; i++) {
                this.f.set(i, te1.b((String) this.f.get(i), "[]", true, true, false, true));
            }
            List list = this.g;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = (String) this.g.get(i2);
                    if (str != null) {
                        this.g.set(i2, te1.b(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.h;
            if (str2 != null) {
                this.h = te1.b(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        public final void r(String str) {
            for (int size = this.g.size() - 2; size >= 0; size -= 2) {
                if (str.equals(this.g.get(size))) {
                    this.g.remove(size + 1);
                    this.g.remove(size);
                    if (this.g.isEmpty()) {
                        this.g = null;
                        return;
                    }
                }
            }
        }

        public a s(String str) {
            if (str == null) {
                di2.a("name == null");
                return null;
            }
            if (this.g == null) {
                return this;
            }
            r(te1.b(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
            return this;
        }

        public final void t(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f.clear();
                this.f.add("");
                i++;
            } else {
                List list = this.f;
                list.set(list.size() - 1, "");
            }
            int i3 = i;
            while (i3 < i2) {
                int iO = fl3.o(str, i3, i2, "/\\");
                boolean z = iO < i2;
                String str2 = str;
                p(str2, i3, iO, z, true);
                if (z) {
                    iO++;
                }
                i3 = iO;
                str = str2;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.b.isEmpty() || !this.c.isEmpty()) {
                sb.append(this.b);
                if (!this.c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.c);
                }
                sb.append('@');
            }
            String str2 = this.d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.d);
                    sb.append(']');
                } else {
                    sb.append(this.d);
                }
            }
            if (this.e != -1 || this.a != null) {
                int iD = d();
                String str3 = this.a;
                if (str3 == null || iD != te1.d(str3)) {
                    sb.append(':');
                    sb.append(iD);
                }
            }
            te1.s(sb, this.f);
            if (this.g != null) {
                sb.append('?');
                te1.n(sb, this.g);
            }
            if (this.h != null) {
                sb.append('#');
                sb.append(this.h);
            }
            return sb.toString();
        }

        public a u(String str) {
            if (str == null) {
                di2.a("scheme == null");
                return null;
            }
            if (str.equalsIgnoreCase("http")) {
                this.a = "http";
                return this;
            }
            if (str.equalsIgnoreCase("https")) {
                this.a = "https";
                return this;
            }
            py1.a("unexpected scheme: ".concat(str));
            return null;
        }

        public a w(String str, String str2) {
            s(str);
            a(str, str2);
            return this;
        }
    }

    public te1(a aVar) {
        this.a = aVar.a;
        this.b = u(aVar.b, false);
        this.c = u(aVar.c, false);
        this.d = aVar.d;
        this.e = aVar.d();
        this.f = v(aVar.f, false);
        List list = aVar.g;
        this.g = list != null ? v(list, true) : null;
        String str = aVar.h;
        this.h = str != null ? u(str, false) : null;
        this.i = aVar.toString();
    }

    public static List A(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || ((iCodePointAt == 37 && (!z || (z2 && !x(str, iCharCount, i2)))) || (iCodePointAt == 43 && z3)))) {
                okio.a aVar = new okio.a();
                aVar.i0(str, i, iCharCount);
                c(aVar, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return aVar.p();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i, i2);
    }

    public static String b(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }

    public static void c(okio.a aVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        okio.a aVar2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    aVar.I(z ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z || (z2 && !x(str, i, i2)))))) {
                    if (aVar2 == null) {
                        aVar2 = new okio.a();
                    }
                    if (charset == null || charset.equals(fl3.j)) {
                        aVar2.j0(iCodePointAt);
                    } else {
                        aVar2.g0(str, i, Character.charCount(iCodePointAt) + i, charset);
                    }
                    while (!aVar2.D()) {
                        byte b = aVar2.readByte();
                        aVar.writeByte(37);
                        char[] cArr = j;
                        aVar.writeByte(cArr[((b & 255) >> 4) & 15]);
                        aVar.writeByte(cArr[b & 15]);
                    }
                } else {
                    aVar.j0(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    public static int d(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static te1 k(String str) {
        return new a().k(null, str).b();
    }

    public static void n(StringBuilder sb, List list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = (String) list.get(i);
            String str2 = (String) list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static te1 q(String str) {
        try {
            return k(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static void s(StringBuilder sb, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append((String) list.get(i));
        }
    }

    public static String t(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                okio.a aVar = new okio.a();
                aVar.i0(str, i, i3);
                w(aVar, str, i3, i2, z);
                return aVar.p();
            }
        }
        return str.substring(i, i2);
    }

    public static String u(String str, boolean z) {
        return t(str, 0, str.length(), z);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public static void w(okio.a aVar, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iK = fl3.k(str.charAt(i + 1));
                int iK2 = fl3.k(str.charAt(i3));
                if (iK == -1 || iK2 == -1) {
                    aVar.j0(iCodePointAt);
                } else {
                    aVar.writeByte((iK << 4) + iK2);
                    i = i3;
                }
            } else if (iCodePointAt == 43 && z) {
                aVar.writeByte(32);
            } else {
                aVar.j0(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    public static boolean x(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && fl3.k(str.charAt(i + 1)) != -1 && fl3.k(str.charAt(i3)) != -1;
    }

    public te1 B(String str) {
        a aVarP = p(str);
        if (aVarP != null) {
            return aVarP.b();
        }
        return null;
    }

    public String C() {
        return this.a;
    }

    public String D() {
        if (fl3.J(this.d)) {
            return null;
        }
        return PublicSuffixDatabase.c().d(this.d);
    }

    public URI E() {
        String string = o().q().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public String e() {
        if (this.h == null) {
            return null;
        }
        return this.i.substring(this.i.indexOf(35) + 1);
    }

    public boolean equals(Object obj) {
        return (obj instanceof te1) && ((te1) obj).i.equals(this.i);
    }

    public String f() {
        if (this.c.isEmpty()) {
            return "";
        }
        return this.i.substring(this.i.indexOf(58, this.a.length() + 3) + 1, this.i.indexOf(64));
    }

    public String g() {
        int iIndexOf = this.i.indexOf(47, this.a.length() + 3);
        String str = this.i;
        return this.i.substring(iIndexOf, fl3.o(str, iIndexOf, str.length(), "?#"));
    }

    public List h() {
        int iIndexOf = this.i.indexOf(47, this.a.length() + 3);
        String str = this.i;
        int iO = fl3.o(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iO) {
            int i = iIndexOf + 1;
            int iN = fl3.n(this.i, i, iO, '/');
            arrayList.add(this.i.substring(i, iN));
            iIndexOf = iN;
        }
        return arrayList;
    }

    public int hashCode() {
        return this.i.hashCode();
    }

    public String i() {
        if (this.g == null) {
            return null;
        }
        int iIndexOf = this.i.indexOf(63) + 1;
        String str = this.i;
        return this.i.substring(iIndexOf, fl3.n(str, iIndexOf, str.length(), '#'));
    }

    public String j() {
        if (this.b.isEmpty()) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return this.i.substring(length, fl3.o(str, length, str.length(), ":@"));
    }

    public String l() {
        return this.d;
    }

    public boolean m() {
        return this.a.equals("https");
    }

    public a o() {
        a aVar = new a();
        aVar.a = this.a;
        aVar.b = j();
        aVar.c = f();
        aVar.d = this.d;
        aVar.e = this.e != d(this.a) ? this.e : -1;
        aVar.f.clear();
        aVar.f.addAll(h());
        aVar.f(i());
        aVar.h = e();
        return aVar;
    }

    public a p(String str) {
        try {
            return new a().k(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public List r() {
        return this.f;
    }

    public String toString() {
        return this.i;
    }

    public final List v(List list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = (String) list.get(i);
            arrayList.add(str != null ? u(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int y() {
        return this.e;
    }

    public String z() {
        if (this.g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        n(sb, this.g);
        return sb.toString();
    }
}
