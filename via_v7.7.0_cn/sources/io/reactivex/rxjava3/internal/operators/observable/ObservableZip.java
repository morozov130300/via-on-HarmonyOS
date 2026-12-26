package io.reactivex.rxjava3.internal.operators.observable;

import defpackage.ex1;
import defpackage.hx0;
import defpackage.iw1;
import defpackage.j43;
import defpackage.n71;
import defpackage.wj0;
import defpackage.zw1;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ObservableZip extends iw1 {
    public final zw1[] c;
    public final Iterable e;
    public final n71 m;
    public final int n;
    public final boolean o;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ZipCoordinator<T, R> extends AtomicInteger implements wj0 {
        private static final long serialVersionUID = 2983708048395377667L;
        volatile boolean cancelled;
        final boolean delayError;
        final ex1 downstream;
        final a[] observers;
        final T[] row;
        final n71 zipper;

        public ZipCoordinator(ex1 ex1Var, n71 n71Var, int i, boolean z) {
            this.downstream = ex1Var;
            this.zipper = n71Var;
            this.observers = new a[i];
            this.row = (T[]) new Object[i];
            this.delayError = z;
        }

        public void cancel() {
            clear();
            cancelSources();
        }

        public void cancelSources() {
            for (a aVar : this.observers) {
                aVar.a();
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, ex1 ex1Var, boolean z3, a aVar) {
            if (this.cancelled) {
                cancel();
                return true;
            }
            if (!z) {
                return false;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = aVar.n;
                this.cancelled = true;
                cancel();
                if (th != null) {
                    ex1Var.onError(th);
                } else {
                    ex1Var.onComplete();
                }
                return true;
            }
            Throwable th2 = aVar.n;
            if (th2 != null) {
                this.cancelled = true;
                cancel();
                ex1Var.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            this.cancelled = true;
            cancel();
            ex1Var.onComplete();
            return true;
        }

        public void clear() {
            for (a aVar : this.observers) {
                aVar.e.clear();
            }
        }

        @Override // defpackage.wj0
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelSources();
            if (getAndIncrement() == 0) {
                clear();
            }
        }

        public void drain() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            a[] aVarArr = this.observers;
            ex1 ex1Var = this.downstream;
            T[] tArr = this.row;
            boolean z = this.delayError;
            int iAddAndGet = 1;
            while (true) {
                int i = 0;
                int i2 = 0;
                for (a aVar : aVarArr) {
                    if (tArr[i2] == null) {
                        boolean z2 = aVar.m;
                        Object objPoll = aVar.e.poll();
                        boolean z3 = objPoll == null;
                        if (checkTerminated(z2, z3, ex1Var, z, aVar)) {
                            return;
                        }
                        if (z3) {
                            i++;
                        } else {
                            tArr[i2] = objPoll;
                        }
                    } else if (aVar.m && !z && (th = aVar.n) != null) {
                        this.cancelled = true;
                        cancel();
                        ex1Var.onError(th);
                        return;
                    }
                    i2++;
                }
                if (i != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        Object objApply = this.zipper.apply(tArr.clone());
                        Objects.requireNonNull(objApply, "The zipper returned a null value");
                        ex1Var.onNext(objApply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th2) {
                        hx0.b(th2);
                        cancel();
                        ex1Var.onError(th2);
                        return;
                    }
                }
            }
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(zw1[] zw1VarArr, int i) {
            a[] aVarArr = this.observers;
            int length = aVarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                aVarArr[i2] = new a(this, i);
            }
            lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i3 = 0; i3 < length && !this.cancelled; i3++) {
                zw1VarArr[i3].b(aVarArr[i3]);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements ex1 {
        public final ZipCoordinator c;
        public final j43 e;
        public volatile boolean m;
        public Throwable n;
        public final AtomicReference o = new AtomicReference();

        public a(ZipCoordinator zipCoordinator, int i) {
            this.c = zipCoordinator;
            this.e = new j43(i);
        }

        public void a() {
            DisposableHelper.dispose(this.o);
        }

        @Override // defpackage.ex1
        public void onComplete() {
            this.m = true;
            this.c.drain();
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            this.n = th;
            this.m = true;
            this.c.drain();
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            this.e.offer(obj);
            this.c.drain();
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            DisposableHelper.setOnce(this.o, wj0Var);
        }
    }

    public ObservableZip(zw1[] zw1VarArr, Iterable iterable, n71 n71Var, int i, boolean z) {
        this.c = zw1VarArr;
        this.e = iterable;
        this.m = n71Var;
        this.n = i;
        this.o = z;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        int length;
        zw1[] zw1VarArr = this.c;
        if (zw1VarArr == null) {
            zw1VarArr = new zw1[8];
            length = 0;
            for (zw1 zw1Var : this.e) {
                if (length == zw1VarArr.length) {
                    zw1[] zw1VarArr2 = new zw1[(length >> 2) + length];
                    System.arraycopy(zw1VarArr, 0, zw1VarArr2, 0, length);
                    zw1VarArr = zw1VarArr2;
                }
                zw1VarArr[length] = zw1Var;
                length++;
            }
        } else {
            length = zw1VarArr.length;
        }
        if (length == 0) {
            EmptyDisposable.complete(ex1Var);
        } else {
            new ZipCoordinator(ex1Var, this.m, length, this.o).subscribe(zw1VarArr, this.n);
        }
    }
}
