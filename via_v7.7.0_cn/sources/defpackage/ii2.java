package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.exceptions.UndeliverableException;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ii2 {
    public static volatile l20 a;
    public static volatile n71 b;
    public static volatile n71 c;
    public static volatile n71 d;
    public static volatile n71 e;
    public static volatile n71 f;
    public static volatile n71 g;
    public static volatile n71 h;
    public static volatile n71 i;
    public static volatile n71 j;
    public static volatile n71 k;
    public static volatile n71 l;
    public static volatile n71 m;
    public static volatile mc n;
    public static volatile mc o;
    public static volatile mc p;
    public static volatile mc q;
    public static volatile boolean r;

    public static Object a(mc mcVar, Object obj, Object obj2) {
        try {
            return mcVar.apply(obj, obj2);
        } catch (Throwable th) {
            throw ExceptionHelper.f(th);
        }
    }

    public static Object b(n71 n71Var, Object obj) {
        try {
            return n71Var.apply(obj);
        } catch (Throwable th) {
            throw ExceptionHelper.f(th);
        }
    }

    public static qk2 c(n71 n71Var, k73 k73Var) {
        Object objB = b(n71Var, k73Var);
        Objects.requireNonNull(objB, "Scheduler Supplier result can't be null");
        return (qk2) objB;
    }

    public static qk2 d(k73 k73Var) {
        try {
            Object obj = k73Var.get();
            Objects.requireNonNull(obj, "Scheduler Supplier result can't be null");
            return (qk2) obj;
        } catch (Throwable th) {
            throw ExceptionHelper.f(th);
        }
    }

    public static qk2 e(k73 k73Var) {
        Objects.requireNonNull(k73Var, "Scheduler Supplier can't be null");
        n71 n71Var = c;
        return n71Var == null ? d(k73Var) : c(n71Var, k73Var);
    }

    public static qk2 f(k73 k73Var) {
        Objects.requireNonNull(k73Var, "Scheduler Supplier can't be null");
        n71 n71Var = e;
        return n71Var == null ? d(k73Var) : c(n71Var, k73Var);
    }

    public static qk2 g(k73 k73Var) {
        Objects.requireNonNull(k73Var, "Scheduler Supplier can't be null");
        n71 n71Var = f;
        return n71Var == null ? d(k73Var) : c(n71Var, k73Var);
    }

    public static qk2 h(k73 k73Var) {
        Objects.requireNonNull(k73Var, "Scheduler Supplier can't be null");
        n71 n71Var = d;
        return n71Var == null ? d(k73Var) : c(n71Var, k73Var);
    }

    public static boolean i(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    public static g00 j(g00 g00Var) {
        n71 n71Var = m;
        return n71Var != null ? (g00) b(n71Var, g00Var) : g00Var;
    }

    public static pr1 k(pr1 pr1Var) {
        n71 n71Var = k;
        return n71Var != null ? (pr1) b(n71Var, pr1Var) : pr1Var;
    }

    public static iw1 l(iw1 iw1Var) {
        n71 n71Var = j;
        return n71Var != null ? (iw1) b(n71Var, iw1Var) : iw1Var;
    }

    public static nz2 m(nz2 nz2Var) {
        n71 n71Var = l;
        return n71Var != null ? (nz2) b(n71Var, nz2Var) : nz2Var;
    }

    public static qk2 n(qk2 qk2Var) {
        n71 n71Var = g;
        return n71Var == null ? qk2Var : (qk2) b(n71Var, qk2Var);
    }

    public static void o(Throwable th) {
        l20 l20Var = a;
        if (th == null) {
            th = ExceptionHelper.b("onError called with a null Throwable.");
        } else if (!i(th)) {
            th = new UndeliverableException(th);
        }
        if (l20Var != null) {
            try {
                l20Var.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                x(th2);
            }
        }
        th.printStackTrace();
        x(th);
    }

    public static qk2 p(qk2 qk2Var) {
        n71 n71Var = i;
        return n71Var == null ? qk2Var : (qk2) b(n71Var, qk2Var);
    }

    public static Runnable q(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        n71 n71Var = b;
        return n71Var == null ? runnable : (Runnable) b(n71Var, runnable);
    }

    public static qk2 r(qk2 qk2Var) {
        n71 n71Var = h;
        return n71Var == null ? qk2Var : (qk2) b(n71Var, qk2Var);
    }

    public static n00 s(g00 g00Var, n00 n00Var) {
        mc mcVar = q;
        return mcVar != null ? (n00) a(mcVar, g00Var, n00Var) : n00Var;
    }

    public static xr1 t(pr1 pr1Var, xr1 xr1Var) {
        mc mcVar = n;
        return mcVar != null ? (xr1) a(mcVar, pr1Var, xr1Var) : xr1Var;
    }

    public static ex1 u(iw1 iw1Var, ex1 ex1Var) {
        mc mcVar = o;
        return mcVar != null ? (ex1) a(mcVar, iw1Var, ex1Var) : ex1Var;
    }

    public static yz2 v(nz2 nz2Var, yz2 yz2Var) {
        mc mcVar = p;
        return mcVar != null ? (yz2) a(mcVar, nz2Var, yz2Var) : yz2Var;
    }

    public static void w(l20 l20Var) {
        if (r) {
            xu.a("Plugins can't be changed anymore");
        } else {
            a = l20Var;
        }
    }

    public static void x(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
