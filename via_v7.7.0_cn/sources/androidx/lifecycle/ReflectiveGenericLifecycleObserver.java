package androidx.lifecycle;

import defpackage.ql1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements d {
    public final Object c;
    public final a.C0008a e;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.c = obj;
        this.e = a.c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.d
    public void b(ql1 ql1Var, Lifecycle.Event event) {
        this.e.a(ql1Var, event, this.c);
    }
}
