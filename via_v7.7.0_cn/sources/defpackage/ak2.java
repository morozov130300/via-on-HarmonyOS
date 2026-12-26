package defpackage;

import android.app.Application;
import androidx.lifecycle.i;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ak2 {
    public static final List a = lz.k(Application.class, i.class);
    public static final List b = kz.e(i.class);

    public static final Constructor c(Class cls, List list) {
        cls.getClass();
        list.getClass();
        Constructor<?>[] constructors = cls.getConstructors();
        constructors.getClass();
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List listZ = c7.z(parameterTypes);
            if (ai1.a(list, listZ)) {
                return constructor;
            }
            if (list.size() == listZ.size() && listZ.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final wm3 d(Class cls, Constructor constructor, Object... objArr) {
        cls.getClass();
        constructor.getClass();
        objArr.getClass();
        try {
            return (wm3) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            yf2.a("Failed to access ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
