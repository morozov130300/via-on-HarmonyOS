package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wx3 extends cw3 implements ay3 {
    public wx3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // defpackage.ay3
    public final void v(Bundle bundle) {
        Parcel parcelW = W();
        gw3.d(parcelW, bundle);
        Y(1, parcelW);
    }
}
