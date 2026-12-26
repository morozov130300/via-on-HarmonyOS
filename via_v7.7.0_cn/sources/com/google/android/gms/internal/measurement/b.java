package com.google.android.gms.internal.measurement;

import defpackage.b24;
import defpackage.g24;
import defpackage.lf4;
import defpackage.rg4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b extends g0 implements rg4 {
    private static final b zza;
    private int zzd;
    private int zze;
    private String zzf = "";
    private lf4 zzg = g0.s();
    private boolean zzh;
    private d zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        b bVar = new b();
        zza = bVar;
        g0.y(b.class, bVar);
    }

    public static g24 F() {
        return (g24) zza.l();
    }

    public static /* synthetic */ void L(b bVar, String str) {
        bVar.zzd |= 2;
        bVar.zzf = str;
    }

    public static /* synthetic */ void M(b bVar, int i, c cVar) {
        cVar.getClass();
        lf4 lf4Var = bVar.zzg;
        if (!lf4Var.b()) {
            bVar.zzg = g0.t(lf4Var);
        }
        bVar.zzg.set(i, cVar);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", c.class, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new b();
        }
        b24 b24Var = null;
        if (i2 == 4) {
            return new g24(b24Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzg.size();
    }

    public final int E() {
        return this.zze;
    }

    public final c H(int i) {
        return (c) this.zzg.get(i);
    }

    public final d I() {
        d dVar = this.zzi;
        return dVar == null ? d.E() : dVar;
    }

    public final String J() {
        return this.zzf;
    }

    public final List K() {
        return this.zzg;
    }

    public final boolean N() {
        return this.zzj;
    }

    public final boolean O() {
        return this.zzk;
    }

    public final boolean P() {
        return this.zzl;
    }

    public final boolean Q() {
        return (this.zzd & 8) != 0;
    }

    public final boolean R() {
        return (this.zzd & 1) != 0;
    }

    public final boolean S() {
        return (this.zzd & 64) != 0;
    }
}
