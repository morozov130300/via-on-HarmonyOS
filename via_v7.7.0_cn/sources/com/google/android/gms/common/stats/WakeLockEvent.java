package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.sj2;
import defpackage.xr3;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new xr3();
    public final int c;
    public final long e;
    public int m;
    public final String n;
    public final String o;
    public final String p;
    public final int q;
    public final List r;
    public final String s;
    public final long t;
    public int u;
    public final String v;
    public final float w;
    public final long x;
    public final boolean y;
    public long z = -1;

    public WakeLockEvent(int i, long j, int i2, String str, int i3, List list, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5, boolean z) {
        this.c = i;
        this.e = j;
        this.m = i2;
        this.n = str;
        this.o = str3;
        this.p = str5;
        this.q = i3;
        this.r = list;
        this.s = str2;
        this.t = j2;
        this.u = i4;
        this.v = str4;
        this.w = f;
        this.x = j3;
        this.y = z;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int c() {
        return this.m;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long f() {
        return this.z;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long g() {
        return this.e;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String h() {
        List list = this.r;
        String str = this.n;
        int i = this.q;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        int i2 = this.u;
        String str2 = this.o;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.v;
        if (str3 == null) {
            str3 = "";
        }
        float f = this.w;
        String str4 = this.p;
        return "\t" + str + "\t" + i + "\t" + strJoin + "\t" + i2 + "\t" + str2 + "\t" + str3 + "\t" + f + "\t" + (str4 != null ? str4 : "") + "\t" + this.y;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.j(parcel, 1, this.c);
        sj2.l(parcel, 2, this.e);
        sj2.o(parcel, 4, this.n, false);
        sj2.j(parcel, 5, this.q);
        sj2.p(parcel, 6, this.r, false);
        sj2.l(parcel, 8, this.t);
        sj2.o(parcel, 10, this.o, false);
        sj2.j(parcel, 11, this.m);
        sj2.o(parcel, 12, this.s, false);
        sj2.o(parcel, 13, this.v, false);
        sj2.j(parcel, 14, this.u);
        sj2.g(parcel, 15, this.w);
        sj2.l(parcel, 16, this.x);
        sj2.o(parcel, 17, this.p, false);
        sj2.c(parcel, 18, this.y);
        sj2.b(parcel, iA);
    }
}
