package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
final class zzny extends IllegalArgumentException {
    public zzny(int i, int i2) {
        super("Unpaired surrogate at index " + i + " of " + i2);
    }
}
