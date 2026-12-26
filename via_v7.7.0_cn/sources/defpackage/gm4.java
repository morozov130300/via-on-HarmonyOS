package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gm4 extends gt3 {
    public final boolean m;
    public final boolean n;
    public final /* synthetic */ jm4 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm4(jm4 jm4Var, boolean z, boolean z2) {
        super("log");
        this.o = jm4Var;
        this.m = z;
        this.n = z2;
    }

    @Override // defpackage.gt3
    public final xt3 a(f54 f54Var, List list) {
        int i;
        c74.i("log", 1, list);
        if (list.size() == 1) {
            this.o.m.a(3, f54Var.b((xt3) list.get(0)).f(), Collections.EMPTY_LIST, this.m, this.n);
            return xt3.d;
        }
        int iB = c74.b(f54Var.b((xt3) list.get(0)).e().doubleValue());
        if (iB == 2) {
            i = 4;
        } else if (iB == 3) {
            i = 1;
        } else if (iB != 5) {
            i = iB != 6 ? 3 : 2;
        } else {
            i = 5;
        }
        String strF = f54Var.b((xt3) list.get(1)).f();
        if (list.size() == 2) {
            this.o.m.a(i, strF, Collections.EMPTY_LIST, this.m, this.n);
            return xt3.d;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 2; i2 < Math.min(list.size(), 5); i2++) {
            arrayList.add(f54Var.b((xt3) list.get(i2)).f());
        }
        this.o.m.a(i, strF, arrayList, this.m, this.n);
        return xt3.d;
    }
}
