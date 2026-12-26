package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class t74 implements l24 {
    public final /* synthetic */ p54 a;

    public t74(v74 v74Var, p54 p54Var) {
        this.a = p54Var;
    }

    @Override // defpackage.l24
    public final boolean zza() {
        return this.a.q() && Log.isLoggable(this.a.d().D(), 3);
    }
}
