package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.c82;
import defpackage.gu3;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zzau extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzau> CREATOR = new gu3();
    public final String c;
    public final zzas e;
    public final String m;
    public final long n;

    public zzau(zzau zzauVar, long j) {
        c82.h(zzauVar);
        this.c = zzauVar.c;
        this.e = zzauVar.e;
        this.m = zzauVar.m;
        this.n = j;
    }

    public final String toString() {
        return "origin=" + this.m + ",name=" + this.c + ",params=" + String.valueOf(this.e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        gu3.a(this, parcel, i);
    }

    public zzau(String str, zzas zzasVar, String str2, long j) {
        this.c = str;
        this.e = zzasVar;
        this.m = str2;
        this.n = j;
    }
}
