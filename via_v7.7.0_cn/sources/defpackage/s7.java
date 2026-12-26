package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class s7 {
    public static final tj a = new tj() { // from class: r7
        @Override // defpackage.tj
        public final boolean a() {
            return s7.a();
        }
    };

    public static /* synthetic */ boolean a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static boolean b() {
        return q7.a(a);
    }
}
