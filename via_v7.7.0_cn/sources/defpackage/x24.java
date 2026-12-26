package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzas;
import com.google.android.gms.measurement.internal.zzau;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class x24 {
    public final String a;
    public final String b;
    public final long c;
    public final Bundle d;

    public x24(String str, String str2, Bundle bundle, long j) {
        this.a = str;
        this.b = str2;
        this.d = bundle;
        this.c = j;
    }

    public static x24 b(zzau zzauVar) {
        return new x24(zzauVar.c, zzauVar.m, zzauVar.e.g(), zzauVar.n);
    }

    public final zzau a() {
        return new zzau(this.a, new zzas(new Bundle(this.d)), this.b, this.c);
    }

    public final String toString() {
        return "origin=" + this.b + ",name=" + this.a + ",params=" + this.d.toString();
    }
}
