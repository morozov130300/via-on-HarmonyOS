package androidx.lifecycle;

import defpackage.ql1;
import defpackage.xu;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleController implements d {
    public final String c;
    public final i e;
    public boolean m;

    public SavedStateHandleController(String str, i iVar) {
        str.getClass();
        iVar.getClass();
        this.c = str;
        this.e = iVar;
    }

    public final void a(androidx.savedstate.a aVar, Lifecycle lifecycle) {
        aVar.getClass();
        lifecycle.getClass();
        if (this.m) {
            xu.a("Already attached to lifecycleOwner");
            return;
        }
        this.m = true;
        lifecycle.a(this);
        aVar.g(this.c, this.e.c());
    }

    @Override // androidx.lifecycle.d
    public void b(ql1 ql1Var, Lifecycle.Event event) {
        ql1Var.getClass();
        event.getClass();
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.m = false;
            ql1Var.e0().c(this);
        }
    }

    public final i e() {
        return this.e;
    }

    public final boolean g() {
        return this.m;
    }
}
