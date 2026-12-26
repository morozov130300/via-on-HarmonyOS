package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class to3 {
    public static String a(Context context) {
        boolean zB = so1.b(context);
        StringBuilder sb = new StringBuilder();
        if (sg1.j().e()) {
            sb.append(":root{--text:#dedede;--hint:#aaa;--border:rgba(255,255,255,.1);}@media (prefers-color-scheme:light){:root{--text:#1b1b1b;--hint:#2b2b2b;--border:rgba(0,0,0,.1);}}");
        } else {
            sb.append(":root{--text:#1b1b1b;--hint:#2b2b2b;--border:rgba(0,0,0,.1);}@media (prefers-color-scheme:dark){:root{--text:#dedede;--hint:#aaa;--border:rgba(255,255,255,.1);}}");
        }
        sb.append("* {padding:0;margin:0;box-sizing:border-box;}html{height:100%;-webkit-tap-highlight-color:var(--border);-webkit-focus-ring-color: rgba(0, 0, 0, 0);}body{min-height:100%;max-width:100%; width: 600px;margin: auto;text-align: center;}");
        if (zB) {
            sb.append("html{direction:rtl;}");
        }
        sb.append("body{background:transparent;}.box {margin: 12px 0; text-align: left; vertical-align:middle;position:relative;display: block;padding-top:10px; padding-bottom:10px; padding-left:10px; padding-right:10px;}.box a {width: 100%;height: 100%;position: absolute;left: 0;top: 0;}span, .url, .box {word-break: break-all;}.block{opacity:0.5;}.tag{background:#cd8282;padding:0 8px;margin:0 4px;color:white;font-size:12px;}.res{background:#5c91cb;}.title {color:var(--hint);font-size: 15px; padding: 4px 0px;}.url {line-height: 1.2em; max-height: 4.8em;font-size: 15px;color:var(--text); white-space: normal; word-wrap: break-word; overflow: auto;text-overflow: ellipsis;}.hint {line-height: 1.8em; color:var(--hint);font-size: 15px; white-space: normal; word-wrap: break-word; overflow: auto;text-overflow: ellipsis; padding: 50px 5px; text-align: center; margin: auto;}#filter-box{padding:10px}#filter{border: 1px solid var(--border);border-radius:2px;-webkit-appearance:none;-moz-appearance:none;appearance:none;background:transparent;padding:5px;width:100%;font-size: 15px;color:var(--text);}");
        if (zB) {
            sb.append(".box{text-align:right;}");
        }
        return sb.toString();
    }

    public static String b(String str, String str2, boolean z, String str3) {
        StringBuilder sb = new StringBuilder("<div class=\"box");
        String str4 = "";
        sb.append(z ? " block" : "");
        sb.append("\"><a href=\"");
        sb.append(str);
        sb.append("\" title=\"");
        sb.append(str);
        sb.append("\"></a><p class=\"title\">");
        sb.append(str3);
        sb.append("<font class=\"tag\">");
        sb.append(z ? "block" : "load");
        sb.append("</font>");
        if (!str2.isEmpty()) {
            str4 = "<font class=\"res tag\">" + str2 + "</font>";
        }
        sb.append(str4);
        sb.append("</p><p class=\"url\">");
        sb.append(str);
        sb.append("</p></div>");
        return sb.toString();
    }

    public static int c(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        String str2 = "file://" + context.getFilesDir().getPath() + "/";
        if (!str.startsWith(str2)) {
            return -1;
        }
        String strSubstring = str.substring(str2.length());
        int iIndexOf = strSubstring.indexOf(63);
        if (iIndexOf > 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        int iIndexOf2 = strSubstring.indexOf(35);
        if (iIndexOf2 > 0) {
            strSubstring = strSubstring.substring(0, iIndexOf2);
        }
        if ("homepage.html".equals(strSubstring) || "homepage2.html".equals(strSubstring)) {
            return 1;
        }
        if ("log.html".equals(strSubstring)) {
            return 6;
        }
        if ("res.html".equals(strSubstring)) {
            return 10;
        }
        return "images.html".equals(strSubstring) ? 13 : -1;
    }

    public static String d(String str) {
        return "<div class='hint'>" + str.replace("\n", "<br>") + "</div>";
    }

    public static String e(String str) {
        return "<script type=\"text/javascript\">" + str + "</script>";
    }

    public static String f(String str) {
        return g(str, null);
    }

    public static String g(String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder("<!DOCTYPE html><html><head><meta content=\"text/html; charset=utf-8\" http-equiv=\"Content-Type\"/><meta name=\"color-scheme\" content=\"light dark\"><meta name=\"viewport\" content=\"width=device-width, initial-scale=1, user-scalable=no, minimal-ui\">");
        if (TextUtils.isEmpty(str)) {
            str3 = "";
        } else {
            str3 = "<title>" + str + "</title>";
        }
        sb.append(str3);
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("</head>");
        return sb.toString();
    }

    public static String h(String... strArr) {
        StringBuilder sb = new StringBuilder("<style>");
        for (String str : strArr) {
            sb.append(str);
        }
        sb.append("</style>");
        return sb.toString();
    }

    public static boolean i(Context context, String str) {
        return c(context, str) == 1;
    }

    public static boolean j(int i) {
        return (i == 0 || i == -1) ? false : true;
    }

    public static boolean k(Context context, String str) {
        return j(c(context, str));
    }

    public static boolean l(int i, String str) {
        String strO = sg1.j().o();
        if (i == 1) {
            return "about:home".equals(strO);
        }
        if (str == null) {
            return false;
        }
        if (!str.equalsIgnoreCase(strO)) {
            if (!str.equalsIgnoreCase(strO + "/")) {
                return false;
            }
        }
        return true;
    }

    public static boolean m(Context context, String str) {
        return l(c(context, str), str);
    }
}
