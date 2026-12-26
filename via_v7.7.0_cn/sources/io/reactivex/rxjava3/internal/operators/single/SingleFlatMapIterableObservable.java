package io.reactivex.rxjava3.internal.operators.single;

import defpackage.b03;
import defpackage.ex1;
import defpackage.hx0;
import defpackage.iw1;
import defpackage.n71;
import defpackage.wj0;
import defpackage.yz2;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SingleFlatMapIterableObservable extends iw1 {
    public final b03 c;
    public final n71 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class FlatMapIterableObserver<T, R> extends BasicIntQueueDisposable<R> implements yz2 {
        private static final long serialVersionUID = -8938804753851907758L;
        volatile boolean cancelled;
        final ex1 downstream;
        volatile Iterator<? extends R> it;
        final n71 mapper;
        boolean outputFused;
        wj0 upstream;

        public FlatMapIterableObserver(ex1 ex1Var, n71 n71Var) {
            this.downstream = ex1Var;
            this.mapper = n71Var;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.jz2
        public void clear() {
            this.it = null;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.wj0
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.wj0
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.jz2
        public boolean isEmpty() {
            return this.it == null;
        }

        @Override // defpackage.yz2
        public void onError(Throwable th) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(th);
        }

        @Override // defpackage.yz2
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.upstream, wj0Var)) {
                this.upstream = wj0Var;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // defpackage.yz2
        public void onSuccess(T t) {
            ex1 ex1Var = this.downstream;
            try {
                Iterator<? extends R> it = ((Iterable) this.mapper.apply(t)).iterator();
                if (!it.hasNext()) {
                    ex1Var.onComplete();
                    return;
                }
                if (this.outputFused) {
                    this.it = it;
                    ex1Var.onNext(null);
                    ex1Var.onComplete();
                    return;
                }
                while (!this.cancelled) {
                    try {
                        ex1Var.onNext(it.next());
                        if (this.cancelled) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                ex1Var.onComplete();
                                return;
                            }
                        } catch (Throwable th) {
                            hx0.b(th);
                            ex1Var.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        hx0.b(th2);
                        ex1Var.onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                hx0.b(th3);
                this.downstream.onError(th3);
            }
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.jz2
        public R poll() {
            Iterator<? extends R> it = this.it;
            if (it == null) {
                return null;
            }
            R next = it.next();
            Objects.requireNonNull(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.it = null;
            }
            return next;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.ya2
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }
    }

    public SingleFlatMapIterableObservable(b03 b03Var, n71 n71Var) {
        this.c = b03Var;
        this.e = n71Var;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.c(new FlatMapIterableObserver(ex1Var, this.e));
    }
}
