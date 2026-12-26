package defpackage;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tr1 extends iw1 {
    public final zr1 c;
    public final n71 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends fc implements xr1 {
        public final ex1 c;
        public final n71 e;
        public wj0 m;
        public volatile Iterator n;
        public volatile boolean o;
        public boolean p;

        public a(ex1 ex1Var, n71 n71Var) {
            this.c = ex1Var;
            this.e = n71Var;
        }

        @Override // defpackage.jz2
        public void clear() {
            this.n = null;
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.o = true;
            this.m.dispose();
            this.m = DisposableHelper.DISPOSED;
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.o;
        }

        @Override // defpackage.jz2
        public boolean isEmpty() {
            return this.n == null;
        }

        @Override // defpackage.xr1
        public void onComplete() {
            this.c.onComplete();
        }

        @Override // defpackage.xr1
        public void onError(Throwable th) {
            this.m = DisposableHelper.DISPOSED;
            this.c.onError(th);
        }

        @Override // defpackage.xr1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.m, wj0Var)) {
                this.m = wj0Var;
                this.c.onSubscribe(this);
            }
        }

        @Override // defpackage.xr1
        public void onSuccess(Object obj) {
            ex1 ex1Var = this.c;
            try {
                Iterator it = ((Iterable) this.e.apply(obj)).iterator();
                if (!it.hasNext()) {
                    ex1Var.onComplete();
                    return;
                }
                this.n = it;
                if (this.p) {
                    ex1Var.onNext(null);
                    ex1Var.onComplete();
                    return;
                }
                while (!this.o) {
                    try {
                        ex1Var.onNext(it.next());
                        if (this.o) {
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
                ex1Var.onError(th3);
            }
        }

        @Override // defpackage.jz2
        public Object poll() {
            Iterator it = this.n;
            if (it == null) {
                return null;
            }
            Object next = it.next();
            Objects.requireNonNull(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.n = null;
            }
            return next;
        }

        @Override // defpackage.ya2
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.p = true;
            return 2;
        }
    }

    public tr1(zr1 zr1Var, n71 n71Var) {
        this.c = zr1Var;
        this.e = n71Var;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.c(new a(ex1Var, this.e));
    }
}
