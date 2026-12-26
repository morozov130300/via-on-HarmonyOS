package defpackage;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.Recreator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yj2 {
    public static final a d = new a(null);
    public final zj2 a;
    public final androidx.savedstate.a b;
    public boolean c;

    public yj2(zj2 zj2Var) {
        this.a = zj2Var;
        this.b = new androidx.savedstate.a();
    }

    public static final yj2 a(zj2 zj2Var) {
        return d.a(zj2Var);
    }

    public final androidx.savedstate.a b() {
        return this.b;
    }

    public final void c() {
        Lifecycle lifecycleE0 = this.a.e0();
        if (lifecycleE0.b() != Lifecycle.State.INITIALIZED) {
            xu.a("Restarter must be created only during owner's initialization stage");
            return;
        }
        lifecycleE0.a(new Recreator(this.a));
        this.b.d(lifecycleE0);
        this.c = true;
    }

    public final void d(Bundle bundle) {
        if (!this.c) {
            c();
        }
        Lifecycle lifecycleE0 = this.a.e0();
        if (!lifecycleE0.b().isAtLeast(Lifecycle.State.STARTED)) {
            this.b.e(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycleE0.b()).toString());
    }

    public final void e(Bundle bundle) {
        bundle.getClass();
        this.b.f(bundle);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final yj2 a(zj2 zj2Var) {
            zj2Var.getClass();
            return new yj2(zj2Var, null);
        }

        public a() {
        }
    }

    public /* synthetic */ yj2(zj2 zj2Var, xe0 xe0Var) {
        this(zj2Var);
    }
}
