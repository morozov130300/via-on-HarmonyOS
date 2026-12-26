package defpackage;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class nx0 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements ThreadFactory {
        public final /* synthetic */ String c;
        public final /* synthetic */ AtomicLong e;

        /* JADX INFO: renamed from: nx0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class C0045a extends pa {
            public final /* synthetic */ Runnable c;

            public C0045a(Runnable runnable) {
                this.c = runnable;
            }

            @Override // defpackage.pa
            public void a() {
                this.c.run();
            }
        }

        public a(String str, AtomicLong atomicLong) {
            this.c = str;
            this.e = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C0045a(runnable));
            threadNewThread.setName(this.c + this.e.getAndIncrement());
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends pa {
        public final /* synthetic */ String c;
        public final /* synthetic */ ExecutorService e;
        public final /* synthetic */ long m;
        public final /* synthetic */ TimeUnit n;

        public b(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
            this.c = str;
            this.e = executorService;
            this.m = j;
            this.n = timeUnit;
        }

        @Override // defpackage.pa
        public void a() {
            try {
                np1.f().b("Executing shutdown hook for " + this.c);
                this.e.shutdown();
                if (this.e.awaitTermination(this.m, this.n)) {
                    return;
                }
                np1.f().b(this.c + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.e.shutdownNow();
            } catch (InterruptedException unused) {
                np1.f().b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.c));
                this.e.shutdownNow();
            }
        }
    }

    public static void a(String str, ExecutorService executorService) {
        b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    public static void b(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    public static ExecutorService c(String str) {
        ExecutorService executorServiceE = e(d(str), new ThreadPoolExecutor.DiscardPolicy());
        a(str, executorServiceE);
        return executorServiceE;
    }

    public static ThreadFactory d(String str) {
        return new a(str, new AtomicLong(1L));
    }

    public static ExecutorService e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
