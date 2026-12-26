package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jr3 implements sy0 {
    public final p92 a;
    public final p92 b;
    public final p92 c;
    public final p92 d;

    public jr3(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4) {
        this.a = p92Var;
        this.b = p92Var2;
        this.c = p92Var3;
        this.d = p92Var4;
    }

    public static jr3 a(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4) {
        return new jr3(p92Var, p92Var2, p92Var3, p92Var4);
    }

    public static ir3 c(Executor executor, ax0 ax0Var, kr3 kr3Var, x73 x73Var) {
        return new ir3(executor, ax0Var, kr3Var, x73Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ir3 get() {
        return c((Executor) this.a.get(), (ax0) this.b.get(), (kr3) this.c.get(), (x73) this.d.get());
    }
}
