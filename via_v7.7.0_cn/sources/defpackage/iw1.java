package defpackage;

import io.reactivex.rxjava3.internal.observers.LambdaObserver;
import io.reactivex.rxjava3.internal.operators.observable.ObservableConcatWithMaybe;
import io.reactivex.rxjava3.internal.operators.observable.ObservableCreate;
import io.reactivex.rxjava3.internal.operators.observable.ObservableDebounceTimed;
import io.reactivex.rxjava3.internal.operators.observable.ObservableFlatMap;
import io.reactivex.rxjava3.internal.operators.observable.ObservableFlatMapSingle;
import io.reactivex.rxjava3.internal.operators.observable.ObservableObserveOn;
import io.reactivex.rxjava3.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.rxjava3.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.rxjava3.internal.operators.observable.ObservableSwitchMap;
import io.reactivex.rxjava3.internal.operators.observable.ObservableZip;
import io.reactivex.rxjava3.internal.operators.observable.a;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class iw1 implements zw1 {
    public static iw1 B(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return ii2.l(new a(obj));
    }

    public static iw1 D(zw1 zw1Var, zw1 zw1Var2) {
        Objects.requireNonNull(zw1Var, "source1 is null");
        Objects.requireNonNull(zw1Var2, "source2 is null");
        return w(zw1Var, zw1Var2).s(y71.c(), false, 2);
    }

    public static iw1 Q(zw1 zw1Var, zw1 zw1Var2, mc mcVar) {
        Objects.requireNonNull(zw1Var, "source1 is null");
        Objects.requireNonNull(zw1Var2, "source2 is null");
        Objects.requireNonNull(mcVar, "zipper is null");
        return R(y71.e(mcVar), false, d(), zw1Var, zw1Var2);
    }

    public static iw1 R(n71 n71Var, boolean z, int i, zw1... zw1VarArr) {
        Objects.requireNonNull(zw1VarArr, "sources is null");
        if (zw1VarArr.length == 0) {
            return o();
        }
        Objects.requireNonNull(n71Var, "zipper is null");
        cw1.b(i, "bufferSize");
        return ii2.l(new ObservableZip(zw1VarArr, null, n71Var, i, z));
    }

    public static int d() {
        return y31.a();
    }

    public static iw1 g(xw1 xw1Var) {
        Objects.requireNonNull(xw1Var, "source is null");
        return ii2.l(new ObservableCreate(xw1Var));
    }

    public static iw1 o() {
        return ii2.l(ow1.c);
    }

    public static iw1 w(Object... objArr) {
        Objects.requireNonNull(objArr, "items is null");
        if (objArr.length == 0) {
            return o();
        }
        return objArr.length == 1 ? B(objArr[0]) : ii2.l(new qw1(objArr));
    }

    public static iw1 x(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return ii2.l(new rw1(callable));
    }

    public static iw1 y(Iterable iterable) {
        Objects.requireNonNull(iterable, "source is null");
        return ii2.l(new sw1(iterable));
    }

    public final g00 A() {
        return ii2.j(new uw1(this));
    }

    public final iw1 C(n71 n71Var) {
        Objects.requireNonNull(n71Var, "mapper is null");
        return ii2.l(new ww1(this, n71Var));
    }

    public final iw1 E(qk2 qk2Var) {
        return F(qk2Var, false, d());
    }

    public final iw1 F(qk2 qk2Var, boolean z, int i) {
        Objects.requireNonNull(qk2Var, "scheduler is null");
        cw1.b(i, "bufferSize");
        return ii2.l(new ObservableObserveOn(this, qk2Var, z, i));
    }

    public final iw1 G(long j) {
        if (j >= 0) {
            return j == 0 ? ii2.l(this) : ii2.l(new yw1(this, j));
        }
        cv.a("count >= 0 expected but it was ", j);
        return null;
    }

    public abstract void H(ex1 ex1Var);

    public final iw1 I(qk2 qk2Var) {
        Objects.requireNonNull(qk2Var, "scheduler is null");
        return ii2.l(new ObservableSubscribeOn(this, qk2Var));
    }

    public final iw1 J(zw1 zw1Var) {
        Objects.requireNonNull(zw1Var, "other is null");
        return ii2.l(new bx1(this, zw1Var));
    }

    public final iw1 K(n71 n71Var) {
        return L(n71Var, d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final iw1 L(n71 n71Var, int i) {
        Objects.requireNonNull(n71Var, "mapper is null");
        cw1.b(i, "bufferSize");
        if (!(this instanceof bk2)) {
            return ii2.l(new ObservableSwitchMap(this, n71Var, i, false));
        }
        Object obj = ((bk2) this).get();
        return obj == null ? o() : ObservableScalarXMap.a(obj, n71Var);
    }

    public final iw1 M(g82 g82Var) {
        Objects.requireNonNull(g82Var, "stopPredicate is null");
        return ii2.l(new cx1(this, g82Var));
    }

    public final Object N(jw1 jw1Var) {
        Objects.requireNonNull(jw1Var, "converter is null");
        return jw1Var.a(this);
    }

    public final nz2 O() {
        return P(16);
    }

    public final nz2 P(int i) {
        cw1.b(i, "capacityHint");
        return ii2.m(new dx1(this, i));
    }

    public final wj0 a(l20 l20Var, l20 l20Var2) {
        return c(l20Var, l20Var2, y71.c);
    }

    @Override // defpackage.zw1
    public final void b(ex1 ex1Var) {
        Objects.requireNonNull(ex1Var, "observer is null");
        try {
            ex1 ex1VarU = ii2.u(this, ex1Var);
            Objects.requireNonNull(ex1VarU, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            H(ex1VarU);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            hx0.b(th);
            ii2.o(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final wj0 c(l20 l20Var, l20 l20Var2, h1 h1Var) {
        Objects.requireNonNull(l20Var, "onNext is null");
        Objects.requireNonNull(l20Var2, "onError is null");
        Objects.requireNonNull(h1Var, "onComplete is null");
        LambdaObserver lambdaObserver = new LambdaObserver(l20Var, l20Var2, h1Var, y71.b());
        b(lambdaObserver);
        return lambdaObserver;
    }

    public final iw1 e(zr1 zr1Var) {
        Objects.requireNonNull(zr1Var, "other is null");
        return ii2.l(new ObservableConcatWithMaybe(this, zr1Var));
    }

    public final nz2 f() {
        return ii2.m(new kw1(this));
    }

    public final iw1 h(long j, TimeUnit timeUnit) {
        return i(j, timeUnit, tk2.a());
    }

    public final iw1 i(long j, TimeUnit timeUnit, qk2 qk2Var) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(qk2Var, "scheduler is null");
        return ii2.l(new ObservableDebounceTimed(this, j, timeUnit, qk2Var));
    }

    public final iw1 j() {
        return k(y71.c());
    }

    public final iw1 k(n71 n71Var) {
        Objects.requireNonNull(n71Var, "keySelector is null");
        return ii2.l(new lw1(this, n71Var, cw1.a()));
    }

    public final iw1 l(h1 h1Var) {
        return m(y71.b(), y71.b(), h1Var, y71.c);
    }

    public final iw1 m(l20 l20Var, l20 l20Var2, h1 h1Var, h1 h1Var2) {
        Objects.requireNonNull(l20Var, "onNext is null");
        Objects.requireNonNull(l20Var2, "onError is null");
        Objects.requireNonNull(h1Var, "onComplete is null");
        Objects.requireNonNull(h1Var2, "onAfterTerminate is null");
        return ii2.l(new mw1(this, l20Var, l20Var2, h1Var, h1Var2));
    }

    public final iw1 n(l20 l20Var) {
        l20 l20VarB = y71.b();
        h1 h1Var = y71.c;
        return m(l20Var, l20VarB, h1Var, h1Var);
    }

    public final iw1 p(g82 g82Var) {
        Objects.requireNonNull(g82Var, "predicate is null");
        return ii2.l(new pw1(this, g82Var));
    }

    public final iw1 q(n71 n71Var) {
        return r(n71Var, false);
    }

    public final iw1 r(n71 n71Var, boolean z) {
        return s(n71Var, z, Integer.MAX_VALUE);
    }

    public final iw1 s(n71 n71Var, boolean z, int i) {
        return t(n71Var, z, i, d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final iw1 t(n71 n71Var, boolean z, int i, int i2) {
        Objects.requireNonNull(n71Var, "mapper is null");
        cw1.b(i, "maxConcurrency");
        cw1.b(i2, "bufferSize");
        if (!(this instanceof bk2)) {
            return ii2.l(new ObservableFlatMap(this, n71Var, z, i, i2));
        }
        Object obj = ((bk2) this).get();
        return obj == null ? o() : ObservableScalarXMap.a(obj, n71Var);
    }

    public final iw1 u(n71 n71Var) {
        return v(n71Var, false);
    }

    public final iw1 v(n71 n71Var, boolean z) {
        Objects.requireNonNull(n71Var, "mapper is null");
        return ii2.l(new ObservableFlatMapSingle(this, n71Var, z));
    }

    public final iw1 z() {
        return ii2.l(new tw1(this));
    }
}
