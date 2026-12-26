package io.reactivex.rxjava3.internal.operators.observable;

import defpackage.ex1;
import defpackage.hx0;
import defpackage.ii2;
import defpackage.iw1;
import defpackage.j43;
import defpackage.nw1;
import defpackage.tw;
import defpackage.wj0;
import defpackage.xw1;
import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ObservableCreate extends iw1 {
    public final xw1 c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class CreateEmitter<T> extends AtomicReference<wj0> implements nw1, wj0 {
        private static final long serialVersionUID = -3434801548987643227L;
        final ex1 observer;

        public CreateEmitter(ex1 ex1Var) {
            this.observer = ex1Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // defpackage.nw1, defpackage.wj0
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // defpackage.lv0
        public void onComplete() {
            if (isDisposed()) {
                return;
            }
            try {
                this.observer.onComplete();
            } finally {
                dispose();
            }
        }

        @Override // defpackage.lv0
        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            ii2.o(th);
        }

        @Override // defpackage.lv0
        public void onNext(T t) {
            if (t == null) {
                onError(ExceptionHelper.b("onNext called with a null value."));
            } else {
                if (isDisposed()) {
                    return;
                }
                this.observer.onNext(t);
            }
        }

        @Override // defpackage.nw1
        public nw1 serialize() {
            return new SerializedEmitter(this);
        }

        @Override // defpackage.nw1
        public void setCancellable(tw twVar) {
            setDisposable(new CancellableDisposable(twVar));
        }

        @Override // defpackage.nw1
        public void setDisposable(wj0 wj0Var) {
            DisposableHelper.set(this, wj0Var);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", CreateEmitter.class.getSimpleName(), super.toString());
        }

        public boolean tryOnError(Throwable th) {
            if (th == null) {
                th = ExceptionHelper.b("onError called with a null Throwable.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.observer.onError(th);
                return true;
            } finally {
                dispose();
            }
        }
    }

    public ObservableCreate(xw1 xw1Var) {
        this.c = xw1Var;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        CreateEmitter createEmitter = new CreateEmitter(ex1Var);
        ex1Var.onSubscribe(createEmitter);
        try {
            this.c.a(createEmitter);
        } catch (Throwable th) {
            hx0.b(th);
            createEmitter.onError(th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class SerializedEmitter<T> extends AtomicInteger implements nw1 {
        private static final long serialVersionUID = 4883307006032401862L;
        volatile boolean done;
        final nw1 emitter;
        final AtomicThrowable errors = new AtomicThrowable();
        final j43 queue = new j43(16);

        public SerializedEmitter(nw1 nw1Var) {
            this.emitter = nw1Var;
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void drainLoop() {
            nw1 nw1Var = this.emitter;
            j43 j43Var = this.queue;
            AtomicThrowable atomicThrowable = this.errors;
            int iAddAndGet = 1;
            while (!nw1Var.isDisposed()) {
                if (atomicThrowable.get() != null) {
                    j43Var.clear();
                    atomicThrowable.tryTerminateConsumer(nw1Var);
                    return;
                }
                boolean z = this.done;
                Object objPoll = j43Var.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    nw1Var.onComplete();
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    nw1Var.onNext(objPoll);
                }
            }
            j43Var.clear();
        }

        @Override // defpackage.nw1, defpackage.wj0
        public boolean isDisposed() {
            return this.emitter.isDisposed();
        }

        @Override // defpackage.lv0
        public void onComplete() {
            if (this.done || this.emitter.isDisposed()) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // defpackage.lv0
        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            ii2.o(th);
        }

        @Override // defpackage.lv0
        public void onNext(T t) {
            if (this.done || this.emitter.isDisposed()) {
                return;
            }
            if (t == null) {
                onError(ExceptionHelper.b("onNext called with a null value."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.emitter.onNext(t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                j43 j43Var = this.queue;
                synchronized (j43Var) {
                    j43Var.offer(t);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        @Override // defpackage.nw1
        public void setCancellable(tw twVar) {
            this.emitter.setCancellable(twVar);
        }

        @Override // defpackage.nw1
        public void setDisposable(wj0 wj0Var) {
            this.emitter.setDisposable(wj0Var);
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.emitter.toString();
        }

        public boolean tryOnError(Throwable th) {
            if (!this.done && !this.emitter.isDisposed()) {
                if (th == null) {
                    th = ExceptionHelper.b("onError called with a null Throwable.");
                }
                if (this.errors.tryAddThrowable(th)) {
                    this.done = true;
                    drain();
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.nw1
        public nw1 serialize() {
            return this;
        }
    }
}
