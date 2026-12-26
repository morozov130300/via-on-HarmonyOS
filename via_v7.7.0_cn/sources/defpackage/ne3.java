package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ne3 {
    public static final ne3 d = new a();
    public boolean a;
    public long b;
    public long c;

    public ne3 a() {
        this.a = false;
        return this;
    }

    public ne3 b() {
        this.c = 0L;
        return this;
    }

    public long c() {
        if (this.a) {
            return this.b;
        }
        xu.a("No deadline");
        return 0L;
    }

    public ne3 d(long j) {
        this.a = true;
        this.b = j;
        return this;
    }

    public boolean e() {
        return this.a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.a && this.b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public ne3 g(long j, TimeUnit timeUnit) {
        if (j < 0) {
            cv.a("timeout < 0: ", j);
            return null;
        }
        if (timeUnit != null) {
            this.c = timeUnit.toNanos(j);
            return this;
        }
        py1.a("unit == null");
        return null;
    }

    public long h() {
        return this.c;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends ne3 {
        @Override // defpackage.ne3
        public ne3 d(long j) {
            return this;
        }

        @Override // defpackage.ne3
        public void f() {
        }

        @Override // defpackage.ne3
        public ne3 g(long j, TimeUnit timeUnit) {
            return this;
        }
    }
}
