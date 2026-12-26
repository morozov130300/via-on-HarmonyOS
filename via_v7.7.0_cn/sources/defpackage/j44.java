package defpackage;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class j44 {
    public final i44 a;

    public j44(i44 i44Var) {
        c82.h(i44Var);
        this.a = i44Var;
    }

    public final void a(Context context, Intent intent) {
        p54 p54VarH = p54.H(context, null, null);
        w24 w24VarD = p54VarH.d();
        if (intent == null) {
            w24VarD.w().a("Receiver called with null intent");
            return;
        }
        p54VarH.b();
        String action = intent.getAction();
        w24VarD.v().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                w24VarD.w().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            w24VarD.v().a("Starting wakeful intent.");
            this.a.a(context, className);
        }
    }
}
