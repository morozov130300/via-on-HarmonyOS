package defpackage;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzha;
import com.google.android.gms.measurement.internal.zzq;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mb4 implements Runnable {
    public final /* synthetic */ zzq c;
    public final /* synthetic */ ay3 e;
    public final /* synthetic */ tc4 m;

    public mb4(tc4 tc4Var, zzq zzqVar, ay3 ay3Var) {
        this.m = tc4Var;
        this.c = zzqVar;
        this.e = ay3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p54 p54Var;
        String strO = null;
        try {
            boolean zJ = this.m.a.F().q().j(zzha.ANALYTICS_STORAGE);
            tc4 tc4Var = this.m;
            if (zJ) {
                f24 f24Var = tc4Var.d;
                if (f24Var == null) {
                    tc4Var.a.d().r().a("Failed to get app instance id");
                    p54Var = this.m.a;
                } else {
                    c82.h(this.c);
                    strO = f24Var.o(this.c);
                    if (strO != null) {
                        this.m.a.I().C(strO);
                        this.m.a.F().g.b(strO);
                    }
                    this.m.E();
                    p54Var = this.m.a;
                }
            } else {
                tc4Var.a.d().x().a("Analytics storage consent denied; will not get app instance id");
                this.m.a.I().C(null);
                this.m.a.F().g.b(null);
                p54Var = this.m.a;
            }
        } catch (RemoteException e) {
            this.m.a.d().r().b("Failed to get app instance id", e);
            p54Var = this.m.a;
        } finally {
            this.m.a.N().K(this.e, null);
        }
        sf4 sf4VarN = p54Var.N();
    }
}
