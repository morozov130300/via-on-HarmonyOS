package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rg3 implements sy0 {
    public final p92 a;
    public final p92 b;
    public final p92 c;
    public final p92 d;
    public final p92 e;

    public rg3(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4, p92 p92Var5) {
        this.a = p92Var;
        this.b = p92Var2;
        this.c = p92Var3;
        this.d = p92Var4;
        this.e = p92Var5;
    }

    public static rg3 a(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4, p92 p92Var5) {
        return new rg3(p92Var, p92Var2, p92Var3, p92Var4, p92Var5);
    }

    public static pg3 c(uy uyVar, uy uyVar2, rk2 rk2Var, ji3 ji3Var, ir3 ir3Var) {
        return new pg3(uyVar, uyVar2, rk2Var, ji3Var, ir3Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public pg3 get() {
        return c((uy) this.a.get(), (uy) this.b.get(), (rk2) this.c.get(), (ji3) this.d.get(), (ir3) this.e.get());
    }
}
