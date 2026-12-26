package autodispose2;

import defpackage.wj0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
enum AutoDisposableHelper implements wj0 {
    DISPOSED;

    public static boolean dispose(AtomicReference<wj0> atomicReference) {
        wj0 andSet;
        wj0 wj0Var = atomicReference.get();
        AutoDisposableHelper autoDisposableHelper = DISPOSED;
        if (wj0Var == autoDisposableHelper || (andSet = atomicReference.getAndSet(autoDisposableHelper)) == autoDisposableHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return true;
    }

    @Override // defpackage.wj0
    public void dispose() {
    }
}
