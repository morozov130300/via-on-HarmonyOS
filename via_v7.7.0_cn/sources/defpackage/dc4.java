package defpackage;

import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzq;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class dc4 implements Runnable {
    public final /* synthetic */ zzq c;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ zzac m;
    public final /* synthetic */ zzac n;
    public final /* synthetic */ tc4 o;

    public dc4(tc4 tc4Var, boolean z, zzq zzqVar, boolean z2, zzac zzacVar, zzac zzacVar2) {
        this.o = tc4Var;
        this.c = zzqVar;
        this.e = z2;
        this.m = zzacVar;
        this.n = zzacVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tc4 tc4Var = this.o;
        f24 f24Var = tc4Var.d;
        if (f24Var == null) {
            tc4Var.a.d().r().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        c82.h(this.c);
        this.o.r(f24Var, this.e ? null : this.m, this.c);
        this.o.E();
    }
}
