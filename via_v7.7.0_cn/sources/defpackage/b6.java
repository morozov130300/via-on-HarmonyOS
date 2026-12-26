package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b6 implements ry0 {
    public final y5 a;
    public final p92 b;

    public b6(y5 y5Var, p92 p92Var) {
        this.a = y5Var;
        this.b = p92Var;
    }

    public static b6 a(y5 y5Var, p92 p92Var) {
        return new b6(y5Var, p92Var);
    }

    public static k60 c(y5 y5Var, Context context) {
        return (k60) e82.b(y5Var.d(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k60 get() {
        return c(this.a, (Context) this.b.get());
    }
}
