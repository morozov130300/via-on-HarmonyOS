package com.google.android.gms.internal.measurement;

import defpackage.h34;
import defpackage.lf4;
import defpackage.q34;
import defpackage.rg4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class g extends g0 implements rg4 {
    private static final g zza;
    private int zzd;
    private String zze = "";
    private lf4 zzf = g0.s();
    private boolean zzg;

    static {
        g gVar = new g();
        zza = gVar;
        g0.y(g.class, gVar);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzd", "zze", "zzf", j.class, "zzg"});
        }
        if (i2 == 3) {
            return new g();
        }
        h34 h34Var = null;
        if (i2 == 4) {
            return new q34(h34Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String E() {
        return this.zze;
    }
}
