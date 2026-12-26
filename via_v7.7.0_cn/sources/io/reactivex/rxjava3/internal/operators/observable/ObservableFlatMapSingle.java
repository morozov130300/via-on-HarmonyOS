package io.reactivex.rxjava3.internal.operators.observable;

import defpackage.b0;
import defpackage.b03;
import defpackage.ex1;
import defpackage.hx0;
import defpackage.iw1;
import defpackage.j43;
import defpackage.n71;
import defpackage.v10;
import defpackage.v7;
import defpackage.wj0;
import defpackage.yz2;
import defpackage.zw1;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ObservableFlatMapSingle extends b0 {
    public final n71 e;
    public final boolean m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class FlatMapSingleObserver<T, R> extends AtomicInteger implements ex1, wj0 {
        private static final long serialVersionUID = 8600231336733376951L;
        volatile boolean cancelled;
        final boolean delayErrors;
        final ex1 downstream;
        final n71 mapper;
        wj0 upstream;
        final v10 set = new v10();
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicInteger active = new AtomicInteger(1);
        final AtomicReference<j43> queue = new AtomicReference<>();

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public final class InnerObserver extends AtomicReference<wj0> implements yz2, wj0 {
            private static final long serialVersionUID = -502562646270949838L;

            public InnerObserver() {
            }

            @Override // defpackage.wj0
            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // defpackage.wj0
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(get());
            }

            @Override // defpackage.yz2
            public void onError(Throwable th) {
                FlatMapSingleObserver.this.innerError(this, th);
            }

            @Override // defpackage.yz2
            public void onSubscribe(wj0 wj0Var) {
                DisposableHelper.setOnce(this, wj0Var);
            }

            @Override // defpackage.yz2
            public void onSuccess(R r) {
                FlatMapSingleObserver.this.innerSuccess(this, r);
            }
        }

        public FlatMapSingleObserver(ex1 ex1Var, n71 n71Var, boolean z) {
            this.downstream = ex1Var;
            this.mapper = n71Var;
            this.delayErrors = z;
        }

        public void clear() {
            j43 j43Var = this.queue.get();
            if (j43Var != null) {
                j43Var.clear();
            }
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.set.dispose();
            this.errors.tryTerminateAndReport();
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void drainLoop() {
            ex1 ex1Var = this.downstream;
            AtomicInteger atomicInteger = this.active;
            AtomicReference<j43> atomicReference = this.queue;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (!this.delayErrors && this.errors.get() != null) {
                    clear();
                    this.errors.tryTerminateConsumer(ex1Var);
                    return;
                }
                boolean z = atomicInteger.get() == 0;
                j43 j43Var = atomicReference.get();
                Object objPoll = j43Var != null ? j43Var.poll() : null;
                boolean z2 = objPoll == null;
                if (z && z2) {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    ex1Var.onNext(objPoll);
                }
            }
            clear();
        }

        public j43 getOrCreateQueue() {
            j43 j43Var = this.queue.get();
            if (j43Var != null) {
                return j43Var;
            }
            j43 j43Var2 = new j43(iw1.d());
            return v7.a(this.queue, null, j43Var2) ? j43Var2 : this.queue.get();
        }

        public void innerError(FlatMapSingleObserver<T, R>.InnerObserver innerObserver, Throwable th) {
            this.set.c(innerObserver);
            if (this.errors.tryAddThrowableOrReport(th)) {
                if (!this.delayErrors) {
                    this.upstream.dispose();
                    this.set.dispose();
                }
                this.active.decrementAndGet();
                drain();
            }
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0042  */
        /* JADX WARN: Code duplicated, block: B:25:0x0056 A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public void innerSuccess(FlatMapSingleObserver<T, R>.InnerObserver innerObserver, R r) {
            j43 orCreateQueue;
            this.set.c(innerObserver);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    this.downstream.onNext(r);
                    boolean z = this.active.decrementAndGet() == 0;
                    j43 j43Var = this.queue.get();
                    if (z && (j43Var == null || j43Var.isEmpty())) {
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    } else if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    orCreateQueue = getOrCreateQueue();
                    synchronized (orCreateQueue) {
                        orCreateQueue.offer(r);
                    }
                    this.active.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            } else {
                orCreateQueue = getOrCreateQueue();
                synchronized (orCreateQueue) {
                    orCreateQueue.offer(r);
                    this.active.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            drainLoop();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // defpackage.ex1
        public void onComplete() {
            this.active.decrementAndGet();
            drain();
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            this.active.decrementAndGet();
            if (this.errors.tryAddThrowableOrReport(th)) {
                if (!this.delayErrors) {
                    this.set.dispose();
                }
                drain();
            }
        }

        @Override // defpackage.ex1
        public void onNext(T t) {
            try {
                Object objApply = this.mapper.apply(t);
                Objects.requireNonNull(objApply, "The mapper returned a null SingleSource");
                b03 b03Var = (b03) objApply;
                this.active.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.cancelled || !this.set.a(innerObserver)) {
                    return;
                }
                b03Var.c(innerObserver);
            } catch (Throwable th) {
                hx0.b(th);
                this.upstream.dispose();
                onError(th);
            }
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.upstream, wj0Var)) {
                this.upstream = wj0Var;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableFlatMapSingle(zw1 zw1Var, n71 n71Var, boolean z) {
        super(zw1Var);
        this.e = n71Var;
        this.m = z;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.b(new FlatMapSingleObserver(ex1Var, this.e, this.m));
    }
}
