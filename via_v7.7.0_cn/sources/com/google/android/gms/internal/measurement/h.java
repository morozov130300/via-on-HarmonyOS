package com.google.android.gms.internal.measurement;

import defpackage.h34;
import defpackage.rg4;
import defpackage.t34;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class h extends g0 implements rg4 {
    private static final h zza;
    private int zzd;
    private String zze = "";
    private boolean zzf;
    private boolean zzg;
    private int zzh;

    static {
        h hVar = new h();
        zza = hVar;
        g0.y(h.class, hVar);
    }

    public static /* synthetic */ void G(h hVar, String str) {
        str.getClass();
        hVar.zzd |= 1;
        hVar.zze = str;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new h();
        }
        h34 h34Var = null;
        if (i2 == 4) {
            return new t34(h34Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzh;
    }

    public final String F() {
        return this.zze;
    }

    public final boolean H() {
        return this.zzf;
    }

    public final boolean I() {
        return this.zzg;
    }

    public final boolean J() {
        return (this.zzd & 2) != 0;
    }

    public final boolean K() {
        return (this.zzd & 4) != 0;
    }

    public final boolean L() {
        return (this.zzd & 8) != 0;
    }
}
