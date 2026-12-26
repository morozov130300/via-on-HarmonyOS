package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a54 extends FutureTask implements Comparable {
    public final long c;
    public final boolean e;
    public final String m;
    public final /* synthetic */ k54 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a54(k54 k54Var, Callable callable, boolean z, String str) {
        super(callable);
        this.n = k54Var;
        c82.h("Task exception on worker thread");
        long andIncrement = k54.l.getAndIncrement();
        this.c = andIncrement;
        this.m = "Task exception on worker thread";
        this.e = z;
        if (andIncrement == Long.MAX_VALUE) {
            k54Var.a.d().r().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        a54 a54Var = (a54) obj;
        boolean z = this.e;
        if (z != a54Var.e) {
            return !z ? 1 : -1;
        }
        long j = this.c;
        long j2 = a54Var.c;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.n.a.d().t().b("Two tasks share the same index. index", Long.valueOf(this.c));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        this.n.a.d().r().b(this.m, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a54(k54 k54Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.n = k54Var;
        c82.h(str);
        long andIncrement = k54.l.getAndIncrement();
        this.c = andIncrement;
        this.m = str;
        this.e = z;
        if (andIncrement == Long.MAX_VALUE) {
            k54Var.a.d().r().a("Tasks index overflow");
        }
    }
}
