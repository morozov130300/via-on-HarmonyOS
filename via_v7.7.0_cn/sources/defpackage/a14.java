package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a14 extends ey3 {
    public final s74 d;

    public a14(s74 s74Var) {
        this.d = s74Var;
    }

    @Override // defpackage.gy3
    public final int c() {
        return System.identityHashCode(this.d);
    }

    @Override // defpackage.gy3
    public final void e(String str, String str2, Bundle bundle, long j) {
        this.d.a(str, str2, bundle, j);
    }
}
