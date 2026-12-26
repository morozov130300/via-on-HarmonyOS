package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sj0 {
    public Runnable c;
    public ExecutorService d;
    public int a = 64;
    public int b = 5;
    public final Deque e = new ArrayDeque();
    public final Deque f = new ArrayDeque();
    public final Deque g = new ArrayDeque();

    public synchronized void a() {
        Iterator it = this.e.iterator();
        if (it.hasNext()) {
            su1.a(it.next());
            throw null;
        }
        Iterator it2 = this.f.iterator();
        if (it2.hasNext()) {
            su1.a(it2.next());
            throw null;
        }
        Iterator it3 = this.g.iterator();
        while (it3.hasNext()) {
            ((ye2) it3.next()).cancel();
        }
    }

    public synchronized void b(ye2 ye2Var) {
        this.g.add(ye2Var);
    }

    public synchronized ExecutorService c() {
        ExecutorService executorService;
        executorService = this.d;
        if (executorService == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), fl3.G("OkHttp Dispatcher", false));
            this.d = threadPoolExecutor;
            executorService = threadPoolExecutor;
        }
        return executorService;
    }

    public void d(ye2 ye2Var) {
        e(this.g, ye2Var);
    }

    public final void e(Deque deque, Object obj) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.c;
        }
        if (f() || runnable == null) {
            return;
        }
        runnable.run();
    }

    public final boolean f() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.e.iterator();
                while (it.hasNext()) {
                    su1.a(it.next());
                    if (this.f.size() >= this.a) {
                        break;
                    }
                    if (h(null) < this.b) {
                        it.remove();
                        arrayList.add(null);
                        this.f.add(null);
                    }
                }
                z = g() > 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList.size() <= 0) {
            return z;
        }
        su1.a(arrayList.get(0));
        c();
        throw null;
    }

    public synchronized int g() {
        return this.f.size() + this.g.size();
    }

    public final int h(ye2.b bVar) {
        Iterator it = this.f.iterator();
        if (!it.hasNext()) {
            return 0;
        }
        su1.a(it.next());
        throw null;
    }
}
