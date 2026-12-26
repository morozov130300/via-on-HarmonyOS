package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import mark.via.Shell;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class m6 {
    public static String a() {
        return f() ? "心随飞鸟过寒沙，两岸沿江曲又斜。" : "Less is more.";
    }

    public static String b(Context context) {
        Locale locale = Locale.getDefault();
        StringBuilder sb = new StringBuilder(String.format("Device: %s %s(%s)\n", ej0.a(), ej0.c(), ej0.d()));
        sb.append(String.format("Package Name: %s\n", "mark.via"));
        sb.append(String.format("App Version: %s(%s)\n", "7.7.0", 20261222));
        sb.append(String.format("Snapshot Time: %s\n", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).format(Long.valueOf(System.currentTimeMillis()))));
        sb.append(String.format("Supported ABIs: %s\n", ej0.e()));
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        sb.append(String.format(locale, "Display Size: %dx%d\n", Integer.valueOf(displayMetrics.heightPixels), Integer.valueOf(displayMetrics.widthPixels)));
        sb.append(String.format(locale, "Android Version: %s API%d\n", ej0.f(), Integer.valueOf(ej0.b)));
        sb.append(String.format("Language: %s\n", ro1.n(locale)));
        rp3 rp3VarO = sg1.o();
        if (rp3VarO != null && rp3VarO.c() != null) {
            sb.append(String.format("WebView Impl: %s\n", rp3VarO.c()));
            sb.append(String.format(locale, "WebView Version: %s(%d)\n", rp3VarO.e(), Long.valueOf(rp3VarO.d())));
        }
        return sb.toString().trim();
    }

    public static void c(View view) {
        InputMethodManager inputMethodManager;
        if (view == null || (inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static void d(Activity activity) {
        wg2.a().h(activity);
        r82 r82VarJ = sg1.j();
        r82VarJ.u2(tk3.a(activity));
        r82VarJ.f2().V(Build.VERSION.SDK_INT >= 26 || !ej0.j());
        r82VarJ.f2().W(uu.B(activity) != 2);
    }

    public static void e(Context context, String str) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str)));
        } catch (ActivityNotFoundException unused) {
            uu.O(context, (gx.f() ? "https://play.google.com/store/apps/details?id=" : "https://sj.qq.com/appdetail/") + str);
        }
    }

    public static boolean f() {
        return "CN".equalsIgnoreCase(Locale.getDefault().getCountry());
    }

    public static boolean g(Fragment fragment, String... strArr) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (fragment.F().checkSelfPermission(str) != 0) {
                arrayList.add(str);
            }
        }
        if (arrayList.size() > 0) {
            fragment.v2((String[]) arrayList.toArray(new String[0]), 111);
        }
        return arrayList.size() <= 0;
    }

    public static boolean h(Fragment fragment, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            return true;
        }
        if (i2 < 26) {
            return g(fragment, "android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (i != 0) {
            return i != 1 ? g(fragment, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE") : g(fragment, "android.permission.WRITE_EXTERNAL_STORAGE");
        }
        return g(fragment, "android.permission.READ_EXTERNAL_STORAGE");
    }

    public static void i(Context context) {
        Intent intentMakeRestartActivityTask = Intent.makeRestartActivityTask(new ComponentName(context, (Class<?>) Shell.class));
        intentMakeRestartActivityTask.setPackage(context.getPackageName());
        context.startActivity(intentMakeRestartActivityTask);
        System.exit(0);
    }

    public static void j(View view) {
        if (view != null && view.requestFocus()) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 1);
        }
    }
}
