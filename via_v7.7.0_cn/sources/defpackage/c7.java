package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class c7 extends b7 {
    public static final List A(Object[] objArr) {
        objArr.getClass();
        return new ArrayList(lz.g(objArr));
    }

    public static final Set B(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? (Set) y(objArr, new LinkedHashSet(nq1.e(objArr.length))) : hw2.c(objArr[0]);
        }
        return iw2.d();
    }

    public static boolean m(char[] cArr, char c) {
        cArr.getClass();
        return t(cArr, c) >= 0;
    }

    public static boolean n(int[] iArr, int i) {
        iArr.getClass();
        return u(iArr, i) >= 0;
    }

    public static final boolean o(Object[] objArr, Object obj) {
        objArr.getClass();
        return v(objArr, obj) >= 0;
    }

    public static List p(Object[] objArr) {
        objArr.getClass();
        return (List) q(objArr, new ArrayList());
    }

    public static final Collection q(Object[] objArr, Collection collection) {
        objArr.getClass();
        collection.getClass();
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static final int r(Object[] objArr) {
        objArr.getClass();
        return objArr.length - 1;
    }

    public static Object s(Object[] objArr, int i) {
        objArr.getClass();
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    public static final int t(char[] cArr, char c) {
        cArr.getClass();
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            if (c == cArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final int u(int[] iArr, int i) {
        iArr.getClass();
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int v(Object[] objArr, Object obj) {
        objArr.getClass();
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (ai1.a(obj, objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static char w(char[] cArr) {
        cArr.getClass();
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        py1.a("Array has more than one element.");
        return (char) 0;
    }

    public static Object x(Object[] objArr) {
        objArr.getClass();
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static final Collection y(Object[] objArr, Collection collection) {
        objArr.getClass();
        collection.getClass();
        for (Object obj : objArr) {
            collection.add(obj);
        }
        return collection;
    }

    public static List z(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? A(objArr) : kz.e(objArr[0]);
        }
        return lz.h();
    }
}
