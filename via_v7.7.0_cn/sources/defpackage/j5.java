package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class j5 {
    public static volatile j5 b;
    public int a = 1;

    public static j5 b() {
        if (b == null) {
            synchronized (j5.class) {
                try {
                    if (b == null) {
                        b = new j5();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public int a() {
        int i = this.a;
        this.a = i + 1;
        return i;
    }
}
