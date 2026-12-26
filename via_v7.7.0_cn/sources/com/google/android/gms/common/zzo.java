package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dj4;
import defpackage.ew1;
import defpackage.ff1;
import defpackage.sj2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new dj4();
    public final String c;
    public final boolean e;
    public final boolean m;
    public final Context n;
    public final boolean o;

    public zzo(String str, boolean z, boolean z2, IBinder iBinder, boolean z3) {
        this.c = str;
        this.e = z;
        this.m = z2;
        this.n = (Context) ew1.Y(ff1.a.X(iBinder));
        this.o = z3;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.IBinder, ff1] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.o(parcel, 1, this.c, false);
        sj2.c(parcel, 2, this.e);
        sj2.c(parcel, 3, this.m);
        sj2.i(parcel, 4, ew1.Z(this.n), false);
        sj2.c(parcel, 5, this.o);
        sj2.b(parcel, iA);
    }
}
