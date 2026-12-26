package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i90 implements Thread.UncaughtExceptionHandler {
    public final a a;
    public final zw2 b;
    public final Thread.UncaughtExceptionHandler c;
    public final m80 d;
    public final AtomicBoolean e = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(zw2 zw2Var, Thread thread, Throwable th);
    }

    public i90(a aVar, zw2 zw2Var, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, m80 m80Var) {
        this.a = aVar;
        this.b = zw2Var;
        this.c = uncaughtExceptionHandler;
        this.d = m80Var;
    }

    public boolean a() {
        return this.e.get();
    }

    public final boolean b(Thread thread, Throwable th) {
        if (thread == null) {
            np1.f().d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            np1.f().d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.d.b()) {
            return true;
        }
        np1.f().b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.e.set(true);
        try {
            try {
                if (b(thread, th)) {
                    this.a.a(this.b, thread, th);
                } else {
                    np1.f().b("Uncaught exception will not be recorded by Crashlytics.");
                }
            } catch (Exception e) {
                np1.f().e("An error occurred in the uncaught exception handler", e);
            }
        } finally {
            np1.f().b("Completed exception processing. Invoking default exception handler.");
            this.c.uncaughtException(thread, th);
            this.e.set(false);
        }
    }
}
