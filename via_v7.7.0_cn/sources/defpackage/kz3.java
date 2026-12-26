package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class kz3 extends as3 implements j34 {
    public kz3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // defpackage.j34
    public final String b() {
        Parcel parcelX = X(1, W());
        String string = parcelX.readString();
        parcelX.recycle();
        return string;
    }

    @Override // defpackage.j34
    public final boolean n(boolean z) {
        Parcel parcelW = W();
        ix3.a(parcelW, true);
        Parcel parcelX = X(2, parcelW);
        boolean zB = ix3.b(parcelX);
        parcelX.recycle();
        return zB;
    }
}
