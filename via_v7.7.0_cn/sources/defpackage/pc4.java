package defpackage;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pc4 implements Runnable {
    public final /* synthetic */ rc4 c;

    public pc4(rc4 rc4Var) {
        this.c = rc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tc4 tc4Var = this.c.c;
        Context contextC = tc4Var.a.c();
        this.c.c.a.b();
        tc4.M(tc4Var, new ComponentName(contextC, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
