package defpackage;

import com.google.android.gms.measurement.internal.zzha;
import com.google.android.gms.measurement.internal.zzq;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class we4 implements Callable {
    public final /* synthetic */ zzq c;
    public final /* synthetic */ if4 e;

    public we4(if4 if4Var, zzq zzqVar) {
        this.e = if4Var;
        this.c = zzqVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        i74 i74VarC0 = this.e.c0((String) c82.h(this.c.c));
        zzha zzhaVar = zzha.ANALYTICS_STORAGE;
        if (i74VarC0.j(zzhaVar) && i74.c(this.c.F, 100).j(zzhaVar)) {
            return this.e.S(this.c).m0();
        }
        this.e.d().v().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
