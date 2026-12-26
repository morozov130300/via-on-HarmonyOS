package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class j6 implements ry0 {
    public final y5 a;
    public final p92 b;
    public final p92 c;

    public j6(y5 y5Var, p92 p92Var, p92 p92Var2) {
        this.a = y5Var;
        this.b = p92Var;
        this.c = p92Var2;
    }

    public static j6 a(y5 y5Var, p92 p92Var, p92 p92Var2) {
        return new j6(y5Var, p92Var, p92Var2);
    }

    public static jb3 c(y5 y5Var, Context context, r82 r82Var) {
        return (jb3) e82.b(y5Var.l(context, r82Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public jb3 get() {
        return c(this.a, (Context) this.b.get(), (r82) this.c.get());
    }
}
