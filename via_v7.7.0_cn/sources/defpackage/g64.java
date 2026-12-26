package defpackage;

import com.google.android.gms.measurement.internal.zzau;
import com.google.android.gms.measurement.internal.zzq;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class g64 implements Runnable {
    public final /* synthetic */ zzau c;
    public final /* synthetic */ zzq e;
    public final /* synthetic */ r64 m;

    public g64(r64 r64Var, zzau zzauVar, zzq zzqVar) {
        this.m = r64Var;
        this.c = zzauVar;
        this.e = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.a0(this.m.Y(this.c, this.e), this.e);
    }
}
