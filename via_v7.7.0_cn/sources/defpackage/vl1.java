package defpackage;

import autodispose2.lifecycle.LifecycleEndedException;
import autodispose2.lifecycle.LifecycleNotStartedException;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class vl1 {
    public static final Comparator a = new Comparator() { // from class: ul1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    };

    public static /* synthetic */ boolean b(Comparator comparator, Object obj, Object obj2) {
        return comparator.compare(obj2, obj) >= 0;
    }

    public static p00 c(rl1 rl1Var) {
        return d(rl1Var, true);
    }

    public static p00 d(rl1 rl1Var, boolean z) throws Exception {
        Object objA = rl1Var.a();
        y70 y70VarC = rl1Var.c();
        if (objA == null) {
            throw new LifecycleNotStartedException();
        }
        try {
            return e(rl1Var.b(), y70VarC.apply(objA));
        } catch (Exception e) {
            if (!z || !(e instanceof LifecycleEndedException)) {
                return g00.f(e);
            }
            l20 l20VarA = x7.a();
            if (l20VarA == null) {
                throw e;
            }
            try {
                l20VarA.accept((LifecycleEndedException) e);
                return g00.c();
            } catch (Throwable th) {
                return g00.f(th);
            }
        }
    }

    public static p00 e(iw1 iw1Var, Object obj) {
        return f(iw1Var, obj, obj instanceof Comparable ? a : null);
    }

    public static p00 f(iw1 iw1Var, final Object obj, final Comparator comparator) {
        return iw1Var.G(1L).M(comparator != null ? new g82() { // from class: sl1
            @Override // defpackage.g82
            public final boolean test(Object obj2) {
                return vl1.b(comparator, obj, obj2);
            }
        } : new g82() { // from class: tl1
            @Override // defpackage.g82
            public final boolean test(Object obj2) {
                return obj2.equals(obj);
            }
        }).A();
    }
}
