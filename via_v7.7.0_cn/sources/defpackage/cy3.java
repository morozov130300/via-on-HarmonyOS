package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class cy3 extends cw3 implements gy3 {
    public cy3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // defpackage.gy3
    public final int c() {
        Parcel parcelX = X(2, W());
        int i = parcelX.readInt();
        parcelX.recycle();
        return i;
    }

    @Override // defpackage.gy3
    public final void e(String str, String str2, Bundle bundle, long j) {
        Parcel parcelW = W();
        parcelW.writeString(str);
        parcelW.writeString(str2);
        gw3.d(parcelW, bundle);
        parcelW.writeLong(j);
        Y(1, parcelW);
    }
}
