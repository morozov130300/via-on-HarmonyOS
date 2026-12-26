package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class v54 implements Callable {
    public final /* synthetic */ String c;
    public final /* synthetic */ String e;
    public final /* synthetic */ String m;
    public final /* synthetic */ r64 n;

    public v54(r64 r64Var, String str, String str2, String str3) {
        this.n = r64Var;
        this.c = str;
        this.e = str2;
        this.m = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.n.d.e();
        return this.n.d.V().d0(this.c, this.e, this.m);
    }
}
