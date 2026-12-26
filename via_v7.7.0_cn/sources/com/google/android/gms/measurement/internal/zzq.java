package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.c82;
import defpackage.ll4;
import defpackage.sj2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new ll4();
    public final String A;
    public final Boolean B;
    public final long C;
    public final List D;
    public final String E;
    public final String F;
    public final String G;
    public final String H;
    public final boolean I;
    public final long J;
    public final String c;
    public final String e;
    public final String m;
    public final String n;
    public final long o;
    public final long p;
    public final String q;
    public final boolean r;
    public final boolean s;
    public final long t;
    public final String u;
    public final long v;
    public final long w;
    public final int x;
    public final boolean y;
    public final boolean z;

    public zzq(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List list, String str8, String str9, String str10, String str11, boolean z5, long j7) {
        c82.d(str);
        this.c = str;
        this.e = true == TextUtils.isEmpty(str2) ? null : str2;
        this.m = str3;
        this.t = j;
        this.n = str4;
        this.o = j2;
        this.p = j3;
        this.q = str5;
        this.r = z;
        this.s = z2;
        this.u = str6;
        this.v = 0L;
        this.w = j5;
        this.x = i;
        this.y = z3;
        this.z = z4;
        this.A = str7;
        this.B = bool;
        this.C = j6;
        this.D = list;
        this.E = null;
        this.F = str9;
        this.G = str10;
        this.H = str11;
        this.I = z5;
        this.J = j7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.o(parcel, 2, this.c, false);
        sj2.o(parcel, 3, this.e, false);
        sj2.o(parcel, 4, this.m, false);
        sj2.o(parcel, 5, this.n, false);
        sj2.l(parcel, 6, this.o);
        sj2.l(parcel, 7, this.p);
        sj2.o(parcel, 8, this.q, false);
        sj2.c(parcel, 9, this.r);
        sj2.c(parcel, 10, this.s);
        sj2.l(parcel, 11, this.t);
        sj2.o(parcel, 12, this.u, false);
        sj2.l(parcel, 13, this.v);
        sj2.l(parcel, 14, this.w);
        sj2.j(parcel, 15, this.x);
        sj2.c(parcel, 16, this.y);
        sj2.c(parcel, 18, this.z);
        sj2.o(parcel, 19, this.A, false);
        sj2.d(parcel, 21, this.B, false);
        sj2.l(parcel, 22, this.C);
        sj2.p(parcel, 23, this.D, false);
        sj2.o(parcel, 24, this.E, false);
        sj2.o(parcel, 25, this.F, false);
        sj2.o(parcel, 26, this.G, false);
        sj2.o(parcel, 27, this.H, false);
        sj2.c(parcel, 28, this.I);
        sj2.l(parcel, 29, this.J);
        sj2.b(parcel, iA);
    }

    public zzq(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List list, String str8, String str9, String str10, String str11, boolean z5, long j7) {
        this.c = str;
        this.e = str2;
        this.m = str3;
        this.t = j3;
        this.n = str4;
        this.o = j;
        this.p = j2;
        this.q = str5;
        this.r = z;
        this.s = z2;
        this.u = str6;
        this.v = j4;
        this.w = j5;
        this.x = i;
        this.y = z3;
        this.z = z4;
        this.A = str7;
        this.B = bool;
        this.C = j6;
        this.D = list;
        this.E = str8;
        this.F = str9;
        this.G = str10;
        this.H = str11;
        this.I = z5;
        this.J = j7;
    }
}
