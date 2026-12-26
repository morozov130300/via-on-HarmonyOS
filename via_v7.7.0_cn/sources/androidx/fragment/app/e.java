package androidx.fragment.app;

import defpackage.y41;
import defpackage.yy2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final yy2 a = new yy2();

    public static boolean b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static Class c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        yy2 yy2Var = a;
        yy2 yy2Var2 = (yy2) yy2Var.get(classLoader);
        if (yy2Var2 == null) {
            yy2Var2 = new yy2();
            yy2Var.put(classLoader, yy2Var2);
        }
        Class cls = (Class) yy2Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        yy2Var2.put(str, cls2);
        return cls2;
    }

    public static Class d(ClassLoader classLoader, String str) {
        try {
            return c(classLoader, str);
        } catch (ClassCastException e) {
            y41.a(str, ": make sure class is a valid subclass of Fragment", e);
            return null;
        } catch (ClassNotFoundException e2) {
            y41.a(str, ": make sure class name exists", e2);
            return null;
        }
    }

    public abstract Fragment a(ClassLoader classLoader, String str);
}
