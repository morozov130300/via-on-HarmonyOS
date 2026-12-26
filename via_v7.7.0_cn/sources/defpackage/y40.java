package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class y40 implements ry0 {
    public final p92 a;
    public final p92 b;
    public final p92 c;

    public y40(p92 p92Var, p92 p92Var2, p92 p92Var3) {
        this.a = p92Var;
        this.b = p92Var2;
        this.c = p92Var3;
    }

    public static y40 a(p92 p92Var, p92 p92Var2, p92 p92Var3) {
        return new y40(p92Var, p92Var2, p92Var3);
    }

    public static x40 c(r82 r82Var, k60 k60Var, sq1 sq1Var) {
        return new x40(r82Var, k60Var, sq1Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x40 get() {
        return c((r82) this.a.get(), (k60) this.b.get(), (sq1) this.c.get());
    }
}
