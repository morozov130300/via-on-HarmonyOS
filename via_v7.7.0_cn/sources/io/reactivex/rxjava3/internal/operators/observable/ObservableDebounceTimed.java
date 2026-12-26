package io.reactivex.rxjava3.internal.operators.observable;

import defpackage.b0;
import defpackage.ex1;
import defpackage.ii2;
import defpackage.qk2;
import defpackage.sv2;
import defpackage.wj0;
import defpackage.zw1;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ObservableDebounceTimed extends b0 {
    public final long e;
    public final TimeUnit m;
    public final qk2 n;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class DebounceEmitter<T> extends AtomicReference<wj0> implements Runnable, wj0 {
        private static final long serialVersionUID = 6812032969491025141L;
        final long idx;
        final AtomicBoolean once = new AtomicBoolean();
        final a parent;
        final T value;

        public DebounceEmitter(T t, long j, a aVar) {
            this.value = t;
            this.idx = j;
            this.parent = aVar;
        }

        @Override // defpackage.wj0
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.a(this.idx, this.value, this);
            }
        }

        public void setResource(wj0 wj0Var) {
            DisposableHelper.replace(this, wj0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements ex1, wj0 {
        public final ex1 c;
        public final long e;
        public final TimeUnit m;
        public final qk2.c n;
        public wj0 o;
        public wj0 p;
        public volatile long q;
        public boolean r;

        public a(ex1 ex1Var, long j, TimeUnit timeUnit, qk2.c cVar) {
            this.c = ex1Var;
            this.e = j;
            this.m = timeUnit;
            this.n = cVar;
        }

        public void a(long j, Object obj, DebounceEmitter debounceEmitter) {
            if (j == this.q) {
                this.c.onNext(obj);
                debounceEmitter.dispose();
            }
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.o.dispose();
            this.n.dispose();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.n.isDisposed();
        }

        @Override // defpackage.ex1
        public void onComplete() {
            if (this.r) {
                return;
            }
            this.r = true;
            wj0 wj0Var = this.p;
            if (wj0Var != null) {
                wj0Var.dispose();
            }
            DebounceEmitter debounceEmitter = (DebounceEmitter) wj0Var;
            if (debounceEmitter != null) {
                debounceEmitter.run();
            }
            this.c.onComplete();
            this.n.dispose();
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            if (this.r) {
                ii2.o(th);
                return;
            }
            wj0 wj0Var = this.p;
            if (wj0Var != null) {
                wj0Var.dispose();
            }
            this.r = true;
            this.c.onError(th);
            this.n.dispose();
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            if (this.r) {
                return;
            }
            long j = this.q + 1;
            this.q = j;
            wj0 wj0Var = this.p;
            if (wj0Var != null) {
                wj0Var.dispose();
            }
            DebounceEmitter debounceEmitter = new DebounceEmitter(obj, j, this);
            this.p = debounceEmitter;
            debounceEmitter.setResource(this.n.c(debounceEmitter, this.e, this.m));
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.o, wj0Var)) {
                this.o = wj0Var;
                this.c.onSubscribe(this);
            }
        }
    }

    public ObservableDebounceTimed(zw1 zw1Var, long j, TimeUnit timeUnit, qk2 qk2Var) {
        super(zw1Var);
        this.e = j;
        this.m = timeUnit;
        this.n = qk2Var;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.b(new a(new sv2(ex1Var), this.e, this.m, this.n.c()));
    }
}
