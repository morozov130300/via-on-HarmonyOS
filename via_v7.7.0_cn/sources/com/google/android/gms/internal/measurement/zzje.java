package com.google.android.gms.internal.measurement;

import defpackage.ca4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
final class zzje extends zzja {
    static final zzja zza = new zzje(new Object[0], 0);
    public final transient int m;
    final transient Object[] zzb;

    public zzje(Object[] objArr, int i) {
        this.zzb = objArr;
        this.m = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ca4.a(i, this.m, "index");
        Object obj = this.zzb[i];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }

    @Override // com.google.android.gms.internal.measurement.zzja, com.google.android.gms.internal.measurement.zziw
    public final int zza(Object[] objArr, int i) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.m);
        return this.m;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzb() {
        return this.m;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final Object[] zze() {
        return this.zzb;
    }
}
