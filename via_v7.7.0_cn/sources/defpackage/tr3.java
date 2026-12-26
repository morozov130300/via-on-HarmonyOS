package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tr3 implements Runnable {
    public final /* synthetic */ String c;
    public final /* synthetic */ long e;
    public final /* synthetic */ mz3 m;

    public tr3(mz3 mz3Var, String str, long j) {
        this.m = mz3Var;
        this.c = str;
        this.e = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mz3.i(this.m, this.c, this.e);
    }
}
