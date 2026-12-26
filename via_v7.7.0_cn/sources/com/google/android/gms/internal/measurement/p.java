package com.google.android.gms.internal.measurement;

import defpackage.f44;
import defpackage.rg4;
import defpackage.w44;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p extends g0 implements rg4 {
    private static final p zza;
    private int zzd;
    private String zze = "";
    private long zzf;

    static {
        p pVar = new p();
        zza = pVar;
        g0.y(p.class, pVar);
    }

    public static w44 D() {
        return (w44) zza.l();
    }

    public static /* synthetic */ void F(p pVar, String str) {
        str.getClass();
        pVar.zzd |= 1;
        pVar.zze = str;
    }

    public static /* synthetic */ void G(p pVar, long j) {
        pVar.zzd |= 2;
        pVar.zzf = j;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new p();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new w44(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
