package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class k84 implements Runnable {
    public final /* synthetic */ String c;
    public final /* synthetic */ String e;
    public final /* synthetic */ long m;
    public final /* synthetic */ Bundle n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ String r;
    public final /* synthetic */ da4 s;

    public k84(da4 da4Var, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.s = da4Var;
        this.c = str;
        this.e = str2;
        this.m = j;
        this.n = bundle;
        this.o = z;
        this.p = z2;
        this.q = z3;
        this.r = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.s.w(this.c, this.e, this.m, this.n, this.o, this.p, this.q, this.r);
    }
}
