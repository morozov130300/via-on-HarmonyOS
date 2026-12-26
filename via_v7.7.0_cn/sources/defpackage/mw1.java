package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mw1 extends b0 {
    public final l20 e;
    public final l20 m;
    public final h1 n;
    public final h1 o;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements ex1, wj0 {
        public final ex1 c;
        public final l20 e;
        public final l20 m;
        public final h1 n;
        public final h1 o;
        public wj0 p;
        public boolean q;

        public a(ex1 ex1Var, l20 l20Var, l20 l20Var2, h1 h1Var, h1 h1Var2) {
            this.c = ex1Var;
            this.e = l20Var;
            this.m = l20Var2;
            this.n = h1Var;
            this.o = h1Var2;
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.p.dispose();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.p.isDisposed();
        }

        @Override // defpackage.ex1
        public void onComplete() {
            if (this.q) {
                return;
            }
            try {
                this.n.run();
                this.q = true;
                this.c.onComplete();
                try {
                    this.o.run();
                } catch (Throwable th) {
                    hx0.b(th);
                    ii2.o(th);
                }
            } catch (Throwable th2) {
                hx0.b(th2);
                onError(th2);
            }
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            if (this.q) {
                ii2.o(th);
                return;
            }
            this.q = true;
            try {
                this.m.accept(th);
            } catch (Throwable th2) {
                hx0.b(th2);
                th = new CompositeException(th, th2);
            }
            this.c.onError(th);
            try {
                this.o.run();
            } catch (Throwable th3) {
                hx0.b(th3);
                ii2.o(th3);
            }
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            if (this.q) {
                return;
            }
            try {
                this.e.accept(obj);
                this.c.onNext(obj);
            } catch (Throwable th) {
                hx0.b(th);
                this.p.dispose();
                onError(th);
            }
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.p, wj0Var)) {
                this.p = wj0Var;
                this.c.onSubscribe(this);
            }
        }
    }

    public mw1(zw1 zw1Var, l20 l20Var, l20 l20Var2, h1 h1Var, h1 h1Var2) {
        super(zw1Var);
        this.e = l20Var;
        this.m = l20Var2;
        this.n = h1Var;
        this.o = h1Var2;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.b(new a(ex1Var, this.e, this.m, this.n, this.o));
    }
}
