package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ak0 extends s {
    public final Iterator m;
    public final y61 n;
    public final HashSet o;

    public ak0(Iterator it, y61 y61Var) {
        it.getClass();
        y61Var.getClass();
        this.m = it;
        this.n = y61Var;
        this.o = new HashSet();
    }

    @Override // defpackage.s
    public void a() {
        while (this.m.hasNext()) {
            Object next = this.m.next();
            if (this.o.add(this.n.invoke(next))) {
                c(next);
                return;
            }
        }
        b();
    }
}
