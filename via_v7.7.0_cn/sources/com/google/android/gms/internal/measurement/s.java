package com.google.android.gms.internal.measurement;

import defpackage.f44;
import defpackage.l54;
import defpackage.lf4;
import defpackage.rg4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class s extends g0 implements rg4 {
    private static final s zza;
    private lf4 zzd = g0.s();

    static {
        s sVar = new s();
        zza = sVar;
        g0.y(s.class, sVar);
    }

    public static l54 D() {
        return (l54) zza.l();
    }

    public static /* synthetic */ void H(s sVar, t tVar) {
        tVar.getClass();
        lf4 lf4Var = sVar.zzd;
        if (!lf4Var.b()) {
            sVar.zzd = g0.t(lf4Var);
        }
        sVar.zzd.add(tVar);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", t.class});
        }
        if (i2 == 3) {
            return new s();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new l54(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final t F(int i) {
        return (t) this.zzd.get(0);
    }

    public final List G() {
        return this.zzd;
    }
}
