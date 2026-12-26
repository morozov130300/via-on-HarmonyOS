package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class il4 extends da1 {
    public final HashMap f = new HashMap();
    public final Context g;
    public volatile Handler h;
    public final hk4 i;
    public final h20 j;
    public final long k;
    public final long l;

    public il4(Context context, Looper looper) {
        hk4 hk4Var = new hk4(this, null);
        this.i = hk4Var;
        this.g = context.getApplicationContext();
        this.h = new h94(looper, hk4Var);
        this.j = h20.b();
        this.k = 5000L;
        this.l = 300000L;
    }

    @Override // defpackage.da1
    public final void d(bh4 bh4Var, ServiceConnection serviceConnection, String str) {
        c82.i(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f) {
            try {
                zh4 zh4Var = (zh4) this.f.get(bh4Var);
                if (zh4Var == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + bh4Var.toString());
                }
                if (!zh4Var.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + bh4Var.toString());
                }
                zh4Var.f(serviceConnection, str);
                if (zh4Var.i()) {
                    this.h.sendMessageDelayed(this.h.obtainMessage(0, bh4Var), this.k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.da1
    public final boolean f(bh4 bh4Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        c82.i(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f) {
            try {
                zh4 zh4Var = (zh4) this.f.get(bh4Var);
                if (zh4Var == null) {
                    zh4Var = new zh4(this, bh4Var);
                    zh4Var.d(serviceConnection, serviceConnection, str);
                    zh4Var.e(str, executor);
                    this.f.put(bh4Var, zh4Var);
                } else {
                    this.h.removeMessages(0, bh4Var);
                    if (zh4Var.h(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + bh4Var.toString());
                    }
                    zh4Var.d(serviceConnection, serviceConnection, str);
                    int iA = zh4Var.a();
                    if (iA == 1) {
                        serviceConnection.onServiceConnected(zh4Var.b(), zh4Var.c());
                    } else if (iA == 2) {
                        zh4Var.e(str, executor);
                    }
                }
                zJ = zh4Var.j();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zJ;
    }
}
