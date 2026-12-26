package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class du2 implements ry0 {
    public final p92 a;

    public du2(p92 p92Var) {
        this.a = p92Var;
    }

    public static du2 a(p92 p92Var) {
        return new du2(p92Var);
    }

    public static cu2 c(cj cjVar) {
        return new cu2(cjVar);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public cu2 get() {
        return c((cj) this.a.get());
    }
}
