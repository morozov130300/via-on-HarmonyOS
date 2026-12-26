package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tg0 implements ry0 {
    public final p92 a;

    public tg0(p92 p92Var) {
        this.a = p92Var;
    }

    public static tg0 a(p92 p92Var) {
        return new tg0(p92Var);
    }

    public static sg0 c(p03 p03Var) {
        return new sg0(p03Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public sg0 get() {
        return c((p03) this.a.get());
    }
}
