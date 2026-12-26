package io.reactivex.rxjava3.internal.operators.observable;

import defpackage.ex1;
import defpackage.hx0;
import defpackage.ii2;
import defpackage.iw1;
import defpackage.k73;
import defpackage.n71;
import defpackage.va2;
import defpackage.zw1;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ObservableScalarXMap {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends iw1 {
        public final Object c;
        public final n71 e;

        public a(Object obj, n71 n71Var) {
            this.c = obj;
            this.e = n71Var;
        }

        @Override // defpackage.iw1
        public void H(ex1 ex1Var) {
            try {
                Object objApply = this.e.apply(this.c);
                Objects.requireNonNull(objApply, "The mapper returned a null ObservableSource");
                zw1 zw1Var = (zw1) objApply;
                if (!(zw1Var instanceof k73)) {
                    zw1Var.b(ex1Var);
                    return;
                }
                try {
                    Object obj = ((k73) zw1Var).get();
                    if (obj == null) {
                        EmptyDisposable.complete(ex1Var);
                        return;
                    }
                    ScalarDisposable scalarDisposable = new ScalarDisposable(ex1Var, obj);
                    ex1Var.onSubscribe(scalarDisposable);
                    scalarDisposable.run();
                } catch (Throwable th) {
                    hx0.b(th);
                    EmptyDisposable.error(th, ex1Var);
                }
            } catch (Throwable th2) {
                hx0.b(th2);
                EmptyDisposable.error(th2, ex1Var);
            }
        }
    }

    public static iw1 a(Object obj, n71 n71Var) {
        return ii2.l(new a(obj, n71Var));
    }

    public static boolean b(zw1 zw1Var, ex1 ex1Var, n71 n71Var) {
        if (!(zw1Var instanceof k73)) {
            return false;
        }
        try {
            Object obj = ((k73) zw1Var).get();
            if (obj == null) {
                EmptyDisposable.complete(ex1Var);
                return true;
            }
            try {
                Object objApply = n71Var.apply(obj);
                Objects.requireNonNull(objApply, "The mapper returned a null ObservableSource");
                zw1 zw1Var2 = (zw1) objApply;
                if (zw1Var2 instanceof k73) {
                    try {
                        Object obj2 = ((k73) zw1Var2).get();
                        if (obj2 == null) {
                            EmptyDisposable.complete(ex1Var);
                            return true;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(ex1Var, obj2);
                        ex1Var.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th) {
                        hx0.b(th);
                        EmptyDisposable.error(th, ex1Var);
                        return true;
                    }
                } else {
                    zw1Var2.b(ex1Var);
                }
                return true;
            } catch (Throwable th2) {
                hx0.b(th2);
                EmptyDisposable.error(th2, ex1Var);
                return true;
            }
        } catch (Throwable th3) {
            hx0.b(th3);
            EmptyDisposable.error(th3, ex1Var);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ScalarDisposable<T> extends AtomicInteger implements va2, Runnable {
        static final int FUSED = 1;
        static final int ON_COMPLETE = 3;
        static final int ON_NEXT = 2;
        static final int START = 0;
        private static final long serialVersionUID = 3880992722410194083L;
        final ex1 observer;
        final T value;

        public ScalarDisposable(ex1 ex1Var, T t) {
            this.observer = ex1Var;
            this.value = t;
        }

        @Override // defpackage.jz2
        public void clear() {
            lazySet(3);
        }

        @Override // defpackage.wj0
        public void dispose() {
            set(3);
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return get() == 3;
        }

        @Override // defpackage.jz2
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // defpackage.jz2
        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // defpackage.jz2
        public T poll() {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.value;
        }

        @Override // defpackage.ya2
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.observer.onNext(this.value);
                if (get() == 2) {
                    lazySet(3);
                    this.observer.onComplete();
                }
            }
        }

        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException("Should not be called!");
        }
    }
}
