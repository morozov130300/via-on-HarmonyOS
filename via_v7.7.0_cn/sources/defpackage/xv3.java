package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xv3 extends ju3 {
    @Override // defpackage.ju3
    public final xt3 a(String str, f54 f54Var, List list) {
        if (str == null || str.isEmpty() || !f54Var.h(str)) {
            bv.a("Command not found: %s", new Object[]{str});
            return null;
        }
        xt3 xt3VarD = f54Var.d(str);
        if (xt3VarD instanceof gt3) {
            return ((gt3) xt3VarD).a(f54Var, list);
        }
        bv.a("Function %s is not defined", new Object[]{str});
        return null;
    }
}
