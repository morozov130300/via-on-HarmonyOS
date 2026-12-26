package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a6 implements ry0 {
    public final y5 a;
    public final p92 b;
    public final p92 c;
    public final p92 d;

    public a6(y5 y5Var, p92 p92Var, p92 p92Var2, p92 p92Var3) {
        this.a = y5Var;
        this.b = p92Var;
        this.c = p92Var2;
        this.d = p92Var3;
    }

    public static a6 a(y5 y5Var, p92 p92Var, p92 p92Var2, p92 p92Var3) {
        return new a6(y5Var, p92Var, p92Var2, p92Var3);
    }

    public static ae c(y5 y5Var, Context context, r82 r82Var, rp3 rp3Var) {
        return (ae) e82.b(y5Var.c(context, r82Var, rp3Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ae get() {
        return c(this.a, (Context) this.b.get(), (r82) this.c.get(), (rp3) this.d.get());
    }
}
