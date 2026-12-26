package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.measurement.internal.zzlk;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class of4 implements Parcelable.Creator {
    public static void a(zzlk zzlkVar, Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.j(parcel, 1, zzlkVar.c);
        sj2.o(parcel, 2, zzlkVar.e, false);
        sj2.l(parcel, 3, zzlkVar.m);
        sj2.m(parcel, 4, zzlkVar.n, false);
        sj2.h(parcel, 5, null, false);
        sj2.o(parcel, 6, zzlkVar.o, false);
        sj2.o(parcel, 7, zzlkVar.p, false);
        sj2.f(parcel, 8, zzlkVar.q, false);
        sj2.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = SafeParcelReader.u(parcel);
        String strD = null;
        Long lR = null;
        Float fM = null;
        String strD2 = null;
        String strD3 = null;
        Double dK = null;
        long jQ = 0;
        int iP = 0;
        while (parcel.dataPosition() < iU) {
            int iN = SafeParcelReader.n(parcel);
            switch (SafeParcelReader.h(iN)) {
                case 1:
                    iP = SafeParcelReader.p(parcel, iN);
                    break;
                case 2:
                    strD = SafeParcelReader.d(parcel, iN);
                    break;
                case 3:
                    jQ = SafeParcelReader.q(parcel, iN);
                    break;
                case 4:
                    lR = SafeParcelReader.r(parcel, iN);
                    break;
                case 5:
                    fM = SafeParcelReader.m(parcel, iN);
                    break;
                case 6:
                    strD2 = SafeParcelReader.d(parcel, iN);
                    break;
                case 7:
                    strD3 = SafeParcelReader.d(parcel, iN);
                    break;
                case 8:
                    dK = SafeParcelReader.k(parcel, iN);
                    break;
                default:
                    SafeParcelReader.t(parcel, iN);
                    break;
            }
        }
        SafeParcelReader.g(parcel, iU);
        return new zzlk(iP, strD, jQ, lR, fM, strD2, strD3, dK);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzlk[i];
    }
}
