package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class m64 implements Callable {
    public final /* synthetic */ String c;
    public final /* synthetic */ r64 e;

    public m64(r64 r64Var, String str) {
        this.e = r64Var;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.e.d.e();
        return this.e.d.V().c0(this.c);
    }
}
