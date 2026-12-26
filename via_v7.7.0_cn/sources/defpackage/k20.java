package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class k20 implements fv2 {
    public final AtomicReference a;

    public k20(fv2 fv2Var) {
        fv2Var.getClass();
        this.a = new AtomicReference(fv2Var);
    }

    @Override // defpackage.fv2
    public Iterator iterator() {
        fv2 fv2Var = (fv2) this.a.getAndSet(null);
        if (fv2Var != null) {
            return fv2Var.iterator();
        }
        xu.a("This sequence can be consumed only once.");
        return null;
    }
}
