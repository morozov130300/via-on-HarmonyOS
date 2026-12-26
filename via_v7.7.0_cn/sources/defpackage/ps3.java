package defpackage;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ps3 implements ts3 {
    public final CountDownLatch a = new CountDownLatch(1);

    public /* synthetic */ ps3(ls3 ls3Var) {
    }

    public final void a() throws InterruptedException {
        this.a.await();
    }

    @Override // defpackage.yy1
    public final void b() {
        this.a.countDown();
    }

    @Override // defpackage.fz1
    public final void c(Exception exc) {
        this.a.countDown();
    }

    public final boolean d(long j, TimeUnit timeUnit) {
        return this.a.await(j, timeUnit);
    }

    @Override // defpackage.nz1
    public final void onSuccess(Object obj) {
        this.a.countDown();
    }
}
