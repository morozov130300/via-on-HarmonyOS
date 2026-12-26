package com.google.android.gms.internal.measurement;

import defpackage.h34;
import defpackage.lf4;
import defpackage.rg4;
import defpackage.w34;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i extends g0 implements rg4 {
    private static final i zza;
    private int zzd;
    private long zze;
    private int zzg;
    private boolean zzl;
    private String zzf = "";
    private lf4 zzh = g0.s();
    private lf4 zzi = g0.s();
    private lf4 zzj = g0.s();
    private String zzk = "";
    private lf4 zzm = g0.s();
    private lf4 zzn = g0.s();
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        i iVar = new i();
        zza = iVar;
        g0.y(i.class, iVar);
    }

    public static w34 H() {
        return (w34) zza.l();
    }

    public static i J() {
        return zza;
    }

    public static /* synthetic */ void S(i iVar, int i, h hVar) {
        hVar.getClass();
        lf4 lf4Var = iVar.zzi;
        if (!lf4Var.b()) {
            iVar.zzi = g0.t(lf4Var);
        }
        iVar.zzi.set(i, hVar);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\fဈ\u0006\rဈ\u0007\u000eဈ\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", k.class, "zzi", h.class, "zzj", a.class, "zzk", "zzl", "zzm", a0.class, "zzn", g.class, "zzo", "zzp", "zzq", "zzr"});
        }
        if (i2 == 3) {
            return new i();
        }
        h34 h34Var = null;
        if (i2 == 4) {
            return new w34(h34Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzm.size();
    }

    public final int E() {
        return this.zzi.size();
    }

    public final long F() {
        return this.zze;
    }

    public final h G(int i) {
        return (h) this.zzi.get(i);
    }

    public final String K() {
        return this.zzf;
    }

    public final String L() {
        return this.zzq;
    }

    public final String M() {
        return this.zzp;
    }

    public final String N() {
        return this.zzo;
    }

    public final List O() {
        return this.zzj;
    }

    public final List P() {
        return this.zzn;
    }

    public final List Q() {
        return this.zzm;
    }

    public final List R() {
        return this.zzh;
    }

    public final boolean U() {
        return this.zzl;
    }

    public final boolean V() {
        return (this.zzd & 2) != 0;
    }

    public final boolean W() {
        return (this.zzd & 1) != 0;
    }
}
