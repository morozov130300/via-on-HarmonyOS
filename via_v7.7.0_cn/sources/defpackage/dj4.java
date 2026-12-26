package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.zzo;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class dj4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = SafeParcelReader.u(parcel);
        String strD = null;
        IBinder iBinderO = null;
        boolean zI = false;
        boolean zI2 = false;
        boolean zI3 = false;
        while (parcel.dataPosition() < iU) {
            int iN = SafeParcelReader.n(parcel);
            int iH = SafeParcelReader.h(iN);
            if (iH == 1) {
                strD = SafeParcelReader.d(parcel, iN);
            } else if (iH == 2) {
                zI = SafeParcelReader.i(parcel, iN);
            } else if (iH == 3) {
                zI2 = SafeParcelReader.i(parcel, iN);
            } else if (iH == 4) {
                iBinderO = SafeParcelReader.o(parcel, iN);
            } else if (iH != 5) {
                SafeParcelReader.t(parcel, iN);
            } else {
                zI3 = SafeParcelReader.i(parcel, iN);
            }
        }
        SafeParcelReader.g(parcel, iU);
        return new zzo(strD, zI, zI2, iBinderO, zI3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzo[i];
    }
}
