package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class j4 {
    public static final qk2 a = hi2.d(new Callable() { // from class: i4
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return j4.a.a;
        }
    });

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public static final qk2 a = new ya1(new Handler(Looper.getMainLooper()), true);
    }

    public static qk2 b() {
        return hi2.e(a);
    }
}
