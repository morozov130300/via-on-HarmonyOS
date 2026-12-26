package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class f53 {
    public static String a(String str) {
        return (str == null || str.isEmpty()) ? "" : new String(Character.toChars(str.codePointAt(0)));
    }

    public static String b(int i) {
        if (i <= 0) {
            return "";
        }
        Random random = new Random();
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("abcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(36)));
        }
        return sb.toString();
    }

    public static CharSequence c(List list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m22 m22Var = (m22) list.get(i);
            if (i > 0) {
                sb.append("<br />");
            }
            if (!f((String) m22Var.a)) {
                sb.append("<b>");
                sb.append((String) m22Var.a);
                sb.append("</b><br />");
            }
            if (!f((String) m22Var.b)) {
                sb.append((String) m22Var.b);
            }
        }
        return md1.a(sb.toString(), 0);
    }

    public static int d(String str, String str2) {
        if (str2.isEmpty() || str.isEmpty()) {
            return str.indexOf(str2);
        }
        for (int i = 0; i < str.length() && str2.length() + i <= str.length(); i++) {
            int i2 = 0;
            for (int i3 = i; i3 < str.length() && i2 < str2.length() && Character.toLowerCase(str.charAt(i3)) == Character.toLowerCase(str2.charAt(i2)); i3++) {
                i2++;
            }
            if (i2 == str2.length()) {
                return i;
            }
        }
        return -1;
    }

    public static int e(String str) {
        if (str == null) {
            return -1;
        }
        for (int i = 0; i < str.length(); i++) {
            if (Character.isWhitespace(str.charAt(i))) {
                return i;
            }
        }
        return -1;
    }

    public static boolean f(String str) {
        return str == null || str.length() == 0;
    }

    public static String g(char c, Iterable iterable) {
        if (iterable == null) {
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(it.next());
        while (it.hasNext()) {
            sb.append(c);
            sb.append(it.next());
        }
        return sb.toString();
    }

    public static String h(char c, int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iArr.length - 1; i++) {
            sb.append(iArr[i]);
            sb.append(c);
        }
        sb.append(iArr[iArr.length - 1]);
        return sb.toString();
    }

    public static CharSequence i(CharSequence charSequence, int i) {
        if (charSequence == null || charSequence.length() <= i) {
            return charSequence;
        }
        return ((Object) charSequence.subSequence(0, i)) + "...";
    }

    public static String j(String str, int i) {
        return (str == null || str.length() <= i) ? str : str.substring(0, i).concat("...");
    }

    public static String k(String str) {
        return str == null ? "" : str;
    }

    public static String l(String str) {
        if (f(str)) {
            return str;
        }
        int length = str.length();
        char[] cArr = new char[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (!Character.isWhitespace(cCharAt)) {
                int i3 = i + 1;
                if (cCharAt == 160) {
                    cCharAt = ' ';
                }
                cArr[i] = cCharAt;
                i = i3;
            } else if (cCharAt != '\r') {
                cArr[i] = " ".charAt(0);
                i++;
            }
        }
        return new String(cArr, 0, i);
    }

    public static String m(String str) {
        return n(str, "");
    }

    public static String n(String str, String str2) {
        return (str == null || str.isEmpty()) ? str2 : str;
    }

    public static List o(String str, char c) {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            int length = str.length();
            int i = 0;
            while (i < length) {
                int iIndexOf = str.indexOf(c, i);
                if (iIndexOf < 0) {
                    iIndexOf = length;
                }
                arrayList.add(str.substring(i, iIndexOf).trim());
                i = iIndexOf + 1;
            }
        }
        return arrayList;
    }

    public static int[] p(String str, char c) {
        if (str == null || str.length() == 0) {
            return new int[0];
        }
        String[] strArrSplit = str.split(String.valueOf(c));
        int[] iArr = new int[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                iArr[i] = Integer.parseInt(strArrSplit[i]);
            } catch (Exception unused) {
            }
        }
        return iArr;
    }

    public static String q(String str, int i) {
        if (str == null || i < 5 || str.length() <= i) {
            return str;
        }
        int length = str.length();
        int i2 = (i / 2) - 1;
        int i3 = (i - i2) - 3;
        return str.substring(0, i2) + "..." + str.substring(length - i3);
    }
}
