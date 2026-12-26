package androidx.lifecycle;

import defpackage.cj1;
import defpackage.nl1;
import defpackage.ql1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends nl1 implements d {
    public final Lifecycle c;
    public final kotlin.coroutines.b e;

    public kotlin.coroutines.b a() {
        return this.e;
    }

    @Override // androidx.lifecycle.d
    public void b(ql1 ql1Var, Lifecycle.Event event) {
        ql1Var.getClass();
        event.getClass();
        if (e().b().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            e().c(this);
            cj1.b(a(), null, 1, null);
        }
    }

    public Lifecycle e() {
        return this.c;
    }
}
