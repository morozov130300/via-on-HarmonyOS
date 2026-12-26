package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class n34 implements v5.a {
    public final /* synthetic */ i54 a;

    public n34(i54 i54Var) {
        this.a = i54Var;
    }

    @Override // defpackage.s74
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (str == null || !ex3.c(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j);
        bundle2.putBundle("params", bundle);
        this.a.a.a(3, bundle2);
    }
}
