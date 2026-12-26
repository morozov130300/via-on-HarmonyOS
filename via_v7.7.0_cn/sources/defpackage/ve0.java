package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ve0 implements sy {
    public static final ve0 a = new ve0();

    public static sy d() {
        return a;
    }

    @Override // defpackage.sy
    public final long a() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.sy
    public final long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.sy
    public final long c() {
        return System.nanoTime();
    }
}
