package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class uu3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = SafeParcelReader.u(parcel);
        int iP = 0;
        PendingIntent pendingIntent = null;
        String strD = null;
        int iP2 = 0;
        while (parcel.dataPosition() < iU) {
            int iN = SafeParcelReader.n(parcel);
            int iH = SafeParcelReader.h(iN);
            if (iH == 1) {
                iP = SafeParcelReader.p(parcel, iN);
            } else if (iH == 2) {
                iP2 = SafeParcelReader.p(parcel, iN);
            } else if (iH == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.c(parcel, iN, PendingIntent.CREATOR);
            } else if (iH != 4) {
                SafeParcelReader.t(parcel, iN);
            } else {
                strD = SafeParcelReader.d(parcel, iN);
            }
        }
        SafeParcelReader.g(parcel, iU);
        return new ConnectionResult(iP, iP2, pendingIntent, strD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ConnectionResult[i];
    }
}
