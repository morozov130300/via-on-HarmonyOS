package defpackage;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class p74 extends ContentObserver {
    public final /* synthetic */ r74 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p74(r74 r74Var, Handler handler) {
        super(null);
        this.a = r74Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.f();
    }
}
