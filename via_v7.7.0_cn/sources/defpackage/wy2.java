package defpackage;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class wy2 {
    public static int a(Context context) {
        Intent intent = new Intent("android.intent.action.CREATE_SHORTCUT");
        try {
            Class<?> cls = Class.forName("com.huawei.hsm.permission.PermissionManager");
            return ((Boolean) cls.getDeclaredMethod("canSendBroadcast", Context.class, Intent.class).invoke(cls, context, intent)).booleanValue() ? 0 : -1;
        } catch (NullPointerException | ReflectiveOperationException e) {
            he3.b(e);
            return 2;
        }
    }

    public static int b(Context context) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            String packageName = context.getApplicationContext().getPackageName();
            int i = context.getApplicationInfo().uid;
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Object objInvoke = cls.getDeclaredMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, 10017, Integer.valueOf(i), packageName);
            if (objInvoke == null) {
                return 2;
            }
            String string = objInvoke.toString();
            int iHashCode = string.hashCode();
            if (iHashCode != 48) {
                if (iHashCode != 49) {
                    if (iHashCode == 53 && string.equals("5")) {
                        return 1;
                    }
                } else if (string.equals("1")) {
                    return -1;
                }
            } else if (string.equals("0")) {
                return 0;
            }
        } catch (Exception unused) {
        }
        return 2;
    }

    public static int c(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            return 2;
        }
        try {
            Cursor cursorQuery = contentResolver.query(Uri.parse("content://settings/secure/launcher_shortcut_permission_settings"), new String[]{"value"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(0);
                            if (string.contains("mark.via, 1")) {
                                cursorQuery.close();
                                return 0;
                            }
                            if (string.contains("mark.via, 0")) {
                                cursorQuery.close();
                                return -1;
                            }
                        }
                        cursorQuery.close();
                        return 2;
                    }
                    return 2;
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                he3.b(e);
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 2;
        } catch (Exception e) {
            he3.b(e);
        }
    }

    public static int d(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            return 2;
        }
        try {
            Cursor cursorQuery = contentResolver.query(Uri.parse("content://com.bbk.launcher2.settings/favorites"), new String[]{"shortcutPermission"}, "itemType = ? and intent like ?", new String[]{"30", "mark.via/%"}, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        while (cursorQuery.moveToNext()) {
                            int i = cursorQuery.getInt(0);
                            if (i == 1 || i == 17) {
                                cursorQuery.close();
                                return -1;
                            }
                            if (i == 16) {
                                cursorQuery.close();
                                return 0;
                            }
                            if (i == 18) {
                                cursorQuery.close();
                                return 1;
                            }
                        }
                        cursorQuery.close();
                        return 2;
                    }
                    return 2;
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                e.printStackTrace();
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 2;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int e(Context context) {
        if (ej0.i("HUAWEI")) {
            return a(context);
        }
        if (ej0.i("Xiaomi")) {
            return b(context);
        }
        if (ej0.l()) {
            return c(context);
        }
        if (ej0.i("vivo")) {
            return d(context);
        }
        return (ej0.i("Samsung") || ej0.i("Meizu")) ? 0 : 2;
    }

    public static int f(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return sn3.f(context, 108.0f);
        }
        ActivityManager activityManager = (ActivityManager) s20.f(context, ActivityManager.class);
        return activityManager != null ? activityManager.getLauncherLargeIconSize() : sn3.f(context, 48.0f);
    }

    public static void g(Context context) {
        try {
            Intent intentK = k(context);
            if (intentK != null) {
                context.startActivity(intentK);
                return;
            }
        } catch (RuntimeException e) {
            he3.b(e);
        }
        context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null)));
    }

    public static boolean h(Context context, Intent intent) {
        return !context.getPackageManager().queryIntentActivities(intent, 65536).isEmpty();
    }

    public static boolean i(Context context, String str) {
        ShortcutManager shortcutManagerA;
        if (str == null || str.isEmpty() || Build.VERSION.SDK_INT < 25 || (shortcutManagerA = oy2.a(s20.f(context, my2.a()))) == null) {
            return false;
        }
        Iterator it = shortcutManagerA.getPinnedShortcuts().iterator();
        while (it.hasNext()) {
            if (str.equals(uy2.a(it.next()).getId())) {
                return true;
            }
        }
        return false;
    }

    public static int j() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.miui.ui.version.name").getInputStream()));
            try {
                String line = bufferedReader.readLine();
                int i = TextUtils.isEmpty(line) ? 0 : Integer.parseInt(line.substring(1));
                bufferedReader.close();
                return i;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | NumberFormatException e) {
            he3.b(e);
            return 0;
        }
    }

    public static Intent k(Context context) {
        String packageName = context.getPackageName();
        if (ej0.i("HUAWEI")) {
            if (Build.VERSION.SDK_INT < 23) {
                return new Intent().setClassName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity");
            }
            return null;
        }
        if (ej0.i("Xiaomi")) {
            int iJ = j();
            if (iJ < 7) {
                return null;
            }
            Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
            intent.putExtra("extra_pkgname", packageName);
            if (iJ >= 9) {
                intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
            }
            return intent;
        }
        if (ej0.l()) {
            Intent intentPutExtra = new Intent().putExtra("packageName", packageName);
            intentPutExtra.setClassName("com.oppo.launcher", "com.oppo.launcher.shortcut.ShortcutSettingsActivity");
            if (!h(context, intentPutExtra)) {
                intentPutExtra.setClassName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity");
            }
            return intentPutExtra;
        }
        if (!ej0.i("vivo")) {
            if (!ej0.i("Meizu") || Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            return new Intent("com.meizu.safe.security.SHOW_APPSEC").putExtra("packageName", packageName).setClassName("com.meizu.safe", "com.meizu.safe.security.AppSecActivity");
        }
        Intent intentPutExtra2 = new Intent().putExtra("packagename", packageName);
        intentPutExtra2.setClassName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity");
        if (!h(context, intentPutExtra2)) {
            intentPutExtra2.setClassName("com.iqoo.secure", "com.iqoo.secure.safeguard.SoftPermissionDetailActivity");
        }
        return intentPutExtra2;
    }
}
