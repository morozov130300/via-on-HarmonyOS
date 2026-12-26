package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.b00;
import defpackage.fw1;
import defpackage.sj2;
import defpackage.vu3;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements ReflectedParcelable {
    public final int c;
    public final int e;
    public final String m;
    public final PendingIntent n;
    public final ConnectionResult o;
    public static final Status p = new Status(-1);
    public static final Status q = new Status(0);
    public static final Status r = new Status(14);
    public static final Status s = new Status(8);
    public static final Status t = new Status(15);
    public static final Status u = new Status(16);
    public static final Status w = new Status(17);
    public static final Status v = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new vu3();

    public Status(int i, int i2, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.c = i;
        this.e = i2;
        this.m = str;
        this.n = pendingIntent;
        this.o = connectionResult;
    }

    public ConnectionResult c() {
        return this.o;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.c == status.c && this.e == status.e && fw1.a(this.m, status.m) && fw1.a(this.n, status.n) && fw1.a(this.o, status.o);
    }

    public int f() {
        return this.e;
    }

    public String g() {
        return this.m;
    }

    public final String h() {
        String str = this.m;
        return str != null ? str : b00.a(this.e);
    }

    public int hashCode() {
        return fw1.b(Integer.valueOf(this.c), Integer.valueOf(this.e), this.m, this.n, this.o);
    }

    public String toString() {
        fw1.a aVarC = fw1.c(this);
        aVarC.a("statusCode", h());
        aVarC.a("resolution", this.n);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.j(parcel, 1, f());
        sj2.o(parcel, 2, g(), false);
        sj2.n(parcel, 3, this.n, i, false);
        sj2.n(parcel, 4, c(), i, false);
        sj2.j(parcel, 1000, this.c);
        sj2.b(parcel, iA);
    }

    public Status(int i) {
        this(i, null);
    }

    public Status(int i, String str) {
        this(1, i, str, null, null);
    }
}
