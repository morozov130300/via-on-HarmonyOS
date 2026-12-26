package com.google.android.gms.internal.measurement;

import defpackage.b24;
import defpackage.j24;
import defpackage.rg4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class c extends g0 implements rg4 {
    private static final c zza;
    private int zzd;
    private f zze;
    private d zzf;
    private boolean zzg;
    private String zzh = "";

    static {
        c cVar = new c();
        zza = cVar;
        g0.y(c.class, cVar);
    }

    public static c E() {
        return zza;
    }

    public static /* synthetic */ void I(c cVar, String str) {
        cVar.zzd |= 8;
        cVar.zzh = str;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new c();
        }
        b24 b24Var = null;
        if (i2 == 4) {
            return new j24(b24Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final d F() {
        d dVar = this.zzf;
        return dVar == null ? d.E() : dVar;
    }

    public final f G() {
        f fVar = this.zze;
        return fVar == null ? f.F() : fVar;
    }

    public final String H() {
        return this.zzh;
    }

    public final boolean J() {
        return this.zzg;
    }

    public final boolean K() {
        return (this.zzd & 4) != 0;
    }

    public final boolean L() {
        return (this.zzd & 2) != 0;
    }

    public final boolean M() {
        return (this.zzd & 8) != 0;
    }

    public final boolean N() {
        return (this.zzd & 1) != 0;
    }
}
