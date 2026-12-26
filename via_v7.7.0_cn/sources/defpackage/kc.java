package defpackage;

import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class kc extends e63 {
    public static final a[] r = new a[0];
    public static final a[] s = new a[0];
    public final AtomicReference c;
    public final AtomicReference e;
    public final ReadWriteLock m;
    public final Lock n;
    public final Lock o;
    public final AtomicReference p;
    public long q;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements wj0, n6.a {
        public final ex1 c;
        public final kc e;
        public boolean m;
        public boolean n;
        public n6 o;
        public boolean p;
        public volatile boolean q;
        public long r;

        public a(ex1 ex1Var, kc kcVar) {
            this.c = ex1Var;
            this.e = kcVar;
        }

        public void a() {
            if (this.q) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.q) {
                        return;
                    }
                    if (this.m) {
                        return;
                    }
                    kc kcVar = this.e;
                    Lock lock = kcVar.n;
                    lock.lock();
                    this.r = kcVar.q;
                    Object obj = kcVar.c.get();
                    lock.unlock();
                    this.n = obj != null;
                    this.m = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b() {
            n6 n6Var;
            while (!this.q) {
                synchronized (this) {
                    try {
                        n6Var = this.o;
                        if (n6Var == null) {
                            this.n = false;
                            return;
                        }
                        this.o = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                n6Var.c(this);
            }
        }

        public void c(Object obj, long j) {
            if (this.q) {
                return;
            }
            if (!this.p) {
                synchronized (this) {
                    try {
                        if (this.q) {
                            return;
                        }
                        if (this.r == j) {
                            return;
                        }
                        if (this.n) {
                            n6 n6Var = this.o;
                            if (n6Var == null) {
                                n6Var = new n6(4);
                                this.o = n6Var;
                            }
                            n6Var.b(obj);
                            return;
                        }
                        this.m = true;
                        this.p = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(obj);
        }

        @Override // defpackage.wj0
        public void dispose() {
            if (this.q) {
                return;
            }
            this.q = true;
            this.e.W(this);
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.q;
        }

        @Override // n6.a, defpackage.g82
        public boolean test(Object obj) {
            return this.q || NotificationLite.accept(obj, this.c);
        }
    }

    public kc(Object obj) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.m = reentrantReadWriteLock;
        this.n = reentrantReadWriteLock.readLock();
        this.o = reentrantReadWriteLock.writeLock();
        this.e = new AtomicReference(r);
        this.c = new AtomicReference(obj);
        this.p = new AtomicReference();
    }

    public static kc T() {
        return new kc(null);
    }

    public static kc U(Object obj) {
        Objects.requireNonNull(obj, "defaultValue is null");
        return new kc(obj);
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        a aVar = new a(ex1Var, this);
        ex1Var.onSubscribe(aVar);
        if (S(aVar)) {
            if (aVar.q) {
                W(aVar);
                return;
            } else {
                aVar.a();
                return;
            }
        }
        Throwable th = (Throwable) this.p.get();
        if (th == ExceptionHelper.a) {
            ex1Var.onComplete();
        } else {
            ex1Var.onError(th);
        }
    }

    public boolean S(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.e.get();
            if (aVarArr == s) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!v7.a(this.e, aVarArr, aVarArr2));
        return true;
    }

    public Object V() {
        Object obj = this.c.get();
        if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            return null;
        }
        return NotificationLite.getValue(obj);
    }

    public void W(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.e.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (aVarArr[i] == aVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = r;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!v7.a(this.e, aVarArr, aVarArr2));
    }

    public void X(Object obj) {
        this.o.lock();
        this.q++;
        this.c.lazySet(obj);
        this.o.unlock();
    }

    public a[] Y(Object obj) {
        X(obj);
        return (a[]) this.e.getAndSet(s);
    }

    @Override // defpackage.ex1
    public void onComplete() {
        if (v7.a(this.p, null, ExceptionHelper.a)) {
            Object objComplete = NotificationLite.complete();
            for (a aVar : Y(objComplete)) {
                aVar.c(objComplete, this.q);
            }
        }
    }

    @Override // defpackage.ex1
    public void onError(Throwable th) {
        ExceptionHelper.c(th, "onError called with a null Throwable.");
        if (!v7.a(this.p, null, th)) {
            ii2.o(th);
            return;
        }
        Object objError = NotificationLite.error(th);
        for (a aVar : Y(objError)) {
            aVar.c(objError, this.q);
        }
    }

    @Override // defpackage.ex1
    public void onNext(Object obj) {
        ExceptionHelper.c(obj, "onNext called with a null value.");
        if (this.p.get() != null) {
            return;
        }
        Object next = NotificationLite.next(obj);
        X(next);
        for (a aVar : (a[]) this.e.get()) {
            aVar.c(next, this.q);
        }
    }

    @Override // defpackage.ex1
    public void onSubscribe(wj0 wj0Var) {
        if (this.p.get() != null) {
            wj0Var.dispose();
        }
    }
}
