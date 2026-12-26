package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yy2 {
    public static Object[] n;
    public static int o;
    public static Object[] p;
    public static int q;
    public int[] c;
    public Object[] e;
    public int m;

    public yy2(int i) {
        if (i == 0) {
            this.c = n20.a;
            this.e = n20.c;
        } else {
            a(i);
        }
        this.m = 0;
    }

    public static int b(int[] iArr, int i, int i2) {
        try {
            return n20.a(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static void e(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (yy2.class) {
                try {
                    if (q < 10) {
                        objArr[0] = p;
                        objArr[1] = iArr;
                        for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        p = objArr;
                        q++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (yy2.class) {
                try {
                    if (o < 10) {
                        objArr[0] = n;
                        objArr[1] = iArr;
                        for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        n = objArr;
                        o++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void a(int i) {
        if (i == 8) {
            synchronized (yy2.class) {
                try {
                    Object[] objArr = p;
                    if (objArr != null) {
                        this.e = objArr;
                        p = (Object[]) objArr[0];
                        this.c = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        q--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i == 4) {
            synchronized (yy2.class) {
                try {
                    Object[] objArr2 = n;
                    if (objArr2 != null) {
                        this.e = objArr2;
                        n = (Object[]) objArr2[0];
                        this.c = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        o--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.c = new int[i];
        this.e = new Object[i << 1];
    }

    public void clear() {
        int i = this.m;
        if (i > 0) {
            int[] iArr = this.c;
            Object[] objArr = this.e;
            this.c = n20.a;
            this.e = n20.c;
            this.m = 0;
            e(iArr, objArr, i);
        }
        if (this.m > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return i(obj) >= 0;
    }

    public void d(int i) {
        int i2 = this.m;
        int[] iArr = this.c;
        if (iArr.length < i) {
            Object[] objArr = this.e;
            a(i);
            if (this.m > 0) {
                System.arraycopy(iArr, 0, this.c, 0, i2);
                System.arraycopy(objArr, 0, this.e, 0, i2 << 1);
            }
            e(iArr, objArr, i2);
        }
        if (this.m != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yy2) {
            yy2 yy2Var = (yy2) obj;
            if (size() != yy2Var.size()) {
                return false;
            }
            for (int i = 0; i < this.m; i++) {
                try {
                    Object objJ = j(i);
                    Object objM = m(i);
                    Object obj2 = yy2Var.get(objJ);
                    if (objM == null) {
                        if (obj2 != null || !yy2Var.containsKey(objJ)) {
                            return false;
                        }
                    } else if (!objM.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.m; i2++) {
                try {
                    Object objJ2 = j(i2);
                    Object objM2 = m(i2);
                    Object obj3 = map.get(objJ2);
                    if (objM2 == null) {
                        if (obj3 != null || !map.containsKey(objJ2)) {
                            return false;
                        }
                    } else if (!objM2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public int f(Object obj, int i) {
        int i2 = this.m;
        if (i2 == 0) {
            return -1;
        }
        int iB = b(this.c, i2, i);
        if (iB < 0 || obj.equals(this.e[iB << 1])) {
            return iB;
        }
        int i3 = iB + 1;
        while (i3 < i2 && this.c[i3] == i) {
            if (obj.equals(this.e[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iB - 1; i4 >= 0 && this.c[i4] == i; i4--) {
            if (obj.equals(this.e[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public int g(Object obj) {
        return obj == null ? h() : f(obj, obj.hashCode());
    }

    public Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iG = g(obj);
        return iG >= 0 ? this.e[(iG << 1) + 1] : obj2;
    }

    public int h() {
        int i = this.m;
        if (i == 0) {
            return -1;
        }
        int iB = b(this.c, i, 0);
        if (iB < 0 || this.e[iB << 1] == null) {
            return iB;
        }
        int i2 = iB + 1;
        while (i2 < i && this.c[i2] == 0) {
            if (this.e[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iB - 1; i3 >= 0 && this.c[i3] == 0; i3--) {
            if (this.e[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public int hashCode() {
        int[] iArr = this.c;
        Object[] objArr = this.e;
        int i = this.m;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public int i(Object obj) {
        int i = this.m * 2;
        Object[] objArr = this.e;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.m <= 0;
    }

    public Object j(int i) {
        return this.e[i << 1];
    }

    public Object k(int i) {
        Object[] objArr = this.e;
        int i2 = i << 1;
        Object obj = objArr[i2 + 1];
        int i3 = this.m;
        int[] iArr = this.c;
        int i4 = 0;
        if (i3 <= 1) {
            e(iArr, objArr, i3);
            this.c = n20.a;
            this.e = n20.c;
        } else {
            int i5 = i3 - 1;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int i6 = i + 1;
                    int i7 = i5 - i;
                    System.arraycopy(iArr, i6, iArr, i, i7);
                    Object[] objArr2 = this.e;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i2, i7 << 1);
                }
                Object[] objArr3 = this.e;
                int i8 = i5 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                a(i3 > 8 ? i3 + (i3 >> 1) : 8);
                if (i3 != this.m) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.c, 0, i);
                    System.arraycopy(objArr, 0, this.e, 0, i2);
                }
                if (i < i5) {
                    int i9 = i + 1;
                    int i10 = i5 - i;
                    System.arraycopy(iArr, i9, this.c, i, i10);
                    System.arraycopy(objArr, i9 << 1, this.e, i2, i10 << 1);
                }
            }
            i4 = i5;
        }
        if (i3 != this.m) {
            throw new ConcurrentModificationException();
        }
        this.m = i4;
        return obj;
    }

    public Object l(int i, Object obj) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.e;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public Object m(int i) {
        return this.e[(i << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i;
        int iF;
        int i2 = this.m;
        if (obj == null) {
            iF = h();
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iF = f(obj, iHashCode);
        }
        if (iF >= 0) {
            int i3 = (iF << 1) + 1;
            Object[] objArr = this.e;
            Object obj3 = objArr[i3];
            objArr[i3] = obj2;
            return obj3;
        }
        int i4 = ~iF;
        int[] iArr = this.c;
        if (i2 >= iArr.length) {
            int i5 = 8;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i5 = 4;
            }
            Object[] objArr2 = this.e;
            a(i5);
            if (i2 != this.m) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.c;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.e, 0, objArr2.length);
            }
            e(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.c;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.e;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.m - i4) << 1);
        }
        int i7 = this.m;
        if (i2 == i7) {
            int[] iArr4 = this.c;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.e;
                int i8 = i4 << 1;
                objArr4[i8] = obj;
                objArr4[i8 + 1] = obj2;
                this.m = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public boolean remove(Object obj, Object obj2) {
        int iG = g(obj);
        if (iG < 0) {
            return false;
        }
        Object objM = m(iG);
        if (obj2 != objM && (obj2 == null || !obj2.equals(objM))) {
            return false;
        }
        k(iG);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iG = g(obj);
        if (iG < 0) {
            return false;
        }
        Object objM = m(iG);
        if (objM != obj2 && (obj2 == null || !obj2.equals(objM))) {
            return false;
        }
        l(iG, obj3);
        return true;
    }

    public int size() {
        return this.m;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.m * 28);
        sb.append('{');
        for (int i = 0; i < this.m; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object objJ = j(i);
            if (objJ != this) {
                sb.append(objJ);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objM = m(i);
            if (objM != this) {
                sb.append(objM);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public yy2() {
        this.c = n20.a;
        this.e = n20.c;
        this.m = 0;
    }

    public Object remove(Object obj) {
        int iG = g(obj);
        if (iG >= 0) {
            return k(iG);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iG = g(obj);
        if (iG >= 0) {
            return l(iG, obj2);
        }
        return null;
    }
}
