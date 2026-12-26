package defpackage;

import android.content.ComponentName;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mc4 implements Runnable {
    public final /* synthetic */ ComponentName c;
    public final /* synthetic */ rc4 e;

    public mc4(rc4 rc4Var, ComponentName componentName) {
        this.e = rc4Var;
        this.c = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tc4.M(this.e.c, this.c);
    }
}
