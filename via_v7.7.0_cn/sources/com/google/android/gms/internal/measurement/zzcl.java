package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ny3;
import defpackage.sj2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zzcl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcl> CREATOR = new ny3();
    public final long c;
    public final long e;
    public final boolean m;
    public final String n;
    public final String o;
    public final String p;
    public final Bundle q;
    public final String r;

    public zzcl(long j, long j2, boolean z, String str, String str2, String str3, Bundle bundle, String str4) {
        this.c = j;
        this.e = j2;
        this.m = z;
        this.n = str;
        this.o = str2;
        this.p = str3;
        this.q = bundle;
        this.r = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.l(parcel, 1, this.c);
        sj2.l(parcel, 2, this.e);
        sj2.c(parcel, 3, this.m);
        sj2.o(parcel, 4, this.n, false);
        sj2.o(parcel, 5, this.o, false);
        sj2.o(parcel, 6, this.p, false);
        sj2.e(parcel, 7, this.q, false);
        sj2.o(parcel, 8, this.r, false);
        sj2.b(parcel, iA);
    }
}
