package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class dc3 {
    public static Object a(xb3 xb3Var) throws InterruptedException {
        c82.f();
        c82.i(xb3Var, "Task must not be null");
        if (xb3Var.j()) {
            return h(xb3Var);
        }
        ps3 ps3Var = new ps3(null);
        i(xb3Var, ps3Var);
        ps3Var.a();
        return h(xb3Var);
    }

    public static Object b(xb3 xb3Var, long j, TimeUnit timeUnit) throws TimeoutException {
        c82.f();
        c82.i(xb3Var, "Task must not be null");
        c82.i(timeUnit, "TimeUnit must not be null");
        if (xb3Var.j()) {
            return h(xb3Var);
        }
        ps3 ps3Var = new ps3(null);
        i(xb3Var, ps3Var);
        if (ps3Var.d(j, timeUnit)) {
            return h(xb3Var);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static xb3 c(Executor executor, Callable callable) {
        c82.i(executor, "Executor must not be null");
        c82.i(callable, "Callback must not be null");
        xm4 xm4Var = new xm4();
        executor.execute(new jn4(xm4Var, callable));
        return xm4Var;
    }

    public static xb3 d(Exception exc) {
        xm4 xm4Var = new xm4();
        xm4Var.n(exc);
        return xm4Var;
    }

    public static xb3 e(Object obj) {
        xm4 xm4Var = new xm4();
        xm4Var.o(obj);
        return xm4Var;
    }

    public static xb3 f(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return e(null);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((xb3) it.next()) == null) {
                di2.a("null tasks are not accepted");
                return null;
            }
        }
        xm4 xm4Var = new xm4();
        xs3 xs3Var = new xs3(collection.size(), xm4Var);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            i((xb3) it2.next(), xs3Var);
        }
        return xm4Var;
    }

    public static xb3 g(xb3... xb3VarArr) {
        return (xb3VarArr == null || xb3VarArr.length == 0) ? e(null) : f(Arrays.asList(xb3VarArr));
    }

    public static Object h(xb3 xb3Var) throws ExecutionException {
        if (xb3Var.k()) {
            return xb3Var.h();
        }
        if (xb3Var.i()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(xb3Var.g());
    }

    public static void i(xb3 xb3Var, ts3 ts3Var) {
        Executor executor = ac3.b;
        xb3Var.c(executor, ts3Var);
        xb3Var.b(executor, ts3Var);
        xb3Var.a(executor, ts3Var);
    }
}
