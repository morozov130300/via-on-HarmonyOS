package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i7 implements pw0 {
    public final Executor a;
    public final pw0 b;
    public final mp1 c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                i7.this.b.b();
            } catch (Exception e) {
                i7.this.h(e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                i7.this.b.d();
            } catch (Exception e) {
                i7.this.h(e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements Runnable {
        public final /* synthetic */ String c;

        public c(String str) {
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                i7.this.b.a(this.c);
            } catch (Exception e) {
                i7.this.h(e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements Runnable {
        public final /* synthetic */ String c;
        public final /* synthetic */ is1 e;

        public d(String str, is1 is1Var) {
            this.c = str;
            this.e = is1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                i7.this.b.c(this.c, this.e);
            } catch (Exception e) {
                i7.this.h(e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements Runnable {
        public final /* synthetic */ Throwable c;

        public e(Throwable th) {
            this.c = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            i7.this.i(this.c);
        }
    }

    public i7(Executor executor, pw0 pw0Var, mp1 mp1Var) {
        this.a = executor;
        this.b = pw0Var;
        this.c = mp1Var;
    }

    @Override // defpackage.pw0
    public void a(String str) {
        this.a.execute(new c(str));
    }

    @Override // defpackage.pw0
    public void b() {
        this.a.execute(new a());
    }

    @Override // defpackage.pw0
    public void c(String str, is1 is1Var) {
        this.a.execute(new d(str, is1Var));
    }

    @Override // defpackage.pw0
    public void d() {
        this.a.execute(new b());
    }

    public final void h(Throwable th) {
        this.c.d("Caught unexpected error from EventHandler: " + th.toString());
        this.c.b("Stack trace: {}", new vk1(th));
        i(th);
    }

    public final void i(Throwable th) {
        try {
            this.b.onError(th);
        } catch (Throwable th2) {
            this.c.d("Caught unexpected error from EventHandler.onError(): " + th2.toString());
            this.c.b("Stack trace: {}", new vk1(th));
        }
    }

    @Override // defpackage.pw0
    public void onError(Throwable th) {
        this.a.execute(new e(th));
    }
}
