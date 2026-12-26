package defpackage;

import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xm4 extends xb3 {
    public final Object a = new Object();
    public final ml4 b = new ml4();
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    @Override // defpackage.xb3
    public final xb3 a(Executor executor, yy1 yy1Var) {
        this.b.a(new e74(executor, yy1Var));
        v();
        return this;
    }

    @Override // defpackage.xb3
    public final xb3 b(Executor executor, fz1 fz1Var) {
        this.b.a(new ue4(executor, fz1Var));
        v();
        return this;
    }

    @Override // defpackage.xb3
    public final xb3 c(Executor executor, nz1 nz1Var) {
        this.b.a(new fh4(executor, nz1Var));
        v();
        return this;
    }

    @Override // defpackage.xb3
    public final xb3 d(u20 u20Var) {
        return e(ac3.a, u20Var);
    }

    @Override // defpackage.xb3
    public final xb3 e(Executor executor, u20 u20Var) {
        xm4 xm4Var = new xm4();
        this.b.a(new nz3(executor, u20Var, xm4Var));
        v();
        return xm4Var;
    }

    @Override // defpackage.xb3
    public final xb3 f(Executor executor, u20 u20Var) {
        xm4 xm4Var = new xm4();
        this.b.a(new m34(executor, u20Var, xm4Var));
        v();
        return xm4Var;
    }

    @Override // defpackage.xb3
    public final Exception g() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // defpackage.xb3
    public final Object h() {
        Object obj;
        synchronized (this.a) {
            try {
                s();
                t();
                Exception exc = this.f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // defpackage.xb3
    public final boolean i() {
        return this.d;
    }

    @Override // defpackage.xb3
    public final boolean j() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // defpackage.xb3
    public final boolean k() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.xb3
    public final xb3 l(j73 j73Var) {
        Executor executor = ac3.a;
        xm4 xm4Var = new xm4();
        this.b.a(new cj4(executor, j73Var, xm4Var));
        v();
        return xm4Var;
    }

    @Override // defpackage.xb3
    public final xb3 m(Executor executor, j73 j73Var) {
        xm4 xm4Var = new xm4();
        this.b.a(new cj4(executor, j73Var, xm4Var));
        v();
        return xm4Var;
    }

    public final void n(Exception exc) {
        c82.i(exc, "Exception must not be null");
        synchronized (this.a) {
            u();
            this.c = true;
            this.f = exc;
        }
        this.b.b(this);
    }

    public final void o(Object obj) {
        synchronized (this.a) {
            u();
            this.c = true;
            this.e = obj;
        }
        this.b.b(this);
    }

    public final boolean p() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.d = true;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean q(Exception exc) {
        c82.i(exc, "Exception must not be null");
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.f = exc;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean r(Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        c82.l(this.c, "Task is not yet complete");
    }

    public final void t() {
        if (this.d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    public final void u() {
        if (this.c) {
            throw DuplicateTaskCompletionException.of(this);
        }
    }

    public final void v() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
