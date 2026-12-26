package com.google.android.gms.internal.measurement;

import defpackage.f64;
import defpackage.k64;
import defpackage.lf4;
import defpackage.rg4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class z extends g0 implements rg4 {
    private static final z zza;
    private int zzd;
    private String zze = "";
    private lf4 zzf = g0.s();

    static {
        z zVar = new z();
        zza = zVar;
        g0.y(z.class, zVar);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", b0.class});
        }
        if (i2 == 3) {
            return new z();
        }
        f64 f64Var = null;
        if (i2 == 4) {
            return new k64(f64Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String E() {
        return this.zze;
    }

    public final List F() {
        return this.zzf;
    }
}
