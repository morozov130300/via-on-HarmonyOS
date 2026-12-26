package defpackage;

import android.app.Application;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class z5 implements ry0 {
    public final y5 a;
    public final p92 b;

    public z5(y5 y5Var, p92 p92Var) {
        this.a = y5Var;
        this.b = p92Var;
    }

    public static z5 a(y5 y5Var, p92 p92Var) {
        return new z5(y5Var, p92Var);
    }

    public static Context c(y5 y5Var, Application application) {
        return (Context) e82.b(y5Var.b(application), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return c(this.a, (Application) this.b.get());
    }
}
