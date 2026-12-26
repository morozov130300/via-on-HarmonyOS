package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.measurement.internal.zzas;
import com.google.android.gms.measurement.internal.zzau;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gu3 implements Parcelable.Creator {
    public static void a(zzau zzauVar, Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.o(parcel, 2, zzauVar.c, false);
        sj2.n(parcel, 3, zzauVar.e, i, false);
        sj2.o(parcel, 4, zzauVar.m, false);
        sj2.l(parcel, 5, zzauVar.n);
        sj2.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = SafeParcelReader.u(parcel);
        long jQ = 0;
        String strD = null;
        zzas zzasVar = null;
        String strD2 = null;
        while (parcel.dataPosition() < iU) {
            int iN = SafeParcelReader.n(parcel);
            int iH = SafeParcelReader.h(iN);
            if (iH == 2) {
                strD = SafeParcelReader.d(parcel, iN);
            } else if (iH == 3) {
                zzasVar = (zzas) SafeParcelReader.c(parcel, iN, zzas.CREATOR);
            } else if (iH == 4) {
                strD2 = SafeParcelReader.d(parcel, iN);
            } else if (iH != 5) {
                SafeParcelReader.t(parcel, iN);
            } else {
                jQ = SafeParcelReader.q(parcel, iN);
            }
        }
        SafeParcelReader.g(parcel, iU);
        return new zzau(strD, zzasVar, strD2, jQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzau[i];
    }
}
