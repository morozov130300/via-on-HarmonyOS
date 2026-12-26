package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vm4 extends gt3 {
    public final db4 m;
    public final Map n;

    public vm4(db4 db4Var) {
        super("require");
        this.n = new HashMap();
        this.m = db4Var;
    }

    @Override // defpackage.gt3
    public final xt3 a(f54 f54Var, List list) {
        xt3 xt3Var;
        c74.h("require", 1, list);
        String strF = f54Var.b((xt3) list.get(0)).f();
        if (this.n.containsKey(strF)) {
            return (xt3) this.n.get(strF);
        }
        db4 db4Var = this.m;
        if (db4Var.a.containsKey(strF)) {
            try {
                xt3Var = (xt3) ((Callable) db4Var.a.get(strF)).call();
            } catch (Exception unused) {
                xu.a("Failed to create API implementation: ".concat(String.valueOf(strF)));
                return null;
            }
        } else {
            xt3Var = xt3.d;
        }
        if (xt3Var instanceof gt3) {
            this.n.put(strF, (gt3) xt3Var);
        }
        return xt3Var;
    }
}
