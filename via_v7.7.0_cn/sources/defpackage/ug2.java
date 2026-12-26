package defpackage;

import android.database.SQLException;
import android.os.SystemClock;
import com.google.android.datatransport.Priority;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ug2 {
    public final double a;
    public final double b;
    public final long c;
    public final long d;
    public final int e;
    public final BlockingQueue f;
    public final ThreadPoolExecutor g;
    public final ig3 h;
    public final dz1 i;
    public int j;
    public long k;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class b implements Runnable {
        public final h90 c;
        public final yb3 e;

        public b(h90 h90Var, yb3 yb3Var) {
            this.c = h90Var;
            this.e = yb3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ug2.this.n(this.c, this.e);
            ug2.this.i.c();
            double dG = ug2.this.g();
            np1.f().b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dG / 1000.0d)) + " s for report: " + this.c.d());
            ug2.o(dG);
        }
    }

    public ug2(double d, double d2, long j, ig3 ig3Var, dz1 dz1Var) {
        this.a = d;
        this.b = d2;
        this.c = j;
        this.h = ig3Var;
        this.i = dz1Var;
        this.d = SystemClock.elapsedRealtime();
        int i = (int) d;
        this.e = i;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
        this.f = arrayBlockingQueue;
        this.g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.j = 0;
        this.k = 0L;
    }

    public static /* synthetic */ void a(ug2 ug2Var, yb3 yb3Var, boolean z, h90 h90Var, Exception exc) {
        ug2Var.getClass();
        if (exc != null) {
            yb3Var.d(exc);
            return;
        }
        if (z) {
            ug2Var.j();
        }
        yb3Var.e(h90Var);
    }

    public static /* synthetic */ void b(ug2 ug2Var, CountDownLatch countDownLatch) {
        ug2Var.getClass();
        try {
            s41.a(ug2Var.h, Priority.HIGHEST);
        } catch (SQLException unused) {
        }
        countDownLatch.countDown();
    }

    public static void o(double d) {
        try {
            Thread.sleep((long) d);
        } catch (InterruptedException unused) {
        }
    }

    public final double g() {
        return Math.min(3600000.0d, (60000.0d / this.a) * Math.pow(this.b, h()));
    }

    public final int h() {
        if (this.k == 0) {
            this.k = m();
        }
        int iM = (int) ((m() - this.k) / this.c);
        boolean zL = l();
        int i = this.j;
        int iMin = zL ? Math.min(100, i + iM) : Math.max(0, i - iM);
        if (this.j != iMin) {
            this.j = iMin;
            this.k = m();
        }
        return iMin;
    }

    public yb3 i(h90 h90Var, boolean z) {
        synchronized (this.f) {
            try {
                yb3 yb3Var = new yb3();
                if (!z) {
                    n(h90Var, yb3Var);
                    return yb3Var;
                }
                this.i.b();
                if (!k()) {
                    h();
                    np1.f().b("Dropping report due to queue being full: " + h90Var.d());
                    this.i.a();
                    yb3Var.e(h90Var);
                    return yb3Var;
                }
                np1.f().b("Enqueueing report: " + h90Var.d());
                np1.f().b("Queue size: " + this.f.size());
                this.g.execute(new b(h90Var, yb3Var));
                np1.f().b("Closing task for report: " + h90Var.d());
                yb3Var.e(h90Var);
                return yb3Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: tg2
            @Override // java.lang.Runnable
            public final void run() {
                ug2.b(this.c, countDownLatch);
            }
        }).start();
        ol3.g(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    public final boolean k() {
        return this.f.size() < this.e;
    }

    public final boolean l() {
        return this.f.size() == this.e;
    }

    public final long m() {
        return System.currentTimeMillis();
    }

    public final void n(final h90 h90Var, final yb3 yb3Var) {
        np1.f().b("Sending report through Google DataTransport: " + h90Var.d());
        final boolean z = SystemClock.elapsedRealtime() - this.d < 2000;
        this.h.a(mw0.d(h90Var.b()), new sg3() { // from class: sg2
            @Override // defpackage.sg3
            public final void a(Exception exc) {
                ug2.a(this.a, yb3Var, z, h90Var, exc);
            }
        });
    }

    public ug2(ig3 ig3Var, kw2 kw2Var, dz1 dz1Var) {
        this(kw2Var.f, kw2Var.g, ((long) kw2Var.h) * 1000, ig3Var, dz1Var);
    }
}
