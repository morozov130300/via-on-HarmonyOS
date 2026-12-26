package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class z44 implements Thread.UncaughtExceptionHandler {
    public final String a;
    public final /* synthetic */ k54 b;

    public z44(k54 k54Var, String str) {
        this.b = k54Var;
        c82.h(str);
        this.a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.b.a.d().r().b(this.a, th);
    }
}
