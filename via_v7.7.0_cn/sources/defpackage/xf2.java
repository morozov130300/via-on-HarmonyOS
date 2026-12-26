package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xf2 implements ry0 {
    public final p92 a;
    public final p92 b;

    public xf2(p92 p92Var, p92 p92Var2) {
        this.a = p92Var;
        this.b = p92Var2;
    }

    public static xf2 a(p92 p92Var, p92 p92Var2) {
        return new xf2(p92Var, p92Var2);
    }

    public static wf2 c(lk lkVar, ca3 ca3Var) {
        return new wf2(lkVar, ca3Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wf2 get() {
        return c((lk) this.a.get(), (ca3) this.b.get());
    }
}
