package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class g43 {
    public static boolean a(String str, String str2) {
        if (y(str, str2)) {
            return str.length() <= str2.length() || str.charAt(str2.length()) == '?' || str.charAt(str2.length()) == '/';
        }
        return false;
    }

    public static String b(String str) {
        return !j(str) ? str : yv0.h(str.substring(21));
    }

    public static String c(String str) {
        return "v://blocker/jump?url=" + yv0.i(str);
    }

    public static String d(String str) {
        return (str == null || str.isEmpty()) ? "v://bookmarks" : "v://bookmarks/?folder=".concat(str);
    }

    public static String e(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return "v://bookmarks";
        }
        if (str2 == null || str2.isEmpty()) {
            return d(str);
        }
        return "v://bookmarks/?folder=" + str + "&folderName=" + yv0.i(str2);
    }

    public static String f(String str) {
        if (!m(str)) {
            return str;
        }
        int iIndexOf = str.indexOf(38, 19);
        if (iIndexOf < 0) {
            iIndexOf = str.length();
        }
        return yv0.h(str.substring(19, iIndexOf));
    }

    public static m22 g(String str) {
        String strH = h(str);
        return m22.a(strH, (strH == null || strH.isEmpty()) ? null : sj3.a.h(str, "folderName=", true));
    }

    public static String h(String str) {
        if (k(str)) {
            return sj3.a.h(str, "folder=", true);
        }
        return null;
    }

    public static String i(String str) {
        if (v(str)) {
            return sj3.a.h(str, "q=", true);
        }
        return null;
    }

    public static boolean j(String str) {
        return y(str, "v://blocker/jump?url=");
    }

    public static boolean k(String str) {
        return a(str, "v://bookmarks");
    }

    public static boolean l(String str) {
        return a(str, "v://downloader");
    }

    public static boolean m(String str) {
        return y(str, "v://error/jump?url=");
    }

    public static boolean n(String str) {
        return a(str, "v://history");
    }

    public static boolean o(String str) {
        return a(str, "v://home");
    }

    public static boolean p(String str) {
        return a(str, "v://log");
    }

    public static boolean q(String str) {
        return a(str, "v://offline");
    }

    public static boolean r(String str) {
        return y(str, "folder://");
    }

    public static boolean s(String str) {
        return y(str, "history://");
    }

    public static boolean t(String str) {
        return a(str, "v://readaloud");
    }

    public static boolean u(String str) {
        return a(str, "v://scanner");
    }

    public static boolean v(String str) {
        return a(str, "v://search");
    }

    public static boolean w(String str) {
        return a(str, "v://skins");
    }

    public static boolean x(String str) {
        return y(str, "v://");
    }

    public static boolean y(String str, String str2) {
        return str != null && str.length() >= str2.length() && str2.equalsIgnoreCase(str.substring(0, str2.length()));
    }
}
