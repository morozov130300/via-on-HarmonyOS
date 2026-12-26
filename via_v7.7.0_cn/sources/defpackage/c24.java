package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzau;
import com.google.android.gms.measurement.internal.zzlk;
import com.google.android.gms.measurement.internal.zzq;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class c24 extends cw3 implements f24 {
    public c24(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // defpackage.f24
    public final void C(zzq zzqVar) {
        Parcel parcelW = W();
        gw3.d(parcelW, zzqVar);
        Y(4, parcelW);
    }

    @Override // defpackage.f24
    public final List D(String str, String str2, zzq zzqVar) {
        Parcel parcelW = W();
        parcelW.writeString(str);
        parcelW.writeString(str2);
        gw3.d(parcelW, zzqVar);
        Parcel parcelX = X(16, parcelW);
        ArrayList arrayListCreateTypedArrayList = parcelX.createTypedArrayList(zzac.CREATOR);
        parcelX.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.f24
    public final void G(long j, String str, String str2, String str3) {
        Parcel parcelW = W();
        parcelW.writeLong(j);
        parcelW.writeString(str);
        parcelW.writeString(str2);
        parcelW.writeString(str3);
        Y(10, parcelW);
    }

    @Override // defpackage.f24
    public final void L(zzq zzqVar) {
        Parcel parcelW = W();
        gw3.d(parcelW, zzqVar);
        Y(20, parcelW);
    }

    @Override // defpackage.f24
    public final List M(String str, String str2, boolean z, zzq zzqVar) {
        Parcel parcelW = W();
        parcelW.writeString(str);
        parcelW.writeString(str2);
        ClassLoader classLoader = gw3.a;
        parcelW.writeInt(z ? 1 : 0);
        gw3.d(parcelW, zzqVar);
        Parcel parcelX = X(14, parcelW);
        ArrayList arrayListCreateTypedArrayList = parcelX.createTypedArrayList(zzlk.CREATOR);
        parcelX.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.f24
    public final void O(zzq zzqVar) {
        Parcel parcelW = W();
        gw3.d(parcelW, zzqVar);
        Y(18, parcelW);
    }

    @Override // defpackage.f24
    public final void P(zzac zzacVar, zzq zzqVar) {
        Parcel parcelW = W();
        gw3.d(parcelW, zzacVar);
        gw3.d(parcelW, zzqVar);
        Y(12, parcelW);
    }

    @Override // defpackage.f24
    public final byte[] S(zzau zzauVar, String str) {
        Parcel parcelW = W();
        gw3.d(parcelW, zzauVar);
        parcelW.writeString(str);
        Parcel parcelX = X(9, parcelW);
        byte[] bArrCreateByteArray = parcelX.createByteArray();
        parcelX.recycle();
        return bArrCreateByteArray;
    }

    @Override // defpackage.f24
    public final void T(zzlk zzlkVar, zzq zzqVar) {
        Parcel parcelW = W();
        gw3.d(parcelW, zzlkVar);
        gw3.d(parcelW, zzqVar);
        Y(2, parcelW);
    }

    @Override // defpackage.f24
    public final void g(zzq zzqVar) {
        Parcel parcelW = W();
        gw3.d(parcelW, zzqVar);
        Y(6, parcelW);
    }

    @Override // defpackage.f24
    public final void i(Bundle bundle, zzq zzqVar) {
        Parcel parcelW = W();
        gw3.d(parcelW, bundle);
        gw3.d(parcelW, zzqVar);
        Y(19, parcelW);
    }

    @Override // defpackage.f24
    public final List j(String str, String str2, String str3, boolean z) {
        Parcel parcelW = W();
        parcelW.writeString(null);
        parcelW.writeString(str2);
        parcelW.writeString(str3);
        ClassLoader classLoader = gw3.a;
        parcelW.writeInt(z ? 1 : 0);
        Parcel parcelX = X(15, parcelW);
        ArrayList arrayListCreateTypedArrayList = parcelX.createTypedArrayList(zzlk.CREATOR);
        parcelX.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.f24
    public final String o(zzq zzqVar) {
        Parcel parcelW = W();
        gw3.d(parcelW, zzqVar);
        Parcel parcelX = X(11, parcelW);
        String string = parcelX.readString();
        parcelX.recycle();
        return string;
    }

    @Override // defpackage.f24
    public final void q(zzau zzauVar, zzq zzqVar) {
        Parcel parcelW = W();
        gw3.d(parcelW, zzauVar);
        gw3.d(parcelW, zzqVar);
        Y(1, parcelW);
    }

    @Override // defpackage.f24
    public final List r(String str, String str2, String str3) {
        Parcel parcelW = W();
        parcelW.writeString(null);
        parcelW.writeString(str2);
        parcelW.writeString(str3);
        Parcel parcelX = X(17, parcelW);
        ArrayList arrayListCreateTypedArrayList = parcelX.createTypedArrayList(zzac.CREATOR);
        parcelX.recycle();
        return arrayListCreateTypedArrayList;
    }
}
