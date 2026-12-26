package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class d34 implements Runnable {
    public final z24 c;
    public final int e;
    public final Throwable m;
    public final byte[] n;
    public final String o;
    public final Map p;

    public /* synthetic */ d34(String str, z24 z24Var, int i, Throwable th, byte[] bArr, Map map, b34 b34Var) {
        c82.h(z24Var);
        this.c = z24Var;
        this.e = i;
        this.m = th;
        this.n = bArr;
        this.o = str;
        this.p = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a(this.o, this.e, this.m, this.n, this.p);
    }
}
