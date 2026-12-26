package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Build;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.GeolocationPermissions;
import android.webkit.URLUtil;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import com.tuyafeng.support.dialog.a;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import mark.via.Shell;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class uu {
    public static WeakHashMap a;

    public static String A(Intent intent, String str) {
        String stringExtra;
        String strX = null;
        if (intent != null && (intent.getFlags() & 1048576) == 0) {
            String action = intent.getAction();
            if (action != null) {
                if (action.equalsIgnoreCase("mark.via.BOOKMARK")) {
                    strX = "v://bookmarks";
                } else if (action.equalsIgnoreCase("mark.via.HISTORY")) {
                    strX = "v://history";
                } else if ("mark.via.SCAN".equalsIgnoreCase(intent.getAction())) {
                    strX = "v://scanner";
                } else if ("mark.via.DOWNLOADER".equalsIgnoreCase(intent.getAction())) {
                    strX = "v://downloader";
                } else if ("mark.via.READ_ALOUD".equalsIgnoreCase(intent.getAction())) {
                    strX = "v://readaloud";
                } else if ("mark.via.SEARCH".equalsIgnoreCase(intent.getAction())) {
                    strX = "v://search";
                } else if (action.equalsIgnoreCase("android.intent.action.SEND") && (stringExtra = intent.getStringExtra("android.intent.extra.TEXT")) != null && !stringExtra.isEmpty()) {
                    strX = sj3.a.x(stringExtra, str);
                }
            }
            if (strX != null && !strX.isEmpty()) {
                return strX;
            }
            if (intent.hasExtra("OPEN")) {
                return intent.getStringExtra("OPEN");
            }
            if (intent.hasExtra("query")) {
                return pi3.a.i(str, intent.getStringExtra("query"));
            }
            if (Build.VERSION.SDK_INT >= 23 && intent.hasExtra("android.intent.extra.PROCESS_TEXT")) {
                return pi3.a.i(str, intent.getStringExtra("android.intent.extra.PROCESS_TEXT"));
            }
            if (intent.getDataString() != null) {
                return intent.getDataString();
            }
        }
        return strX;
    }

    public static int B(Context context) {
        int iA = iu1.a(context);
        if (iA != 0) {
            return iA != 2 ? 1 : 2;
        }
        return 0;
    }

    public static int C(String str) {
        String strI = I(str);
        int i = Integer.parseInt(strI.substring(0, 3), 16) + Integer.parseInt(strI.substring((strI.length() / 2) - 3, strI.length() / 2), 16) + Integer.parseInt(strI.substring(strI.length() - 3), 16);
        do {
            i /= 2;
        } while (i > 80);
        return i;
    }

    public static String D(String str) {
        String strReplace = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("thunder://")) {
            String strA = yv0.a(strTrim.replace("thunder://", ""));
            if (strA.length() > 4) {
                strReplace = strA.substring(2, strA.length() - 2);
            }
        } else if (strTrim.startsWith("qqdl://")) {
            strReplace = yv0.a(strTrim.replace("qqdl://", ""));
        } else if (strTrim.startsWith("flashget://")) {
            strReplace = yv0.a(strTrim.replace("flashget://", "")).replace("[FLASHGET]", "");
        }
        return strReplace.trim();
    }

    public static String E(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        String strG = pi3.a.g(str);
        return strG.length() <= 8192 ? strG : strG.substring(0, 8192);
    }

    public static String F(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf("?");
        if (iLastIndexOf > -1) {
            str = str.substring(0, iLastIndexOf);
        }
        int iLastIndexOf2 = str.lastIndexOf("/");
        if (iLastIndexOf2 > -1) {
            str = str.substring(iLastIndexOf2);
        }
        int iLastIndexOf3 = str.lastIndexOf(".");
        if (iLastIndexOf3 > -1) {
            str = str.substring(iLastIndexOf3);
        }
        return (str.length() >= 7 || str.length() < 2 || !str.startsWith(".")) ? "" : str;
    }

    public static String G(String str, String str2) {
        String strH;
        if (str2 == null || str == null) {
            return str;
        }
        if (str2.length() > 38 && ((str.length() == 7 && "QQ浏览器搜索".equals(str)) || (str.length() == 8 && "QQ 浏览器搜索".equals(str)))) {
            String strH2 = pi3.a.h(str2, "https://wap.sogou.com/web/sl?keyword=");
            if (strH2 != null && !strH2.isEmpty()) {
                return strH2 + " - " + str;
            }
        } else if (str2.length() > 47 && (((str.length() == 6 && "秘塔AI搜索".equals(str)) || (str.length() == 8 && "秘塔 AI 搜索".equals(str))) && (strH = pi3.a.h(str2, "https://metaso.cn/search/3333?q=")) != null && !strH.isEmpty())) {
            return strH + " - " + str;
        }
        return ((str.length() == 6 && "网页无法打开".equals(str)) || (str.length() == 21 && "Webpage not available".equals(str))) ? pi3.a.c(str2) : str;
    }

    public static boolean H(Intent intent) {
        if (intent == null || (intent.getFlags() & 1048576) != 0) {
            return false;
        }
        if ("mark.via.BROWSER".equalsIgnoreCase(intent.getStringExtra("intent"))) {
            return true;
        }
        String action = intent.getAction();
        if ("android.intent.action.SEND".equals(action) && intent.hasExtra("android.intent.extra.TEXT")) {
            return true;
        }
        return (action != null && action.startsWith("mark.via.")) || intent.hasExtra("OPEN") || intent.hasExtra("query") || (Build.VERSION.SDK_INT >= 23 && intent.hasExtra("android.intent.extra.PROCESS_TEXT")) || intent.getDataString() != null;
    }

    public static String I(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(j20.a));
            return h(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return String.valueOf(str.hashCode());
        }
    }

    public static boolean J(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return (str.startsWith("192.168.") || "x.com".equals(str) || "metaso.cn".equals(str) || str.contains("forum.softpedia.com") || str.contains("3g.163.com") || str.contains("bbs.binmt.cc") || str.contains("www.giant.com.cn") || str.contains("www.10099.com.cn") || str.contains(".10086.cn") || str.contains(".10010.com") || str.contains("myaccount.google.com") || str.contains("accounts.google.com")) ? false : true;
    }

    public static boolean K(String str) {
        if (str == null || str.length() < 5) {
            return false;
        }
        String[] strArr = {"login", "signup", "signin", "register", "sign-up", "create-account", "createaccount", "auth"};
        int iD = -1;
        int length = 0;
        for (int i = 0; i < 8; i++) {
            String str2 = strArr[i];
            length = str2.length();
            iD = f53.d(str, str2);
            if (iD > 0) {
                break;
            }
        }
        if (iD <= 0) {
            return false;
        }
        char cCharAt = str.charAt(iD - 1);
        ix ixVar = ix.a;
        if (ixVar.f(cCharAt, 3, new int[]{61})) {
            return false;
        }
        int i2 = iD + length;
        if (str.length() <= i2) {
            return true;
        }
        char cCharAt2 = str.charAt(i2);
        if (cCharAt == '.' && cCharAt2 == '.') {
            return false;
        }
        return !ixVar.f(cCharAt2, 3, null);
    }

    public static boolean L(Intent intent) {
        boolean zEqualsIgnoreCase = false;
        if (intent != null) {
            if (intent.getAction() != null && (intent.getAction().startsWith("mark.via.") || "android.intent.action.WEB_SEARCH".equalsIgnoreCase(intent.getAction()) || (Build.VERSION.SDK_INT >= 23 && "android.intent.extra.PROCESS_TEXT".equalsIgnoreCase(intent.getAction())))) {
                zEqualsIgnoreCase = true;
            }
            if (intent.hasExtra("intent")) {
                zEqualsIgnoreCase = "mark.via.BROWSER".equalsIgnoreCase(intent.getStringExtra("intent"));
            }
        }
        return !zEqualsIgnoreCase;
    }

    public static boolean M(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return URLUtil.isValidUrl(str) || str.startsWith("ftp://") || str.startsWith("view-source:") || N(str);
    }

    public static boolean N(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return g43.x(str) || g43.r(str) || g43.s(str);
    }

    public static void O(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        context.startActivity(Intent.createChooser(intent, context.getString(dc2.W)));
    }

    public static void P(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.setComponent(new ComponentName(context, (Class<?>) Shell.class));
        intent.putExtra("intent", "mark.via.BROWSER");
        context.startActivity(intent);
    }

    public static boolean Q(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return (str.contains("youku.com") || str.contains("youtube.com") || str.contains("v.qq.com") || str.contains("film.qq.com") || str.contains("mgtv.com") || str.contains("iqiyi.com") || str.contains("douyin.com")) ? false : true;
    }

    public static boolean R(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return (str.contains("youku.com") || str.contains("youtube.com") || str.contains("v.qq.com") || str.contains("film.qq.com") || str.contains("mgtv.com") || str.contains("iqiyi.com") || str.contains("douyin.com")) ? false : true;
    }

    public static void S(final Context context, final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        a.m(context).l0(context.getString(dc2.a9)).P(str).d0(dc2.U8, new a.c() { // from class: nu
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                uu.P(context, str);
            }
        }).V(dc2.U0, null).Z(dc2.z2, new View.OnClickListener() { // from class: ou
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ab2.a(context, str);
            }
        }).m0();
    }

    public static void T() {
        GeolocationPermissions.getInstance().clearAll();
    }

    public static void U(WebView webView, int i) {
        int contentHeight;
        Animator animator;
        if (webView == null || webView.getContext() == null) {
            return;
        }
        WeakHashMap weakHashMap = a;
        if (weakHashMap == null || (animator = (Animator) weakHashMap.get(webView)) == null || !animator.isRunning()) {
            float f = webView.getContext().getResources().getDisplayMetrics().density;
            int measuredHeight = webView.getMeasuredHeight();
            int scrollY = webView.getScrollY();
            if (i == 1) {
                contentHeight = ((int) (webView.getContentHeight() * f)) - scrollY;
            } else if (i != 2) {
                contentHeight = i != 3 ? -scrollY : Math.min((measuredHeight / 5) * 4, (int) (((webView.getContentHeight() * f) - measuredHeight) - scrollY));
            } else {
                contentHeight = -Math.min((measuredHeight / 5) * 4, scrollY);
            }
            if (contentHeight == 0) {
                return;
            }
            long jMin = (long) ((Math.min(1.0f, Math.abs(contentHeight) / 3000.0f) * 400.0f) + 100.0f);
            if (a == null) {
                a = new WeakHashMap();
            }
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(webView, "scrollY", scrollY, contentHeight + scrollY);
            objectAnimatorOfInt.setDuration(jMin);
            objectAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfInt.setAutoCancel(true);
            a.put(webView, objectAnimatorOfInt);
            objectAnimatorOfInt.start();
        }
    }

    public static void V(final Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            rh1.j(context, new Intent("android.settings.MANAGE_DEFAULT_APPS_SETTINGS"));
            return;
        }
        String str = j20.c;
        final Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
        String str2 = resolveInfoResolveActivity == null ? null : resolveInfoResolveActivity.activityInfo.packageName;
        if ("android".equals(str2)) {
            ab2.n(context, context.getString(dc2.Lc), context.getString(dc2.Kc, pi3.a.e(str)), new a.c() { // from class: su
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    context.startActivity(intent);
                }
            });
            return;
        }
        if ("mark.via".equals(str2)) {
            ab2.s(context, context.getString(dc2.U), mb2.N0);
            return;
        }
        final Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + str2));
        ab2.n(context, context.getString(dc2.Lc), context.getResources().getString(dc2.o1), new a.c() { // from class: tu
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                context.startActivity(intent2);
            }
        });
    }

    public static boolean W(String str) {
        return str == null || str.isEmpty() || !str.contains("youtube.com");
    }

    public static boolean X(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return (str.contains("youku.com") || str.contains("youtube.com") || str.contains("douyin.com") || str.contains("gaze.run")) ? false : true;
    }

    public static /* synthetic */ void a(Context context) {
        sg1.f().s();
        sg1.l().g(0L);
        t11.g(t11.w(context, "favicons"));
        t11.g(t11.A(context));
        cz0.i().h();
    }

    public static /* synthetic */ void b(Context context) {
        try {
            qj0.a(context);
            cz0.i().h();
            qj0.b(context, sg1.j());
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void c(Context context) {
        WebViewDatabase webViewDatabase = WebViewDatabase.getInstance(context);
        webViewDatabase.clearFormData();
        webViewDatabase.clearHttpAuthUsernamePassword();
        CookieSyncManager.createInstance(context);
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.removeAllCookies(null);
        cookieManager.flush();
    }

    public static String h(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static void i(final Context context) {
        l7.b(new Runnable() { // from class: qu
            @Override // java.lang.Runnable
            public final void run() {
                uu.b(context);
            }
        });
    }

    public static void j() {
        WebStorage.getInstance().deleteAllData();
    }

    public static void k(Context context) {
        if (context == null) {
            return;
        }
        WebView webView = new WebView(context);
        webView.clearCache(true);
        webView.clearSslPreferences();
        webView.destroy();
    }

    public static void l(final Context context) {
        l7.b(new Runnable() { // from class: ru
            @Override // java.lang.Runnable
            public final void run() {
                uu.c(context);
            }
        });
    }

    public static void m(Context context) {
        WebViewDatabase.getInstance(context).clearFormData();
    }

    public static void n(final Context context) {
        l7.b(new Runnable() { // from class: pu
            @Override // java.lang.Runnable
            public final void run() {
                uu.a(context);
            }
        });
    }

    public static void o(Context context) {
        File dataDir = Build.VERSION.SDK_INT >= 24 ? context.getDataDir() : new File(context.getApplicationInfo().dataDir);
        if (dataDir == null || !dataDir.exists()) {
            return;
        }
        String[] strArr = {"app_webview/Default/Service Worker/CacheStorage", "app_webview/Default/Service Worker/ScriptCache", "app_webview/Default/GPUCache", "app_webview/BrowserMetrics"};
        for (int i = 0; i < 4; i++) {
            t11.f(new File(dataDir, strArr[i]));
        }
    }

    public static void p(WebSettings webSettings) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                webSettings.setSafeBrowsingEnabled(gx.f());
            } catch (Throwable th) {
                he3.b(th);
            }
        }
    }

    public static boolean q(String str) {
        boolean z = s(str) || r(str);
        if (z) {
            CookieManager.getInstance().flush();
        }
        return z;
    }

    public static boolean r(String str) {
        int i = 0;
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            te1 te1VarK = te1.k(str);
            ArrayList arrayList = new ArrayList();
            arrayList.add("");
            Iterator it = te1VarK.h().iterator();
            String str2 = "";
            while (it.hasNext()) {
                str2 = str2 + "/" + ((String) it.next());
                arrayList.add(str2);
            }
            ArrayList arrayList2 = new ArrayList();
            String strL = te1VarK.l();
            arrayList2.add(strL);
            String strD = te1VarK.D();
            char c = 1;
            if (strD != null) {
                while (!strL.equals(strD)) {
                    strL = strL.substring(strL.indexOf(46) + 1);
                    arrayList2.add(strL);
                }
            }
            arrayList2.add("");
            CookieManager cookieManager = CookieManager.getInstance();
            Iterator it2 = u(str).iterator();
            while (it2.hasNext()) {
                String[] strArrSplit = ((String) it2.next()).split(";");
                ArrayList arrayList3 = new ArrayList();
                int length = strArrSplit.length;
                int i2 = 0;
                while (true) {
                    String strTrim = null;
                    if (i2 >= length) {
                        break;
                    }
                    String[] strArrSplit2 = strArrSplit[i2].split("=", 2);
                    String strTrim2 = strArrSplit2[i].trim();
                    if (strArrSplit2.length == 2) {
                        strTrim = strArrSplit2[c].trim();
                    }
                    arrayList3.add(new m22(strTrim2, strTrim));
                    i2++;
                }
                String str3 = (String) ((m22) arrayList3.get(i)).a;
                int size = arrayList3.size();
                m22 m22Var = null;
                m22 m22Var2 = null;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList3.get(i3);
                    i3++;
                    m22 m22Var3 = (m22) obj;
                    if ("path".equalsIgnoreCase((String) m22Var3.a)) {
                        m22Var = m22Var3;
                    }
                    if ("domain".equalsIgnoreCase((String) m22Var3.a)) {
                        m22Var2 = m22Var3;
                    }
                }
                if (m22Var == null || m22Var2 == null) {
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList2.get(i4);
                        i4++;
                        String str4 = (String) obj2;
                        int size3 = arrayList.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj3 = arrayList.get(i5);
                            i5++;
                            cookieManager.setCookie(str, str3 + "=;Domain=" + str4 + ";Path=" + ((String) obj3) + ";Max-Age=0", null);
                        }
                    }
                } else {
                    cookieManager.setCookie(str, str3 + "=;Path=" + ((String) m22Var.b) + ";Max-Age=0", null);
                    cookieManager.setCookie(str, str3 + "=;Domain=" + ((String) m22Var2.b) + ";Path=" + ((String) m22Var.b) + ";Max-Age=0", null);
                }
                i = 0;
                c = 1;
            }
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public static boolean s(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                te1 te1VarK = te1.k(str);
                ArrayList arrayList = new ArrayList();
                String strL = te1VarK.l();
                String strD = te1VarK.D();
                while (true) {
                    arrayList.add(strL);
                    arrayList.add("." + strL);
                    if (strL.equals(strD)) {
                        break;
                    }
                    int iIndexOf = strL.indexOf(46);
                    if (strD == null || iIndexOf < 0) {
                        break;
                    }
                    strL = strL.substring(iIndexOf + 1);
                }
                File file = new File("/data/user/0/mark.via", "app_webview/Default/Cookies");
                if (!file.isFile()) {
                    return false;
                }
                try {
                    SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 0);
                    try {
                        sQLiteDatabaseOpenDatabase.beginTransaction();
                        try {
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                sQLiteDatabaseOpenDatabase.delete("cookies", "host_key = ?", new String[]{(String) obj});
                            }
                            sQLiteDatabaseOpenDatabase.setTransactionSuccessful();
                            sQLiteDatabaseOpenDatabase.endTransaction();
                            sQLiteDatabaseOpenDatabase.close();
                            return true;
                        } catch (Throwable th) {
                            sQLiteDatabaseOpenDatabase.endTransaction();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        if (sQLiteDatabaseOpenDatabase != null) {
                            try {
                                sQLiteDatabaseOpenDatabase.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (Exception e) {
                    he3.k(e, "Failed to delete cookies for host: %s", te1VarK.l());
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return false;
    }

    public static CharSequence t(Context context, SslCertificate sslCertificate) {
        X509Certificate x509Certificate;
        if (sslCertificate == null) {
            return context.getString(dc2.E8);
        }
        DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(1, 3);
        Spanned spannedA = md1.a(context.getString(dc2.c1, f53.n(sslCertificate.getIssuedTo().getCName(), " - "), f53.n(sslCertificate.getIssuedTo().getOName(), " - "), f53.n(sslCertificate.getIssuedTo().getUName(), " - "), f53.n(sslCertificate.getIssuedBy().getCName(), " - "), f53.n(sslCertificate.getIssuedBy().getOName(), " - "), dateTimeInstance.format(sslCertificate.getValidNotBeforeDate()), dateTimeInstance.format(sslCertificate.getValidNotAfterDate())), 0);
        if (Build.VERSION.SDK_INT < 29 || (x509Certificate = sslCertificate.getX509Certificate()) == null) {
            return spannedA;
        }
        try {
            return TextUtils.concat(spannedA, "\n", md1.a(context.getString(dc2.d1, f53.n(yv0.e(x509Certificate.getEncoded()), " - "), f53.n(yv0.e(x509Certificate.getPublicKey().getEncoded()), " - ")), 0));
        } catch (NullPointerException | CertificateEncodingException e) {
            he3.b(e);
            return spannedA;
        }
    }

    public static List u(String str) {
        CookieManager cookieManager = CookieManager.getInstance();
        if (Build.VERSION.SDK_INT >= 24 && np3.a("GET_COOKIE_INFO")) {
            return a30.b(cookieManager, str);
        }
        String cookie = cookieManager.getCookie(str);
        return (cookie == null || cookie.isEmpty()) ? Collections.EMPTY_LIST : f53.o(cookie, ';');
    }

    public static String v(String str) {
        return CookieManager.getInstance().getCookie(str);
    }

    public static String w(Context context, long j) {
        String str;
        double d = j;
        if (d >= 8.589934592E8d) {
            d = ((d / 1024.0d) / 1024.0d) / 1024.0d;
            str = "GB";
        } else if (d >= 838860.8d) {
            d = (d / 1024.0d) / 1024.0d;
            str = "MB";
        } else if (d >= 819.2d) {
            d /= 1024.0d;
            str = "KB";
        } else {
            str = "B";
        }
        return String.format(Locale.ROOT, "%.1f %s", Double.valueOf(d), str);
    }

    public static String x(Context context, long j) {
        return w(context, j * 1024);
    }

    public static int y(String str) {
        return z(str, 100);
    }

    public static int z(String str, int i) {
        String strI = I(str);
        String strSubstring = strI.substring(0, 3);
        String strSubstring2 = strI.substring((strI.length() / 2) - 3, strI.length() / 2);
        String strSubstring3 = strI.substring(strI.length() - 3);
        return Color.rgb((Integer.parseInt(strSubstring, 16) % 128) + i, (Integer.parseInt(strSubstring3, 16) % 128) + i, (Integer.parseInt(strSubstring2, 16) % 128) + i);
    }
}
