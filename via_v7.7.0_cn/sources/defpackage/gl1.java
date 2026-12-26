package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gl1 {
    public static final gl1 a = new gl1();

    public final String a(String str) {
        return f(str, "bookmarks", "item=");
    }

    public final String b(String str) {
        if (!sj3.a.q(str)) {
            return "";
        }
        return " data-script=\"" + cw0.a.c(str) + "\" onclick=\"location.href=this.dataset.script;return false\"";
    }

    public final String c(String str) {
        String strE = w62.e(str);
        strE.getClass();
        return s53.C(s53.C(strE, "&", "%26", false, 4, null), "=", "%3D", false, 4, null);
    }

    public final String d(String str) {
        return f(str, "favorites", "id=");
    }

    public final String e(String str) {
        str.getClass();
        return "v://favorites?id=" + c(str);
    }

    public final String f(String str, String str2, String str3) {
        int i;
        if (str == null) {
            return null;
        }
        if (s53.E(str, "v://", true)) {
            i = 4;
        } else {
            if (!s53.E(str, "via://", true)) {
                return null;
            }
            i = 6;
        }
        if (!s53.w(str, i, str2, 0, str2.length(), true)) {
            return null;
        }
        int length = i + str2.length();
        if (s53.F(str, "?", length, false, 4, null) || s53.F(str, "/?", length, false, 4, null)) {
            return sj3.a.h(str, str3, true);
        }
        return null;
    }
}
