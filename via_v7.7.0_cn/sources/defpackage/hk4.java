package defpackage;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hk4 implements Handler.Callback {
    public final /* synthetic */ il4 a;

    public /* synthetic */ hk4(il4 il4Var, yi4 yi4Var) {
        this.a = il4Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.a.f) {
                try {
                    bh4 bh4Var = (bh4) message.obj;
                    zh4 zh4Var = (zh4) this.a.f.get(bh4Var);
                    if (zh4Var != null && zh4Var.i()) {
                        if (zh4Var.j()) {
                            zh4Var.g("GmsClientSupervisor");
                        }
                        this.a.f.remove(bh4Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.a.f) {
            try {
                bh4 bh4Var2 = (bh4) message.obj;
                zh4 zh4Var2 = (zh4) this.a.f.get(bh4Var2);
                if (zh4Var2 != null && zh4Var2.a() == 3) {
                    String strValueOf = String.valueOf(bh4Var2);
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(strValueOf), new Exception());
                    ComponentName componentNameB = zh4Var2.b();
                    if (componentNameB == null) {
                        componentNameB = bh4Var2.b();
                    }
                    if (componentNameB == null) {
                        String strD = bh4Var2.d();
                        c82.h(strD);
                        componentNameB = new ComponentName(strD, "unknown");
                    }
                    zh4Var2.onServiceDisconnected(componentNameB);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
