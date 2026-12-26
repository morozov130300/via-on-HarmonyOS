package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p84 implements Runnable {
    public final /* synthetic */ long c;
    public final /* synthetic */ da4 e;

    public p84(da4 da4Var, long j) {
        this.e = da4Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.z(this.c, true);
        this.e.a.L().S(new AtomicReference());
    }
}
