package defpackage;

import kotlin.coroutines.b;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class r00 implements t20 {
    public static final r00 c = new r00();

    @Override // defpackage.t20
    public b getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // defpackage.t20
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
