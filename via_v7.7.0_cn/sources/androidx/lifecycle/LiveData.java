package androidx.lifecycle;

import defpackage.fx1;
import defpackage.py1;
import defpackage.q6;
import defpackage.qj2;
import defpackage.ql1;
import defpackage.qm1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData {
    public static final Object k = new Object();
    public final Object a;
    public qj2 b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final Runnable j;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class LifecycleBoundObserver extends androidx.lifecycle.LiveData.c implements d {
        public final ql1 o;

        public LifecycleBoundObserver(ql1 ql1Var, fx1 fx1Var) {
            super(fx1Var);
            this.o = ql1Var;
        }

        @Override // androidx.lifecycle.d
        public void b(ql1 ql1Var, Lifecycle.Event event) {
            Lifecycle.State stateB = this.o.e0().b();
            if (stateB == Lifecycle.State.DESTROYED) {
                LiveData.this.l(this.c);
                return;
            }
            Lifecycle.State state = null;
            while (state != stateB) {
                a(h());
                state = stateB;
                stateB = this.o.e0().b();
            }
        }

        public void e() {
            this.o.e0().c(this);
        }

        public boolean g(ql1 ql1Var) {
            return this.o == ql1Var;
        }

        public boolean h() {
            return this.o.e0().b().isAtLeast(Lifecycle.State.STARTED);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.a) {
                obj = LiveData.this.f;
                LiveData.this.f = LiveData.k;
            }
            LiveData.this.m(obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends c {
        public b(fx1 fx1Var) {
            super(fx1Var);
        }

        @Override // androidx.lifecycle.LiveData.c
        public boolean h() {
            return true;
        }
    }

    public LiveData() {
        this.a = new Object();
        this.b = new qj2();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new a();
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        if (q6.f().b()) {
            return;
        }
        qm1.a("Cannot invoke ", str, " on a background thread");
    }

    public void b(int i) {
        int i2 = this.c;
        this.c = i + i2;
        if (this.d) {
            return;
        }
        this.d = true;
        while (true) {
            try {
                int i3 = this.c;
                if (i2 == i3) {
                    this.d = false;
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    i();
                } else if (z2) {
                    j();
                }
                i2 = i3;
            } catch (Throwable th) {
                this.d = false;
                throw th;
            }
        }
    }

    public final void c(c cVar) {
        if (cVar.e) {
            if (!cVar.h()) {
                cVar.a(false);
                return;
            }
            int i = cVar.m;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            cVar.m = i2;
            cVar.c.a(this.e);
        }
    }

    public void d(c cVar) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (cVar != null) {
                c(cVar);
                cVar = null;
            } else {
                qj2.d dVarG = this.b.g();
                while (dVarG.hasNext()) {
                    c((c) ((Map.Entry) dVarG.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public Object e() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public boolean f() {
        return this.c > 0;
    }

    public void g(ql1 ql1Var, fx1 fx1Var) {
        a("observe");
        if (ql1Var.e0().b() == Lifecycle.State.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(ql1Var, fx1Var);
        c cVar = (c) this.b.n(fx1Var, lifecycleBoundObserver);
        if (cVar != null && !cVar.g(ql1Var)) {
            py1.a("Cannot add the same observer with different lifecycles");
        } else {
            if (cVar != null) {
                return;
            }
            ql1Var.e0().a(lifecycleBoundObserver);
        }
    }

    public void h(fx1 fx1Var) {
        a("observeForever");
        b bVar = new b(fx1Var);
        c cVar = (c) this.b.n(fx1Var, bVar);
        if (cVar instanceof LifecycleBoundObserver) {
            py1.a("Cannot add the same observer with different lifecycles");
        } else {
            if (cVar != null) {
                return;
            }
            bVar.a(true);
        }
    }

    public void k(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            q6.f().c(this.j);
        }
    }

    public void l(fx1 fx1Var) {
        a("removeObserver");
        c cVar = (c) this.b.o(fx1Var);
        if (cVar == null) {
            return;
        }
        cVar.e();
        cVar.a(false);
    }

    public void m(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        d(null);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public abstract class c {
        public final fx1 c;
        public boolean e;
        public int m = -1;

        public c(fx1 fx1Var) {
            this.c = fx1Var;
        }

        public void a(boolean z) {
            if (z == this.e) {
                return;
            }
            this.e = z;
            LiveData.this.b(z ? 1 : -1);
            if (this.e) {
                LiveData.this.d(this);
            }
        }

        public boolean g(ql1 ql1Var) {
            return false;
        }

        public abstract boolean h();

        public void e() {
        }
    }

    public void i() {
    }

    public void j() {
    }

    public LiveData(Object obj) {
        this.a = new Object();
        this.b = new qj2();
        this.c = 0;
        this.f = k;
        this.j = new a();
        this.e = obj;
        this.g = 0;
    }
}
