package com.google.android.gms.internal.measurement;

import defpackage.f64;
import defpackage.lf4;
import defpackage.n64;
import defpackage.rg4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends g0 implements rg4 {
    private static final a0 zza;
    private int zzd;
    private lf4 zze = g0.s();
    private y zzf;

    static {
        a0 a0Var = new a0();
        zza = a0Var;
        g0.y(a0.class, a0Var);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzd", "zze", b0.class, "zzf"});
        }
        if (i2 == 3) {
            return new a0();
        }
        f64 f64Var = null;
        if (i2 == 4) {
            return new n64(f64Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final y D() {
        y yVar = this.zzf;
        return yVar == null ? y.F() : yVar;
    }

    public final List F() {
        return this.zze;
    }
}
