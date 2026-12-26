package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class n7 {
    public static final void a(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                mk0.a(autoCloseable);
                return;
            }
            try {
                mk0.a(autoCloseable);
            } catch (Throwable th2) {
                ix0.a(th, th2);
            }
        }
    }
}
