package defpackage;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class kb0 implements ThreadFactory {
    public static final ThreadFactory o = Executors.defaultThreadFactory();
    public final AtomicLong c = new AtomicLong();
    public final String e;
    public final int m;
    public final StrictMode.ThreadPolicy n;

    public kb0(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        this.e = str;
        this.m = i;
        this.n = threadPolicy;
    }

    public static /* synthetic */ void a(kb0 kb0Var, Runnable runnable) {
        Process.setThreadPriority(kb0Var.m);
        StrictMode.ThreadPolicy threadPolicy = kb0Var.n;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = o.newThread(new Runnable() { // from class: jb0
            @Override // java.lang.Runnable
            public final void run() {
                kb0.a(this.c, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.e, Long.valueOf(this.c.getAndIncrement())));
        return threadNewThread;
    }
}
