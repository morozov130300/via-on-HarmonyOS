package defpackage;

import android.os.IBinder;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ew1 extends ff1.a {
    public final Object d;

    public ew1(Object obj) {
        this.d = obj;
    }

    public static Object Y(ff1 ff1Var) {
        if (ff1Var instanceof ew1) {
            return ((ew1) ff1Var).d;
        }
        IBinder iBinderAsBinder = ff1Var.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            w9.a("Unexpected number of IObjectWrapper declared fields: ", declaredFields.length);
            return null;
        }
        c82.h(field);
        if (field.isAccessible()) {
            py1.a("IObjectWrapper declared field not private!");
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }

    public static ff1 Z(Object obj) {
        return new ew1(obj);
    }
}
