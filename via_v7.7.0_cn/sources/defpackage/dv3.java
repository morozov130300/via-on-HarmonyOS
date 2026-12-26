package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class dv3 extends Thread {
    public final WeakReference c;
    public final long e;
    public final CountDownLatch m = new CountDownLatch(1);
    public boolean n = false;

    public dv3(b3 b3Var, long j) {
        this.c = new WeakReference(b3Var);
        this.e = j;
        start();
    }

    public final void a() {
        b3 b3Var = (b3) this.c.get();
        if (b3Var != null) {
            b3Var.c();
            this.n = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.m.await(this.e, TimeUnit.MILLISECONDS)) {
                return;
            }
            a();
        } catch (InterruptedException unused) {
            a();
        }
    }
}
