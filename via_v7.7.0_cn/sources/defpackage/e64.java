package defpackage;

import com.google.android.gms.measurement.internal.zzq;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class e64 implements Runnable {
    public final /* synthetic */ zzq c;
    public final /* synthetic */ r64 e;

    public e64(r64 r64Var, zzq zzqVar) {
        this.e = r64Var;
        this.c = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.d.e();
        if4 if4Var = this.e.d;
        zzq zzqVar = this.c;
        if4Var.f().h();
        if4Var.g();
        c82.d(zzqVar.c);
        i74 i74VarC = i74.c(zzqVar.F, 100);
        i74 i74VarC0 = if4Var.c0(zzqVar.c);
        if4Var.d().v().c("Setting consent, package, consent", zzqVar.c, i74VarC);
        if4Var.A(zzqVar.c, i74VarC);
        if (i74VarC.m(i74VarC0)) {
            if4Var.v(zzqVar);
        }
    }
}
