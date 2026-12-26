package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class m84 implements Runnable {
    public final /* synthetic */ String c;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object m;
    public final /* synthetic */ long n;
    public final /* synthetic */ da4 o;

    public m84(da4 da4Var, String str, String str2, Object obj, long j) {
        this.o = da4Var;
        this.c = str;
        this.e = str2;
        this.m = obj;
        this.n = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.M(this.c, this.e, this.m, this.n);
    }
}
