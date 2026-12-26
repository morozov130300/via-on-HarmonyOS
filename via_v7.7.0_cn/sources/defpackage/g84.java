package defpackage;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class g84 implements a84 {
    public static g84 c;
    public final Context a;
    public final ContentObserver b;

    public g84(Context context) {
        this.a = context;
        e84 e84Var = new e84(this, null);
        this.b = e84Var;
        context.getContentResolver().registerContentObserver(g74.a, true, e84Var);
    }

    public static g84 b(Context context) {
        g84 g84Var;
        synchronized (g84.class) {
            try {
                g84Var = c;
                if (g84Var == null) {
                    g84Var = m52.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new g84(context) : new g84();
                    c = g84Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return g84Var;
    }

    public static synchronized void e() {
        Context context;
        try {
            g84 g84Var = c;
            if (g84Var != null && (context = g84Var.a) != null && g84Var.b != null) {
                context.getContentResolver().unregisterContentObserver(c.b);
            }
            c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.a84
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        Context context = this.a;
        if (context != null && !j74.a(context)) {
            try {
                return (String) w74.a(new y74() { // from class: c84
                    @Override // defpackage.y74
                    public final Object zza() {
                        return this.a.d(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e);
            }
        }
        return null;
    }

    public final /* synthetic */ String d(String str) {
        return g74.a(this.a.getContentResolver(), str, null);
    }

    public g84() {
        this.a = null;
        this.b = null;
    }
}
