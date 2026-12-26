package androidx.lifecycle;

import defpackage.py1;
import defpackage.qf0;
import defpackage.ql1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements d {
    public final qf0 c;
    public final d e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(qf0 qf0Var, d dVar) {
        qf0Var.getClass();
        this.c = qf0Var;
        this.e = dVar;
    }

    @Override // androidx.lifecycle.d
    public void b(ql1 ql1Var, Lifecycle.Event event) {
        ql1Var.getClass();
        event.getClass();
        switch (a.a[event.ordinal()]) {
            case 1:
                this.c.k(ql1Var);
                break;
            case 2:
                this.c.d(ql1Var);
                break;
            case 3:
                this.c.j(ql1Var);
                break;
            case 4:
                this.c.f(ql1Var);
                break;
            case 5:
                this.c.c(ql1Var);
                break;
            case 6:
                this.c.i(ql1Var);
                break;
            case 7:
                py1.a("ON_ANY must not been send by anybody");
                return;
        }
        d dVar = this.e;
        if (dVar != null) {
            dVar.b(ql1Var, event);
        }
    }
}
