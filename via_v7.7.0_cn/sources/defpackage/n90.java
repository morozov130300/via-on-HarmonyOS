package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class n90 implements sy0 {
    public final p92 a;
    public final p92 b;
    public final p92 c;

    public n90(p92 p92Var, p92 p92Var2, p92 p92Var3) {
        this.a = p92Var;
        this.b = p92Var2;
        this.c = p92Var3;
    }

    public static n90 a(p92 p92Var, p92 p92Var2, p92 p92Var3) {
        return new n90(p92Var, p92Var2, p92Var3);
    }

    public static m90 c(Context context, uy uyVar, uy uyVar2) {
        return new m90(context, uyVar, uyVar2);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m90 get() {
        return c((Context) this.a.get(), (uy) this.b.get(), (uy) this.c.get());
    }
}
