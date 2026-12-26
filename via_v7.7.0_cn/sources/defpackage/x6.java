package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class x6 implements Collection, Set {
    public static final int[] o = new int[0];
    public static final Object[] p = new Object[0];
    public static Object[] q;
    public static int r;
    public static Object[] s;
    public static int t;
    public int[] c;
    public Object[] e;
    public int m;
    public jq1 n;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends jq1 {
        public a() {
        }

        @Override // defpackage.jq1
        public void a() {
            x6.this.clear();
        }

        @Override // defpackage.jq1
        public Object b(int i, int i2) {
            return x6.this.e[i];
        }

        @Override // defpackage.jq1
        public Map c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // defpackage.jq1
        public int d() {
            return x6.this.m;
        }

        @Override // defpackage.jq1
        public int e(Object obj) {
            return x6.this.indexOf(obj);
        }

        @Override // defpackage.jq1
        public int f(Object obj) {
            return x6.this.indexOf(obj);
        }

        @Override // defpackage.jq1
        public void g(Object obj, Object obj2) {
            x6.this.add(obj);
        }

        @Override // defpackage.jq1
        public void h(int i) {
            x6.this.o(i);
        }

        @Override // defpackage.jq1
        public Object i(int i, Object obj) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public x6(int i) {
        if (i == 0) {
            this.c = o;
            this.e = p;
        } else {
            c(i);
        }
        this.m = 0;
    }

    public static void g(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (x6.class) {
                try {
                    if (t < 10) {
                        objArr[0] = s;
                        objArr[1] = iArr;
                        for (int i2 = i - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        s = objArr;
                        t++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (x6.class) {
                try {
                    if (r < 10) {
                        objArr[0] = q;
                        objArr[1] = iArr;
                        for (int i3 = i - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        q = objArr;
                        r++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i;
        int iK;
        if (obj == null) {
            iK = n();
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iK = k(obj, iHashCode);
        }
        if (iK >= 0) {
            return false;
        }
        int i2 = ~iK;
        int i3 = this.m;
        int[] iArr = this.c;
        if (i3 >= iArr.length) {
            int i4 = 8;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.e;
            c(i4);
            int[] iArr2 = this.c;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.e, 0, objArr.length);
            }
            g(iArr, objArr, this.m);
        }
        int i5 = this.m;
        if (i2 < i5) {
            int[] iArr3 = this.c;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.e;
            System.arraycopy(objArr2, i2, objArr2, i6, this.m - i2);
        }
        this.c[i2] = i;
        this.e[i2] = obj;
        this.m++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        f(this.m + collection.size());
        Iterator it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final void c(int i) {
        if (i == 8) {
            synchronized (x6.class) {
                try {
                    Object[] objArr = s;
                    if (objArr != null) {
                        this.e = objArr;
                        s = (Object[]) objArr[0];
                        this.c = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        t--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i == 4) {
            synchronized (x6.class) {
                try {
                    Object[] objArr2 = q;
                    if (objArr2 != null) {
                        this.e = objArr2;
                        q = (Object[]) objArr2[0];
                        this.c = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        r--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.c = new int[i];
        this.e = new Object[i];
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.m;
        if (i != 0) {
            g(this.c, this.e, i);
            this.c = o;
            this.e = p;
            this.m = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.m; i++) {
                try {
                    if (!set.contains(p(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public void f(int i) {
        int[] iArr = this.c;
        if (iArr.length < i) {
            Object[] objArr = this.e;
            c(i);
            int i2 = this.m;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.c, 0, i2);
                System.arraycopy(objArr, 0, this.e, 0, this.m);
            }
            g(iArr, objArr, this.m);
        }
    }

    public final jq1 h() {
        jq1 jq1Var = this.n;
        if (jq1Var != null) {
            return jq1Var;
        }
        a aVar = new a();
        this.n = aVar;
        return aVar;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.c;
        int i = this.m;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public int indexOf(Object obj) {
        return obj == null ? n() : k(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.m <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return h().m().iterator();
    }

    public final int k(Object obj, int i) {
        int i2 = this.m;
        if (i2 == 0) {
            return -1;
        }
        int iA = n20.a(this.c, i2, i);
        if (iA < 0 || obj.equals(this.e[iA])) {
            return iA;
        }
        int i3 = iA + 1;
        while (i3 < i2 && this.c[i3] == i) {
            if (obj.equals(this.e[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iA - 1; i4 >= 0 && this.c[i4] == i; i4--) {
            if (obj.equals(this.e[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int n() {
        int i = this.m;
        if (i == 0) {
            return -1;
        }
        int iA = n20.a(this.c, i, 0);
        if (iA < 0 || this.e[iA] == null) {
            return iA;
        }
        int i2 = iA + 1;
        while (i2 < i && this.c[i2] == 0) {
            if (this.e[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iA - 1; i3 >= 0 && this.c[i3] == 0; i3--) {
            if (this.e[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public Object o(int i) {
        Object[] objArr = this.e;
        Object obj = objArr[i];
        int i2 = this.m;
        int[] iArr = this.c;
        if (i2 <= 1) {
            g(iArr, objArr, i2);
            this.c = o;
            this.e = p;
            this.m = 0;
            return obj;
        }
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            int i3 = i2 - 1;
            this.m = i3;
            if (i < i3) {
                int i4 = i + 1;
                System.arraycopy(iArr, i4, iArr, i, i3 - i);
                Object[] objArr2 = this.e;
                System.arraycopy(objArr2, i4, objArr2, i, this.m - i);
            }
            this.e[this.m] = null;
            return obj;
        }
        c(i2 > 8 ? i2 + (i2 >> 1) : 8);
        this.m--;
        if (i > 0) {
            System.arraycopy(iArr, 0, this.c, 0, i);
            System.arraycopy(objArr, 0, this.e, 0, i);
        }
        int i5 = this.m;
        if (i < i5) {
            int i6 = i + 1;
            System.arraycopy(iArr, i6, this.c, i, i5 - i);
            System.arraycopy(objArr, i6, this.e, i, this.m - i);
        }
        return obj;
    }

    public Object p(int i) {
        return this.e[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        o(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        boolean z = false;
        for (int i = this.m - 1; i >= 0; i--) {
            if (!collection.contains(this.e[i])) {
                o(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.m;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (objArr.length < this.m) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.m);
        }
        System.arraycopy(this.e, 0, objArr, 0, this.m);
        int length = objArr.length;
        int i = this.m;
        if (length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.m * 14);
        sb.append('{');
        for (int i = 0; i < this.m; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object objP = p(i);
            if (objP != this) {
                sb.append(objP);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public x6() {
        this(0);
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.m;
        Object[] objArr = new Object[i];
        System.arraycopy(this.e, 0, objArr, 0, i);
        return objArr;
    }
}
