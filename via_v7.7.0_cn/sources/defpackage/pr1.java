package defpackage;

import io.reactivex.rxjava3.internal.operators.maybe.MaybeCallbackObserver;
import io.reactivex.rxjava3.internal.operators.maybe.MaybeDoFinally;
import io.reactivex.rxjava3.internal.operators.maybe.MaybeFlatten;
import io.reactivex.rxjava3.internal.operators.maybe.MaybeObserveOn;
import io.reactivex.rxjava3.internal.operators.maybe.MaybeSubscribeOn;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class pr1 implements zr1 {
    public static pr1 i(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return ii2.k(new ur1(callable));
    }

    public static pr1 j(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return ii2.k(new vr1(obj));
    }

    public final wj0 a(l20 l20Var, l20 l20Var2) {
        return m(l20Var, l20Var2, y71.c);
    }

    public final wj0 b(l20 l20Var) {
        return m(l20Var, y71.f, y71.c);
    }

    @Override // defpackage.zr1
    public final void c(xr1 xr1Var) {
        Objects.requireNonNull(xr1Var, "observer is null");
        xr1 xr1VarT = ii2.t(this, xr1Var);
        Objects.requireNonNull(xr1VarT, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            n(xr1VarT);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            hx0.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final pr1 d(h1 h1Var) {
        Objects.requireNonNull(h1Var, "onFinally is null");
        return ii2.k(new MaybeDoFinally(this, h1Var));
    }

    public final pr1 e(l20 l20Var) {
        l20 l20VarB = y71.b();
        Objects.requireNonNull(l20Var, "onSuccess is null");
        l20 l20VarB2 = y71.b();
        h1 h1Var = y71.c;
        return ii2.k(new yr1(this, l20VarB, l20Var, l20VarB2, h1Var, h1Var, h1Var));
    }

    public final pr1 f(g82 g82Var) {
        Objects.requireNonNull(g82Var, "predicate is null");
        return ii2.k(new rr1(this, g82Var));
    }

    public final pr1 g(n71 n71Var) {
        Objects.requireNonNull(n71Var, "mapper is null");
        return ii2.k(new MaybeFlatten(this, n71Var));
    }

    public final iw1 h(n71 n71Var) {
        Objects.requireNonNull(n71Var, "mapper is null");
        return ii2.l(new tr1(this, n71Var));
    }

    public final pr1 k(n71 n71Var) {
        Objects.requireNonNull(n71Var, "mapper is null");
        return ii2.k(new wr1(this, n71Var));
    }

    public final pr1 l(qk2 qk2Var) {
        Objects.requireNonNull(qk2Var, "scheduler is null");
        return ii2.k(new MaybeObserveOn(this, qk2Var));
    }

    public final wj0 m(l20 l20Var, l20 l20Var2, h1 h1Var) {
        Objects.requireNonNull(l20Var, "onSuccess is null");
        Objects.requireNonNull(l20Var2, "onError is null");
        Objects.requireNonNull(h1Var, "onComplete is null");
        return (wj0) p(new MaybeCallbackObserver(l20Var, l20Var2, h1Var));
    }

    public abstract void n(xr1 xr1Var);

    public final pr1 o(qk2 qk2Var) {
        Objects.requireNonNull(qk2Var, "scheduler is null");
        return ii2.k(new MaybeSubscribeOn(this, qk2Var));
    }

    public final xr1 p(xr1 xr1Var) {
        c(xr1Var);
        return xr1Var;
    }

    public final Object q(qr1 qr1Var) {
        Objects.requireNonNull(qr1Var, "converter is null");
        return qr1Var.c(this);
    }
}
