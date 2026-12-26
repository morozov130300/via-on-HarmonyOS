package defpackage;

import android.content.Context;
import mark.via.syncing.manager.SyncingManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i6 implements ry0 {
    public final y5 a;
    public final p92 b;
    public final p92 c;
    public final p92 d;

    public i6(y5 y5Var, p92 p92Var, p92 p92Var2, p92 p92Var3) {
        this.a = y5Var;
        this.b = p92Var;
        this.c = p92Var2;
        this.d = p92Var3;
    }

    public static i6 a(y5 y5Var, p92 p92Var, p92 p92Var2, p92 p92Var3) {
        return new i6(y5Var, p92Var, p92Var2, p92Var3);
    }

    public static SyncingManager c(y5 y5Var, Context context, r82 r82Var, en1 en1Var) {
        return (SyncingManager) e82.b(y5Var.k(context, r82Var, en1Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SyncingManager get() {
        return c(this.a, (Context) this.b.get(), (r82) this.c.get(), (en1) this.d.get());
    }
}
