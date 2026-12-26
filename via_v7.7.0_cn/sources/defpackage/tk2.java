package defpackage;

import io.reactivex.rxjava3.internal.schedulers.ExecutorScheduler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class tk2 {
    public static final qk2 a = ii2.h(new h());
    public static final qk2 b = ii2.e(new b());
    public static final qk2 c = ii2.f(new c());
    public static final qk2 d = nf3.g();
    public static final qk2 e = ii2.g(new f());

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public static final qk2 a = new w10();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements k73 {
        @Override // defpackage.k73
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public qk2 get() {
            return a.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c implements k73 {
        @Override // defpackage.k73
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public qk2 get() {
            return d.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class d {
        public static final qk2 a = new ei1();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class e {
        public static final qk2 a = new ju1();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class f implements k73 {
        @Override // defpackage.k73
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public qk2 get() {
            return e.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class g {
        public static final qk2 a = new io.reactivex.rxjava3.internal.schedulers.b();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class h implements k73 {
        @Override // defpackage.k73
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public qk2 get() {
            return g.a;
        }
    }

    public static qk2 a() {
        return ii2.n(b);
    }

    public static qk2 b(Executor executor) {
        return new ExecutorScheduler(executor, false, false);
    }

    public static qk2 c() {
        return ii2.p(c);
    }

    public static qk2 d() {
        return ii2.r(a);
    }
}
