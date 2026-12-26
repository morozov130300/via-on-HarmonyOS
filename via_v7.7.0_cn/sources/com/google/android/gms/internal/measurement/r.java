package com.google.android.gms.internal.measurement;

import defpackage.b54;
import defpackage.f44;
import defpackage.rg4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class r extends g0 implements rg4 {
    private static final r zza;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private l zzg;

    static {
        r rVar = new r();
        zza = rVar;
        g0.y(r.class, rVar);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new r();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new b54(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
