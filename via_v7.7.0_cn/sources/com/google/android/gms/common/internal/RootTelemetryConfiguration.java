package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.it3;
import defpackage.sj2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new it3();
    public final int c;
    public final boolean e;
    public final boolean m;
    public final int n;
    public final int o;

    public RootTelemetryConfiguration(int i, boolean z, boolean z2, int i2, int i3) {
        this.c = i;
        this.e = z;
        this.m = z2;
        this.n = i2;
        this.o = i3;
    }

    public int c() {
        return this.n;
    }

    public int f() {
        return this.o;
    }

    public boolean g() {
        return this.e;
    }

    public boolean h() {
        return this.m;
    }

    public int k() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.j(parcel, 1, k());
        sj2.c(parcel, 2, g());
        sj2.c(parcel, 3, h());
        sj2.j(parcel, 4, c());
        sj2.j(parcel, 5, f());
        sj2.b(parcel, iA);
    }
}
