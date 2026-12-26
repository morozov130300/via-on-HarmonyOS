package com.google.android.gms.internal.measurement;

import defpackage.f44;
import defpackage.n44;
import defpackage.rg4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class m extends g0 implements rg4 {
    private static final m zza;
    private int zzd;
    private int zze;
    private v zzf;
    private v zzg;
    private boolean zzh;

    static {
        m mVar = new m();
        zza = mVar;
        g0.y(m.class, mVar);
    }

    public static n44 E() {
        return (n44) zza.l();
    }

    public static /* synthetic */ void I(m mVar, int i) {
        mVar.zzd |= 1;
        mVar.zze = i;
    }

    public static /* synthetic */ void J(m mVar, v vVar) {
        vVar.getClass();
        mVar.zzf = vVar;
        mVar.zzd |= 2;
    }

    public static /* synthetic */ void K(m mVar, v vVar) {
        mVar.zzg = vVar;
        mVar.zzd |= 4;
    }

    public static /* synthetic */ void L(m mVar, boolean z) {
        mVar.zzd |= 8;
        mVar.zzh = z;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new m();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new n44(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zze;
    }

    public final v G() {
        v vVar = this.zzf;
        return vVar == null ? v.J() : vVar;
    }

    public final v H() {
        v vVar = this.zzg;
        return vVar == null ? v.J() : vVar;
    }

    public final boolean M() {
        return this.zzh;
    }

    public final boolean N() {
        return (this.zzd & 1) != 0;
    }

    public final boolean O() {
        return (this.zzd & 8) != 0;
    }

    public final boolean P() {
        return (this.zzd & 4) != 0;
    }
}
