package defpackage;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class eg4 implements Parcelable.Creator {
    public static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.j(parcel, 1, getServiceRequest.c);
        sj2.j(parcel, 2, getServiceRequest.e);
        sj2.j(parcel, 3, getServiceRequest.m);
        sj2.o(parcel, 4, getServiceRequest.n, false);
        sj2.i(parcel, 5, getServiceRequest.o, false);
        sj2.q(parcel, 6, getServiceRequest.p, i, false);
        sj2.e(parcel, 7, getServiceRequest.q, false);
        sj2.n(parcel, 8, getServiceRequest.r, i, false);
        sj2.q(parcel, 10, getServiceRequest.s, i, false);
        sj2.q(parcel, 11, getServiceRequest.t, i, false);
        sj2.c(parcel, 12, getServiceRequest.u);
        sj2.j(parcel, 13, getServiceRequest.v);
        sj2.c(parcel, 14, getServiceRequest.w);
        sj2.o(parcel, 15, getServiceRequest.c(), false);
        sj2.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = SafeParcelReader.u(parcel);
        Scope[] scopeArr = GetServiceRequest.y;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.z;
        Feature[] featureArr2 = featureArr;
        String strD = null;
        IBinder iBinderO = null;
        Account account = null;
        String strD2 = null;
        int iP = 0;
        int iP2 = 0;
        int iP3 = 0;
        boolean zI = false;
        int iP4 = 0;
        boolean zI2 = false;
        while (parcel.dataPosition() < iU) {
            int iN = SafeParcelReader.n(parcel);
            switch (SafeParcelReader.h(iN)) {
                case 1:
                    iP = SafeParcelReader.p(parcel, iN);
                    break;
                case 2:
                    iP2 = SafeParcelReader.p(parcel, iN);
                    break;
                case 3:
                    iP3 = SafeParcelReader.p(parcel, iN);
                    break;
                case 4:
                    strD = SafeParcelReader.d(parcel, iN);
                    break;
                case 5:
                    iBinderO = SafeParcelReader.o(parcel, iN);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.f(parcel, iN, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.a(parcel, iN);
                    break;
                case 8:
                    account = (Account) SafeParcelReader.c(parcel, iN, Account.CREATOR);
                    break;
                case 9:
                default:
                    SafeParcelReader.t(parcel, iN);
                    break;
                case 10:
                    featureArr = (Feature[]) SafeParcelReader.f(parcel, iN, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) SafeParcelReader.f(parcel, iN, Feature.CREATOR);
                    break;
                case 12:
                    zI = SafeParcelReader.i(parcel, iN);
                    break;
                case 13:
                    iP4 = SafeParcelReader.p(parcel, iN);
                    break;
                case 14:
                    zI2 = SafeParcelReader.i(parcel, iN);
                    break;
                case 15:
                    strD2 = SafeParcelReader.d(parcel, iN);
                    break;
            }
        }
        SafeParcelReader.g(parcel, iU);
        return new GetServiceRequest(iP, iP2, iP3, strD, iBinderO, scopeArr, bundle, account, featureArr, featureArr2, zI, iP4, zI2, strD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetServiceRequest[i];
    }
}
