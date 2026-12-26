package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class c22 implements ry0 {
    public final p92 a;
    public final p92 b;

    public c22(p92 p92Var, p92 p92Var2) {
        this.a = p92Var;
        this.b = p92Var2;
    }

    public static c22 a(p92 p92Var, p92 p92Var2) {
        return new c22(p92Var, p92Var2);
    }

    public static b22 c(o03 o03Var, r82 r82Var) {
        return new b22(o03Var, r82Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b22 get() {
        return c((o03) this.a.get(), (r82) this.b.get());
    }
}
