package defpackage;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class c54 extends Thread {
    public final Object c;
    public final BlockingQueue e;
    public boolean m = false;
    public final /* synthetic */ k54 n;

    public c54(k54 k54Var, String str, BlockingQueue blockingQueue) {
        this.n = k54Var;
        c82.h(str);
        c82.h(blockingQueue);
        this.c = new Object();
        this.e = blockingQueue;
        setName(str);
    }

    public final void a() {
        synchronized (this.c) {
            this.c.notifyAll();
        }
    }

    public final void b() {
        synchronized (this.n.i) {
            try {
                if (!this.m) {
                    this.n.j.release();
                    this.n.i.notifyAll();
                    k54 k54Var = this.n;
                    if (this == k54Var.c) {
                        k54Var.c = null;
                    } else if (this == k54Var.d) {
                        k54Var.d = null;
                    } else {
                        k54Var.a.d().r().a("Current scheduler thread is neither worker nor network");
                    }
                    this.m = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(InterruptedException interruptedException) {
        this.n.a.d().w().b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.n.j.acquire();
                z = true;
            } catch (InterruptedException e) {
                c(e);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                a54 a54Var = (a54) this.e.poll();
                if (a54Var != null) {
                    Process.setThreadPriority(true != a54Var.e ? 10 : threadPriority);
                    a54Var.run();
                } else {
                    synchronized (this.c) {
                        if (this.e.peek() == null) {
                            k54.B(this.n);
                            try {
                                this.c.wait(30000L);
                            } catch (InterruptedException e2) {
                                c(e2);
                            }
                        }
                    }
                    synchronized (this.n.i) {
                        if (this.e.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
