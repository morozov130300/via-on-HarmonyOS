package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p34 implements Runnable {
    public final /* synthetic */ boolean c;
    public final /* synthetic */ r34 e;

    public p34(r34 r34Var, boolean z) {
        this.e = r34Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.a.o(this.c);
    }
}
