package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzau;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ye4 implements Runnable {
    public final /* synthetic */ String c;
    public final /* synthetic */ String e = "_err";
    public final /* synthetic */ Bundle m;
    public final /* synthetic */ ze4 n;

    public ye4(ze4 ze4Var, String str, String str2, Bundle bundle) {
        this.n = ze4Var;
        this.c = str;
        this.m = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.a.k((zzau) c82.h(this.n.a.h0().y0(this.c, this.e, this.m, "auto", this.n.a.a().a(), false, true)), this.c);
    }
}
