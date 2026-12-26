package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.sj2;
import defpackage.vc4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new vc4();
    public Bundle c;
    public Feature[] e;
    public int m;
    public ConnectionTelemetryConfiguration n;

    public zzj(Bundle bundle, Feature[] featureArr, int i, ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.c = bundle;
        this.e = featureArr;
        this.m = i;
        this.n = connectionTelemetryConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.e(parcel, 1, this.c, false);
        sj2.q(parcel, 2, this.e, i, false);
        sj2.j(parcel, 3, this.m);
        sj2.n(parcel, 4, this.n, i, false);
        sj2.b(parcel, iA);
    }
}
