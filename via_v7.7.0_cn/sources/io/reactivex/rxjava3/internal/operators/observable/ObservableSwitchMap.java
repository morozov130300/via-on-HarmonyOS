package io.reactivex.rxjava3.internal.operators.observable;

import defpackage.b0;
import defpackage.ex1;
import defpackage.hx0;
import defpackage.ii2;
import defpackage.j43;
import defpackage.jz2;
import defpackage.n71;
import defpackage.v7;
import defpackage.va2;
import defpackage.wj0;
import defpackage.zw1;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ObservableSwitchMap extends b0 {
    public final n71 e;
    public final int m;
    public final boolean n;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class SwitchMapInnerObserver<T, R> extends AtomicReference<wj0> implements ex1 {
        private static final long serialVersionUID = 3837284832786408377L;
        final int bufferSize;
        volatile boolean done;
        final long index;
        final SwitchMapObserver<T, R> parent;
        volatile jz2 queue;

        public SwitchMapInnerObserver(SwitchMapObserver<T, R> switchMapObserver, long j, int i) {
            this.parent = switchMapObserver;
            this.index = j;
            this.bufferSize = i;
        }

        public void cancel() {
            DisposableHelper.dispose(this);
        }

        @Override // defpackage.ex1
        public void onComplete() {
            if (this.index == this.parent.unique) {
                this.done = true;
                this.parent.drain();
            }
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            this.parent.innerError(this, th);
        }

        @Override // defpackage.ex1
        public void onNext(R r) {
            if (this.index == this.parent.unique) {
                if (r != null) {
                    this.queue.offer(r);
                }
                this.parent.drain();
            }
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.setOnce(this, wj0Var)) {
                if (wj0Var instanceof va2) {
                    va2 va2Var = (va2) wj0Var;
                    int iRequestFusion = va2Var.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.queue = va2Var;
                        this.done = true;
                        this.parent.drain();
                        return;
                    } else if (iRequestFusion == 2) {
                        this.queue = va2Var;
                        return;
                    }
                }
                this.queue = new j43(this.bufferSize);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class SwitchMapObserver<T, R> extends AtomicInteger implements ex1, wj0 {
        static final SwitchMapInnerObserver<Object, Object> CANCELLED;
        private static final long serialVersionUID = -3491074160481096299L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final ex1 downstream;
        final n71 mapper;
        volatile long unique;
        wj0 upstream;
        final AtomicReference<SwitchMapInnerObserver<T, R>> active = new AtomicReference<>();
        final AtomicThrowable errors = new AtomicThrowable();

        static {
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver = new SwitchMapInnerObserver<>(null, -1L, 1);
            CANCELLED = switchMapInnerObserver;
            switchMapInnerObserver.cancel();
        }

        public SwitchMapObserver(ex1 ex1Var, n71 n71Var, int i, boolean z) {
            this.downstream = ex1Var;
            this.mapper = n71Var;
            this.bufferSize = i;
            this.delayErrors = z;
        }

        @Override // defpackage.wj0
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
            disposeInner();
            this.errors.tryTerminateAndReport();
        }

        public void disposeInner() {
            SwitchMapInnerObserver<T, R> andSet = this.active.getAndSet((SwitchMapInnerObserver<T, R>) CANCELLED);
            if (andSet != null) {
                andSet.cancel();
            }
        }

        /* JADX WARN: Code duplicated, block: B:76:0x00bb A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:79:0x0010 A[SYNTHETIC] */
        public void drain() {
            jz2 jz2Var;
            Object objPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            ex1 ex1Var = this.downstream;
            AtomicReference<SwitchMapInnerObserver<T, R>> atomicReference = this.active;
            boolean z = this.delayErrors;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (this.done) {
                    boolean z2 = atomicReference.get() == null;
                    if (z) {
                        if (z2) {
                            Throwable th = this.errors.get();
                            if (th != null) {
                                ex1Var.onError(th);
                                return;
                            } else {
                                ex1Var.onComplete();
                                return;
                            }
                        }
                    } else if (this.errors.get() != null) {
                        this.errors.tryTerminateConsumer(ex1Var);
                        return;
                    } else if (z2) {
                        ex1Var.onComplete();
                        return;
                    }
                }
                SwitchMapInnerObserver<T, R> switchMapInnerObserver = atomicReference.get();
                if (switchMapInnerObserver != null && (jz2Var = switchMapInnerObserver.queue) != null) {
                    boolean z3 = false;
                    while (!this.cancelled) {
                        if (switchMapInnerObserver == atomicReference.get()) {
                            if (!z && this.errors.get() != null) {
                                this.errors.tryTerminateConsumer(ex1Var);
                                return;
                            }
                            boolean z4 = switchMapInnerObserver.done;
                            try {
                                objPoll = jz2Var.poll();
                            } catch (Throwable th2) {
                                hx0.b(th2);
                                this.errors.tryAddThrowableOrReport(th2);
                                v7.a(atomicReference, switchMapInnerObserver, null);
                                if (z) {
                                    switchMapInnerObserver.cancel();
                                } else {
                                    disposeInner();
                                    this.upstream.dispose();
                                    this.done = true;
                                }
                                objPoll = null;
                                z3 = true;
                            }
                            boolean z5 = objPoll == null;
                            if (z4 && z5) {
                                v7.a(atomicReference, switchMapInnerObserver, null);
                            } else if (!z5) {
                                ex1Var.onNext(objPoll);
                            }
                            if (z3) {
                                continue;
                            }
                        }
                        z3 = true;
                        if (z3) {
                            continue;
                        }
                    }
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public void innerError(SwitchMapInnerObserver<T, R> switchMapInnerObserver, Throwable th) {
            if (switchMapInnerObserver.index != this.unique || !this.errors.tryAddThrowable(th)) {
                ii2.o(th);
                return;
            }
            if (!this.delayErrors) {
                this.upstream.dispose();
                this.done = true;
            }
            switchMapInnerObserver.done = true;
            drain();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // defpackage.ex1
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            if (this.done || !this.errors.tryAddThrowable(th)) {
                ii2.o(th);
                return;
            }
            if (!this.delayErrors) {
                disposeInner();
            }
            this.done = true;
            drain();
        }

        @Override // defpackage.ex1
        public void onNext(T t) {
            SwitchMapInnerObserver<T, R> switchMapInnerObserver;
            long j = this.unique + 1;
            this.unique = j;
            SwitchMapInnerObserver<T, R> switchMapInnerObserver2 = this.active.get();
            if (switchMapInnerObserver2 != null) {
                switchMapInnerObserver2.cancel();
            }
            try {
                Object objApply = this.mapper.apply(t);
                Objects.requireNonNull(objApply, "The ObservableSource returned is null");
                zw1 zw1Var = (zw1) objApply;
                SwitchMapInnerObserver switchMapInnerObserver3 = new SwitchMapInnerObserver(this, j, this.bufferSize);
                do {
                    switchMapInnerObserver = this.active.get();
                    if (switchMapInnerObserver == CANCELLED) {
                        return;
                    }
                } while (!v7.a(this.active, switchMapInnerObserver, switchMapInnerObserver3));
                zw1Var.b(switchMapInnerObserver3);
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

    public ObservableSwitchMap(zw1 zw1Var, n71 n71Var, int i, boolean z) {
        super(zw1Var);
        this.e = n71Var;
        this.m = i;
        this.n = z;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        if (ObservableScalarXMap.b(this.c, ex1Var, this.e)) {
            return;
        }
        this.c.b(new SwitchMapObserver(ex1Var, this.e, this.m, this.n));
    }
}
