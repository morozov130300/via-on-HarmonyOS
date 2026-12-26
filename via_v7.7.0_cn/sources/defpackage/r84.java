package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzau;
import com.google.android.gms.measurement.internal.zzlk;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class r84 implements Runnable {
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ da4 e;

    public r84(da4 da4Var, Bundle bundle) {
        this.e = da4Var;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        da4 da4Var = this.e;
        Bundle bundle = this.c;
        da4Var.h();
        da4Var.i();
        c82.h(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        c82.d(string);
        c82.d(string2);
        c82.h(bundle.get("value"));
        if (!da4Var.a.o()) {
            da4Var.a.d().v().a("Conditional property not set since app measurement is disabled");
            return;
        }
        zzlk zzlkVar = new zzlk(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            zzau zzauVarY0 = da4Var.a.N().y0(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            da4Var.a.L().s(new zzac(bundle.getString("app_id"), string2, zzlkVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), da4Var.a.N().y0(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), zzauVarY0, bundle.getLong("time_to_live"), da4Var.a.N().y0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
