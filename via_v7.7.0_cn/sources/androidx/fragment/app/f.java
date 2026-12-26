package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import defpackage.uh3;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final FragmentManager a;
    public final CopyOnWriteArrayList b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public final FragmentManager.k a;
        public final boolean b;

        public a(FragmentManager.k kVar, boolean z) {
            kVar.getClass();
            this.a = kVar;
            this.b = z;
        }

        public final FragmentManager.k a() {
            return this.a;
        }

        public final boolean b() {
            return this.b;
        }
    }

    public f(FragmentManager fragmentManager) {
        fragmentManager.getClass();
        this.a = fragmentManager;
        this.b = new CopyOnWriteArrayList();
    }

    public final void a(Fragment fragment, Bundle bundle, boolean z) {
        fragment.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().a(fragment, bundle, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().a(this.a, fragment, bundle);
            }
        }
    }

    public final void b(Fragment fragment, boolean z) {
        fragment.getClass();
        Context contextQ = this.a.B0().q();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().b(fragment, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().b(this.a, fragment, contextQ);
            }
        }
    }

    public final void c(Fragment fragment, Bundle bundle, boolean z) {
        fragment.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().c(fragment, bundle, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().c(this.a, fragment, bundle);
            }
        }
    }

    public final void d(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().d(fragment, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().d(this.a, fragment);
            }
        }
    }

    public final void e(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().e(fragment, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().e(this.a, fragment);
            }
        }
    }

    public final void f(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().f(fragment, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().f(this.a, fragment);
            }
        }
    }

    public final void g(Fragment fragment, boolean z) {
        fragment.getClass();
        Context contextQ = this.a.B0().q();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().g(fragment, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().g(this.a, fragment, contextQ);
            }
        }
    }

    public final void h(Fragment fragment, Bundle bundle, boolean z) {
        fragment.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().h(fragment, bundle, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().h(this.a, fragment, bundle);
            }
        }
    }

    public final void i(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().i(fragment, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().i(this.a, fragment);
            }
        }
    }

    public final void j(Fragment fragment, Bundle bundle, boolean z) {
        fragment.getClass();
        bundle.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().j(fragment, bundle, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().j(this.a, fragment, bundle);
            }
        }
    }

    public final void k(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().k(fragment, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().k(this.a, fragment);
            }
        }
    }

    public final void l(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().l(fragment, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().l(this.a, fragment);
            }
        }
    }

    public final void m(Fragment fragment, View view, Bundle bundle, boolean z) {
        fragment.getClass();
        view.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().m(fragment, view, bundle, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().m(this.a, fragment, view, bundle);
            }
        }
    }

    public final void n(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragmentE0 = this.a.E0();
        if (fragmentE0 != null) {
            FragmentManager fragmentManagerI0 = fragmentE0.I0();
            fragmentManagerI0.getClass();
            fragmentManagerI0.D0().n(fragment, true);
        }
        for (a aVar : this.b) {
            if (!z || aVar.b()) {
                aVar.a().n(this.a, fragment);
            }
        }
    }

    public final void o(FragmentManager.k kVar, boolean z) {
        kVar.getClass();
        this.b.add(new a(kVar, z));
    }

    public final void p(FragmentManager.k kVar) {
        kVar.getClass();
        synchronized (this.b) {
            try {
                int size = this.b.size();
                for (int i = 0; i < size; i++) {
                    if (((a) this.b.get(i)).a() == kVar) {
                        this.b.remove(i);
                        break;
                    }
                }
                uh3 uh3Var = uh3.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
