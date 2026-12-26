package defpackage;

import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class y71 {
    public static final n71 a = new i();
    public static final Runnable b = new f();
    public static final h1 c = new c();
    public static final l20 d = new d();
    public static final l20 e = new g();
    public static final l20 f = new m();
    public static final zp1 g = new e();
    public static final g82 h = new n();
    public static final g82 i = new h();
    public static final k73 j = new l();
    public static final l20 k = new k();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements n71 {
        public final mc c;

        public a(mc mcVar) {
            this.c = mcVar;
        }

        @Override // defpackage.n71
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length == 2) {
                return this.c.apply(objArr[0], objArr[1]);
            }
            w9.a("Array of size 2 expected but got ", objArr.length);
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements k73 {
        public final int c;

        public b(int i) {
            this.c = i;
        }

        @Override // defpackage.k73
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List get() {
            return new ArrayList(this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class e implements zp1 {
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class g implements l20 {
        @Override // defpackage.l20
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            ii2.o(th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class h implements g82 {
        @Override // defpackage.g82
        public boolean test(Object obj) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class j implements Callable, k73, n71 {
        public final Object c;

        public j(Object obj) {
            this.c = obj;
        }

        @Override // defpackage.n71
        public Object apply(Object obj) {
            return this.c;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return this.c;
        }

        @Override // defpackage.k73
        public Object get() {
            return this.c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class k implements l20 {
        public void a(h73 h73Var) {
            h73Var.a(Long.MAX_VALUE);
        }

        @Override // defpackage.l20
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            su1.a(obj);
            a(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class l implements k73 {
        @Override // defpackage.k73
        public Object get() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class m implements l20 {
        @Override // defpackage.l20
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            ii2.o(new OnErrorNotImplementedException(th));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class n implements g82 {
        @Override // defpackage.g82
        public boolean test(Object obj) {
            return true;
        }
    }

    public static k73 a(int i2) {
        return new b(i2);
    }

    public static l20 b() {
        return d;
    }

    public static n71 c() {
        return a;
    }

    public static k73 d(Object obj) {
        return new j(obj);
    }

    public static n71 e(mc mcVar) {
        return new a(mcVar);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c implements h1 {
        public String toString() {
            return "EmptyAction";
        }

        @Override // defpackage.h1
        public void run() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class d implements l20 {
        public String toString() {
            return "EmptyConsumer";
        }

        @Override // defpackage.l20
        public void accept(Object obj) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class f implements Runnable {
        public String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class i implements n71 {
        public String toString() {
            return "IdentityFunction";
        }

        @Override // defpackage.n71
        public Object apply(Object obj) {
            return obj;
        }
    }
}
