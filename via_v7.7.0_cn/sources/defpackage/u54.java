package defpackage;

import com.google.android.gms.measurement.internal.zzac;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u54 implements Runnable {
    public final /* synthetic */ zzac c;
    public final /* synthetic */ r64 e;

    public u54(r64 r64Var, zzac zzacVar) {
        this.e = r64Var;
        this.c = zzacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.d.e();
        Object objC = this.c.m.c();
        r64 r64Var = this.e;
        if (objC == null) {
            r64Var.d.s(this.c);
        } else {
            r64Var.d.y(this.c);
        }
    }
}
