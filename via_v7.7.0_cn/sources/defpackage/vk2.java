package defpackage;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vk2 implements sy0 {
    public final p92 a;

    public vk2(p92 p92Var) {
        this.a = p92Var;
    }

    public static SchedulerConfig a(uy uyVar) {
        return (SchedulerConfig) b82.c(uk2.a(uyVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static vk2 b(p92 p92Var) {
        return new vk2(p92Var);
    }

    @Override // defpackage.p92
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SchedulerConfig get() {
        return a((uy) this.a.get());
    }
}
