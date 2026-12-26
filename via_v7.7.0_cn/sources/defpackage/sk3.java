package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sk3 implements ry0 {
    public final p92 a;
    public final p92 b;
    public final p92 c;

    public sk3(p92 p92Var, p92 p92Var2, p92 p92Var3) {
        this.a = p92Var;
        this.b = p92Var2;
        this.c = p92Var3;
    }

    public static sk3 a(p92 p92Var, p92 p92Var2, p92 p92Var3) {
        return new sk3(p92Var, p92Var2, p92Var3);
    }

    public static rk3 c(lk lkVar, o03 o03Var, r82 r82Var) {
        return new rk3(lkVar, o03Var, r82Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public rk3 get() {
        return c((lk) this.a.get(), (o03) this.b.get(), (r82) this.c.get());
    }
}
