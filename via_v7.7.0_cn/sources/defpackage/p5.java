package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p5 implements ry0 {
    public final p92 a;

    public p5(p92 p92Var) {
        this.a = p92Var;
    }

    public static p5 a(p92 p92Var) {
        return new p5(p92Var);
    }

    public static o5 c(Context context) {
        return new o5(context);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o5 get() {
        return c((Context) this.a.get());
    }
}
