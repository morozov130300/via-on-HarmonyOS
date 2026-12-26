package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yr1 extends x {
    public final l20 e;
    public final l20 m;
    public final l20 n;
    public final h1 o;
    public final h1 p;
    public final h1 q;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements xr1, wj0 {
        public final xr1 c;
        public final yr1 e;
        public wj0 m;

        public a(xr1 xr1Var, yr1 yr1Var) {
            this.c = xr1Var;
            this.e = yr1Var;
        }

        public void a() {
            try {
                this.e.p.run();
            } catch (Throwable th) {
                hx0.b(th);
                ii2.o(th);
            }
        }

        public void b(Throwable th) {
            try {
                this.e.n.accept(th);
            } catch (Throwable th2) {
                hx0.b(th2);
                th = new CompositeException(th, th2);
            }
            this.m = DisposableHelper.DISPOSED;
            this.c.onError(th);
            a();
        }

        @Override // defpackage.wj0
        public void dispose() {
            try {
                this.e.q.run();
            } catch (Throwable th) {
                hx0.b(th);
                ii2.o(th);
            }
            this.m.dispose();
            this.m = DisposableHelper.DISPOSED;
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.m.isDisposed();
        }

        @Override // defpackage.xr1
        public void onComplete() {
            wj0 wj0Var = this.m;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (wj0Var == disposableHelper) {
                return;
            }
            try {
                this.e.o.run();
                this.m = disposableHelper;
                this.c.onComplete();
                a();
            } catch (Throwable th) {
                hx0.b(th);
                b(th);
            }
        }

        @Override // defpackage.xr1
        public void onError(Throwable th) {
            if (this.m == DisposableHelper.DISPOSED) {
                ii2.o(th);
            } else {
                b(th);
            }
        }

        @Override // defpackage.xr1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.m, wj0Var)) {
                try {
                    this.e.e.accept(wj0Var);
                    this.m = wj0Var;
                    this.c.onSubscribe(this);
                } catch (Throwable th) {
                    hx0.b(th);
                    wj0Var.dispose();
                    this.m = DisposableHelper.DISPOSED;
                    EmptyDisposable.error(th, this.c);
                }
            }
        }

        @Override // defpackage.xr1
        public void onSuccess(Object obj) {
            wj0 wj0Var = this.m;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (wj0Var == disposableHelper) {
                return;
            }
            try {
                this.e.m.accept(obj);
                this.m = disposableHelper;
                this.c.onSuccess(obj);
                a();
            } catch (Throwable th) {
                hx0.b(th);
                b(th);
            }
        }
    }

    public yr1(zr1 zr1Var, l20 l20Var, l20 l20Var2, l20 l20Var3, h1 h1Var, h1 h1Var2, h1 h1Var3) {
        super(zr1Var);
        this.e = l20Var;
        this.m = l20Var2;
        this.n = l20Var3;
        this.o = h1Var;
        this.p = h1Var2;
        this.q = h1Var3;
    }

    @Override // defpackage.pr1
    public void n(xr1 xr1Var) {
        this.c.c(new a(xr1Var, this));
    }
}
