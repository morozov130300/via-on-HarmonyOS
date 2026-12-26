package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ya1 extends qk2 {
    public final Handler c;
    public final boolean d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends qk2.c {
        public final Handler c;
        public final boolean e;
        public volatile boolean m;

        public a(Handler handler, boolean z) {
            this.c = handler;
            this.e = z;
        }

        @Override // qk2.c
        public wj0 c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                di2.a("run == null");
                return null;
            }
            if (timeUnit == null) {
                di2.a("unit == null");
                return null;
            }
            if (this.m) {
                return io.reactivex.rxjava3.disposables.a.a();
            }
            b bVar = new b(this.c, ii2.q(runnable));
            Message messageObtain = Message.obtain(this.c, bVar);
            messageObtain.obj = this;
            if (this.e) {
                messageObtain.setAsynchronous(true);
            }
            this.c.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.m) {
                return bVar;
            }
            this.c.removeCallbacks(bVar);
            return io.reactivex.rxjava3.disposables.a.a();
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.m = true;
            this.c.removeCallbacksAndMessages(this);
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.m;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements Runnable, wj0 {
        public final Handler c;
        public final Runnable e;
        public volatile boolean m;

        public b(Handler handler, Runnable runnable) {
            this.c = handler;
            this.e = runnable;
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.c.removeCallbacks(this);
            this.m = true;
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.m;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.e.run();
            } catch (Throwable th) {
                ii2.o(th);
            }
        }
    }

    public ya1(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
    }

    @Override // defpackage.qk2
    public qk2.c c() {
        return new a(this.c, this.d);
    }

    @Override // defpackage.qk2
    public wj0 e(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            di2.a("run == null");
            return null;
        }
        if (timeUnit == null) {
            di2.a("unit == null");
            return null;
        }
        b bVar = new b(this.c, ii2.q(runnable));
        Message messageObtain = Message.obtain(this.c, bVar);
        if (this.d) {
            messageObtain.setAsynchronous(true);
        }
        this.c.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return bVar;
    }
}
