package androidx.lifecycle;

import defpackage.ql1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SingleGeneratedAdapterObserver implements d {
    public final b c;

    public SingleGeneratedAdapterObserver(b bVar) {
        bVar.getClass();
        this.c = bVar;
    }

    @Override // androidx.lifecycle.d
    public void b(ql1 ql1Var, Lifecycle.Event event) {
        ql1Var.getClass();
        event.getClass();
        this.c.a(ql1Var, event, false, null);
        this.c.a(ql1Var, event, true, null);
    }
}
