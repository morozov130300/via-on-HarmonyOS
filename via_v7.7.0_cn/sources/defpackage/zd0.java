package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zd0 {
    public static final String k = "zd0";
    public ew a;
    public HandlerThread b;
    public Handler c;
    public ud0 d;
    public Handler e;
    public Rect f;
    public boolean g = false;
    public final Object h = new Object();
    public final Handler.Callback i = new a();
    public final t82 j = new b();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == tb2.d) {
                zd0.this.g((x33) message.obj);
                return true;
            }
            if (i != tb2.h) {
                return true;
            }
            zd0.this.h();
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements t82 {
        public b() {
        }

        @Override // defpackage.t82
        public void a(Exception exc) {
            synchronized (zd0.this.h) {
                try {
                    if (zd0.this.g) {
                        zd0.this.c.obtainMessage(tb2.h).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.t82
        public void b(x33 x33Var) {
            synchronized (zd0.this.h) {
                try {
                    if (zd0.this.g) {
                        zd0.this.c.obtainMessage(tb2.d, x33Var).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public zd0(ew ewVar, ud0 ud0Var, Handler handler) {
        gl3.a();
        this.a = ewVar;
        this.d = ud0Var;
        this.e = handler;
    }

    public dq1 f(x33 x33Var) {
        if (this.f == null) {
            return null;
        }
        return x33Var.a();
    }

    public final void g(x33 x33Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        x33Var.b(this.f);
        dq1 dq1VarF = f(x33Var);
        sh2 sh2VarC = dq1VarF != null ? this.d.c(dq1VarF) : null;
        if (sh2VarC != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Log.d(k, "Found barcode in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (this.e != null) {
                Message messageObtain = Message.obtain(this.e, tb2.f, new cb(sh2VarC, x33Var));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.e;
            if (handler != null) {
                Message.obtain(handler, tb2.e).sendToTarget();
            }
        }
        if (this.e != null) {
            Message.obtain(this.e, tb2.g, cb.b(this.d.d(), x33Var)).sendToTarget();
        }
        h();
    }

    public final void h() {
        this.a.p(this.j);
    }

    public void i(Rect rect) {
        this.f = rect;
    }

    public void j(ud0 ud0Var) {
        this.d = ud0Var;
    }

    public void k() {
        gl3.a();
        HandlerThread handlerThread = new HandlerThread(k);
        this.b = handlerThread;
        handlerThread.start();
        this.c = new Handler(this.b.getLooper(), this.i);
        this.g = true;
        h();
    }

    public void l() {
        gl3.a();
        synchronized (this.h) {
            this.g = false;
            this.c.removeCallbacksAndMessages(null);
            this.b.quit();
        }
    }
}
