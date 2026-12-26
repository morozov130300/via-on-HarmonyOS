package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class op0 implements ry0 {
    public final p92 a;
    public final p92 b;

    public op0(p92 p92Var, p92 p92Var2) {
        this.a = p92Var;
        this.b = p92Var2;
    }

    public static op0 a(p92 p92Var, p92 p92Var2) {
        return new op0(p92Var, p92Var2);
    }

    public static np0 c(lk lkVar, cj cjVar) {
        return new np0(lkVar, cjVar);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public np0 get() {
        return c((lk) this.a.get(), (cj) this.b.get());
    }
}
