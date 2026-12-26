package com.google.android.gms.internal.measurement;

import defpackage.f44;
import defpackage.lf4;
import defpackage.r54;
import defpackage.rg4;
import defpackage.t54;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u extends g0 implements rg4 {
    private static final u zza;
    private int zzd;
    private int zze = 1;
    private lf4 zzf = g0.s();

    static {
        u uVar = new u();
        zza = uVar;
        g0.y(u.class, uVar);
    }

    public static r54 D() {
        return (r54) zza.l();
    }

    public static /* synthetic */ void F(u uVar, p pVar) {
        pVar.getClass();
        lf4 lf4Var = uVar.zzf;
        if (!lf4Var.b()) {
            uVar.zzf = g0.t(lf4Var);
        }
        uVar.zzf.add(pVar);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zzd", "zze", t54.a, "zzf", p.class});
        }
        if (i2 == 3) {
            return new u();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new r54(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
