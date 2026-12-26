package defpackage;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.tuyafeng.scanner.camera.CameraSettings;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ew {
    public static final String n = "ew";
    public sw a;
    public rw b;
    public com.tuyafeng.scanner.camera.b c;
    public Handler d;
    public tj0 e;
    public Handler h;
    public boolean f = false;
    public boolean g = true;
    public CameraSettings i = new CameraSettings();
    public Runnable j = new c();
    public Runnable k = new d();
    public Runnable l = new e();
    public Runnable m = new f();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public final /* synthetic */ boolean c;

        public a(boolean z) {
            this.c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ew.this.c.t(this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Runnable {
        public final /* synthetic */ t82 c;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ew.this.c.m(b.this.c);
            }
        }

        public b(t82 t82Var) {
            this.c = t82Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ew.this.f) {
                ew.this.a.c(new a());
            } else {
                Log.d(ew.n, "Camera is closed, not requesting preview");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(ew.n, "Opening camera");
                ew.this.c.l();
            } catch (Exception e) {
                ew.this.n(e);
                Log.e(ew.n, "Failed to open camera", e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(ew.n, "Configuring camera");
                ew.this.c.e();
                if (ew.this.d != null) {
                    ew.this.d.obtainMessage(tb2.i, ew.this.m()).sendToTarget();
                }
            } catch (Exception e) {
                ew.this.n(e);
                Log.e(ew.n, "Failed to configure camera", e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(ew.n, "Starting preview");
                ew.this.c.s(ew.this.b);
                ew.this.c.u();
            } catch (Exception e) {
                ew.this.n(e);
                Log.e(ew.n, "Failed to start preview", e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(ew.n, "Closing camera");
                ew.this.c.v();
                ew.this.c.d();
            } catch (Exception e) {
                Log.e(ew.n, "Failed to close camera", e);
            }
            ew.this.g = true;
            ew.this.d.sendEmptyMessage(tb2.b);
            ew.this.a.b();
        }
    }

    public ew(Context context) {
        gl3.a();
        this.a = sw.d();
        com.tuyafeng.scanner.camera.b bVar = new com.tuyafeng.scanner.camera.b(context);
        this.c = bVar;
        bVar.o(this.i);
        this.h = new Handler();
    }

    public void j() {
        gl3.a();
        if (this.f) {
            this.a.c(this.m);
        } else {
            this.g = true;
        }
        this.f = false;
    }

    public void k() {
        gl3.a();
        w();
        this.a.c(this.k);
    }

    public tj0 l() {
        return this.e;
    }

    public final v23 m() {
        return this.c.h();
    }

    public final void n(Exception exc) {
        Handler handler = this.d;
        if (handler != null) {
            handler.obtainMessage(tb2.c, exc).sendToTarget();
        }
    }

    public void o() {
        gl3.a();
        this.f = true;
        this.g = false;
        this.a.e(this.j);
    }

    public void p(t82 t82Var) {
        this.h.post(new b(t82Var));
    }

    public void q(CameraSettings cameraSettings) {
        if (this.f) {
            return;
        }
        this.i = cameraSettings;
        this.c.o(cameraSettings);
    }

    public void r(tj0 tj0Var) {
        this.e = tj0Var;
        this.c.q(tj0Var);
    }

    public void s(Handler handler) {
        this.d = handler;
    }

    public void t(rw rwVar) {
        this.b = rwVar;
    }

    public void u(boolean z) {
        gl3.a();
        if (this.f) {
            this.a.c(new a(z));
        }
    }

    public void v() {
        gl3.a();
        w();
        this.a.c(this.l);
    }

    public final void w() {
        if (this.f) {
            return;
        }
        xu.a("CameraInstance is not open");
    }
}
