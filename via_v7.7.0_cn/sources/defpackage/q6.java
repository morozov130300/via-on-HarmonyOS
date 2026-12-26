package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class q6 extends zb3 {
    public static volatile q6 c;
    public static final Executor d = new Executor() { // from class: o6
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            q6.f().c(runnable);
        }
    };
    public static final Executor e = new Executor() { // from class: p6
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            q6.f().a(runnable);
        }
    };
    public zb3 a;
    public final zb3 b;

    public q6() {
        kh0 kh0Var = new kh0();
        this.b = kh0Var;
        this.a = kh0Var;
    }

    public static q6 f() {
        if (c != null) {
            return c;
        }
        synchronized (q6.class) {
            try {
                if (c == null) {
                    c = new q6();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    @Override // defpackage.zb3
    public void a(Runnable runnable) {
        this.a.a(runnable);
    }

    @Override // defpackage.zb3
    public boolean b() {
        return this.a.b();
    }

    @Override // defpackage.zb3
    public void c(Runnable runnable) {
        this.a.c(runnable);
    }
}
