package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class re0 implements ry0 {
    public final p92 a;

    public re0(p92 p92Var) {
        this.a = p92Var;
    }

    public static re0 a(p92 p92Var) {
        return new re0(p92Var);
    }

    public static qe0 c(dj djVar) {
        return new qe0(djVar);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qe0 get() {
        return c((dj) this.a.get());
    }
}
