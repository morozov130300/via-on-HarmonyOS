package defpackage;

import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cl3 {
    public final ls1 a;
    public final f80 b;
    public final String c;
    public final a d = new a(false);
    public final a e = new a(true);
    public final AtomicMarkableReference f = new AtomicMarkableReference(null, false);

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a {
        public final AtomicMarkableReference a;
        public final AtomicReference b = new AtomicReference(null);
        public final boolean c;

        public a(boolean z) {
            this.c = z;
            this.a = new AtomicMarkableReference(new jk1(64, z ? 8192 : 1024), false);
        }

        public static /* synthetic */ Void a(a aVar) throws Throwable {
            aVar.b.set(null);
            aVar.d();
            return null;
        }

        public Map b() {
            return ((jk1) this.a.getReference()).a();
        }

        public final void c() {
            Callable callable = new Callable() { // from class: bl3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return cl3.a.a(this.c);
                }
            };
            if (v7.a(this.b, null, callable)) {
                cl3.this.b.g(callable);
            }
        }

        public final void d() throws Throwable {
            Map mapA;
            synchronized (this) {
                try {
                    if (this.a.isMarked()) {
                        mapA = ((jk1) this.a.getReference()).a();
                        AtomicMarkableReference atomicMarkableReference = this.a;
                        atomicMarkableReference.set((jk1) atomicMarkableReference.getReference(), false);
                    } else {
                        mapA = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (mapA != null) {
                cl3.this.a.k(cl3.this.c, mapA, this.c);
            }
        }

        public boolean e(String str, String str2) {
            synchronized (this) {
                try {
                    if (!((jk1) this.a.getReference()).d(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference atomicMarkableReference = this.a;
                    atomicMarkableReference.set((jk1) atomicMarkableReference.getReference(), true);
                    c();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public cl3(String str, e11 e11Var, f80 f80Var) {
        this.c = str;
        this.a = new ls1(e11Var);
        this.b = f80Var;
    }

    public static cl3 f(String str, e11 e11Var, f80 f80Var) {
        ls1 ls1Var = new ls1(e11Var);
        cl3 cl3Var = new cl3(str, e11Var, f80Var);
        ((jk1) cl3Var.d.a.getReference()).e(ls1Var.g(str, false));
        ((jk1) cl3Var.e.a.getReference()).e(ls1Var.g(str, true));
        cl3Var.f.set(ls1Var.h(str), false);
        return cl3Var;
    }

    public static String g(String str, e11 e11Var) {
        return new ls1(e11Var).h(str);
    }

    public Map d() {
        return this.d.b();
    }

    public Map e() {
        return this.e.b();
    }

    public boolean h(String str, String str2) {
        return this.e.e(str, str2);
    }
}
