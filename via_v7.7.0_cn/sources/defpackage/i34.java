package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i34 extends wr3 {
    public final IBinder g;
    public final /* synthetic */ qb h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i34(qb qbVar, int i, IBinder iBinder, Bundle bundle) {
        super(qbVar, i, bundle);
        this.h = qbVar;
        this.g = iBinder;
    }

    @Override // defpackage.wr3
    public final void f(ConnectionResult connectionResult) {
        if (this.h.v != null) {
            this.h.v.b(connectionResult);
        }
        this.h.y(connectionResult);
    }

    @Override // defpackage.wr3
    public final boolean g() {
        try {
            IBinder iBinder = this.g;
            c82.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            boolean zEquals = this.h.r().equals(interfaceDescriptor);
            qb qbVar = this.h;
            if (!zEquals) {
                Log.w("GmsClient", "service descriptor mismatch: " + qbVar.r() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceD = qbVar.d(this.g);
            if (iInterfaceD == null || !(qb.T(this.h, 2, 4, iInterfaceD) || qb.T(this.h, 3, 4, iInterfaceD))) {
                return false;
            }
            this.h.z = null;
            Bundle bundleJ = this.h.j();
            qb qbVar2 = this.h;
            if (qbVar2.u == null) {
                return true;
            }
            qbVar2.u.c(bundleJ);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
