package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p64 implements Runnable {
    public final /* synthetic */ String c;
    public final /* synthetic */ String e;
    public final /* synthetic */ String m;
    public final /* synthetic */ long n;
    public final /* synthetic */ r64 o;

    public p64(r64 r64Var, String str, String str2, String str3, long j) {
        this.o = r64Var;
        this.c = str;
        this.e = str2;
        this.m = str3;
        this.n = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.c;
        if (str == null) {
            this.o.d.w(this.e, null);
        } else {
            this.o.d.w(this.e, new oa4(this.m, str, this.n));
        }
    }
}
