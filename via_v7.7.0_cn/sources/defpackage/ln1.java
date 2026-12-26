package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ln1 implements ry0 {
    public final p92 a;

    public ln1(p92 p92Var) {
        this.a = p92Var;
    }

    public static ln1 a(p92 p92Var) {
        return new ln1(p92Var);
    }

    public static kn1 c(Context context) {
        return new kn1(context);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public kn1 get() {
        return c((Context) this.a.get());
    }
}
