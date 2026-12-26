package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzq;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qb4 implements Runnable {
    public final /* synthetic */ zzq c;
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ tc4 m;

    public qb4(tc4 tc4Var, zzq zzqVar, Bundle bundle) {
        this.m = tc4Var;
        this.c = zzqVar;
        this.e = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tc4 tc4Var = this.m;
        f24 f24Var = tc4Var.d;
        if (f24Var == null) {
            tc4Var.a.d().r().a("Failed to send default event parameters to service");
            return;
        }
        try {
            c82.h(this.c);
            f24Var.i(this.e, this.c);
        } catch (RemoteException e) {
            this.m.a.d().r().b("Failed to send default event parameters to service", e);
        }
    }
}
