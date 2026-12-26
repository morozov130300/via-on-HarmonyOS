package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rj3 {
    public static final a j = new a(null);
    public final String a;
    public int[] b;
    public int[] c;
    public int[] d;
    public int[] e;
    public int[] f;
    public int[] g;
    public int[] h;
    public boolean i;

    public rj3(String str) {
        this.a = str != null ? w53.M0(str).toString() : null;
        o();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    public final boolean a() {
        String str = this.a;
        if (str == null || str.length() == 0) {
            return false;
        }
        ix ixVar = ix.a;
        int iD = ixVar.d(this.a, 0);
        String strK = k();
        if (strK == null) {
            int[] iArr = this.f;
            if (iArr == null) {
                return false;
            }
            if (iD > 0) {
                iArr.getClass();
                if (iD < iArr[0]) {
                    return false;
                }
            }
            return r(c());
        }
        if (ai1.a("http", strK) || ai1.a("https", strK) || ai1.a("ftp", strK)) {
            int[] iArr2 = this.d;
            if (iArr2 != null) {
                iArr2.getClass();
                if ((iD > iArr2[0] || iD < 0) && p(c(), true)) {
                    return true;
                }
            }
            return false;
        }
        int[] iArr3 = this.f;
        if (iArr3 != null) {
            iArr3.getClass();
            int i = iArr3[0];
            int[] iArr4 = this.b;
            iArr4.getClass();
            if (i == iArr4[1] + 1) {
                if (!ai1.a("javascript", strK) && !ai1.a("data", strK)) {
                    if (ai1.a("about", strK)) {
                        int[] iArr5 = this.f;
                        iArr5.getClass();
                        int i2 = iArr5[0];
                        int[] iArr6 = this.f;
                        iArr6.getClass();
                        if (i2 != iArr6[1] && !ixVar.h(g(), 3, new int[]{45})) {
                            if (ai1.a("view-source", strK) && !ai1.a("magnet", strK) && !ai1.a("sms", strK) && !ai1.a("tel", strK) && !ai1.a("mailto", strK) && !ai1.a("geo", strK) && !ai1.a("tg", strK)) {
                                return false;
                            }
                        }
                    } else if (ai1.a("view-source", strK)) {
                    }
                }
                return true;
            }
        }
        return iD < 0;
    }

    public final String b() {
        return l(this.h);
    }

    public final String c() {
        String strL = l(this.d);
        if (strL == null) {
            return null;
        }
        String lowerCase = strL.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public final int[] d() {
        return this.d;
    }

    public final String e() {
        return l(f());
    }

    public final int[] f() {
        int[] iArr = this.f;
        if (iArr == null) {
            return null;
        }
        iArr.getClass();
        int i = iArr[1];
        String str = this.a;
        str.getClass();
        if (str.charAt(i - 1) == '/') {
            i--;
        }
        int[] iArr2 = this.f;
        iArr2.getClass();
        return j(Math.max(iArr2[0], w53.c0(this.a, '/', i - 1, false, 4, null) + 1), i);
    }

    public final String g() {
        return l(this.f);
    }

    public final String h() {
        return l(this.e);
    }

    public final String i() {
        return l(this.g);
    }

    public final int[] j(int i, int i2) {
        if (i < 0 || i2 < i) {
            return null;
        }
        return new int[]{i, i2};
    }

    public final String k() {
        String strL;
        if (!n() || (strL = l(this.b)) == null) {
            return null;
        }
        String lowerCase = strL.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public final String l(int[] iArr) {
        if (iArr == null || iArr.length < 2 || iArr[1] < iArr[0]) {
            return null;
        }
        String str = this.a;
        str.getClass();
        return str.substring(iArr[0], iArr[1]);
    }

    public final String m() {
        return l(this.c);
    }

    public final boolean n() {
        return this.b != null;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0121  */
    public final void o() {
        int i;
        int i2;
        int i3;
        String str = this.a;
        if (str == null || str.length() == 0) {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = false;
            return;
        }
        int length = this.a.length();
        int[] iArrT = t(0, w53.V(this.a, ':', 0, false, 4, null));
        this.b = iArrT;
        if (iArrT != null) {
            iArrT.getClass();
            int i4 = iArrT[1];
            int i5 = i4 + 1;
            int i6 = i4 + 2;
            if (i6 >= length || this.a.charAt(i5) != '/' || this.a.charAt(i6) != '/') {
                this.f = j(i5, length);
                this.i = a();
                return;
            }
            i = i4 + 3;
        } else {
            i = 0;
        }
        if (i >= length) {
            this.i = a();
            return;
        }
        int[] iArrJ = j(w53.c0(this.a, '#', length, false, 4, null), length);
        this.h = iArrJ;
        if (iArrJ != null) {
            iArrJ.getClass();
            length = iArrJ[0];
            int[] iArr = this.h;
            iArr.getClass();
            iArr[0] = iArr[0] + 1;
        }
        int i7 = length;
        int i8 = i;
        int[] iArrJ2 = j(w53.V(this.a, '?', i8, false, 4, null), i7);
        this.g = iArrJ2;
        if (iArrJ2 != null) {
            iArrJ2.getClass();
            i7 = iArrJ2[0];
            int[] iArr2 = this.g;
            iArr2.getClass();
            iArr2[0] = iArr2[0] + 1;
        }
        int[] iArrJ3 = j(w53.V(this.a, '/', i8, false, 4, null), i7);
        this.f = iArrJ3;
        if (iArrJ3 != null) {
            iArrJ3.getClass();
            i7 = iArrJ3[0];
        } else {
            this.f = new int[]{i7, i7};
        }
        int i9 = i7;
        int iC0 = w53.c0(this.a, ':', i9, false, 4, null);
        if (iC0 > 0 && iC0 < i9 && ((i3 = iC0 + 1) == i9 || ix.i(ix.a, this.a.substring(i3, i9), 4, null, 4, null))) {
            int[] iArrJ4 = j(i3, i9);
            this.e = iArrJ4;
            if (iArrJ4 != null) {
                iArrJ4.getClass();
                i9 = iArrJ4[0] - 1;
            }
        }
        int iV = w53.V(this.a, '@', i8, false, 4, null);
        if (iV <= 0 || iV > i9) {
            i2 = i8;
        } else {
            int[] iArrJ5 = j(i8, iV);
            this.c = iArrJ5;
            if (iArrJ5 != null) {
                iArrJ5.getClass();
                i2 = iArrJ5[1] + 1;
            } else {
                i2 = i8;
            }
        }
        this.d = j(i2, i9);
        this.i = a();
    }

    public final boolean p(String str, boolean z) {
        return !ix.a.b(str, z ? new int[]{33, 35, 36, 38, 34, 39, 40, 41, 42, 43, 44, 47, 59, 60, 61, 62, 63, 64, 92, 94, 96, 123, 124, 125, 126} : new int[]{33, 35, 36, 37, 38, 34, 39, 40, 41, 42, 43, 44, 47, 59, 60, 61, 62, 63, 64, 92, 94, 95, 96, 123, 124, 125, 126});
    }

    public final boolean q(String str) {
        if (str != null && str.length() >= 7) {
            int length = str.length();
            int i = 1;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = str.charAt(i3);
                if (ai1.b(cCharAt, 48) >= 0 && ai1.b(cCharAt, 57) <= 0) {
                    i2 = (i2 * 10) + (cCharAt - '0');
                    if (i2 > 255) {
                        return false;
                    }
                } else {
                    if (cCharAt != '.' || (i = i + 1) > 4) {
                        return false;
                    }
                    i2 = 0;
                }
            }
            if (i == 4) {
                return true;
            }
        }
        return false;
    }

    public final boolean r(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        String strA = j.a(str);
        if (ai1.a("localhost", strA) || (this.b != null && ix.i(ix.a, strA, 6, null, 4, null))) {
            return true;
        }
        if (strA.charAt(0) == '[' && strA.charAt(strA.length() - 1) == ']') {
            return strA.length() > 3 && ix.a.h(strA.substring(1, strA.length() - 1), 8, new int[]{58});
        }
        int iC0 = w53.c0(strA, '.', 0, false, 6, null);
        if (iC0 == strA.length() - 1 || strA.charAt(0) == '.' || ((iC0 > 0 && w53.L(strA, "..", false, 2, null)) || !p(strA, false))) {
            return false;
        }
        if (ai1.a("/", g())) {
            return true;
        }
        if (iC0 < 0) {
            return false;
        }
        String strSubstring = strA.substring(iC0 + 1);
        return ix.i(ix.a, strSubstring, 4, null, 4, null) ? q(strA) : re3.a.a(strSubstring);
    }

    public final boolean s() {
        return this.i;
    }

    public final int[] t(int i, int i2) {
        if (i2 <= i || i < 0) {
            return null;
        }
        ix ixVar = ix.a;
        String str = this.a;
        str.getClass();
        if (!ix.g(ixVar, str.charAt(i), 3, null, 4, null) || !ixVar.h(this.a.substring(i, i2), 7, new int[]{43, 46, 45})) {
            return null;
        }
        if (i2 - i == 7) {
            String lowerCase = this.a.substring(i, i2).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (ai1.a("localhost", lowerCase)) {
                return null;
            }
        }
        if (w53.V(this.a, '.', i, false, 4, null) >= i2 || !new rj3(this.a.substring(i, i2)).i) {
            return new int[]{i, i2};
        }
        return null;
    }

    public String toString() {
        return "UrlParser{url='" + this.a + "', scheme=" + k() + ", userInfo=" + m() + ", host=" + c() + ", port=" + h() + ", path=" + g() + ", lastPathComponent=" + e() + ", query=" + i() + ", fragment=" + b() + ", validUrl=" + this.i + '}';
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final String a(String str) {
            str.getClass();
            int i = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                if (cCharAt == 12290 || cCharAt == 65294 || cCharAt == 65377) {
                    StringBuilder sb = new StringBuilder(str.length());
                    sb.append((CharSequence) str, 0, i);
                    while (i < str.length()) {
                        char cCharAt2 = str.charAt(i);
                        if (cCharAt2 == 12290 || cCharAt2 == 65294 || cCharAt2 == 65377) {
                            cCharAt2 = '.';
                        }
                        sb.append(cCharAt2);
                        i++;
                    }
                    return sb.toString();
                }
                i++;
            }
            return str;
        }

        public final rj3 b(String str) {
            return new rj3(str);
        }

        public a() {
        }
    }
}
