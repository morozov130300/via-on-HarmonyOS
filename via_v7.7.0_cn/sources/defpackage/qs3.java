package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.zzo;
import com.google.android.gms.common.zzq;
import com.google.android.gms.common.zzs;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qs3 extends bs3 implements ys3 {
    public qs3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // defpackage.ys3
    public final zzq H(zzo zzoVar) {
        Parcel parcelX = X();
        jx3.d(parcelX, zzoVar);
        Parcel parcelW = W(8, parcelX);
        zzq zzqVar = (zzq) jx3.a(parcelW, zzq.CREATOR);
        parcelW.recycle();
        return zzqVar;
    }

    @Override // defpackage.ys3
    public final boolean f() {
        Parcel parcelW = W(7, X());
        boolean zF = jx3.f(parcelW);
        parcelW.recycle();
        return zF;
    }

    @Override // defpackage.ys3
    public final boolean p(zzs zzsVar, ff1 ff1Var) {
        Parcel parcelX = X();
        jx3.d(parcelX, zzsVar);
        jx3.e(parcelX, ff1Var);
        Parcel parcelW = W(5, parcelX);
        boolean zF = jx3.f(parcelW);
        parcelW.recycle();
        return zF;
    }

    @Override // defpackage.ys3
    public final zzq z(zzo zzoVar) {
        Parcel parcelX = X();
        jx3.d(parcelX, zzoVar);
        Parcel parcelW = W(6, parcelX);
        zzq zzqVar = (zzq) jx3.a(parcelW, zzq.CREATOR);
        parcelW.recycle();
        return zzqVar;
    }
}
