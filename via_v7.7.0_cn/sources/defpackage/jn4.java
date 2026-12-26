package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jn4 implements Runnable {
    public final /* synthetic */ xm4 c;
    public final /* synthetic */ Callable e;

    public jn4(xm4 xm4Var, Callable callable) {
        this.c = xm4Var;
        this.e = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.c.o(this.e.call());
        } catch (Exception e) {
            this.c.n(e);
        } catch (Throwable th) {
            this.c.n(new RuntimeException(th));
        }
    }
}
