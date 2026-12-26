package defpackage;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzq;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class nb4 implements Runnable {
    public final /* synthetic */ zzq c;
    public final /* synthetic */ tc4 e;

    public nb4(tc4 tc4Var, zzq zzqVar) {
        this.e = tc4Var;
        this.c = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tc4 tc4Var = this.e;
        f24 f24Var = tc4Var.d;
        if (f24Var == null) {
            tc4Var.a.d().r().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            c82.h(this.c);
            f24Var.C(this.c);
            this.e.a.C().t();
            this.e.r(f24Var, null, this.c);
            this.e.E();
        } catch (RemoteException e) {
            this.e.a.d().r().b("Failed to send app launch to the service", e);
        }
    }
}
