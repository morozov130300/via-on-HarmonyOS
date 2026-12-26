package defpackage;

import com.google.android.gms.measurement.internal.zzau;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i64 implements Runnable {
    public final /* synthetic */ zzau c;
    public final /* synthetic */ String e;
    public final /* synthetic */ r64 m;

    public i64(r64 r64Var, zzau zzauVar, String str) {
        this.m = r64Var;
        this.c = zzauVar;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.d.e();
        this.m.d.k(this.c, this.e);
    }
}
