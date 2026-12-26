package defpackage;

import androidx.lifecycle.k;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qg1 implements k.b {
    public final xm3[] a;

    public qg1(xm3... xm3VarArr) {
        xm3VarArr.getClass();
        this.a = xm3VarArr;
    }

    @Override // androidx.lifecycle.k.b
    public /* synthetic */ wm3 a(Class cls) {
        return ym3.a(this, cls);
    }

    @Override // androidx.lifecycle.k.b
    public wm3 b(Class cls, o90 o90Var) {
        cls.getClass();
        o90Var.getClass();
        wm3 wm3Var = null;
        for (xm3 xm3Var : this.a) {
            if (ai1.a(xm3Var.a(), cls)) {
                Object objInvoke = xm3Var.b().invoke(o90Var);
                wm3Var = objInvoke instanceof wm3 ? (wm3) objInvoke : null;
            }
        }
        if (wm3Var != null) {
            return wm3Var;
        }
        py1.a("No initializer set for given class ".concat(cls.getName()));
        return null;
    }
}
