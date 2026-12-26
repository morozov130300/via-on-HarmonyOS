package defpackage;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class gq1 implements wj0 {
    public final AtomicBoolean c = new AtomicBoolean();

    public abstract void a();

    @Override // defpackage.wj0
    public final void dispose() {
        if (this.c.compareAndSet(false, true)) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                a();
            } else {
                j4.b().d(new Runnable() { // from class: eq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.a();
                    }
                });
            }
        }
    }

    @Override // defpackage.wj0
    public final boolean isDisposed() {
        return this.c.get();
    }
}
