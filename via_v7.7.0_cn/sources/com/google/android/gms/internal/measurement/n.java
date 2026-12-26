package com.google.android.gms.internal.measurement;

import defpackage.f44;
import defpackage.q44;
import defpackage.rg4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class n extends g0 implements rg4 {
    private static final n zza;
    private int zzd;
    private int zze;
    private long zzf;

    static {
        n nVar = new n();
        zza = nVar;
        g0.y(n.class, nVar);
    }

    public static q44 F() {
        return (q44) zza.l();
    }

    public static /* synthetic */ void H(n nVar, int i) {
        nVar.zzd |= 1;
        nVar.zze = i;
    }

    public static /* synthetic */ void I(n nVar, long j) {
        nVar.zzd |= 2;
        nVar.zzf = j;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new n();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new q44(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zze;
    }

    public final long E() {
        return this.zzf;
    }

    public final boolean J() {
        return (this.zzd & 2) != 0;
    }

    public final boolean K() {
        return (this.zzd & 1) != 0;
    }
}
