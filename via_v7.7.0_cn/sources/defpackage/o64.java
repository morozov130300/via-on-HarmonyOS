package defpackage;

import com.google.android.gms.measurement.internal.zzq;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class o64 implements Runnable {
    public final /* synthetic */ zzq c;
    public final /* synthetic */ r64 e;

    public o64(r64 r64Var, zzq zzqVar) {
        this.e = r64Var;
        this.c = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.d.e();
        this.e.d.q(this.c);
    }
}
