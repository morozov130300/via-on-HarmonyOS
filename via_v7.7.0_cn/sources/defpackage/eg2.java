package defpackage;

import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class eg2 {
    public static final fg2 a;
    public static final ck1[] b;

    static {
        fg2 fg2Var = null;
        try {
            fg2Var = (fg2) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (fg2Var == null) {
            fg2Var = new fg2();
        }
        a = fg2Var;
        b = new ck1[0];
    }

    public static ek1 a(FunctionReference functionReference) {
        return a.a(functionReference);
    }

    public static ck1 b(Class cls) {
        return a.b(cls);
    }

    public static dk1 c(Class cls) {
        return a.c(cls, "");
    }

    public static String d(x71 x71Var) {
        return a.d(x71Var);
    }

    public static String e(Lambda lambda) {
        return a.e(lambda);
    }
}
