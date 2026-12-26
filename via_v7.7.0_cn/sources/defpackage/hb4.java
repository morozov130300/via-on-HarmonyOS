package defpackage;

import com.google.android.gms.measurement.internal.zzlk;
import com.google.android.gms.measurement.internal.zzq;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hb4 implements Runnable {
    public final /* synthetic */ zzq c;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ zzlk m;
    public final /* synthetic */ tc4 n;

    public hb4(tc4 tc4Var, zzq zzqVar, boolean z, zzlk zzlkVar) {
        this.n = tc4Var;
        this.c = zzqVar;
        this.e = z;
        this.m = zzlkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tc4 tc4Var = this.n;
        f24 f24Var = tc4Var.d;
        if (f24Var == null) {
            tc4Var.a.d().r().a("Discarding data. Failed to set user property");
            return;
        }
        c82.h(this.c);
        this.n.r(f24Var, this.e ? null : this.m, this.c);
        this.n.E();
    }
}
