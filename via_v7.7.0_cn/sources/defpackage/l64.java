package defpackage;

import com.google.android.gms.measurement.internal.zzlk;
import com.google.android.gms.measurement.internal.zzq;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class l64 implements Runnable {
    public final /* synthetic */ zzlk c;
    public final /* synthetic */ zzq e;
    public final /* synthetic */ r64 m;

    public l64(r64 r64Var, zzlk zzlkVar, zzq zzqVar) {
        this.m = r64Var;
        this.c = zzlkVar;
        this.e = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.d.e();
        Object objC = this.c.c();
        r64 r64Var = this.m;
        if (objC == null) {
            r64Var.d.u(this.c.e, this.e);
        } else {
            r64Var.d.B(this.c, this.e);
        }
    }
}
