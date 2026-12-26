package autodispose2;

import defpackage.p00;
import defpackage.wj0;
import defpackage.xj0;
import defpackage.xr1;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class d implements xr1, wj0 {
    public final AtomicReference c = new AtomicReference();
    public final AtomicReference e = new AtomicReference();
    public final p00 m;
    public final xr1 n;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xj0 {
        public a() {
        }

        @Override // defpackage.n00
        public void onComplete() {
            d.this.e.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposableHelper.dispose(d.this.c);
        }

        @Override // defpackage.n00
        public void onError(Throwable th) {
            d.this.e.lazySet(AutoDisposableHelper.DISPOSED);
            d.this.onError(th);
        }
    }

    public d(p00 p00Var, xr1 xr1Var) {
        this.m = p00Var;
        this.n = xr1Var;
    }

    @Override // defpackage.wj0
    public void dispose() {
        AutoDisposableHelper.dispose(this.e);
        AutoDisposableHelper.dispose(this.c);
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return this.c.get() == AutoDisposableHelper.DISPOSED;
    }

    @Override // defpackage.xr1
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        this.c.lazySet(AutoDisposableHelper.DISPOSED);
        AutoDisposableHelper.dispose(this.e);
        this.n.onComplete();
    }

    @Override // defpackage.xr1
    public void onError(Throwable th) {
        if (isDisposed()) {
            return;
        }
        this.c.lazySet(AutoDisposableHelper.DISPOSED);
        AutoDisposableHelper.dispose(this.e);
        this.n.onError(th);
    }

    @Override // defpackage.xr1
    public void onSubscribe(wj0 wj0Var) {
        a aVar = new a();
        if (autodispose2.a.c(this.e, aVar, d.class)) {
            this.n.onSubscribe(this);
            this.m.a(aVar);
            autodispose2.a.c(this.c, wj0Var, d.class);
        }
    }

    @Override // defpackage.xr1
    public void onSuccess(Object obj) {
        if (isDisposed()) {
            return;
        }
        this.c.lazySet(AutoDisposableHelper.DISPOSED);
        AutoDisposableHelper.dispose(this.e);
        this.n.onSuccess(obj);
    }
}
