package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ih0 implements ry0 {
    public final p92 a;
    public final p92 b;

    public ih0(p92 p92Var, p92 p92Var2) {
        this.a = p92Var;
        this.b = p92Var2;
    }

    public static ih0 a(p92 p92Var, p92 p92Var2) {
        return new ih0(p92Var, p92Var2);
    }

    public static hh0 c(o5 o5Var, da3 da3Var) {
        return new hh0(o5Var, da3Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hh0 get() {
        return c((o5) this.a.get(), (da3) this.b.get());
    }
}
