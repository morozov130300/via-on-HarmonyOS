package com.google.android.gms.internal.measurement;

import defpackage.b24;
import defpackage.c34;
import defpackage.e34;
import defpackage.lf4;
import defpackage.rg4;
import defpackage.y24;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g0 implements rg4 {
    private static final f zza;
    private int zzd;
    private int zze;
    private boolean zzg;
    private String zzf = "";
    private lf4 zzh = g0.s();

    static {
        f fVar = new f();
        zza = fVar;
        g0.y(f.class, fVar);
    }

    public static f F() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzd", "zze", c34.a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new f();
        }
        b24 b24Var = null;
        if (i2 == 4) {
            return new y24(b24Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzh.size();
    }

    public final String G() {
        return this.zzf;
    }

    public final List H() {
        return this.zzh;
    }

    public final boolean I() {
        return this.zzg;
    }

    public final boolean J() {
        return (this.zzd & 4) != 0;
    }

    public final boolean K() {
        return (this.zzd & 2) != 0;
    }

    public final boolean L() {
        return (this.zzd & 1) != 0;
    }

    public final int M() {
        int iA = e34.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
