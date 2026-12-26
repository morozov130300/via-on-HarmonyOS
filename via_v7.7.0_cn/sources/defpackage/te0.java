package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class te0 implements ry0 {
    public final p92 a;
    public final p92 b;
    public final p92 c;
    public final p92 d;
    public final p92 e;

    public te0(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4, p92 p92Var5) {
        this.a = p92Var;
        this.b = p92Var2;
        this.c = p92Var3;
        this.d = p92Var4;
        this.e = p92Var5;
    }

    public static te0 a(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4, p92 p92Var5) {
        return new te0(p92Var, p92Var2, p92Var3, p92Var4, p92Var5);
    }

    public static se0 c(ah ahVar, uc1 uc1Var, hz0 hz0Var, xl2 xl2Var, tw2 tw2Var) {
        return new se0(ahVar, uc1Var, hz0Var, xl2Var, tw2Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public se0 get() {
        return c((ah) this.a.get(), (uc1) this.b.get(), (hz0) this.c.get(), (xl2) this.d.get(), (tw2) this.e.get());
    }
}
