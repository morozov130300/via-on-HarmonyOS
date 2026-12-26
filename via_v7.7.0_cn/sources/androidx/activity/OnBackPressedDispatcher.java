package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d;
import defpackage.ai1;
import defpackage.m20;
import defpackage.ql1;
import defpackage.t6;
import defpackage.uh3;
import defpackage.uw;
import defpackage.uy1;
import defpackage.v9;
import defpackage.vy1;
import defpackage.w61;
import defpackage.y61;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    public final Runnable a;
    public final m20 b;
    public final t6 c;
    public uy1 d;
    public OnBackInvokedCallback e;
    public OnBackInvokedDispatcher f;
    public boolean g;
    public boolean h;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class LifecycleOnBackPressedCancellable implements d, uw {
        public final Lifecycle c;
        public final uy1 e;
        public uw m;
        public final /* synthetic */ OnBackPressedDispatcher n;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, Lifecycle lifecycle, uy1 uy1Var) {
            lifecycle.getClass();
            uy1Var.getClass();
            this.n = onBackPressedDispatcher;
            this.c = lifecycle;
            this.e = uy1Var;
            lifecycle.a(this);
        }

        @Override // androidx.lifecycle.d
        public void b(ql1 ql1Var, Lifecycle.Event event) {
            ql1Var.getClass();
            event.getClass();
            if (event == Lifecycle.Event.ON_START) {
                this.m = this.n.i(this.e);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                uw uwVar = this.m;
                if (uwVar != null) {
                    uwVar.cancel();
                }
            }
        }

        @Override // defpackage.uw
        public void cancel() {
            this.c.c(this);
            this.e.i(this);
            uw uwVar = this.m;
            if (uwVar != null) {
                uwVar.cancel();
            }
            this.m = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public static final a a = new a();

        public static void a(w61 w61Var) {
            w61Var.getClass();
            w61Var.invoke();
        }

        public final OnBackInvokedCallback b(final w61 w61Var) {
            w61Var.getClass();
            return new OnBackInvokedCallback() { // from class: wy1
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.a.a(w61Var);
                }
            };
        }

        public final void c(Object obj, int i, Object obj2) {
            obj.getClass();
            obj2.getClass();
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
        }

        public final void d(Object obj, Object obj2) {
            obj.getClass();
            obj2.getClass();
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public static final b a = new b();

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class a implements OnBackAnimationCallback {
            public final /* synthetic */ y61 a;
            public final /* synthetic */ y61 b;
            public final /* synthetic */ w61 c;
            public final /* synthetic */ w61 d;

            public a(y61 y61Var, y61 y61Var2, w61 w61Var, w61 w61Var2) {
                this.a = y61Var;
                this.b = y61Var2;
                this.c = w61Var;
                this.d = w61Var2;
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackCancelled() {
                this.d.invoke();
            }

            @Override // android.window.OnBackInvokedCallback
            public void onBackInvoked() {
                this.c.invoke();
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackProgressed(BackEvent backEvent) {
                backEvent.getClass();
                this.b.invoke(new v9(backEvent));
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackStarted(BackEvent backEvent) {
                backEvent.getClass();
                this.a.invoke(new v9(backEvent));
            }
        }

        public final OnBackInvokedCallback a(y61 y61Var, y61 y61Var2, w61 w61Var, w61 w61Var2) {
            y61Var.getClass();
            y61Var2.getClass();
            w61Var.getClass();
            w61Var2.getClass();
            return new a(y61Var, y61Var2, w61Var, w61Var2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class c implements uw {
        public final uy1 c;
        public final /* synthetic */ OnBackPressedDispatcher e;

        public c(OnBackPressedDispatcher onBackPressedDispatcher, uy1 uy1Var) {
            uy1Var.getClass();
            this.e = onBackPressedDispatcher;
            this.c = uy1Var;
        }

        @Override // defpackage.uw
        public void cancel() {
            this.e.c.remove(this.c);
            if (ai1.a(this.e.d, this.c)) {
                this.c.c();
                this.e.d = null;
            }
            this.c.i(this);
            w61 w61VarB = this.c.b();
            if (w61VarB != null) {
                w61VarB.invoke();
            }
            this.c.k(null);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable, m20 m20Var) {
        this.a = runnable;
        this.b = m20Var;
        this.c = new t6();
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.e = i >= 34 ? b.a.a(new y61() { // from class: androidx.activity.OnBackPressedDispatcher.1
                {
                    super(1);
                }

                public final void invoke(v9 v9Var) {
                    v9Var.getClass();
                    OnBackPressedDispatcher.this.m(v9Var);
                }

                @Override // defpackage.y61
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((v9) obj);
                    return uh3.a;
                }
            }, new y61() { // from class: androidx.activity.OnBackPressedDispatcher.2
                {
                    super(1);
                }

                public final void invoke(v9 v9Var) {
                    v9Var.getClass();
                    OnBackPressedDispatcher.this.l(v9Var);
                }

                @Override // defpackage.y61
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((v9) obj);
                    return uh3.a;
                }
            }, new w61() { // from class: androidx.activity.OnBackPressedDispatcher.3
                {
                    super(0);
                }

                @Override // defpackage.w61
                public /* bridge */ /* synthetic */ Object invoke() {
                    m0invoke();
                    return uh3.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m0invoke() {
                    OnBackPressedDispatcher.this.k();
                }
            }, new w61() { // from class: androidx.activity.OnBackPressedDispatcher.4
                {
                    super(0);
                }

                @Override // defpackage.w61
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1invoke();
                    return uh3.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1invoke() {
                    OnBackPressedDispatcher.this.j();
                }
            }) : a.a.b(new w61() { // from class: androidx.activity.OnBackPressedDispatcher.5
                {
                    super(0);
                }

                @Override // defpackage.w61
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2invoke();
                    return uh3.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2invoke() {
                    OnBackPressedDispatcher.this.k();
                }
            });
        }
    }

    public final void h(ql1 ql1Var, uy1 uy1Var) {
        ql1Var.getClass();
        uy1Var.getClass();
        Lifecycle lifecycleE0 = ql1Var.e0();
        if (lifecycleE0.b() == Lifecycle.State.DESTROYED) {
            return;
        }
        uy1Var.a(new LifecycleOnBackPressedCancellable(this, lifecycleE0, uy1Var));
        p();
        uy1Var.k(new OnBackPressedDispatcher$addCallback$1(this));
    }

    public final uw i(uy1 uy1Var) {
        uy1Var.getClass();
        this.c.add(uy1Var);
        c cVar = new c(this, uy1Var);
        uy1Var.a(cVar);
        p();
        uy1Var.k(new OnBackPressedDispatcher$addCancellableCallback$1(this));
        return cVar;
    }

    public final void j() {
        Object objPrevious;
        uy1 uy1Var = this.d;
        if (uy1Var == null) {
            t6 t6Var = this.c;
            ListIterator<E> listIterator = t6Var.listIterator(t6Var.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((uy1) objPrevious).g());
            uy1Var = (uy1) objPrevious;
        }
        this.d = null;
        if (uy1Var != null) {
            uy1Var.c();
        }
    }

    public final void k() {
        Object objPrevious;
        uy1 uy1Var = this.d;
        if (uy1Var == null) {
            t6 t6Var = this.c;
            ListIterator<E> listIterator = t6Var.listIterator(t6Var.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((uy1) objPrevious).g());
            uy1Var = (uy1) objPrevious;
        }
        this.d = null;
        if (uy1Var != null) {
            uy1Var.d();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void l(v9 v9Var) {
        Object objPrevious;
        uy1 uy1Var = this.d;
        if (uy1Var == null) {
            t6 t6Var = this.c;
            ListIterator<E> listIterator = t6Var.listIterator(t6Var.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((uy1) objPrevious).g());
            uy1Var = (uy1) objPrevious;
        }
        if (uy1Var != null) {
            uy1Var.e(v9Var);
        }
    }

    public final void m(v9 v9Var) {
        Object objPrevious;
        t6 t6Var = this.c;
        ListIterator<E> listIterator = t6Var.listIterator(t6Var.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((uy1) objPrevious).g());
        uy1 uy1Var = (uy1) objPrevious;
        this.d = uy1Var;
        if (uy1Var != null) {
            uy1Var.f(v9Var);
        }
    }

    public final void n(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        onBackInvokedDispatcher.getClass();
        this.f = onBackInvokedDispatcher;
        o(this.h);
    }

    public final void o(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f;
        OnBackInvokedCallback onBackInvokedCallback = this.e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z && !this.g) {
            a.a.c(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.g = true;
        } else {
            if (z || !this.g) {
                return;
            }
            a.a.d(onBackInvokedDispatcher, onBackInvokedCallback);
            this.g = false;
        }
    }

    public final void p() {
        boolean z = this.h;
        t6 t6Var = this.c;
        boolean z2 = false;
        if (!vy1.a(t6Var) || !t6Var.isEmpty()) {
            Iterator<E> it = t6Var.iterator();
            while (it.hasNext()) {
                if (((uy1) it.next()).g()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.h = z2;
        if (z2 != z) {
            m20 m20Var = this.b;
            if (m20Var != null) {
                m20Var.accept(Boolean.valueOf(z2));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z2);
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }
}
