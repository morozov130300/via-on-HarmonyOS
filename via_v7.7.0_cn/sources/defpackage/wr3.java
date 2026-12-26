package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class wr3 extends gx3 {
    public final int d;
    public final Bundle e;
    public final /* synthetic */ qb f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr3(qb qbVar, int i, Bundle bundle) {
        super(qbVar, Boolean.TRUE);
        this.f = qbVar;
        this.d = i;
        this.e = bundle;
    }

    @Override // defpackage.gx3
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        if (this.d != 0) {
            this.f.V(1, null);
            Bundle bundle = this.e;
            f(new ConnectionResult(this.d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (g()) {
                return;
            }
            this.f.V(1, null);
            f(new ConnectionResult(8, null));
        }
    }

    public abstract void f(ConnectionResult connectionResult);

    public abstract boolean g();

    @Override // defpackage.gx3
    public final void b() {
    }
}
