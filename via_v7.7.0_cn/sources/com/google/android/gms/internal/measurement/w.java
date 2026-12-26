package com.google.android.gms.internal.measurement;

import defpackage.f44;
import defpackage.jf4;
import defpackage.rg4;
import defpackage.z54;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class w extends g0 implements rg4 {
    private static final w zza;
    private int zzd;
    private int zze;
    private jf4 zzf = g0.q();

    static {
        w wVar = new w();
        zza = wVar;
        g0.y(w.class, wVar);
    }

    public static z54 G() {
        return (z54) zza.l();
    }

    public static /* synthetic */ void J(w wVar, int i) {
        wVar.zzd |= 1;
        wVar.zze = i;
    }

    public static /* synthetic */ void K(w wVar, Iterable iterable) {
        jf4 jf4Var = wVar.zzf;
        if (!jf4Var.b()) {
            wVar.zzf = g0.r(jf4Var);
        }
        d0.i(iterable, wVar.zzf);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new w();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new z54(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzf.size();
    }

    public final int E() {
        return this.zze;
    }

    public final long F(int i) {
        return this.zzf.i(i);
    }

    public final List I() {
        return this.zzf;
    }

    public final boolean L() {
        return (this.zzd & 1) != 0;
    }
}
