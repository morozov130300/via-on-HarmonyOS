package defpackage;

import io.reactivex.rxjava3.internal.observers.CallbackCompletableObserver;
import io.reactivex.rxjava3.internal.operators.completable.CompletableCreate;
import io.reactivex.rxjava3.internal.operators.completable.CompletableObserveOn;
import io.reactivex.rxjava3.internal.operators.completable.CompletableSubscribeOn;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class g00 implements p00 {
    public static g00 c() {
        return ii2.j(k00.a);
    }

    public static g00 d(o00 o00Var) {
        Objects.requireNonNull(o00Var, "source is null");
        return ii2.j(new CompletableCreate(o00Var));
    }

    public static g00 e(k73 k73Var) {
        Objects.requireNonNull(k73Var, "supplier is null");
        return ii2.j(new i00(k73Var));
    }

    public static g00 f(Throwable th) {
        Objects.requireNonNull(th, "throwable is null");
        return ii2.j(new l00(th));
    }

    public static g00 g(h1 h1Var) {
        Objects.requireNonNull(h1Var, "action is null");
        return ii2.j(new m00(h1Var));
    }

    public static NullPointerException l(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    @Override // defpackage.p00
    public final void a(n00 n00Var) {
        Objects.requireNonNull(n00Var, "observer is null");
        try {
            n00 n00VarS = ii2.s(this, n00Var);
            Objects.requireNonNull(n00VarS, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            i(n00VarS);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            hx0.b(th);
            ii2.o(th);
            throw l(th);
        }
    }

    public final wj0 b(h1 h1Var, l20 l20Var) {
        Objects.requireNonNull(l20Var, "onError is null");
        Objects.requireNonNull(h1Var, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(l20Var, h1Var);
        a(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    public final g00 h(qk2 qk2Var) {
        Objects.requireNonNull(qk2Var, "scheduler is null");
        return ii2.j(new CompletableObserveOn(this, qk2Var));
    }

    public abstract void i(n00 n00Var);

    public final g00 j(qk2 qk2Var) {
        Objects.requireNonNull(qk2Var, "scheduler is null");
        return ii2.j(new CompletableSubscribeOn(this, qk2Var));
    }

    public final Object k(h00 h00Var) {
        Objects.requireNonNull(h00Var, "converter is null");
        return h00Var.d(this);
    }
}
