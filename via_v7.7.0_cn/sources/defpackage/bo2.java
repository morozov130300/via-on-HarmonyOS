package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bo2 implements ry0 {
    public final p92 a;

    public bo2(p92 p92Var) {
        this.a = p92Var;
    }

    public static bo2 a(p92 p92Var) {
        return new bo2(p92Var);
    }

    public static ao2 c(jb3 jb3Var) {
        return new ao2(jb3Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ao2 get() {
        return c((jb3) this.a.get());
    }
}
