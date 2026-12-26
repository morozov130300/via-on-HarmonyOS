package defpackage;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class w10 extends qk2 {
    public static final b e;
    public static final RxThreadFactory f;
    public static final int g = g(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx3.computation-threads", 0).intValue());
    public static final c h;
    public final ThreadFactory c;
    public final AtomicReference d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends qk2.c {
        public final km1 c;
        public final v10 e;
        public final km1 m;
        public final c n;
        public volatile boolean o;

        public a(c cVar) {
            this.n = cVar;
            km1 km1Var = new km1();
            this.c = km1Var;
            v10 v10Var = new v10();
            this.e = v10Var;
            km1 km1Var2 = new km1();
            this.m = km1Var2;
            km1Var2.a(km1Var);
            km1Var2.a(v10Var);
        }

        @Override // qk2.c
        public wj0 b(Runnable runnable) {
            return this.o ? EmptyDisposable.INSTANCE : this.n.e(runnable, 0L, TimeUnit.MILLISECONDS, this.c);
        }

        @Override // qk2.c
        public wj0 c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.o ? EmptyDisposable.INSTANCE : this.n.e(runnable, j, timeUnit, this.e);
        }

        @Override // defpackage.wj0
        public void dispose() {
            if (this.o) {
                return;
            }
            this.o = true;
            this.m.dispose();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.o;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public final int a;
        public final c[] b;
        public long c;

        public b(int i, ThreadFactory threadFactory) {
            this.a = i;
            this.b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new c(threadFactory);
            }
        }

        public c a() {
            int i = this.a;
            if (i == 0) {
                return w10.h;
            }
            c[] cVarArr = this.b;
            long j = this.c;
            this.c = 1 + j;
            return cVarArr[(int) (j % ((long) i))];
        }

        public void b() {
            for (c cVar : this.b) {
                cVar.dispose();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c extends io.reactivex.rxjava3.internal.schedulers.a {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxComputationShutdown"));
        h = cVar;
        cVar.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f = rxThreadFactory;
        b bVar = new b(0, rxThreadFactory);
        e = bVar;
        bVar.b();
    }

    public w10(ThreadFactory threadFactory) {
        this.c = threadFactory;
        this.d = new AtomicReference(e);
        h();
    }

    public static int g(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // defpackage.qk2
    public qk2.c c() {
        return new a(((b) this.d.get()).a());
    }

    @Override // defpackage.qk2
    public wj0 e(Runnable runnable, long j, TimeUnit timeUnit) {
        return ((b) this.d.get()).a().f(runnable, j, timeUnit);
    }

    @Override // defpackage.qk2
    public wj0 f(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return ((b) this.d.get()).a().g(runnable, j, j2, timeUnit);
    }

    public void h() {
        b bVar = new b(g, this.c);
        if (v7.a(this.d, e, bVar)) {
            return;
        }
        bVar.b();
    }

    public w10() {
        this(f);
    }
}
