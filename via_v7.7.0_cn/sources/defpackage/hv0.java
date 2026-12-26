package defpackage;

import com.tuyafeng.blocker.utils.FilterUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hv0 implements x11 {
    public String a;
    public String[] b;
    public int c;

    public hv0(String str, String[] strArr, int i) {
        this.a = str;
        this.b = strArr;
        this.c = i;
    }

    public static hv0 d(String str) {
        int iIndexOf;
        String[] strArrE;
        int iIndexOf2;
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return null;
        }
        int i = 0;
        if (strTrim.charAt(0) == '!' || strTrim.contains("->m:") || strTrim.contains("#?#") || (iIndexOf = strTrim.indexOf(35)) < 0) {
            return null;
        }
        boolean zStartsWith = strTrim.startsWith("#@#", iIndexOf);
        if (!zStartsWith && !strTrim.startsWith("##", iIndexOf)) {
            return null;
        }
        if (iIndexOf != 0) {
            strArrE = FilterUtils.e(strTrim.substring(0, iIndexOf), ',');
            if (zStartsWith) {
                for (int i2 = 0; i2 < strArrE.length; i2++) {
                    if (strArrE[i2].charAt(0) != '~') {
                        strArrE[i2] = "~" + strArrE[i2];
                    }
                }
            }
        } else {
            if (zStartsWith) {
                return null;
            }
            strArrE = null;
        }
        int i3 = iIndexOf + (zStartsWith ? 3 : 2);
        if (i3 == strTrim.length() || strTrim.charAt(i3) == '^' || strTrim.indexOf("js(", i3) >= 0) {
            return null;
        }
        int iIndexOf3 = strTrim.indexOf(58, i3);
        if (iIndexOf3 > 0 && (iIndexOf2 = strTrim.indexOf(40, iIndexOf3)) > iIndexOf3) {
            String strSubstring = strTrim.substring(iIndexOf3, iIndexOf2 + 1);
            if (":has-text(...), :matches-attr(...), :matches-css(...), :matches-css-before(...), :matches-css-after(...), :matches-media(...), :matches-path(...), :min-text-length(n), :NOT(...), :others(...), :upward(...), :watch-attr(...), :xpath(...).:remove(), :style(arg), :remove-attr(arg), :remove-class(arg)".contains(strSubstring)) {
                return null;
            }
            if (":has(...)".contains(strSubstring)) {
                i = 1;
            }
        }
        String strE = e(strTrim.substring(i3));
        if (strE == null) {
            return null;
        }
        return new hv0(strE, strArrE, i);
    }

    public static String e(String str) {
        if (str != null && !str.isEmpty()) {
            int length = str.length();
            int i = 0;
            char c = 0;
            int i2 = 0;
            int i3 = 0;
            boolean z = false;
            while (i < length) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '\\') {
                    i++;
                    if (i >= length) {
                        return null;
                    }
                } else {
                    if (c != 0) {
                        if (cCharAt == c) {
                            c = 0;
                        }
                    } else if (cCharAt == '\"' || cCharAt == '\'') {
                        c = cCharAt;
                    } else {
                        if (cCharAt == '{' || cCharAt == '}' || cCharAt == ';' || cCharAt == '!' || cCharAt == '&' || cCharAt == '?') {
                            return null;
                        }
                        if (cCharAt == '[') {
                            i2++;
                        } else if (cCharAt == ']') {
                            if (i2 == 0) {
                                return null;
                            }
                            i2--;
                        } else if (cCharAt == '(') {
                            i3++;
                        } else if (cCharAt == ')') {
                            if (i3 == 0) {
                                return null;
                            }
                            i3--;
                        } else {
                            if (cCharAt == '=' && i2 == 0) {
                                return null;
                            }
                            if (cCharAt == ',' && i2 == 0 && i3 == 0) {
                                if (!z) {
                                    return null;
                                }
                                z = false;
                            }
                        }
                        if (!Character.isWhitespace(cCharAt)) {
                        }
                    }
                    i++;
                }
                z = true;
                i++;
            }
            if (c == 0 && i2 == 0 && i3 == 0 && z) {
                return str;
            }
        }
        return null;
    }

    public String a() {
        return this.a;
    }

    public String[] b() {
        return this.b;
    }

    public boolean c(int i) {
        return (this.c & i) == i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            hv0 hv0Var = (hv0) obj;
            String str = this.a;
            if (((str == null && hv0Var.a == null) || (str != null && str.equals(hv0Var.a))) && Arrays.equals(this.b, hv0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        return ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.b);
    }

    public String toString() {
        return "ElementFilter{content='" + this.a + "', domains=" + Arrays.toString(this.b) + '}';
    }
}
