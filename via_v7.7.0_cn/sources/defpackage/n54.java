package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class n54 implements Runnable {
    public final /* synthetic */ v74 c;
    public final /* synthetic */ p54 e;

    public n54(p54 p54Var, v74 v74Var) {
        this.e = p54Var;
        this.c = v74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p54.e(this.e, this.c);
        this.e.m(this.c.g);
    }
}
