package defpackage;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzha;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b94 implements Runnable {
    public final /* synthetic */ ay3 c;
    public final /* synthetic */ da4 e;

    public b94(da4 da4Var, ay3 ay3Var) {
        this.e = da4Var;
        this.c = ay3Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0085  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        zd4 zd4VarM = this.e.a.M();
        zk4.b();
        boolean zB = zd4VarM.a.z().B(null, a24.w0);
        p54 p54Var = zd4VarM.a;
        if (zB) {
            boolean zJ = p54Var.F().q().j(zzha.ANALYTICS_STORAGE);
            p54 p54Var2 = zd4VarM.a;
            if (zJ) {
                if (!p54Var2.F().v(zd4VarM.a.a().a()) && zd4VarM.a.F().p.a() != 0) {
                    lValueOf = Long.valueOf(zd4VarM.a.F().p.a());
                }
                if (lValueOf != null) {
                    this.e.a.N().J(this.c, lValueOf.longValue());
                }
                try {
                    this.c.v(null);
                } catch (RemoteException e) {
                    this.e.a.d().r().b("getSessionId failed with exception", e);
                    return;
                }
            }
            p54Var2.d().x().a("Analytics storage consent denied; will not get session id");
        } else {
            p54Var.d().x().a("getSessionId has been disabled.");
        }
        lValueOf = null;
        if (lValueOf != null) {
            this.e.a.N().J(this.c, lValueOf.longValue());
        } else {
            this.c.v(null);
        }
    }
}
