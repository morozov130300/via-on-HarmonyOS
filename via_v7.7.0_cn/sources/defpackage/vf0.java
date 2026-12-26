package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vf0 implements ry0 {
    public final p92 a;

    public vf0(p92 p92Var) {
        this.a = p92Var;
    }

    public static vf0 a(p92 p92Var) {
        return new vf0(p92Var);
    }

    public static uf0 c(ly1 ly1Var) {
        return new uf0(ly1Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public uf0 get() {
        return c((ly1) this.a.get());
    }
}
