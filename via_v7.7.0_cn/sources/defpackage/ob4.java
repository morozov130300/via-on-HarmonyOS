package defpackage;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ob4 implements Runnable {
    public final /* synthetic */ oa4 c;
    public final /* synthetic */ tc4 e;

    public ob4(tc4 tc4Var, oa4 oa4Var) {
        this.e = tc4Var;
        this.c = oa4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tc4 tc4Var = this.e;
        f24 f24Var = tc4Var.d;
        if (f24Var == null) {
            tc4Var.a.d().r().a("Failed to send current screen to service");
            return;
        }
        try {
            oa4 oa4Var = this.c;
            if (oa4Var == null) {
                f24Var.G(0L, null, null, tc4Var.a.c().getPackageName());
            } else {
                f24Var.G(oa4Var.c, oa4Var.a, oa4Var.b, tc4Var.a.c().getPackageName());
            }
            this.e.E();
        } catch (RemoteException e) {
            this.e.a.d().r().b("Failed to send current screen to the service", e);
        }
    }
}
