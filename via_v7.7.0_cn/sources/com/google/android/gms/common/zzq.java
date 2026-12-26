package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gn4;
import defpackage.nl4;
import defpackage.qz3;
import defpackage.sj2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new nl4();
    public final boolean c;
    public final String e;
    public final int m;
    public final int n;

    public zzq(boolean z, String str, int i, int i2) {
        this.c = z;
        this.e = str;
        this.m = gn4.a(i) - 1;
        this.n = qz3.a(i2) - 1;
    }

    public final String c() {
        return this.e;
    }

    public final boolean f() {
        return this.c;
    }

    public final int g() {
        return qz3.a(this.n);
    }

    public final int h() {
        return gn4.a(this.m);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.c(parcel, 1, this.c);
        sj2.o(parcel, 2, this.e, false);
        sj2.j(parcel, 3, this.m);
        sj2.j(parcel, 4, this.n);
        sj2.b(parcel, iA);
    }
}
