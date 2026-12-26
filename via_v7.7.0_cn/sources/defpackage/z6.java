package defpackage;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class z6 {
    public static final Object[] a(Object[] objArr, int i) {
        objArr.getClass();
        Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
        objNewInstance.getClass();
        return (Object[]) objNewInstance;
    }

    public static final void b(int i, int i2) {
        if (i <= i2) {
            return;
        }
        t53.a("toIndex (", i, ") is greater than size (", i2);
    }
}
