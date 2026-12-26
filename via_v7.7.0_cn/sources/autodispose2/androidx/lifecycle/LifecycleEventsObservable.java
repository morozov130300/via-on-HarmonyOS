package autodispose2.androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import defpackage.ex1;
import defpackage.hq1;
import defpackage.iw1;
import defpackage.kc;
import defpackage.pl1;
import defpackage.ql1;
import defpackage.s7;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class LifecycleEventsObservable extends iw1 {
    public final Lifecycle c;
    public final kc e = kc.T();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class AutoDisposeLifecycleObserver extends hq1 implements pl1 {
        public final Lifecycle e;
        public final ex1 m;
        public final kc n;

        public AutoDisposeLifecycleObserver(Lifecycle lifecycle, ex1 ex1Var, kc kcVar) {
            this.e = lifecycle;
            this.m = ex1Var;
            this.n = kcVar;
        }

        @Override // defpackage.hq1
        public void a() {
            this.e.c(this);
        }

        @g(Lifecycle.Event.ON_ANY)
        public void onStateChange(ql1 ql1Var, Lifecycle.Event event) {
            if (isDisposed()) {
                return;
            }
            if (event != Lifecycle.Event.ON_CREATE || this.n.V() != event) {
                this.n.onNext(event);
            }
            this.m.onNext(event);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            a = iArr;
            try {
                iArr[Lifecycle.State.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Lifecycle.State.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Lifecycle.State.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Lifecycle.State.RESUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Lifecycle.State.DESTROYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public LifecycleEventsObservable(Lifecycle lifecycle) {
        this.c = lifecycle;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        AutoDisposeLifecycleObserver autoDisposeLifecycleObserver = new AutoDisposeLifecycleObserver(this.c, ex1Var, this.e);
        ex1Var.onSubscribe(autoDisposeLifecycleObserver);
        if (!s7.b()) {
            ex1Var.onError(new IllegalStateException("Lifecycles can only be bound to on the main thread!"));
            return;
        }
        this.c.a(autoDisposeLifecycleObserver);
        if (autoDisposeLifecycleObserver.isDisposed()) {
            this.c.c(autoDisposeLifecycleObserver);
        }
    }

    public void S() {
        Lifecycle.Event event;
        int i = a.a[this.c.b().ordinal()];
        if (i == 1) {
            event = Lifecycle.Event.ON_CREATE;
        } else if (i != 2) {
            event = (i == 3 || i == 4) ? Lifecycle.Event.ON_RESUME : Lifecycle.Event.ON_DESTROY;
        } else {
            event = Lifecycle.Event.ON_START;
        }
        this.e.onNext(event);
    }

    public Lifecycle.Event T() {
        return (Lifecycle.Event) this.e.V();
    }
}
