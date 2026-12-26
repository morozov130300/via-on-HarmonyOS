package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zc3 implements ry0 {
    public final p92 a;
    public final p92 b;

    public zc3(p92 p92Var, p92 p92Var2) {
        this.a = p92Var;
        this.b = p92Var2;
    }

    public static zc3 a(p92 p92Var, p92 p92Var2) {
        return new zc3(p92Var, p92Var2);
    }

    public static yc3 c(o03 o03Var, r82 r82Var) {
        return new yc3(o03Var, r82Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yc3 get() {
        return c((o03) this.a.get(), (r82) this.b.get());
    }
}
