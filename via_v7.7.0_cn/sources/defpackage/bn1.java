package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bn1 implements ry0 {
    public final p92 a;

    public bn1(p92 p92Var) {
        this.a = p92Var;
    }

    public static bn1 a(p92 p92Var) {
        return new bn1(p92Var);
    }

    public static an1 c(oc0 oc0Var) {
        return new an1(oc0Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public an1 get() {
        return c((oc0) this.a.get());
    }
}
