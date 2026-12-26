package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zm4 extends bs3 implements kn4 {
    public zm4(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // defpackage.kn4
    public final int b() {
        Parcel parcelW = W(2, X());
        int i = parcelW.readInt();
        parcelW.recycle();
        return i;
    }

    @Override // defpackage.kn4
    public final ff1 c() {
        Parcel parcelW = W(1, X());
        ff1 ff1VarX = ff1.a.X(parcelW.readStrongBinder());
        parcelW.recycle();
        return ff1VarX;
    }
}
