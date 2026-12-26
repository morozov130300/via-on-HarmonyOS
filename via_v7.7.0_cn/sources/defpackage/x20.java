package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class x20 {
    public static final Pattern j = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public x20(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = str2;
        this.c = j2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = z2;
        this.i = z3;
        this.h = z4;
    }

    public static int a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static boolean b(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !fl3.J(str);
    }

    public static x20 d(long j2, te1 te1Var, String str) {
        long j3;
        String str2;
        int length = str.length();
        char c = ';';
        int iN = fl3.n(str, 0, length, ';');
        int iN2 = fl3.n(str, 0, iN, '=');
        String strG = null;
        if (iN2 == iN) {
            return null;
        }
        String strI = fl3.I(str, 0, iN2);
        if (strI.isEmpty() || fl3.x(strI) != -1) {
            return null;
        }
        String strI2 = fl3.I(str, iN2 + 1, iN);
        if (fl3.x(strI2) != -1) {
            return null;
        }
        int i = iN + 1;
        String strSubstring = null;
        long jH = 253402300799999L;
        long jI = -1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        boolean z4 = false;
        while (i < length) {
            int iN3 = fl3.n(str, i, length, c);
            int iN4 = fl3.n(str, i, iN3, '=');
            String strI3 = fl3.I(str, i, iN4);
            String strI4 = iN4 < iN3 ? fl3.I(str, iN4 + 1, iN3) : "";
            if (strI3.equalsIgnoreCase("expires")) {
                try {
                    jH = h(strI4, 0, strI4.length());
                    z4 = true;
                } catch (NumberFormatException | IllegalArgumentException unused) {
                }
            } else if (strI3.equalsIgnoreCase("max-age")) {
                jI = i(strI4);
                z4 = true;
            } else if (strI3.equalsIgnoreCase("domain")) {
                strG = g(strI4);
                z3 = false;
            } else if (strI3.equalsIgnoreCase("path")) {
                strSubstring = strI4;
            } else if (strI3.equalsIgnoreCase("secure")) {
                z = true;
            } else if (strI3.equalsIgnoreCase("httponly")) {
                z2 = true;
            }
            i = iN3 + 1;
            c = ';';
        }
        if (jI == Long.MIN_VALUE) {
            j3 = Long.MIN_VALUE;
        } else if (jI != -1) {
            long j4 = j2 + (jI <= 9223372036854775L ? jI * 1000 : Long.MAX_VALUE);
            j3 = (j4 < j2 || j4 > 253402300799999L) ? 253402300799999L : j4;
        } else {
            j3 = jH;
        }
        String strL = te1Var.l();
        if (strG == null) {
            str2 = strL;
        } else {
            if (!b(strL, strG)) {
                return null;
            }
            str2 = strG;
        }
        if (strL.length() != str2.length() && PublicSuffixDatabase.c().d(str2) == null) {
            return null;
        }
        if (strSubstring == null || !strSubstring.startsWith("/")) {
            String strG2 = te1Var.g();
            int iLastIndexOf = strG2.lastIndexOf(47);
            strSubstring = iLastIndexOf != 0 ? strG2.substring(0, iLastIndexOf) : "/";
        }
        return new x20(strI, strI2, j3, str2, strSubstring, z, z2, z3, z4);
    }

    public static x20 e(te1 te1Var, String str) {
        return d(System.currentTimeMillis(), te1Var, str);
    }

    public static List f(te1 te1Var, hb1 hb1Var) {
        List listK = hb1Var.k("Set-Cookie");
        int size = listK.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            x20 x20VarE = e(te1Var, (String) listK.get(i));
            if (x20VarE != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(x20VarE);
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.EMPTY_LIST;
    }

    public static String g(String str) {
        if (str.endsWith(".")) {
            throw new IllegalArgumentException();
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        String strD = fl3.d(str);
        if (strD != null) {
            return strD;
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    public static long h(String str, int i, int i2) {
        int iA = a(str, i, i2, false);
        Matcher matcher = m.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int iIndexOf = -1;
        int i6 = -1;
        int i7 = -1;
        while (iA < i2) {
            int iA2 = a(str, iA + 1, i2, true);
            matcher.region(iA, iA2);
            if (i4 == -1 && matcher.usePattern(m).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i6 = Integer.parseInt(matcher.group(2));
                i7 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(l).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (iIndexOf == -1) {
                Pattern pattern = k;
                if (matcher.usePattern(pattern).matches()) {
                    iIndexOf = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                } else if (i3 != -1 && matcher.usePattern(j).matches()) {
                    i3 = Integer.parseInt(matcher.group(1));
                }
            } else if (i3 != -1) {
            }
            iA = a(str, iA2 + 1, i2, false);
        }
        if (i3 >= 70 && i3 <= 99) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 <= 69) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            throw new IllegalArgumentException();
        }
        if (iIndexOf == -1) {
            throw new IllegalArgumentException();
        }
        if (i5 < 1 || i5 > 31) {
            throw new IllegalArgumentException();
        }
        if (i4 < 0 || i4 > 23) {
            throw new IllegalArgumentException();
        }
        if (i6 < 0 || i6 > 59) {
            throw new IllegalArgumentException();
        }
        if (i7 < 0 || i7 > 59) {
            throw new IllegalArgumentException();
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(fl3.p);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, iIndexOf - 1);
        gregorianCalendar.set(5, i5);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static long i(String str) {
        try {
            long j2 = Long.parseLong(str);
            if (j2 <= 0) {
                return Long.MIN_VALUE;
            }
            return j2;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof x20)) {
            return false;
        }
        x20 x20Var = (x20) obj;
        return x20Var.a.equals(this.a) && x20Var.b.equals(this.b) && x20Var.d.equals(this.d) && x20Var.e.equals(this.e) && x20Var.c == this.c && x20Var.f == this.f && x20Var.g == this.g && x20Var.h == this.h && x20Var.i == this.i;
    }

    public int hashCode() {
        int iHashCode = (((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        long j2 = this.c;
        return ((((((((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (!this.f ? 1 : 0)) * 31) + (!this.g ? 1 : 0)) * 31) + (!this.h ? 1 : 0)) * 31) + (!this.i ? 1 : 0);
    }

    public String j(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('=');
        sb.append(this.b);
        if (this.h) {
            if (this.c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(ie1.a(new Date(this.c)));
            }
        }
        if (!this.i) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.d);
        }
        sb.append("; path=");
        sb.append(this.e);
        if (this.f) {
            sb.append("; secure");
        }
        if (this.g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public String k() {
        return this.b;
    }

    public String toString() {
        return j(false);
    }
}
