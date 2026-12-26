package defpackage;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xk2 implements sy0 {
    public final p92 a;
    public final p92 b;
    public final p92 c;
    public final p92 d;

    public xk2(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4) {
        this.a = p92Var;
        this.b = p92Var2;
        this.c = p92Var3;
        this.d = p92Var4;
    }

    public static xk2 a(p92 p92Var, p92 p92Var2, p92 p92Var3, p92 p92Var4) {
        return new xk2(p92Var, p92Var2, p92Var3, p92Var4);
    }

    public static kr3 c(Context context, ax0 ax0Var, SchedulerConfig schedulerConfig, uy uyVar) {
        return (kr3) b82.c(wk2.a(context, ax0Var, schedulerConfig, uyVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public kr3 get() {
        return c((Context) this.a.get(), (ax0) this.b.get(), (SchedulerConfig) this.c.get(), (uy) this.d.get());
    }
}
