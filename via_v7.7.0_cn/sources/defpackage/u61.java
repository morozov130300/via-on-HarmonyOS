package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u61 {
    public final Executor a;
    public final w61 b;
    public final Object c;
    public int d;
    public boolean e;
    public boolean f;
    public final List g;
    public final Runnable h;

    public u61(Executor executor, w61 w61Var) {
        executor.getClass();
        w61Var.getClass();
        this.a = executor;
        this.b = w61Var;
        this.c = new Object();
        this.g = new ArrayList();
        this.h = new Runnable() { // from class: t61
            @Override // java.lang.Runnable
            public final void run() {
                u61.a(this.c);
            }
        };
    }

    public static void a(u61 u61Var) {
        u61Var.getClass();
        synchronized (u61Var.c) {
            try {
                u61Var.e = false;
                if (u61Var.d == 0 && !u61Var.f) {
                    u61Var.b.invoke();
                    u61Var.b();
                }
                uh3 uh3Var = uh3.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.c) {
            try {
                this.f = true;
                Iterator it = this.g.iterator();
                while (it.hasNext()) {
                    ((w61) it.next()).invoke();
                }
                this.g.clear();
                uh3 uh3Var = uh3.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z;
        synchronized (this.c) {
            z = this.f;
        }
        return z;
    }
}
