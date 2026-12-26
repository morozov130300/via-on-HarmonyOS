package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class iy1 implements ry0 {
    public final p92 a;

    public iy1(p92 p92Var) {
        this.a = p92Var;
    }

    public static iy1 a(p92 p92Var) {
        return new iy1(p92Var);
    }

    public static hy1 c(ky1 ky1Var) {
        return new hy1(ky1Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hy1 get() {
        return c((ky1) this.a.get());
    }
}
