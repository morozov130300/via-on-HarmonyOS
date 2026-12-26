package defpackage;

import java.lang.reflect.Field;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ad0 {
    public static final void a(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    public static final zc0 b(BaseContinuationImpl baseContinuationImpl) {
        return (zc0) baseContinuationImpl.getClass().getAnnotation(zc0.class);
    }

    public static final int c(BaseContinuationImpl baseContinuationImpl) {
        try {
            Field declaredField = baseContinuationImpl.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(baseContinuationImpl);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement d(BaseContinuationImpl baseContinuationImpl) {
        String strC;
        baseContinuationImpl.getClass();
        zc0 zc0VarB = b(baseContinuationImpl);
        if (zc0VarB == null) {
            return null;
        }
        a(1, zc0VarB.v());
        int iC = c(baseContinuationImpl);
        int i = iC < 0 ? -1 : zc0VarB.l()[iC];
        String strB = ht1.a.b(baseContinuationImpl);
        if (strB == null) {
            strC = zc0VarB.c();
        } else {
            strC = strB + '/' + zc0VarB.c();
        }
        return new StackTraceElement(strC, zc0VarB.m(), zc0VarB.f(), i);
    }
}
