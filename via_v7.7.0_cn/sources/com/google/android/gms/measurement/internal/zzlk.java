package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.c82;
import defpackage.of4;
import defpackage.pf4;
import defpackage.py1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zzlk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzlk> CREATOR = new of4();
    public final int c;
    public final String e;
    public final long m;
    public final Long n;
    public final String o;
    public final String p;
    public final Double q;

    public zzlk(String str, long j, Object obj, String str2) {
        c82.d(str);
        this.c = 2;
        this.e = str;
        this.m = j;
        this.p = str2;
        if (obj == null) {
            this.n = null;
            this.q = null;
            this.o = null;
            return;
        }
        if (obj instanceof Long) {
            this.n = (Long) obj;
            this.q = null;
            this.o = null;
        } else if (obj instanceof String) {
            this.n = null;
            this.q = null;
            this.o = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                py1.a("User attribute given of un-supported type");
                throw null;
            }
            this.n = null;
            this.q = (Double) obj;
            this.o = null;
        }
    }

    public final Object c() {
        Long l = this.n;
        if (l != null) {
            return l;
        }
        Double d = this.q;
        if (d != null) {
            return d;
        }
        String str = this.o;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        of4.a(this, parcel, i);
    }

    public zzlk(pf4 pf4Var) {
        this(pf4Var.c, pf4Var.d, pf4Var.e, pf4Var.b);
    }

    public zzlk(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.c = i;
        this.e = str;
        this.m = j;
        this.n = l;
        if (i == 1) {
            this.q = f != null ? Double.valueOf(f.doubleValue()) : null;
        } else {
            this.q = d;
        }
        this.o = str2;
        this.p = str3;
    }
}
