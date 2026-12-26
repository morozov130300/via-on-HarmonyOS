package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzlk;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class t84 implements Runnable {
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ da4 e;

    public t84(da4 da4Var, Bundle bundle) {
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
        String strD = c82.d(bundle.getString("name"));
        if (!da4Var.a.o()) {
            da4Var.a.d().v().a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            da4Var.a.L().s(new zzac(bundle.getString("app_id"), "", new zzlk(strD, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), da4Var.a.N().y0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
