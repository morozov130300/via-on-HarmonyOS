package defpackage;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class bc implements ex1, va2 {
    public final ex1 c;
    public wj0 e;
    public va2 m;
    public boolean n;
    public int o;

    public bc(ex1 ex1Var) {
        this.c = ex1Var;
    }

    public boolean b() {
        return true;
    }

    public final void c(Throwable th) {
        hx0.b(th);
        this.e.dispose();
        onError(th);
    }

    @Override // defpackage.jz2
    public void clear() {
        this.m.clear();
    }

    public final int d(int i) {
        va2 va2Var = this.m;
        if (va2Var == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = va2Var.requestFusion(i);
        if (iRequestFusion != 0) {
            this.o = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // defpackage.wj0
    public void dispose() {
        this.e.dispose();
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override // defpackage.jz2
    public boolean isEmpty() {
        return this.m.isEmpty();
    }

    @Override // defpackage.jz2
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.ex1
    public void onComplete() {
        if (this.n) {
            return;
        }
        this.n = true;
        this.c.onComplete();
    }

    @Override // defpackage.ex1
    public void onError(Throwable th) {
        if (this.n) {
            ii2.o(th);
        } else {
            this.n = true;
            this.c.onError(th);
        }
    }

    @Override // defpackage.ex1
    public final void onSubscribe(wj0 wj0Var) {
        if (DisposableHelper.validate(this.e, wj0Var)) {
            this.e = wj0Var;
            if (wj0Var instanceof va2) {
                this.m = (va2) wj0Var;
            }
            if (b()) {
                this.c.onSubscribe(this);
                a();
            }
        }
    }

    public void a() {
    }
}
