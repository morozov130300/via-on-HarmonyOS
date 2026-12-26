package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class bh3 {
    public static Object a(Object obj, int i) {
        if (obj != null && !c(obj, i)) {
            f(obj, "kotlin.jvm.functions.Function" + i);
        }
        return obj;
    }

    public static int b(Object obj) {
        if (obj instanceof x71) {
            return ((x71) obj).getArity();
        }
        if (obj instanceof w61) {
            return 0;
        }
        if (obj instanceof y61) {
            return 1;
        }
        return obj instanceof m71 ? 2 : -1;
    }

    public static boolean c(Object obj, int i) {
        return (obj instanceof p71) && b(obj) == i;
    }

    public static Throwable d(Throwable th) {
        return ai1.d(th, bh3.class.getName());
    }

    public static ClassCastException e(ClassCastException classCastException) {
        throw ((ClassCastException) d(classCastException));
    }

    public static void f(Object obj, String str) {
        g((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void g(String str) {
        throw e(new ClassCastException(str));
    }
}
