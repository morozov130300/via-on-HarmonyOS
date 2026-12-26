package defpackage;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class c14 extends x04 {
    public final /* synthetic */ Bundle o;
    public final /* synthetic */ Activity p;
    public final /* synthetic */ x14 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c14(x14 x14Var, Bundle bundle, Activity activity) {
        super(x14Var.c, true);
        this.q = x14Var;
        this.o = bundle;
        this.p = activity;
    }

    @Override // defpackage.x04
    public final void a() {
        Bundle bundle;
        if (this.o != null) {
            bundle = new Bundle();
            if (this.o.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.o.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        ((ux3) c82.h(this.q.c.i)).onActivityCreated(ew1.Z(this.p), bundle, this.e);
    }
}
