package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.c82;
import defpackage.os3;
import defpackage.sj2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zzac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzac> CREATOR = new os3();
    public String c;
    public String e;
    public zzlk m;
    public long n;
    public boolean o;
    public String p;
    public final zzau q;
    public long r;
    public zzau s;
    public final long t;
    public final zzau u;

    public zzac(zzac zzacVar) {
        c82.h(zzacVar);
        this.c = zzacVar.c;
        this.e = zzacVar.e;
        this.m = zzacVar.m;
        this.n = zzacVar.n;
        this.o = zzacVar.o;
        this.p = zzacVar.p;
        this.q = zzacVar.q;
        this.r = zzacVar.r;
        this.s = zzacVar.s;
        this.t = zzacVar.t;
        this.u = zzacVar.u;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = sj2.a(parcel);
        sj2.o(parcel, 2, this.c, false);
        sj2.o(parcel, 3, this.e, false);
        sj2.n(parcel, 4, this.m, i, false);
        sj2.l(parcel, 5, this.n);
        sj2.c(parcel, 6, this.o);
        sj2.o(parcel, 7, this.p, false);
        sj2.n(parcel, 8, this.q, i, false);
        sj2.l(parcel, 9, this.r);
        sj2.n(parcel, 10, this.s, i, false);
        sj2.l(parcel, 11, this.t);
        sj2.n(parcel, 12, this.u, i, false);
        sj2.b(parcel, iA);
    }

    public zzac(String str, String str2, zzlk zzlkVar, long j, boolean z, String str3, zzau zzauVar, long j2, zzau zzauVar2, long j3, zzau zzauVar3) {
        this.c = str;
        this.e = str2;
        this.m = zzlkVar;
        this.n = j;
        this.o = z;
        this.p = str3;
        this.q = zzauVar;
        this.r = j2;
        this.s = zzauVar2;
        this.t = j3;
        this.u = zzauVar3;
    }
}
