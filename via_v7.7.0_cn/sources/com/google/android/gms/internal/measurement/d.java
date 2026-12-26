package com.google.android.gms.internal.measurement;

import defpackage.b24;
import defpackage.m24;
import defpackage.q24;
import defpackage.rg4;
import defpackage.s24;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class d extends g0 implements rg4 {
    private static final d zza;
    private int zzd;
    private int zze;
    private boolean zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";

    static {
        d dVar = new d();
        zza = dVar;
        g0.y(d.class, dVar);
    }

    public static d E() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzd", "zze", q24.a, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new d();
        }
        b24 b24Var = null;
        if (i2 == 4) {
            return new m24(b24Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String F() {
        return this.zzg;
    }

    public final String G() {
        return this.zzi;
    }

    public final String H() {
        return this.zzh;
    }

    public final boolean I() {
        return this.zzf;
    }

    public final boolean J() {
        return (this.zzd & 1) != 0;
    }

    public final boolean K() {
        return (this.zzd & 4) != 0;
    }

    public final boolean L() {
        return (this.zzd & 2) != 0;
    }

    public final boolean M() {
        return (this.zzd & 16) != 0;
    }

    public final boolean N() {
        return (this.zzd & 8) != 0;
    }

    public final int O() {
        int iA = s24.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
