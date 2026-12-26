package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hi2 {
    public static volatile n71 a;
    public static volatile n71 b;

    public static Object a(n71 n71Var, Object obj) {
        try {
            return n71Var.apply(obj);
        } catch (Throwable th) {
            throw hx0.a(th);
        }
    }

    public static qk2 b(n71 n71Var, Callable callable) {
        qk2 qk2Var = (qk2) a(n71Var, callable);
        if (qk2Var != null) {
            return qk2Var;
        }
        di2.a("Scheduler Callable returned null");
        return null;
    }

    public static qk2 c(Callable callable) {
        try {
            qk2 qk2Var = (qk2) callable.call();
            if (qk2Var != null) {
                return qk2Var;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw hx0.a(th);
        }
    }

    public static qk2 d(Callable callable) {
        if (callable != null) {
            n71 n71Var = a;
            return n71Var == null ? c(callable) : b(n71Var, callable);
        }
        di2.a("scheduler == null");
        return null;
    }

    public static qk2 e(qk2 qk2Var) {
        if (qk2Var != null) {
            n71 n71Var = b;
            return n71Var == null ? qk2Var : (qk2) a(n71Var, qk2Var);
        }
        di2.a("scheduler == null");
        return null;
    }
}
