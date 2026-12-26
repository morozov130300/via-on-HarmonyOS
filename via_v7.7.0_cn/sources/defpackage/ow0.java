package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ow0 implements g73, ga2 {
    public final Map a = new HashMap();
    public Queue b = new ArrayDeque();
    public final Executor c;

    public ow0(Executor executor) {
        this.c = executor;
    }

    @Override // defpackage.g73
    public synchronized void a(Class cls, Executor executor, qw0 qw0Var) {
        try {
            d82.b(cls);
            d82.b(qw0Var);
            d82.b(executor);
            if (!this.a.containsKey(cls)) {
                this.a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(cls)).put(qw0Var, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void c() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.b;
                if (queue != null) {
                    this.b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                su1.a(it.next());
                e(null);
            }
        }
    }

    public final synchronized Set d(lw0 lw0Var) {
        throw null;
    }

    public void e(final lw0 lw0Var) {
        d82.b(lw0Var);
        synchronized (this) {
            try {
                Queue queue = this.b;
                if (queue != null) {
                    queue.add(lw0Var);
                    return;
                }
                for (final Map.Entry entry : d(lw0Var)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, lw0Var) { // from class: nw0
                        public final /* synthetic */ Map.Entry c;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((qw0) this.c.getKey()).a(null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
