package com.google.android.gms.internal.measurement;

import defpackage.b24;
import defpackage.d24;
import defpackage.lf4;
import defpackage.rg4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a extends g0 implements rg4 {
    private static final a zza;
    private int zzd;
    private int zze;
    private lf4 zzf = g0.s();
    private lf4 zzg = g0.s();
    private boolean zzh;
    private boolean zzi;

    static {
        a aVar = new a();
        zza = aVar;
        g0.y(a.class, aVar);
    }

    public static /* synthetic */ void L(a aVar, int i, e eVar) {
        eVar.getClass();
        lf4 lf4Var = aVar.zzf;
        if (!lf4Var.b()) {
            aVar.zzf = g0.t(lf4Var);
        }
        aVar.zzf.set(i, eVar);
    }

    public static /* synthetic */ void M(a aVar, int i, b bVar) {
        bVar.getClass();
        lf4 lf4Var = aVar.zzg;
        if (!lf4Var.b()) {
            aVar.zzg = g0.t(lf4Var);
        }
        aVar.zzg.set(i, bVar);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzd", "zze", "zzf", e.class, "zzg", b.class, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new a();
        }
        b24 b24Var = null;
        if (i2 == 4) {
            return new d24(b24Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zze;
    }

    public final int E() {
        return this.zzg.size();
    }

    public final int F() {
        return this.zzf.size();
    }

    public final b H(int i) {
        return (b) this.zzg.get(i);
    }

    public final e I(int i) {
        return (e) this.zzf.get(i);
    }

    public final List J() {
        return this.zzg;
    }

    public final List K() {
        return this.zzf;
    }

    public final boolean N() {
        return (this.zzd & 1) != 0;
    }
}
