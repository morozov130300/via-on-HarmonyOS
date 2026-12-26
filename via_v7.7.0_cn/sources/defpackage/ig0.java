package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ig0 implements sy0 {
    public final p92 a;
    public final p92 b;
    public final p92 c;
    public final p92 d;
    public final p92 e;

    public ig0(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4, p92 p92Var5) {
        this.a = p92Var;
        this.b = p92Var2;
        this.c = p92Var3;
        this.d = p92Var4;
        this.e = p92Var5;
    }

    public static ig0 a(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4, p92 p92Var5) {
        return new ig0(p92Var, p92Var2, p92Var3, p92Var4, p92Var5);
    }

    public static hg0 c(Executor executor, z9 z9Var, kr3 kr3Var, ax0 ax0Var, x73 x73Var) {
        return new hg0(executor, z9Var, kr3Var, ax0Var, x73Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hg0 get() {
        return c((Executor) this.a.get(), (z9) this.b.get(), (kr3) this.c.get(), (ax0) this.d.get(), (x73) this.e.get());
    }
}
