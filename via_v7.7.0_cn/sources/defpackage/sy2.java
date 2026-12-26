package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class sy2 {
    public static volatile ly2 a;
    public static volatile List b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends BroadcastReceiver {
        public final /* synthetic */ IntentSender a;

        public a(IntentSender intentSender) {
            this.a = intentSender;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                this.a.sendIntent(context, 0, null, null, null);
            } catch (IntentSender.SendIntentException unused) {
            }
        }
    }

    public static boolean a(Context context, ky2 ky2Var) {
        Bitmap bitmapDecodeStream;
        IconCompat iconCompat = ky2Var.h;
        if (iconCompat == null) {
            return false;
        }
        int i = iconCompat.a;
        if (i != 6 && i != 4) {
            return true;
        }
        InputStream inputStreamM = iconCompat.m(context);
        if (inputStreamM == null || (bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamM)) == null) {
            return false;
        }
        ky2Var.h = i == 6 ? IconCompat.d(bitmapDecodeStream) : IconCompat.e(bitmapDecodeStream);
        return true;
    }

    public static void b(Context context, List list) {
        ArrayList arrayList = new ArrayList(list);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ky2 ky2Var = (ky2) obj;
            if (!a(context, ky2Var)) {
                list.remove(ky2Var);
            }
        }
    }

    public static List c(Context context) {
        Bundle bundle;
        String string;
        if (b == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
            intent.setPackage(context.getPackageName());
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 128).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                    try {
                        su1.a(Class.forName(string, false, sy2.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context));
                        arrayList.add(null);
                    } catch (Exception unused) {
                    }
                }
            }
            if (b == null) {
                b = arrayList;
            }
        }
        return b;
    }

    public static ly2 d(Context context) {
        if (a == null) {
            if (Build.VERSION.SDK_INT >= 23) {
                try {
                    a = (ly2) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, sy2.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
                } catch (Exception unused) {
                }
            }
            if (a == null) {
                a = new ly2.a();
            }
        }
        return a;
    }

    public static boolean e(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return oy2.a(context.getSystemService(my2.a())).isRequestPinShortcutSupported();
        }
        if (q20.a(context, "com.android.launcher.permission.INSTALL_SHORTCUT") != 0) {
            return false;
        }
        Iterator<ResolveInfo> it = context.getPackageManager().queryBroadcastReceivers(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"), 0).iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.permission;
            if (TextUtils.isEmpty(str) || "com.android.launcher.permission.INSTALL_SHORTCUT".equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static List f(List list, int i) {
        Objects.requireNonNull(list);
        if (Build.VERSION.SDK_INT > 31) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ky2 ky2Var = (ky2) it.next();
            if (ky2Var.d(i)) {
                arrayList.remove(ky2Var);
            }
        }
        return arrayList;
    }

    public static boolean g(Context context, ky2 ky2Var, IntentSender intentSender) {
        int i = Build.VERSION.SDK_INT;
        if (i <= 31 && ky2Var.d(1)) {
            return false;
        }
        if (i >= 26) {
            return oy2.a(context.getSystemService(my2.a())).requestPinShortcut(ky2Var.e(), intentSender);
        }
        if (!e(context)) {
            return false;
        }
        Intent intentA = ky2Var.a(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"));
        if (intentSender == null) {
            context.sendBroadcast(intentA);
            return true;
        }
        context.sendOrderedBroadcast(intentA, null, new a(intentSender), null, -1, null, null);
        return true;
    }

    public static boolean h(Context context, List list) {
        List listF = f(list, 1);
        int i = Build.VERSION.SDK_INT;
        if (i <= 29) {
            b(context, listF);
        }
        if (i >= 25) {
            ArrayList arrayList = new ArrayList();
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                arrayList.add(((ky2) it.next()).e());
            }
            if (!oy2.a(context.getSystemService(my2.a())).updateShortcuts(arrayList)) {
                return false;
            }
        }
        d(context).a(listF);
        Iterator it2 = c(context).iterator();
        if (!it2.hasNext()) {
            return true;
        }
        su1.a(it2.next());
        throw null;
    }
}
