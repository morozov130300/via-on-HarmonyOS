package defpackage;

import androidx.lifecycle.Lifecycle;
import autodispose2.androidx.lifecycle.LifecycleEventsObservable;
import autodispose2.lifecycle.LifecycleEndedException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class f4 implements rl1 {
    public static final y70 c = new y70() { // from class: e4
        @Override // defpackage.y70, defpackage.n71
        public final Object apply(Object obj) {
            return f4.e((Lifecycle.Event) obj);
        }
    };
    public final y70 a;
    public final LifecycleEventsObservable b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            a = iArr;
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b implements y70 {
        public final Lifecycle.Event c;

        public b(Lifecycle.Event event) {
            this.c = event;
        }

        @Override // defpackage.y70, defpackage.n71
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Lifecycle.Event apply(Lifecycle.Event event) {
            return this.c;
        }
    }

    public f4(Lifecycle lifecycle, y70 y70Var) {
        this.b = new LifecycleEventsObservable(lifecycle);
        this.a = y70Var;
    }

    public static /* synthetic */ Lifecycle.Event e(Lifecycle.Event event) {
        int i = a.a[event.ordinal()];
        if (i == 1) {
            return Lifecycle.Event.ON_DESTROY;
        }
        if (i == 2) {
            return Lifecycle.Event.ON_STOP;
        }
        if (i == 3) {
            return Lifecycle.Event.ON_PAUSE;
        }
        if (i == 4) {
            return Lifecycle.Event.ON_STOP;
        }
        throw new LifecycleEndedException("Lifecycle has ended! Last event was " + event);
    }

    public static f4 f(ql1 ql1Var) {
        return h(ql1Var.e0());
    }

    public static f4 g(ql1 ql1Var, Lifecycle.Event event) {
        return j(ql1Var.e0(), event);
    }

    public static f4 h(Lifecycle lifecycle) {
        return i(lifecycle, c);
    }

    public static f4 i(Lifecycle lifecycle, y70 y70Var) {
        return new f4(lifecycle, y70Var);
    }

    public static f4 j(Lifecycle lifecycle, Lifecycle.Event event) {
        return i(lifecycle, new b(event));
    }

    @Override // defpackage.rl1
    public iw1 b() {
        return this.b;
    }

    @Override // defpackage.rl1
    public y70 c() {
        return this.a;
    }

    @Override // defpackage.fl2
    public p00 d() {
        return vl1.c(this);
    }

    @Override // defpackage.rl1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Lifecycle.Event a() {
        this.b.S();
        return this.b.T();
    }
}
