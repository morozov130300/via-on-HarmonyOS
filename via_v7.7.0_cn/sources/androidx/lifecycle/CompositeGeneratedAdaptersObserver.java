package androidx.lifecycle;

import defpackage.os1;
import defpackage.ql1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class CompositeGeneratedAdaptersObserver implements d {
    public final b[] c;

    public CompositeGeneratedAdaptersObserver(b[] bVarArr) {
        bVarArr.getClass();
        this.c = bVarArr;
    }

    @Override // androidx.lifecycle.d
    public void b(ql1 ql1Var, Lifecycle.Event event) {
        ql1Var.getClass();
        event.getClass();
        os1 os1Var = new os1();
        for (b bVar : this.c) {
            bVar.a(ql1Var, event, false, os1Var);
        }
        for (b bVar2 : this.c) {
            bVar2.a(ql1Var, event, true, os1Var);
        }
    }
}
