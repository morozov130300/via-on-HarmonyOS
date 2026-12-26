package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class eu3 implements Iterable, xt3 {
    public final String c;

    public eu3(String str) {
        if (str != null) {
            this.c = str;
        } else {
            py1.a("StringValue cannot be null.");
            throw null;
        }
    }

    @Override // defpackage.xt3
    public final xt3 c() {
        return new eu3(this.c);
    }

    @Override // defpackage.xt3
    public final Double e() {
        if (this.c.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.c);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof eu3) {
            return this.c.equals(((eu3) obj).c);
        }
        return false;
    }

    @Override // defpackage.xt3
    public final String f() {
        return this.c;
    }

    @Override // defpackage.xt3
    public final Boolean g() {
        return Boolean.valueOf(!this.c.isEmpty());
    }

    @Override // defpackage.xt3
    public final Iterator h() {
        return new bu3(this);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new cu3(this);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:102:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:111:0x02da  */
    /* JADX WARN: Code duplicated, block: B:113:0x02de A[LOOP:0: B:112:0x02dc->B:113:0x02de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:118:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:120:0x0308  */
    /* JADX WARN: Code duplicated, block: B:121:0x031c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0326  */
    /* JADX WARN: Code duplicated, block: B:125:0x0333  */
    /* JADX WARN: Code duplicated, block: B:128:0x0343  */
    /* JADX WARN: Code duplicated, block: B:129:0x0356  */
    /* JADX WARN: Code duplicated, block: B:132:0x0365  */
    /* JADX WARN: Code duplicated, block: B:133:0x0370  */
    /* JADX WARN: Code duplicated, block: B:136:0x038c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0398  */
    /* JADX WARN: Code duplicated, block: B:140:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:141:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:144:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:146:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:148:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:150:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:152:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:154:0x0405  */
    /* JADX WARN: Code duplicated, block: B:156:0x0416  */
    /* JADX WARN: Code duplicated, block: B:158:0x0422  */
    /* JADX WARN: Code duplicated, block: B:161:0x0430  */
    /* JADX WARN: Code duplicated, block: B:164:0x0446  */
    /* JADX WARN: Code duplicated, block: B:165:0x0449  */
    /* JADX WARN: Code duplicated, block: B:168:0x0462  */
    /* JADX WARN: Code duplicated, block: B:169:0x0465  */
    /* JADX WARN: Code duplicated, block: B:172:0x0479  */
    /* JADX WARN: Code duplicated, block: B:174:0x0483  */
    /* JADX WARN: Code duplicated, block: B:176:0x0493  */
    /* JADX WARN: Code duplicated, block: B:178:0x049f  */
    /* JADX WARN: Code duplicated, block: B:180:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:183:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:185:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:187:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:189:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:191:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:193:0x050b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0511  */
    /* JADX WARN: Code duplicated, block: B:198:0x051f A[LOOP:1: B:196:0x0519->B:198:0x051f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:202:0x053e  */
    /* JADX WARN: Code duplicated, block: B:204:0x054c  */
    /* JADX WARN: Code duplicated, block: B:206:0x0556  */
    /* JADX WARN: Code duplicated, block: B:207:0x056f  */
    /* JADX WARN: Code duplicated, block: B:217:0x058c  */
    /* JADX WARN: Code duplicated, block: B:219:0x0598  */
    /* JADX WARN: Code duplicated, block: B:221:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:223:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:225:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:227:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:229:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:231:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:57:0x0124  */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0151  */
    /* JADX WARN: Code duplicated, block: B:66:0x0165  */
    /* JADX WARN: Code duplicated, block: B:68:0x0169  */
    /* JADX WARN: Code duplicated, block: B:69:0x018f  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x0207  */
    /* JADX WARN: Code duplicated, block: B:85:0x0236  */
    /* JADX WARN: Code duplicated, block: B:87:0x0242  */
    /* JADX WARN: Code duplicated, block: B:89:0x024d  */
    /* JADX WARN: Code duplicated, block: B:91:0x025d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0269  */
    /* JADX WARN: Code duplicated, block: B:94:0x026e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0283  */
    /* JADX WARN: Code duplicated, block: B:97:0x029a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xt3
    public final xt3 n(String str, f54 f54Var, List list) {
        String str2;
        String str3;
        String strF;
        String str4;
        xt3 xt3VarB;
        int i;
        int iA;
        eu3 eu3Var;
        StringBuilder sb;
        int i2;
        double dDoubleValue;
        double dA;
        String strF2;
        String str5;
        double dDoubleValue2;
        double dA2;
        double dMin;
        double length;
        double dA3;
        double dMin2;
        String str6;
        ArrayList arrayList;
        String strF3;
        long jD;
        String[] strArrSplit;
        int length2;
        int i3;
        int i4;
        String str7;
        int iA2;
        int length3;
        xt3 xt3VarA;
        String str8;
        String str9;
        int iIndexOf;
        int i5;
        f54 f54Var2;
        double dDoubleValue3;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str)) {
            str2 = "toLocaleUpperCase";
        } else {
            str2 = "toLocaleUpperCase";
            if (!str2.equals(str)) {
                str3 = "trim";
                if (!str3.equals(str)) {
                    bv.a("%s is not a String function", new Object[]{str});
                    return null;
                }
            }
            strF = "undefined";
            switch (str.hashCode()) {
                case -1789698943:
                    if (str.equals("hasOwnProperty")) {
                        c74.h("hasOwnProperty", 1, list);
                        str4 = this.c;
                        xt3VarB = f54Var.b((xt3) list.get(0));
                        if ("length".equals(xt3VarB.f())) {
                            return xt3.j;
                        }
                        double dDoubleValue4 = xt3VarB.e().doubleValue();
                        return (dDoubleValue4 == Math.floor(dDoubleValue4) || (i = (int) dDoubleValue4) < 0 || i >= str4.length()) ? xt3.k : xt3.j;
                    }
                    py1.a("Command not supported");
                    return null;
                case -1776922004:
                    if (str.equals("toString")) {
                        c74.h("toString", 0, list);
                        return this;
                    }
                    py1.a("Command not supported");
                    return null;
                case -1464939364:
                    if (str.equals("toLocaleLowerCase")) {
                        c74.h("toLocaleLowerCase", 0, list);
                        return new eu3(this.c.toLowerCase());
                    }
                    py1.a("Command not supported");
                    return null;
                case -1361633751:
                    if (str.equals("charAt")) {
                        c74.j("charAt", 1, list);
                        if (list.isEmpty()) {
                            iA = 0;
                        } else {
                            iA = (int) c74.a(f54Var.b((xt3) list.get(0)).e().doubleValue());
                        }
                        String str10 = this.c;
                        return (iA >= 0 || iA >= str10.length()) ? xt3.l : new eu3(String.valueOf(str10.charAt(iA)));
                    }
                    py1.a("Command not supported");
                    return null;
                case -1354795244:
                    eu3Var = this;
                    if (str.equals("concat")) {
                        if (!list.isEmpty()) {
                            sb = new StringBuilder(eu3Var.c);
                            for (i2 = 0; i2 < list.size(); i2++) {
                                sb.append(f54Var.b((xt3) list.get(i2)).f());
                            }
                            return new eu3(sb.toString());
                        }
                        return eu3Var;
                    }
                    py1.a("Command not supported");
                    return null;
                case -1137582698:
                    if (str.equals("toLowerCase")) {
                        c74.h("toLowerCase", 0, list);
                        return new eu3(this.c.toLowerCase(Locale.ENGLISH));
                    }
                    py1.a("Command not supported");
                    return null;
                case -906336856:
                    if (str.equals("search")) {
                        c74.j("search", 1, list);
                        Matcher matcher = Pattern.compile(list.isEmpty() ? "undefined" : f54Var.b((xt3) list.get(0)).f()).matcher(this.c);
                        return matcher.find() ? new dt3(Double.valueOf(matcher.start())) : new dt3(Double.valueOf(-1.0d));
                    }
                    py1.a("Command not supported");
                    return null;
                case -726908483:
                    if (str.equals(str2)) {
                        c74.h(str2, 0, list);
                        return new eu3(this.c.toUpperCase());
                    }
                    py1.a("Command not supported");
                    return null;
                case -467511597:
                    if (str.equals("lastIndexOf")) {
                        c74.j("lastIndexOf", 2, list);
                        String str11 = this.c;
                        String strF4 = list.size() > 0 ? f54Var.b((xt3) list.get(0)).f() : "undefined";
                        if (list.size() < 2) {
                            dDoubleValue = Double.NaN;
                        } else {
                            dDoubleValue = f54Var.b((xt3) list.get(1)).e().doubleValue();
                        }
                        if (Double.isNaN(dDoubleValue)) {
                            dA = Double.POSITIVE_INFINITY;
                        } else {
                            dA = c74.a(dDoubleValue);
                        }
                        return new dt3(Double.valueOf(str11.lastIndexOf(strF4, (int) dA)));
                    }
                    py1.a("Command not supported");
                    return null;
                case -399551817:
                    if (str.equals("toUpperCase")) {
                        c74.h("toUpperCase", 0, list);
                        return new eu3(this.c.toUpperCase(Locale.ENGLISH));
                    }
                    py1.a("Command not supported");
                    return null;
                case 3568674:
                    if (str.equals(str3)) {
                        c74.h("toUpperCase", 0, list);
                        return new eu3(this.c.trim());
                    }
                    py1.a("Command not supported");
                    return null;
                case 103668165:
                    if (str.equals("match")) {
                        c74.j("match", 1, list);
                        String str12 = this.c;
                        if (list.size() <= 0) {
                            strF2 = "";
                        } else {
                            strF2 = f54Var.b((xt3) list.get(0)).f();
                        }
                        Matcher matcher2 = Pattern.compile(strF2).matcher(str12);
                        return matcher2.find() ? new rs3(Arrays.asList(new eu3(matcher2.group()))) : xt3.f;
                    }
                    py1.a("Command not supported");
                    return null;
                case 109526418:
                    if (str.equals("slice")) {
                        c74.j("slice", 2, list);
                        str5 = this.c;
                        if (list.isEmpty()) {
                            dDoubleValue2 = 0.0d;
                        } else {
                            dDoubleValue2 = f54Var.b((xt3) list.get(0)).e().doubleValue();
                        }
                        dA2 = c74.a(dDoubleValue2);
                        if (dA2 < 0.0d) {
                            dMin = Math.max(((double) str5.length()) + dA2, 0.0d);
                        } else {
                            dMin = Math.min(dA2, str5.length());
                        }
                        if (list.size() > 1) {
                            length = f54Var.b((xt3) list.get(1)).e().doubleValue();
                        } else {
                            length = str5.length();
                        }
                        dA3 = c74.a(length);
                        if (dA3 < 0.0d) {
                            dMin2 = Math.max(((double) str5.length()) + dA3, 0.0d);
                        } else {
                            dMin2 = Math.min(dA3, str5.length());
                        }
                        int i6 = (int) dMin;
                        return new eu3(str5.substring(i6, Math.max(0, ((int) dMin2) - i6) + i6));
                    }
                    py1.a("Command not supported");
                    return null;
                case 109648666:
                    if (str.equals("split")) {
                        c74.j("split", 2, list);
                        str6 = this.c;
                        if (str6.length() == 0) {
                            return new rs3(Arrays.asList(this));
                        }
                        arrayList = new ArrayList();
                        if (list.isEmpty()) {
                            arrayList.add(this);
                        } else {
                            strF3 = f54Var.b((xt3) list.get(0)).f();
                            if (list.size() > 1) {
                                jD = c74.d(f54Var.b((xt3) list.get(1)).e().doubleValue());
                            } else {
                                jD = 2147483647L;
                            }
                            if (jD == 0) {
                                return new rs3();
                            }
                            strArrSplit = str6.split(Pattern.quote(strF3), ((int) jD) + 1);
                            length2 = strArrSplit.length;
                            if (strF3.isEmpty() || length2 <= 0) {
                                i3 = length2;
                                i4 = 0;
                            } else {
                                boolean zIsEmpty = strArrSplit[0].isEmpty();
                                i3 = length2 - 1;
                                i4 = zIsEmpty;
                                if (!strArrSplit[i3].isEmpty()) {
                                    i3 = length2;
                                    i4 = zIsEmpty;
                                }
                            }
                            if (length2 > jD) {
                                i3--;
                            }
                            while (i4 < i3) {
                                arrayList.add(new eu3(strArrSplit[i4]));
                                i4++;
                            }
                        }
                        return new rs3(arrayList);
                    }
                    py1.a("Command not supported");
                    return null;
                case 530542161:
                    if (str.equals("substring")) {
                        c74.j("substring", 2, list);
                        str7 = this.c;
                        if (list.isEmpty()) {
                            iA2 = 0;
                        } else {
                            iA2 = (int) c74.a(f54Var.b((xt3) list.get(0)).e().doubleValue());
                        }
                        if (list.size() > 1) {
                            length3 = (int) c74.a(f54Var.b((xt3) list.get(1)).e().doubleValue());
                        } else {
                            length3 = str7.length();
                        }
                        int iMin = Math.min(Math.max(iA2, 0), str7.length());
                        int iMin2 = Math.min(Math.max(length3, 0), str7.length());
                        return new eu3(str7.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                    }
                    py1.a("Command not supported");
                    return null;
                case 1094496948:
                    eu3Var = this;
                    if (str.equals("replace")) {
                        c74.j("replace", 2, list);
                        xt3VarA = xt3.d;
                        if (!list.isEmpty()) {
                            strF = f54Var.b((xt3) list.get(0)).f();
                            if (list.size() > 1) {
                                xt3VarA = f54Var.b((xt3) list.get(1));
                            }
                        }
                        str8 = strF;
                        str9 = eu3Var.c;
                        iIndexOf = str9.indexOf(str8);
                        if (iIndexOf >= 0) {
                            if (xt3VarA instanceof gt3) {
                                i5 = 0;
                                xt3VarA = ((gt3) xt3VarA).a(f54Var, Arrays.asList(new eu3(str8), new dt3(Double.valueOf(iIndexOf)), eu3Var));
                            } else {
                                i5 = 0;
                            }
                            return new eu3(str9.substring(i5, iIndexOf) + xt3VarA.f() + str9.substring(iIndexOf + str8.length()));
                        }
                        return eu3Var;
                    }
                    py1.a("Command not supported");
                    return null;
                case 1943291465:
                    if (str.equals("indexOf")) {
                        c74.j("indexOf", 2, list);
                        String str13 = this.c;
                        if (list.size() <= 0) {
                            f54Var2 = f54Var;
                        } else {
                            f54Var2 = f54Var;
                            strF = f54Var2.b((xt3) list.get(0)).f();
                        }
                        String str14 = strF;
                        if (list.size() < 2) {
                            dDoubleValue3 = 0.0d;
                        } else {
                            dDoubleValue3 = f54Var2.b((xt3) list.get(1)).e().doubleValue();
                        }
                        return new dt3(Double.valueOf(str13.indexOf(str14, (int) c74.a(dDoubleValue3))));
                    }
                default:
                    py1.a("Command not supported");
                    return null;
            }
        }
        str3 = "trim";
        strF = "undefined";
        switch (str.hashCode()) {
            case -1789698943:
                if (str.equals("hasOwnProperty")) {
                    c74.h("hasOwnProperty", 1, list);
                    str4 = this.c;
                    xt3VarB = f54Var.b((xt3) list.get(0));
                    if ("length".equals(xt3VarB.f())) {
                        return xt3.j;
                    }
                    double dDoubleValue5 = xt3VarB.e().doubleValue();
                    if (dDoubleValue5 == Math.floor(dDoubleValue5)) {
                    }
                    break;
                }
                py1.a("Command not supported");
                return null;
            case -1776922004:
                if (str.equals("toString")) {
                    c74.h("toString", 0, list);
                    return this;
                }
                py1.a("Command not supported");
                return null;
            case -1464939364:
                if (str.equals("toLocaleLowerCase")) {
                    c74.h("toLocaleLowerCase", 0, list);
                    return new eu3(this.c.toLowerCase());
                }
                py1.a("Command not supported");
                return null;
            case -1361633751:
                if (str.equals("charAt")) {
                    c74.j("charAt", 1, list);
                    if (list.isEmpty()) {
                        iA = (int) c74.a(f54Var.b((xt3) list.get(0)).e().doubleValue());
                    } else {
                        iA = 0;
                    }
                    String str15 = this.c;
                    if (iA >= 0) {
                    }
                    break;
                }
                py1.a("Command not supported");
                return null;
            case -1354795244:
                eu3Var = this;
                if (str.equals("concat")) {
                    if (!list.isEmpty()) {
                        sb = new StringBuilder(eu3Var.c);
                        while (i2 < list.size()) {
                            sb.append(f54Var.b((xt3) list.get(i2)).f());
                        }
                        return new eu3(sb.toString());
                    }
                    return eu3Var;
                }
                py1.a("Command not supported");
                return null;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    c74.h("toLowerCase", 0, list);
                    return new eu3(this.c.toLowerCase(Locale.ENGLISH));
                }
                py1.a("Command not supported");
                return null;
            case -906336856:
                if (str.equals("search")) {
                    c74.j("search", 1, list);
                    Matcher matcher3 = Pattern.compile(list.isEmpty() ? "undefined" : f54Var.b((xt3) list.get(0)).f()).matcher(this.c);
                    if (matcher3.find()) {
                    }
                }
                py1.a("Command not supported");
                return null;
            case -726908483:
                if (str.equals(str2)) {
                    c74.h(str2, 0, list);
                    return new eu3(this.c.toUpperCase());
                }
                py1.a("Command not supported");
                return null;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    c74.j("lastIndexOf", 2, list);
                    String str16 = this.c;
                    String strF5 = list.size() > 0 ? f54Var.b((xt3) list.get(0)).f() : "undefined";
                    if (list.size() < 2) {
                        dDoubleValue = Double.NaN;
                    } else {
                        dDoubleValue = f54Var.b((xt3) list.get(1)).e().doubleValue();
                    }
                    if (Double.isNaN(dDoubleValue)) {
                        dA = Double.POSITIVE_INFINITY;
                    } else {
                        dA = c74.a(dDoubleValue);
                    }
                    return new dt3(Double.valueOf(str16.lastIndexOf(strF5, (int) dA)));
                }
                py1.a("Command not supported");
                return null;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    c74.h("toUpperCase", 0, list);
                    return new eu3(this.c.toUpperCase(Locale.ENGLISH));
                }
                py1.a("Command not supported");
                return null;
            case 3568674:
                if (str.equals(str3)) {
                    c74.h("toUpperCase", 0, list);
                    return new eu3(this.c.trim());
                }
                py1.a("Command not supported");
                return null;
            case 103668165:
                if (str.equals("match")) {
                    c74.j("match", 1, list);
                    String str17 = this.c;
                    if (list.size() <= 0) {
                        strF2 = "";
                    } else {
                        strF2 = f54Var.b((xt3) list.get(0)).f();
                    }
                    Matcher matcher4 = Pattern.compile(strF2).matcher(str17);
                    if (matcher4.find()) {
                    }
                }
                py1.a("Command not supported");
                return null;
            case 109526418:
                if (str.equals("slice")) {
                    c74.j("slice", 2, list);
                    str5 = this.c;
                    if (list.isEmpty()) {
                        dDoubleValue2 = f54Var.b((xt3) list.get(0)).e().doubleValue();
                    } else {
                        dDoubleValue2 = 0.0d;
                    }
                    dA2 = c74.a(dDoubleValue2);
                    if (dA2 < 0.0d) {
                        dMin = Math.max(((double) str5.length()) + dA2, 0.0d);
                    } else {
                        dMin = Math.min(dA2, str5.length());
                    }
                    if (list.size() > 1) {
                        length = f54Var.b((xt3) list.get(1)).e().doubleValue();
                    } else {
                        length = str5.length();
                    }
                    dA3 = c74.a(length);
                    if (dA3 < 0.0d) {
                        dMin2 = Math.max(((double) str5.length()) + dA3, 0.0d);
                    } else {
                        dMin2 = Math.min(dA3, str5.length());
                    }
                    int i7 = (int) dMin;
                    return new eu3(str5.substring(i7, Math.max(0, ((int) dMin2) - i7) + i7));
                }
                py1.a("Command not supported");
                return null;
            case 109648666:
                if (str.equals("split")) {
                    c74.j("split", 2, list);
                    str6 = this.c;
                    if (str6.length() == 0) {
                        return new rs3(Arrays.asList(this));
                    }
                    arrayList = new ArrayList();
                    if (list.isEmpty()) {
                        arrayList.add(this);
                    } else {
                        strF3 = f54Var.b((xt3) list.get(0)).f();
                        if (list.size() > 1) {
                            jD = c74.d(f54Var.b((xt3) list.get(1)).e().doubleValue());
                        } else {
                            jD = 2147483647L;
                        }
                        if (jD == 0) {
                            return new rs3();
                        }
                        strArrSplit = str6.split(Pattern.quote(strF3), ((int) jD) + 1);
                        length2 = strArrSplit.length;
                        if (strF3.isEmpty()) {
                            i3 = length2;
                            i4 = 0;
                        } else {
                            i3 = length2;
                            i4 = 0;
                        }
                        if (length2 > jD) {
                            i3--;
                        }
                        while (i4 < i3) {
                            arrayList.add(new eu3(strArrSplit[i4]));
                            i4++;
                        }
                    }
                    return new rs3(arrayList);
                }
                py1.a("Command not supported");
                return null;
            case 530542161:
                if (str.equals("substring")) {
                    c74.j("substring", 2, list);
                    str7 = this.c;
                    if (list.isEmpty()) {
                        iA2 = (int) c74.a(f54Var.b((xt3) list.get(0)).e().doubleValue());
                    } else {
                        iA2 = 0;
                    }
                    if (list.size() > 1) {
                        length3 = (int) c74.a(f54Var.b((xt3) list.get(1)).e().doubleValue());
                    } else {
                        length3 = str7.length();
                    }
                    int iMin3 = Math.min(Math.max(iA2, 0), str7.length());
                    int iMin4 = Math.min(Math.max(length3, 0), str7.length());
                    return new eu3(str7.substring(Math.min(iMin3, iMin4), Math.max(iMin3, iMin4)));
                }
                py1.a("Command not supported");
                return null;
            case 1094496948:
                eu3Var = this;
                if (str.equals("replace")) {
                    c74.j("replace", 2, list);
                    xt3VarA = xt3.d;
                    if (!list.isEmpty()) {
                        strF = f54Var.b((xt3) list.get(0)).f();
                        if (list.size() > 1) {
                            xt3VarA = f54Var.b((xt3) list.get(1));
                        }
                    }
                    str8 = strF;
                    str9 = eu3Var.c;
                    iIndexOf = str9.indexOf(str8);
                    if (iIndexOf >= 0) {
                        if (xt3VarA instanceof gt3) {
                            i5 = 0;
                            xt3VarA = ((gt3) xt3VarA).a(f54Var, Arrays.asList(new eu3(str8), new dt3(Double.valueOf(iIndexOf)), eu3Var));
                        } else {
                            i5 = 0;
                        }
                        return new eu3(str9.substring(i5, iIndexOf) + xt3VarA.f() + str9.substring(iIndexOf + str8.length()));
                    }
                    return eu3Var;
                }
                py1.a("Command not supported");
                return null;
            case 1943291465:
                if (str.equals("indexOf")) {
                    c74.j("indexOf", 2, list);
                    String str18 = this.c;
                    if (list.size() <= 0) {
                        f54Var2 = f54Var;
                    } else {
                        f54Var2 = f54Var;
                        strF = f54Var2.b((xt3) list.get(0)).f();
                    }
                    String str19 = strF;
                    if (list.size() < 2) {
                        dDoubleValue3 = 0.0d;
                    } else {
                        dDoubleValue3 = f54Var2.b((xt3) list.get(1)).e().doubleValue();
                    }
                    return new dt3(Double.valueOf(str18.indexOf(str19, (int) c74.a(dDoubleValue3))));
                }
            default:
                py1.a("Command not supported");
                return null;
        }
    }

    public final String toString() {
        return "\"" + this.c + "\"";
    }
}
