package io.reactivex.rxjava3.internal.operators.completable;

import defpackage.g00;
import defpackage.hx0;
import defpackage.ii2;
import defpackage.j00;
import defpackage.n00;
import defpackage.o00;
import defpackage.tw;
import defpackage.wj0;
import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class CompletableCreate extends g00 {
    public final o00 a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class Emitter extends AtomicReference<wj0> implements j00, wj0 {
        private static final long serialVersionUID = -2467358622224974244L;
        final n00 downstream;

        public Emitter(n00 n00Var) {
            this.downstream = n00Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // defpackage.j00
        public void onComplete() {
            wj0 andSet;
            wj0 wj0Var = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (wj0Var == disposableHelper || (andSet = getAndSet(disposableHelper)) == disposableHelper) {
                return;
            }
            try {
                this.downstream.onComplete();
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }

        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            ii2.o(th);
        }

        @Override // defpackage.j00
        public void setCancellable(tw twVar) {
            setDisposable(new CancellableDisposable(twVar));
        }

        public void setDisposable(wj0 wj0Var) {
            DisposableHelper.set(this, wj0Var);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", Emitter.class.getSimpleName(), super.toString());
        }

        @Override // defpackage.j00
        public boolean tryOnError(Throwable th) {
            wj0 andSet;
            if (th == null) {
                th = ExceptionHelper.b("onError called with a null Throwable.");
            }
            wj0 wj0Var = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (wj0Var == disposableHelper || (andSet = getAndSet(disposableHelper)) == disposableHelper) {
                return false;
            }
            try {
                this.downstream.onError(th);
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }
    }

    public CompletableCreate(o00 o00Var) {
        this.a = o00Var;
    }

    @Override // defpackage.g00
    public void i(n00 n00Var) {
        Emitter emitter = new Emitter(n00Var);
        n00Var.onSubscribe(emitter);
        try {
            this.a.a(emitter);
        } catch (Throwable th) {
            hx0.b(th);
            emitter.onError(th);
        }
    }
}
