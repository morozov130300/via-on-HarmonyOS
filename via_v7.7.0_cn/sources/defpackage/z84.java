package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class z84 implements Runnable {
    public final /* synthetic */ AtomicReference c;
    public final /* synthetic */ String e;
    public final /* synthetic */ String m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ da4 o;

    public z84(da4 da4Var, AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        this.o = da4Var;
        this.c = atomicReference;
        this.e = str2;
        this.m = str3;
        this.n = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.a.L().W(this.c, null, this.e, this.m, this.n);
    }
}
