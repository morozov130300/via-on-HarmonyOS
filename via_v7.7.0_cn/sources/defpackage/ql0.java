package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ql0 {
    public static boolean a(int i) {
        return e(i) || b(i);
    }

    public static boolean b(int i) {
        return i >= 200 && i < 300;
    }

    public static boolean c(int i) {
        return i == 80;
    }

    public static boolean d(int i) {
        return i > 0 && i < 100 && !c(i);
    }

    public static boolean e(int i) {
        return i >= 100 && i < 200;
    }

    public static boolean f(int i) {
        return i == 95;
    }
}
