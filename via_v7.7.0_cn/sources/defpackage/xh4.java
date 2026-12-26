package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xh4 implements q74 {
    public final gy3 a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public xh4(AppMeasurementDynamiteService appMeasurementDynamiteService, gy3 gy3Var) {
        this.b = appMeasurementDynamiteService;
        this.a = gy3Var;
    }

    @Override // defpackage.q74
    public final void a(String str, String str2, Bundle bundle, long j) {
        try {
            this.a.e(str, str2, bundle, j);
        } catch (RemoteException e) {
            p54 p54Var = this.b.d;
            if (p54Var != null) {
                p54Var.d().w().b("Event interceptor threw exception", e);
            }
        }
    }
}
