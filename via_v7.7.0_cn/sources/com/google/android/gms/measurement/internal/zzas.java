package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.au3;
import defpackage.du3;
import defpackage.sj2;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zzas extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzas> CREATOR = new du3();
    public final Bundle c;

    public zzas(Bundle bundle) {
        this.c = bundle;
    }

    public final int c() {
        return this.c.size();
    }

    public final Bundle g() {
        return new Bundle(this.c);
    }

    public final Double h(String str) {
        return Double.valueOf(this.c.getDouble("value"));
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new au3(this);
    }

    public final Long k(String str) {
        return Long.valueOf(this.c.getLong("value"));
    }

    public final Object n(String str) {
        return this.c.get(str);
    }

    public final String o(String str) {
        return this.c.getString(str);
    }

    public final String toString() {
        return this.c.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.e(parcel, 2, g(), false);
        sj2.b(parcel, iA);
    }
}
