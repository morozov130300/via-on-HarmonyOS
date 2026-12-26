package io.reactivex.rxjava3.internal.operators.observable;

import defpackage.b0;
import defpackage.ex1;
import defpackage.hx0;
import defpackage.ii2;
import defpackage.j43;
import defpackage.jz2;
import defpackage.nf3;
import defpackage.qk2;
import defpackage.va2;
import defpackage.wj0;
import defpackage.zw1;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ObservableObserveOn extends b0 {
    public final qk2 e;
    public final boolean m;
    public final int n;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements ex1, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        final int bufferSize;
        final boolean delayError;
        volatile boolean disposed;
        volatile boolean done;
        final ex1 downstream;
        Throwable error;
        boolean outputFused;
        jz2 queue;
        int sourceMode;
        wj0 upstream;
        final qk2.c worker;

        public ObserveOnObserver(ex1 ex1Var, qk2.c cVar, boolean z, int i) {
            this.downstream = ex1Var;
            this.worker = cVar;
            this.delayError = z;
            this.bufferSize = i;
        }

        public boolean checkTerminated(boolean z, boolean z2, ex1 ex1Var) {
            if (this.disposed) {
                this.queue.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.error;
            if (this.delayError) {
                if (!z2) {
                    return false;
                }
                this.disposed = true;
                if (th != null) {
                    ex1Var.onError(th);
                } else {
                    ex1Var.onComplete();
                }
                this.worker.dispose();
                return true;
            }
            if (th != null) {
                this.disposed = true;
                this.queue.clear();
                ex1Var.onError(th);
                this.worker.dispose();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.disposed = true;
            ex1Var.onComplete();
            this.worker.dispose();
            return true;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.jz2
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.wj0
        public void dispose() {
            if (this.disposed) {
                return;
            }
            this.disposed = true;
            this.upstream.dispose();
            this.worker.dispose();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        public void drainFused() {
            int iAddAndGet = 1;
            while (!this.disposed) {
                boolean z = this.done;
                Throwable th = this.error;
                if (!this.delayError && z && th != null) {
                    this.disposed = true;
                    this.downstream.onError(this.error);
                    this.worker.dispose();
                    return;
                }
                this.downstream.onNext(null);
                if (z) {
                    this.disposed = true;
                    Throwable th2 = this.error;
                    ex1 ex1Var = this.downstream;
                    if (th2 != null) {
                        ex1Var.onError(th2);
                    } else {
                        ex1Var.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public void drainNormal() {
            jz2 jz2Var = this.queue;
            ex1 ex1Var = this.downstream;
            int iAddAndGet = 1;
            while (!checkTerminated(this.done, jz2Var.isEmpty(), ex1Var)) {
                while (true) {
                    boolean z = this.done;
                    try {
                        Object objPoll = jz2Var.poll();
                        boolean z2 = objPoll == null;
                        if (checkTerminated(z, z2, ex1Var)) {
                            return;
                        }
                        if (z2) {
                            break;
                        } else {
                            ex1Var.onNext(objPoll);
                        }
                    } catch (Throwable th) {
                        hx0.b(th);
                        this.disposed = true;
                        this.upstream.dispose();
                        jz2Var.clear();
                        ex1Var.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.wj0
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.jz2
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // defpackage.ex1
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            schedule();
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            if (this.done) {
                ii2.o(th);
                return;
            }
            this.error = th;
            this.done = true;
            schedule();
        }

        @Override // defpackage.ex1
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 2) {
                this.queue.offer(t);
            }
            schedule();
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.upstream, wj0Var)) {
                this.upstream = wj0Var;
                if (wj0Var instanceof va2) {
                    va2 va2Var = (va2) wj0Var;
                    int iRequestFusion = va2Var.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = va2Var;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        schedule();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = va2Var;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new j43(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.jz2
        public T poll() {
            return (T) this.queue.poll();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.ya2
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        public void schedule() {
            if (getAndIncrement() == 0) {
                this.worker.b(this);
            }
        }
    }

    public ObservableObserveOn(zw1 zw1Var, qk2 qk2Var, boolean z, int i) {
        super(zw1Var);
        this.e = qk2Var;
        this.m = z;
        this.n = i;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        qk2 qk2Var = this.e;
        if (qk2Var instanceof nf3) {
            this.c.b(ex1Var);
        } else {
            this.c.b(new ObserveOnObserver(ex1Var, qk2Var.c(), this.m, this.n));
        }
    }
}
