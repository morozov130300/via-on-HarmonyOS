package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ex0 implements sy0 {
    public final p92 a;

    public ex0(p92 p92Var) {
        this.a = p92Var;
    }

    public static ex0 a(p92 p92Var) {
        return new ex0(p92Var);
    }

    public static String c(Context context) {
        return (String) b82.c(cx0.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c((Context) this.a.get());
    }
}
