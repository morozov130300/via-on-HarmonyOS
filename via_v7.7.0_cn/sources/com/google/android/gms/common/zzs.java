package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dn4;
import defpackage.ew1;
import defpackage.fb4;
import defpackage.ff1;
import defpackage.mm4;
import defpackage.sj2;
import defpackage.zc4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new mm4();
    public final String c;
    public final fb4 e;
    public final boolean m;
    public final boolean n;

    public zzs(String str, IBinder iBinder, boolean z, boolean z2) {
        this.c = str;
        zc4 zc4Var = null;
        if (iBinder != null) {
            try {
                ff1 ff1VarC = dn4.X(iBinder).c();
                byte[] bArr = ff1VarC == null ? null : (byte[]) ew1.Y(ff1VarC);
                if (bArr != null) {
                    zc4Var = new zc4(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.e = zc4Var;
        this.m = z;
        this.n = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.o(parcel, 1, this.c, false);
        fb4 fb4Var = this.e;
        if (fb4Var == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            fb4Var = null;
        }
        sj2.i(parcel, 2, fb4Var, false);
        sj2.c(parcel, 3, this.m);
        sj2.c(parcel, 4, this.n);
        sj2.b(parcel, iA);
    }

    public zzs(String str, fb4 fb4Var, boolean z, boolean z2) {
        this.c = str;
        this.e = fb4Var;
        this.m = z;
        this.n = z2;
    }
}
