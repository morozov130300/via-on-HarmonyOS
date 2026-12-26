package defpackage;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzau;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ub4 implements Runnable {
    public final /* synthetic */ zzau c;
    public final /* synthetic */ String e;
    public final /* synthetic */ ay3 m;
    public final /* synthetic */ tc4 n;

    public ub4(tc4 tc4Var, zzau zzauVar, String str, ay3 ay3Var) {
        this.n = tc4Var;
        this.c = zzauVar;
        this.e = str;
        this.m = ay3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p54 p54Var;
        byte[] bArrS = null;
        try {
            try {
                tc4 tc4Var = this.n;
                f24 f24Var = tc4Var.d;
                if (f24Var == null) {
                    tc4Var.a.d().r().a("Discarding data. Failed to send event to service to bundle");
                    p54Var = this.n.a;
                } else {
                    bArrS = f24Var.S(this.c, this.e);
                    this.n.E();
                    p54Var = this.n.a;
                }
            } catch (RemoteException e) {
                this.n.a.d().r().b("Failed to send event to the service to bundle", e);
                p54Var = this.n.a;
            }
            sf4 sf4VarN = p54Var.N();
        } finally {
            this.n.a.N().H(this.m, bArrS);
        }
    }
}
