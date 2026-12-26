package defpackage;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import io.reactivex.rxjava3.internal.util.NotificationLite;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sv2 implements ex1, wj0 {
    public final ex1 c;
    public final boolean e;
    public wj0 m;
    public boolean n;
    public n6 o;
    public volatile boolean p;

    public sv2(ex1 ex1Var, boolean z) {
        this.c = ex1Var;
        this.e = z;
    }

    public void a() {
        n6 n6Var;
        do {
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
        } while (!n6Var.a(this.c));
    }

    @Override // defpackage.wj0
    public void dispose() {
        this.p = true;
        this.m.dispose();
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return this.m.isDisposed();
    }

    @Override // defpackage.ex1
    public void onComplete() {
        if (this.p) {
            return;
        }
        synchronized (this) {
            try {
                if (this.p) {
                    return;
                }
                if (!this.n) {
                    this.p = true;
                    this.n = true;
                    this.c.onComplete();
                } else {
                    n6 n6Var = this.o;
                    if (n6Var == null) {
                        n6Var = new n6(4);
                        this.o = n6Var;
                    }
                    n6Var.b(NotificationLite.complete());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ex1
    public void onError(Throwable th) {
        if (this.p) {
            ii2.o(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.p) {
                    if (this.n) {
                        this.p = true;
                        n6 n6Var = this.o;
                        if (n6Var == null) {
                            n6Var = new n6(4);
                            this.o = n6Var;
                        }
                        Object objError = NotificationLite.error(th);
                        if (this.e) {
                            n6Var.b(objError);
                        } else {
                            n6Var.d(objError);
                        }
                        return;
                    }
                    this.p = true;
                    this.n = true;
                    z = false;
                }
                if (z) {
                    ii2.o(th);
                } else {
                    this.c.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.ex1
    public void onNext(Object obj) {
        if (this.p) {
            return;
        }
        if (obj == null) {
            this.m.dispose();
            onError(ExceptionHelper.b("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.p) {
                    return;
                }
                if (!this.n) {
                    this.n = true;
                    this.c.onNext(obj);
                    a();
                } else {
                    n6 n6Var = this.o;
                    if (n6Var == null) {
                        n6Var = new n6(4);
                        this.o = n6Var;
                    }
                    n6Var.b(NotificationLite.next(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ex1
    public void onSubscribe(wj0 wj0Var) {
        if (DisposableHelper.validate(this.m, wj0Var)) {
            this.m = wj0Var;
            this.c.onSubscribe(this);
        }
    }

    public sv2(ex1 ex1Var) {
        this(ex1Var, false);
    }
}
