package com.tuyafeng.support.crash;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static c a = null;
    public static Thread.UncaughtExceptionHandler b = null;
    public static boolean c = false;

    /* JADX INFO: renamed from: com.tuyafeng.support.crash.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class RunnableC0032a implements Runnable {
        /* JADX WARN: Bottom block not found for handler: all -> 0x0004 */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r3 = this;
            L0:
                android.os.Looper.loop()     // Catch: java.lang.Throwable -> L4
                goto L0
            L4:
                r0 = move-exception
                boolean r1 = r0 instanceof com.tuyafeng.support.crash.UnknowException
                if (r1 == 0) goto La
                return
            La:
                com.tuyafeng.support.crash.a$c r1 = com.tuyafeng.support.crash.a.a()
                if (r1 == 0) goto L0
                com.tuyafeng.support.crash.a$c r1 = com.tuyafeng.support.crash.a.a()
                android.os.Looper r2 = android.os.Looper.getMainLooper()
                java.lang.Thread r2 = r2.getThread()
                r1.a(r2, r0)
                goto L0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tuyafeng.support.crash.a.RunnableC0032a.run():void");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Thread.UncaughtExceptionHandler {
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (a.a != null) {
                a.a.a(thread, th);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        void a(Thread thread, Throwable th);
    }

    public static synchronized void b(c cVar) {
        if (c) {
            return;
        }
        c = true;
        a = cVar;
        new Handler(Looper.getMainLooper()).post(new RunnableC0032a());
        b = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new b());
    }
}
