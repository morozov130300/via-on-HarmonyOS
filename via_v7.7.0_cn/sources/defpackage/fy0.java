package defpackage;

import android.app.DownloadManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.CookieManager;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class fy0 {
    public static volatile fy0 b;
    public de3 a;

    public static fy0 d() {
        if (b == null) {
            synchronized (fy0.class) {
                try {
                    if (b == null) {
                        b = new fy0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public boolean a(Context context, String str) {
        if (this.a != null && !TextUtils.isEmpty(str)) {
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.setType("text/plain");
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", str);
            String strC = this.a.c();
            String[] strArrA = this.a.a();
            if (strArrA == null) {
                return false;
            }
            for (String str2 : strArrA) {
                intent.setComponent(new ComponentName(strC, str2));
                try {
                    context.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    he3.b(e);
                }
            }
        }
        return false;
    }

    public long b(Context context, String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
                request.setNotificationVisibility(1);
                int i = Build.VERSION.SDK_INT;
                if (i < 29) {
                    request.allowScanningByMediaScanner();
                }
                request.setTitle(str2);
                request.setDescription(str);
                if (str4 != null) {
                    request.setMimeType(str4);
                }
                request.addRequestHeader("Cookie", CookieManager.getInstance().getCookie(str));
                request.addRequestHeader("Referer", str);
                if (str3 != null) {
                    request.addRequestHeader("User-Agent", str3);
                }
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str2);
                if (i < 29) {
                    request.setVisibleInDownloadsUi(true);
                }
                return ((DownloadManager) context.getSystemService("download")).enqueue(request);
            } catch (Exception e) {
                he3.b(e);
            }
        }
        return 0L;
    }

    public String[][] c(Context context) {
        PackageInfo packageInfo;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add("");
        arrayList2.add(context.getString(dc2.P0));
        Iterator it = ee3.a().iterator();
        while (it.hasNext()) {
            String strC = ((de3) it.next()).c();
            if ("system".equals(strC)) {
                arrayList.add(strC);
                arrayList2.add(context.getString(dc2.me));
            } else {
                try {
                    packageInfo = packageManager.getPackageInfo(strC, 1);
                } catch (Exception unused) {
                    packageInfo = null;
                }
                if (packageInfo != null && packageInfo.applicationInfo.enabled) {
                    arrayList.add(strC);
                    arrayList2.add(packageManager.getApplicationLabel(packageInfo.applicationInfo).toString());
                }
            }
        }
        return new String[][]{(String[]) arrayList.toArray(new String[0]), (String[]) arrayList2.toArray(new String[0])};
    }

    public boolean e() {
        de3 de3Var = this.a;
        return (de3Var == null || "system".equals(de3Var.c())) ? false : true;
    }

    public boolean f() {
        de3 de3Var = this.a;
        return de3Var != null && "system".equals(de3Var.c());
    }

    public boolean g(Context context) {
        if (this.a == null) {
            return false;
        }
        Intent intent = new Intent();
        String strC = this.a.c();
        if ("system".equals(strC)) {
            intent.setAction("android.intent.action.VIEW_DOWNLOADS");
            try {
                context.startActivity(intent);
                return true;
            } catch (Exception e) {
                he3.b(e);
                return false;
            }
        }
        String[] strArrB = this.a.b();
        if (strArrB == null) {
            return false;
        }
        for (String str : strArrB) {
            intent.setClassName(strC, str);
            try {
                context.startActivity(intent);
                return true;
            } catch (Exception e2) {
                he3.b(e2);
            }
        }
        return false;
    }

    public void h(String str) {
        this.a = null;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (de3 de3Var : ee3.a()) {
            if (str.equals(de3Var.c())) {
                this.a = de3Var;
                return;
            }
        }
    }
}
