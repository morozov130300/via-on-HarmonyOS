package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class iw3 extends cw3 implements mw3 {
    public iw3(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // defpackage.mw3
    public final Bundle x(Bundle bundle) {
        Parcel parcelW = W();
        gw3.d(parcelW, bundle);
        Parcel parcelX = X(1, parcelW);
        Bundle bundle2 = (Bundle) gw3.a(parcelX, Bundle.CREATOR);
        parcelX.recycle();
        return bundle2;
    }
}
