package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class f80 {
    public final Executor a;
    public xb3 b = dc3.e(null);
    public final Object c = new Object();
    public final ThreadLocal d = new ThreadLocal();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f80.this.d.set(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements u20 {
        public final /* synthetic */ Callable a;

        public b(Callable callable) {
            this.a = callable;
        }

        @Override // defpackage.u20
        public Object a(xb3 xb3Var) {
            return this.a.call();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements u20 {
        public c() {
        }

        @Override // defpackage.u20
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(xb3 xb3Var) {
            return null;
        }
    }

    public f80(Executor executor) {
        this.a = executor;
        executor.execute(new a());
    }

    public void b() {
        if (e()) {
            return;
        }
        xu.a("Not running on background worker thread as intended.");
    }

    public Executor c() {
        return this.a;
    }

    public final xb3 d(xb3 xb3Var) {
        return xb3Var.e(this.a, new c());
    }

    public final boolean e() {
        return Boolean.TRUE.equals(this.d.get());
    }

    public final u20 f(Callable callable) {
        return new b(callable);
    }

    public xb3 g(Callable callable) {
        xb3 xb3VarE;
        synchronized (this.c) {
            xb3VarE = this.b.e(this.a, f(callable));
            this.b = d(xb3VarE);
        }
        return xb3VarE;
    }

    public xb3 h(Callable callable) {
        xb3 xb3VarF;
        synchronized (this.c) {
            xb3VarF = this.b.f(this.a, f(callable));
            this.b = d(xb3VarF);
        }
        return xb3VarF;
    }
}
