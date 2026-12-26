package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b10 {
    public static Object a(c10 c10Var, ua2 ua2Var) {
        q92 q92VarG = c10Var.g(ua2Var);
        if (q92VarG == null) {
            return null;
        }
        return q92VarG.get();
    }

    public static Object b(c10 c10Var, Class cls) {
        return c10Var.h(ua2.b(cls));
    }

    public static rh0 c(c10 c10Var, Class cls) {
        return c10Var.f(ua2.b(cls));
    }

    public static q92 d(c10 c10Var, Class cls) {
        return c10Var.g(ua2.b(cls));
    }

    public static Set e(c10 c10Var, ua2 ua2Var) {
        return (Set) c10Var.d(ua2Var).get();
    }

    public static Set f(c10 c10Var, Class cls) {
        return c10Var.b(ua2.b(cls));
    }
}
