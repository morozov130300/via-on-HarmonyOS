package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p24 extends qb {
    public p24(Context context, Looper looper, qb.a aVar, qb.b bVar) {
        super(context, looper, 93, aVar, bVar, null);
    }

    @Override // defpackage.qb
    public final /* synthetic */ IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof f24 ? (f24) iInterfaceQueryLocalInterface : new c24(iBinder);
    }

    @Override // defpackage.qb
    public final int n() {
        return 12451000;
    }

    @Override // defpackage.qb
    public final String r() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // defpackage.qb
    public final String s() {
        return "com.google.android.gms.measurement.START";
    }
}
