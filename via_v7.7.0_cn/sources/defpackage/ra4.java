package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ra4 implements Runnable {
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ oa4 e;
    public final /* synthetic */ oa4 m;
    public final /* synthetic */ long n;
    public final /* synthetic */ cb4 o;

    public ra4(cb4 cb4Var, Bundle bundle, oa4 oa4Var, oa4 oa4Var2, long j) {
        this.o = cb4Var;
        this.c = bundle;
        this.e = oa4Var;
        this.m = oa4Var2;
        this.n = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cb4.w(this.o, this.c, this.e, this.m, this.n);
    }
}
