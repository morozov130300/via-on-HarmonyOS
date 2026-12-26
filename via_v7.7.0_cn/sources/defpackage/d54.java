package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class d54 extends wr3 {
    public final /* synthetic */ qb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d54(qb qbVar, int i, Bundle bundle) {
        super(qbVar, i, null);
        this.g = qbVar;
    }

    @Override // defpackage.wr3
    public final void f(ConnectionResult connectionResult) {
        if (this.g.f() && qb.U(this.g)) {
            qb.Q(this.g, 16);
        } else {
            this.g.p.a(connectionResult);
            this.g.y(connectionResult);
        }
    }

    @Override // defpackage.wr3
    public final boolean g() {
        this.g.p.a(ConnectionResult.o);
        return true;
    }
}
