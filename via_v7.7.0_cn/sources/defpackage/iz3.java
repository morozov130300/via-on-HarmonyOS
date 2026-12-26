package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.internal.zzj;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class iz3 extends js3 {
    public qb d;
    public final int e;

    public iz3(qb qbVar, int i) {
        this.d = qbVar;
        this.e = i;
    }

    @Override // defpackage.af1
    public final void E(int i, IBinder iBinder, Bundle bundle) {
        c82.i(this.d, "onPostInitComplete can be called only once per call to getRemoteService");
        this.d.A(i, iBinder, bundle, this.e);
        this.d = null;
    }

    @Override // defpackage.af1
    public final void I(int i, IBinder iBinder, zzj zzjVar) {
        qb qbVar = this.d;
        c82.i(qbVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        c82.h(zzjVar);
        qb.P(qbVar, zzjVar);
        E(i, iBinder, zzjVar.c);
    }

    @Override // defpackage.af1
    public final void s(int i, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
