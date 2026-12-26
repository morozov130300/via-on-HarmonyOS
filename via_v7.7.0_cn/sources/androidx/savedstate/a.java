package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d;
import androidx.savedstate.a;
import defpackage.ai1;
import defpackage.py1;
import defpackage.qj2;
import defpackage.ql1;
import defpackage.xe0;
import defpackage.xu;
import defpackage.zj2;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final b g = new b(null);
    public boolean b;
    public Bundle c;
    public boolean d;
    public Recreator.b e;
    public final qj2 a = new qj2();
    public boolean f = true;

    /* JADX INFO: renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface InterfaceC0018a {
        void a(zj2 zj2Var);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        Bundle b();
    }

    public static void a(a aVar, ql1 ql1Var, Lifecycle.Event event) {
        aVar.getClass();
        ql1Var.getClass();
        event.getClass();
        if (event == Lifecycle.Event.ON_START) {
            aVar.f = true;
        } else if (event == Lifecycle.Event.ON_STOP) {
            aVar.f = false;
        }
    }

    public final Bundle b(String str) {
        str.getClass();
        if (!this.d) {
            xu.a("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
            return null;
        }
        Bundle bundle = this.c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.c = null;
        return bundle2;
    }

    public final c c(String str) {
        str.getClass();
        for (Map.Entry entry : this.a) {
            entry.getClass();
            String str2 = (String) entry.getKey();
            c cVar = (c) entry.getValue();
            if (ai1.a(str2, str)) {
                return cVar;
            }
        }
        return null;
    }

    public final void d(Lifecycle lifecycle) {
        lifecycle.getClass();
        if (this.b) {
            xu.a("SavedStateRegistry was already attached.");
        } else {
            lifecycle.a(new d() { // from class: xj2
                @Override // androidx.lifecycle.d
                public final void b(ql1 ql1Var, Lifecycle.Event event) {
                    a.a(this.c, ql1Var, event);
                }
            });
            this.b = true;
        }
    }

    public final void e(Bundle bundle) {
        if (!this.b) {
            xu.a("You must call performAttach() before calling performRestore(Bundle).");
        } else if (this.d) {
            xu.a("SavedStateRegistry was already restored.");
        } else {
            this.c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            this.d = true;
        }
    }

    public final void f(Bundle bundle) {
        bundle.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        qj2.d dVarG = this.a.g();
        dVarG.getClass();
        while (dVarG.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarG.next();
            bundle2.putBundle((String) entry.getKey(), ((c) entry.getValue()).b());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void g(String str, c cVar) {
        str.getClass();
        cVar.getClass();
        if (((c) this.a.n(str, cVar)) == null) {
            return;
        }
        py1.a("SavedStateProvider with the given key is already registered");
    }

    public final void h(Class cls) {
        cls.getClass();
        if (!this.f) {
            xu.a("Can not perform this action after onSaveInstanceState");
            return;
        }
        Recreator.b bVar = this.e;
        if (bVar == null) {
            bVar = new Recreator.b(this);
        }
        this.e = bVar;
        try {
            cls.getDeclaredConstructor(null);
            Recreator.b bVar2 = this.e;
            if (bVar2 != null) {
                bVar2.a(cls.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b {
        public /* synthetic */ b(xe0 xe0Var) {
            this();
        }

        public b() {
        }
    }
}
