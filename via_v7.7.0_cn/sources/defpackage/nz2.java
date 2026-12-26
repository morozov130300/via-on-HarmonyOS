package defpackage;

import io.reactivex.rxjava3.internal.observers.ConsumerSingleObserver;
import io.reactivex.rxjava3.internal.operators.single.SingleDoFinally;
import io.reactivex.rxjava3.internal.operators.single.SingleFlatMapIterableObservable;
import io.reactivex.rxjava3.internal.operators.single.SingleObserveOn;
import io.reactivex.rxjava3.internal.operators.single.SingleSubscribeOn;
import io.reactivex.rxjava3.internal.operators.single.SingleTimer;
import io.reactivex.rxjava3.internal.operators.single.SingleZipArray;
import io.reactivex.rxjava3.internal.operators.single.a;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class nz2 implements b03 {
    public static nz2 g(k73 k73Var) {
        Objects.requireNonNull(k73Var, "supplier is null");
        return ii2.m(new tz2(k73Var));
    }

    public static nz2 h(Throwable th) {
        Objects.requireNonNull(th, "throwable is null");
        return g(y71.d(th));
    }

    public static nz2 k(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return ii2.m(new uz2(callable));
    }

    public static nz2 l(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return ii2.m(new vz2(obj));
    }

    public static nz2 s(long j, TimeUnit timeUnit, qk2 qk2Var) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(qk2Var, "scheduler is null");
        return ii2.m(new SingleTimer(j, timeUnit, qk2Var));
    }

    public static nz2 u(b03 b03Var, b03 b03Var2, mc mcVar) {
        Objects.requireNonNull(b03Var, "source1 is null");
        Objects.requireNonNull(b03Var2, "source2 is null");
        Objects.requireNonNull(mcVar, "zipper is null");
        return v(y71.e(mcVar), b03Var, b03Var2);
    }

    public static nz2 v(n71 n71Var, b03... b03VarArr) {
        Objects.requireNonNull(n71Var, "zipper is null");
        Objects.requireNonNull(b03VarArr, "sources is null");
        return b03VarArr.length == 0 ? h(new NoSuchElementException()) : ii2.m(new SingleZipArray(b03VarArr, n71Var));
    }

    public final wj0 a(l20 l20Var, l20 l20Var2) {
        Objects.requireNonNull(l20Var, "onSuccess is null");
        Objects.requireNonNull(l20Var2, "onError is null");
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(l20Var, l20Var2);
        c(consumerSingleObserver);
        return consumerSingleObserver;
    }

    public final wj0 b(l20 l20Var) {
        return a(l20Var, y71.f);
    }

    @Override // defpackage.b03
    public final void c(yz2 yz2Var) {
        Objects.requireNonNull(yz2Var, "observer is null");
        yz2 yz2VarV = ii2.v(this, yz2Var);
        Objects.requireNonNull(yz2VarV, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            q(yz2VarV);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            hx0.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final nz2 d(h1 h1Var) {
        Objects.requireNonNull(h1Var, "onFinally is null");
        return ii2.m(new SingleDoFinally(this, h1Var));
    }

    public final nz2 e(l20 l20Var) {
        Objects.requireNonNull(l20Var, "onError is null");
        return ii2.m(new qz2(this, l20Var));
    }

    public final nz2 f(l20 l20Var) {
        Objects.requireNonNull(l20Var, "onSuccess is null");
        return ii2.m(new rz2(this, l20Var));
    }

    public final pr1 i(g82 g82Var) {
        Objects.requireNonNull(g82Var, "predicate is null");
        return ii2.k(new sr1(this, g82Var));
    }

    public final iw1 j(n71 n71Var) {
        Objects.requireNonNull(n71Var, "mapper is null");
        return ii2.l(new SingleFlatMapIterableObservable(this, n71Var));
    }

    public final nz2 m(n71 n71Var) {
        Objects.requireNonNull(n71Var, "mapper is null");
        return ii2.m(new a(this, n71Var));
    }

    public final nz2 n(qk2 qk2Var) {
        Objects.requireNonNull(qk2Var, "scheduler is null");
        return ii2.m(new SingleObserveOn(this, qk2Var));
    }

    public final nz2 o(n71 n71Var) {
        Objects.requireNonNull(n71Var, "itemSupplier is null");
        return ii2.m(new zz2(this, n71Var, null));
    }

    public final nz2 p(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return ii2.m(new zz2(this, null, obj));
    }

    public abstract void q(yz2 yz2Var);

    public final nz2 r(qk2 qk2Var) {
        Objects.requireNonNull(qk2Var, "scheduler is null");
        return ii2.m(new SingleSubscribeOn(this, qk2Var));
    }

    public final Object t(pz2 pz2Var) {
        Objects.requireNonNull(pz2Var, "converter is null");
        return pz2Var.b(this);
    }

    public final nz2 w(b03 b03Var, mc mcVar) {
        return u(this, b03Var, mcVar);
    }
}
