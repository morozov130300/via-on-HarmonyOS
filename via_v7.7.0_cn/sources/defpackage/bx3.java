package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bx3 extends Handler {
    public final Looper a;

    public bx3(Looper looper) {
        super(looper);
        this.a = Looper.getMainLooper();
    }
}
