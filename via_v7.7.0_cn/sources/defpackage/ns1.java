package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ns1 implements sy0 {
    public final p92 a;
    public final p92 b;

    public ns1(p92 p92Var, p92 p92Var2) {
        this.a = p92Var;
        this.b = p92Var2;
    }

    public static ns1 a(p92 p92Var, p92 p92Var2) {
        return new ns1(p92Var, p92Var2);
    }

    public static ms1 c(Context context, Object obj) {
        return new ms1(context, (m90) obj);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ms1 get() {
        return c((Context) this.a.get(), this.b.get());
    }
}
