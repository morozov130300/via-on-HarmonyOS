package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class j74 {
    public static UserManager a;
    public static volatile boolean b = !b();

    /* JADX WARN: Code duplicated, block: B:32:0x0052 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:9:0x000f, B:11:0x0013, B:18:0x001d, B:20:0x0021, B:34:0x0056, B:35:0x0058, B:23:0x002f, B:25:0x0035, B:32:0x0052, B:30:0x0044), top: B:41:0x000f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0056 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:9:0x000f, B:11:0x0013, B:18:0x001d, B:20:0x0021, B:34:0x0056, B:35:0x0058, B:23:0x002f, B:25:0x0035, B:32:0x0052, B:30:0x0044), top: B:41:0x000f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x005b A[RETURN] */
    public static boolean a(Context context) {
        boolean z;
        if (b() && !b) {
            synchronized (j74.class) {
                try {
                    if (!b) {
                        int i = 1;
                        while (true) {
                            if (i <= 2) {
                                UserManager userManager = a;
                                if (userManager == null) {
                                    userManager = (UserManager) context.getSystemService(UserManager.class);
                                    a = userManager;
                                }
                                if (userManager == null) {
                                    z = true;
                                } else {
                                    try {
                                        z = userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle());
                                        if (z) {
                                            a = null;
                                        }
                                    } catch (NullPointerException e) {
                                        Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e);
                                        a = null;
                                        i++;
                                    }
                                }
                                if (z) {
                                    b = true;
                                }
                                if (!z) {
                                    return true;
                                }
                            }
                            if (z) {
                                a = null;
                            }
                            if (z) {
                                b = true;
                            }
                            if (!z) {
                                return true;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return false;
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
