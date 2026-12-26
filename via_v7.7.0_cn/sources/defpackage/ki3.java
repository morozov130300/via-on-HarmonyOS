package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ki3 implements sy0 {
    public final p92 a;
    public final p92 b;
    public final p92 c;
    public final p92 d;
    public final p92 e;
    public final p92 f;
    public final p92 g;
    public final p92 h;
    public final p92 i;

    public ki3(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4, p92 p92Var5, p92 p92Var6, p92 p92Var7, p92 p92Var8, p92 p92Var9) {
        this.a = p92Var;
        this.b = p92Var2;
        this.c = p92Var3;
        this.d = p92Var4;
        this.e = p92Var5;
        this.f = p92Var6;
        this.g = p92Var7;
        this.h = p92Var8;
        this.i = p92Var9;
    }

    public static ki3 a(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4, p92 p92Var5, p92 p92Var6, p92 p92Var7, p92 p92Var8, p92 p92Var9) {
        return new ki3(p92Var, p92Var2, p92Var3, p92Var4, p92Var5, p92Var6, p92Var7, p92Var8, p92Var9);
    }

    public static ji3 c(Context context, z9 z9Var, ax0 ax0Var, kr3 kr3Var, Executor executor, x73 x73Var, uy uyVar, uy uyVar2, ey eyVar) {
        return new ji3(context, z9Var, ax0Var, kr3Var, executor, x73Var, uyVar, uyVar2, eyVar);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ji3 get() {
        return c((Context) this.a.get(), (z9) this.b.get(), (ax0) this.c.get(), (kr3) this.d.get(), (Executor) this.e.get(), (x73) this.f.get(), (uy) this.g.get(), (uy) this.h.get(), (ey) this.i.get());
    }
}
