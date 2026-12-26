package com.google.android.gms.internal.measurement;

import defpackage.ha4;
import defpackage.ma4;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {
    public static ha4 a(ha4 ha4Var) {
        if ((ha4Var instanceof ma4) || (ha4Var instanceof zzin)) {
            return ha4Var;
        }
        return ha4Var instanceof Serializable ? new zzin(ha4Var) : new ma4(ha4Var);
    }

    public static ha4 b(Object obj) {
        return new zziq(obj);
    }
}
