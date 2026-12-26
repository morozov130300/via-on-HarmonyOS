package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class fn1 implements ry0 {
    public final p92 a;

    public fn1(p92 p92Var) {
        this.a = p92Var;
    }

    public static fn1 a(p92 p92Var) {
        return new fn1(p92Var);
    }

    public static en1 c(oc0 oc0Var) {
        return new en1(oc0Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public en1 get() {
        return c((oc0) this.a.get());
    }
}
