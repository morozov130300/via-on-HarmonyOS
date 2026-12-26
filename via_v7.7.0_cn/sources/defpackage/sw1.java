package defpackage;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sw1 extends iw1 {
    public final Iterable c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends fc {
        public final ex1 c;
        public final Iterator e;
        public volatile boolean m;
        public boolean n;
        public boolean o;
        public boolean p;

        public a(ex1 ex1Var, Iterator it) {
            this.c = ex1Var;
            this.e = it;
        }

        public void a() {
            while (!isDisposed()) {
                try {
                    Object next = this.e.next();
                    Objects.requireNonNull(next, "The iterator returned a null value");
                    this.c.onNext(next);
                    if (isDisposed()) {
                        return;
                    }
                    try {
                        if (!this.e.hasNext()) {
                            if (isDisposed()) {
                                return;
                            }
                            this.c.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        hx0.b(th);
                        this.c.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    hx0.b(th2);
                    this.c.onError(th2);
                    return;
                }
            }
        }

        @Override // defpackage.jz2
        public void clear() {
            this.o = true;
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.m = true;
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.m;
        }

        @Override // defpackage.jz2
        public boolean isEmpty() {
            return this.o;
        }

        @Override // defpackage.jz2
        public Object poll() {
            if (this.o) {
                return null;
            }
            if (!this.p) {
                this.p = true;
            } else if (!this.e.hasNext()) {
                this.o = true;
                return null;
            }
            Object next = this.e.next();
            Objects.requireNonNull(next, "The iterator returned a null value");
            return next;
        }

        @Override // defpackage.ya2
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.n = true;
            return 1;
        }
    }

    public sw1(Iterable iterable) {
        this.c = iterable;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        try {
            Iterator it = this.c.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.complete(ex1Var);
                    return;
                }
                a aVar = new a(ex1Var, it);
                ex1Var.onSubscribe(aVar);
                if (aVar.n) {
                    return;
                }
                aVar.a();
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
