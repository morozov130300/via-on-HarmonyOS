package com.google.android.gms.internal.measurement;

import defpackage.f64;
import defpackage.lf4;
import defpackage.q64;
import defpackage.rg4;
import defpackage.u64;
import defpackage.w64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends g0 implements rg4 {
    private static final b0 zza;
    private int zzd;
    private int zze;
    private lf4 zzf = g0.s();
    private String zzg = "";
    private String zzh = "";
    private boolean zzi;
    private double zzj;

    static {
        b0 b0Var = new b0();
        zza = b0Var;
        g0.y(b0.class, b0Var);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzd", "zze", u64.a, "zzf", b0.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new b0();
        }
        f64 f64Var = null;
        if (i2 == 4) {
            return new q64(f64Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double D() {
        return this.zzj;
    }

    public final String F() {
        return this.zzg;
    }

    public final String G() {
        return this.zzh;
    }

    public final List H() {
        return this.zzf;
    }

    public final boolean I() {
        return this.zzi;
    }

    public final boolean J() {
        return (this.zzd & 8) != 0;
    }

    public final boolean K() {
        return (this.zzd & 16) != 0;
    }

    public final boolean L() {
        return (this.zzd & 4) != 0;
    }

    public final int M() {
        int iA = w64.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
