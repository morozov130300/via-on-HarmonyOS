package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class da1 {
    public static int a = 4225;
    public static final Object b = new Object();
    public static il4 c = null;
    public static HandlerThread d = null;
    public static boolean e = false;

    public static int a() {
        return a;
    }

    public static da1 b(Context context) {
        il4 il4Var;
        synchronized (b) {
            try {
                il4Var = c;
                if (il4Var == null) {
                    il4Var = new il4(context.getApplicationContext(), e ? c().getLooper() : context.getMainLooper());
                    c = il4Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return il4Var;
    }

    public static HandlerThread c() {
        synchronized (b) {
            try {
                HandlerThread handlerThread = d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                d = handlerThread2;
                handlerThread2.start();
                return d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void d(bh4 bh4Var, ServiceConnection serviceConnection, String str);

    public final void e(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        d(new bh4(str, str2, i, z), serviceConnection, str3);
    }

    public abstract boolean f(bh4 bh4Var, ServiceConnection serviceConnection, String str, Executor executor);
}
