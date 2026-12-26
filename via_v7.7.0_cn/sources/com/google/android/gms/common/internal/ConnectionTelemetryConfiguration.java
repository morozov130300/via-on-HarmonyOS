package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.re4;
import defpackage.sj2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new re4();
    public final RootTelemetryConfiguration c;
    public final boolean e;
    public final boolean m;
    public final int[] n;
    public final int o;
    public final int[] p;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.c = rootTelemetryConfiguration;
        this.e = z;
        this.m = z2;
        this.n = iArr;
        this.o = i;
        this.p = iArr2;
    }

    public int c() {
        return this.o;
    }

    public int[] f() {
        return this.n;
    }

    public int[] g() {
        return this.p;
    }

    public boolean h() {
        return this.e;
    }

    public boolean k() {
        return this.m;
    }

    public final RootTelemetryConfiguration n() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.n(parcel, 1, this.c, i, false);
        sj2.c(parcel, 2, h());
        sj2.c(parcel, 3, k());
        sj2.k(parcel, 4, f(), false);
        sj2.j(parcel, 5, c());
        sj2.k(parcel, 6, g(), false);
        sj2.b(parcel, iA);
    }
}
