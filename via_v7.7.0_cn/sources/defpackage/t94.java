package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class t94 implements Runnable {
    public final /* synthetic */ Boolean c;
    public final /* synthetic */ da4 e;

    public t94(da4 da4Var, Boolean bool) {
        this.e = da4Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.O(this.c, true);
    }
}
