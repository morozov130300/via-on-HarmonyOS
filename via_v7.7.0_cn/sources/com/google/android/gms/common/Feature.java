package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.fw1;
import defpackage.fx3;
import defpackage.sj2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new fx3();
    public final String c;
    public final int e;
    public final long m;

    public Feature(String str, int i, long j) {
        this.c = str;
        this.e = i;
        this.m = j;
    }

    public String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (((c() != null && c().equals(feature.c())) || (c() == null && feature.c() == null)) && f() == feature.f()) {
                return true;
            }
        }
        return false;
    }

    public long f() {
        long j = this.m;
        return j == -1 ? this.e : j;
    }

    public final int hashCode() {
        return fw1.b(c(), Long.valueOf(f()));
    }

    public final String toString() {
        fw1.a aVarC = fw1.c(this);
        aVarC.a("name", c());
        aVarC.a("version", Long.valueOf(f()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.o(parcel, 1, c(), false);
        sj2.j(parcel, 2, this.e);
        sj2.l(parcel, 3, f());
        sj2.b(parcel, iA);
    }
}
