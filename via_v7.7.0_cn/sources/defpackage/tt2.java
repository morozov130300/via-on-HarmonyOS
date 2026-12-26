package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class tt2 {
    public static st2 a;
    public static long b;

    public static void a(st2 st2Var) {
        if (st2Var.f != null || st2Var.g != null) {
            throw new IllegalArgumentException();
        }
        if (st2Var.d) {
            return;
        }
        synchronized (tt2.class) {
            try {
                long j = b;
                if (j + 8192 > 65536) {
                    return;
                }
                b = j + 8192;
                st2Var.f = a;
                st2Var.c = 0;
                st2Var.b = 0;
                a = st2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static st2 b() {
        synchronized (tt2.class) {
            try {
                st2 st2Var = a;
                if (st2Var == null) {
                    return new st2();
                }
                a = st2Var.f;
                st2Var.f = null;
                b -= 8192;
                return st2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
