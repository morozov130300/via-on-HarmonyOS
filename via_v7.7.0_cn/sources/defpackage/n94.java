package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class n94 implements Runnable {
    public final /* synthetic */ AtomicReference c;
    public final /* synthetic */ da4 e;

    public n94(da4 da4Var, AtomicReference atomicReference) {
        this.e = da4Var;
        this.c = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.c) {
            try {
                try {
                    this.c.set(Long.valueOf(this.e.a.z().r(this.e.a.B().s(), a24.O)));
                    this.c.notify();
                } catch (Throwable th) {
                    this.c.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
