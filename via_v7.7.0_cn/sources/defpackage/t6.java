package defpackage;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class t6 extends z {
    public static final a n = new a(null);
    public static final Object[] o = new Object[0];
    public int c;
    public Object[] e = o;
    public int m;

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        t.Companion.c(i, size());
        if (i == size()) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        s();
        h(size() + 1);
        int iP = p(this.c + i);
        if (i < ((size() + 1) >> 1)) {
            int iG = g(iP);
            int iG2 = g(this.c);
            int i2 = this.c;
            Object[] objArr = this.e;
            if (iG >= i2) {
                objArr[iG2] = objArr[i2];
                b7.e(objArr, objArr, i2, i2 + 1, iG + 1);
            } else {
                b7.e(objArr, objArr, i2 - 1, i2, objArr.length);
                Object[] objArr2 = this.e;
                objArr2[objArr2.length - 1] = objArr2[0];
                b7.e(objArr2, objArr2, 0, 1, iG + 1);
            }
            this.e[iG] = obj;
            this.c = iG2;
        } else {
            int iP2 = p(this.c + size());
            Object[] objArr3 = this.e;
            if (iP < iP2) {
                b7.e(objArr3, objArr3, iP + 1, iP, iP2);
            } else {
                b7.e(objArr3, objArr3, 1, 0, iP2);
                Object[] objArr4 = this.e;
                objArr4[0] = objArr4[objArr4.length - 1];
                b7.e(objArr4, objArr4, iP + 1, iP, objArr4.length - 1);
            }
            this.e[iP] = obj;
        }
        this.m = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        collection.getClass();
        t.Companion.c(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        s();
        h(size() + collection.size());
        int iP = p(this.c + size());
        int iP2 = p(this.c + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.c;
            int length = i2 - size;
            if (iP2 >= i2) {
                Object[] objArr = this.e;
                if (length >= 0) {
                    b7.e(objArr, objArr, length, i2, iP2);
                } else {
                    length += objArr.length;
                    int i3 = iP2 - i2;
                    int length2 = objArr.length - length;
                    if (length2 >= i3) {
                        b7.e(objArr, objArr, length, i2, iP2);
                    } else {
                        b7.e(objArr, objArr, length, i2, i2 + length2);
                        Object[] objArr2 = this.e;
                        b7.e(objArr2, objArr2, 0, this.c + length2, iP2);
                    }
                }
            } else {
                Object[] objArr3 = this.e;
                b7.e(objArr3, objArr3, length, i2, objArr3.length);
                Object[] objArr4 = this.e;
                if (size >= iP2) {
                    b7.e(objArr4, objArr4, objArr4.length - size, 0, iP2);
                } else {
                    b7.e(objArr4, objArr4, objArr4.length - size, 0, size);
                    Object[] objArr5 = this.e;
                    b7.e(objArr5, objArr5, 0, size, iP2);
                }
            }
            this.c = length;
            c(n(iP2 - size), collection);
        } else {
            int i4 = iP2 + size;
            Object[] objArr6 = this.e;
            if (iP2 < iP) {
                int i5 = size + iP;
                if (i5 <= objArr6.length) {
                    b7.e(objArr6, objArr6, i4, iP2, iP);
                } else if (i4 >= objArr6.length) {
                    b7.e(objArr6, objArr6, i4 - objArr6.length, iP2, iP);
                } else {
                    int length3 = iP - (i5 - objArr6.length);
                    b7.e(objArr6, objArr6, 0, length3, iP);
                    Object[] objArr7 = this.e;
                    b7.e(objArr7, objArr7, i4, iP2, length3);
                }
            } else {
                b7.e(objArr6, objArr6, size, 0, iP);
                Object[] objArr8 = this.e;
                if (i4 >= objArr8.length) {
                    b7.e(objArr8, objArr8, i4 - objArr8.length, iP2, objArr8.length);
                } else {
                    b7.e(objArr8, objArr8, 0, objArr8.length - size, objArr8.length);
                    Object[] objArr9 = this.e;
                    b7.e(objArr9, objArr9, i4, iP2, objArr9.length - size);
                }
            }
            c(iP2, collection);
        }
        return true;
    }

    public final void addFirst(Object obj) {
        s();
        h(size() + 1);
        int iG = g(this.c);
        this.c = iG;
        this.e[iG] = obj;
        this.m = size() + 1;
    }

    public final void addLast(Object obj) {
        s();
        h(size() + 1);
        this.e[p(this.c + size())] = obj;
        this.m = size() + 1;
    }

    public final void c(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.e.length;
        while (i < length && it.hasNext()) {
            this.e[i] = it.next();
            i++;
        }
        int i2 = this.c;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.e[i3] = it.next();
        }
        this.m = size() + collection.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            s();
            o(this.c, p(this.c + size()));
        }
        this.c = 0;
        this.m = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void f(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.e;
        b7.e(objArr2, objArr, 0, this.c, objArr2.length);
        Object[] objArr3 = this.e;
        int length = objArr3.length;
        int i2 = this.c;
        b7.e(objArr3, objArr, length - i2, 0, i2);
        this.c = 0;
        this.e = objArr;
    }

    public final int g(int i) {
        return i == 0 ? c7.r(this.e) : i - 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        t.Companion.b(i, size());
        return this.e[p(this.c + i)];
    }

    @Override // defpackage.z
    public int getSize() {
        return this.m;
    }

    public final void h(int i) {
        if (i < 0) {
            xu.a("Deque is too big.");
            return;
        }
        Object[] objArr = this.e;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == o) {
            this.e = new Object[tc2.a(i, 10)];
        } else {
            f(t.Companion.e(objArr.length, i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int iP = p(this.c + size());
        int length = this.c;
        if (length < iP) {
            while (length < iP) {
                if (ai1.a(obj, this.e[length])) {
                    i = this.c;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iP) {
            return -1;
        }
        int length2 = this.e.length;
        while (length < length2) {
            if (ai1.a(obj, this.e[length])) {
                i = this.c;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iP; i2++) {
            if (ai1.a(obj, this.e[i2])) {
                length = i2 + this.e.length;
                i = this.c;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final int k(int i) {
        if (i == c7.r(this.e)) {
            return 0;
        }
        return i + 1;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.e[p(this.c + lz.j(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        Object[] objArr;
        int iR;
        int i;
        int iP = p(this.c + size());
        int i2 = this.c;
        if (i2 < iP) {
            iR = iP - 1;
            if (i2 <= iR) {
                while (!ai1.a(obj, this.e[iR])) {
                    if (iR != i2) {
                        iR--;
                    }
                }
                i = this.c;
                return iR - i;
            }
            return -1;
        }
        if (i2 > iP) {
            do {
                iP--;
                objArr = this.e;
                if (-1 >= iP) {
                    iR = c7.r(objArr);
                    int i3 = this.c;
                    if (i3 <= iR) {
                        while (!ai1.a(obj, this.e[iR])) {
                            if (iR != i3) {
                                iR--;
                            }
                        }
                        i = this.c;
                    }
                }
                return iR - i;
            } while (!ai1.a(obj, objArr[iP]));
            iR = iP + this.e.length;
            i = this.c;
            return iR - i;
        }
        return -1;
    }

    public final int n(int i) {
        return i < 0 ? i + this.e.length : i;
    }

    public final void o(int i, int i2) {
        Object[] objArr = this.e;
        if (i < i2) {
            b7.i(objArr, null, i, i2);
        } else {
            b7.i(objArr, null, i, objArr.length);
            b7.i(this.e, null, 0, i2);
        }
    }

    public final int p(int i) {
        Object[] objArr = this.e;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int iP;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.e.length != 0) {
            int iP2 = p(this.c + size());
            int i = this.c;
            if (i < iP2) {
                iP = i;
                while (true) {
                    objArr = this.e;
                    if (i >= iP2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.e[iP] = obj;
                        iP++;
                    }
                    i++;
                }
                b7.i(objArr, null, iP, iP2);
            } else {
                int length = this.e.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr2 = this.e;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.e[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iP = p(i2);
                for (int i3 = 0; i3 < iP2; i3++) {
                    Object[] objArr3 = this.e;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.e[iP] = obj3;
                        iP = k(iP);
                    }
                }
                z = z2;
            }
            if (z) {
                s();
                this.m = n(iP - this.c);
            }
        }
        return z;
    }

    @Override // defpackage.z
    public Object removeAt(int i) {
        t.Companion.b(i, size());
        if (i == lz.j(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        s();
        int iP = p(this.c + i);
        Object obj = this.e[iP];
        int size = size() >> 1;
        int i2 = this.c;
        if (i < size) {
            Object[] objArr = this.e;
            if (iP >= i2) {
                b7.e(objArr, objArr, i2 + 1, i2, iP);
            } else {
                b7.e(objArr, objArr, 1, 0, iP);
                Object[] objArr2 = this.e;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i3 = this.c;
                b7.e(objArr2, objArr2, i3 + 1, i3, objArr2.length - 1);
            }
            Object[] objArr3 = this.e;
            int i4 = this.c;
            objArr3[i4] = null;
            this.c = k(i4);
        } else {
            int iP2 = p(i2 + lz.j(this));
            Object[] objArr4 = this.e;
            if (iP <= iP2) {
                b7.e(objArr4, objArr4, iP, iP + 1, iP2 + 1);
            } else {
                b7.e(objArr4, objArr4, iP, iP + 1, objArr4.length);
                Object[] objArr5 = this.e;
                objArr5[objArr5.length - 1] = objArr5[0];
                b7.e(objArr5, objArr5, 0, 1, iP2 + 1);
            }
            this.e[iP2] = null;
        }
        this.m = size() - 1;
        return obj;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        s();
        Object[] objArr = this.e;
        int i = this.c;
        Object obj = objArr[i];
        objArr[i] = null;
        this.c = k(i);
        this.m = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        s();
        int iP = p(this.c + lz.j(this));
        Object[] objArr = this.e;
        Object obj = objArr[iP];
        objArr[iP] = null;
        this.m = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        t.Companion.d(i, i2, size());
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == size()) {
            clear();
            return;
        }
        if (i3 == 1) {
            remove(i);
            return;
        }
        s();
        if (i < size() - i2) {
            u(i, i2);
            int iP = p(this.c + i3);
            o(this.c, iP);
            this.c = iP;
        } else {
            v(i, i2);
            int iP2 = p(this.c + size());
            o(n(iP2 - i3), iP2);
        }
        this.m = size() - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int iP;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.e.length != 0) {
            int iP2 = p(this.c + size());
            int i = this.c;
            if (i < iP2) {
                iP = i;
                while (true) {
                    objArr = this.e;
                    if (i >= iP2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.e[iP] = obj;
                        iP++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                b7.i(objArr, null, iP, iP2);
            } else {
                int length = this.e.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr2 = this.e;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.e[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iP = p(i2);
                for (int i3 = 0; i3 < iP2; i3++) {
                    Object[] objArr3 = this.e;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.e[iP] = obj3;
                        iP = k(iP);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                s();
                this.m = n(iP - this.c);
            }
        }
        return z;
    }

    public final void s() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        t.Companion.b(i, size());
        int iP = p(this.c + i);
        Object[] objArr = this.e;
        Object obj2 = objArr[iP];
        objArr[iP] = obj;
        return obj2;
    }

    public final Object t() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        objArr.getClass();
        if (objArr.length < size()) {
            objArr = z6.a(objArr, size());
        }
        Object[] objArr2 = objArr;
        int iP = p(this.c + size());
        int i = this.c;
        if (i < iP) {
            b7.f(this.e, objArr2, 0, i, iP, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.e;
            b7.e(objArr3, objArr2, 0, this.c, objArr3.length);
            Object[] objArr4 = this.e;
            b7.e(objArr4, objArr2, objArr4.length - this.c, 0, iP);
        }
        return kz.f(size(), objArr2);
    }

    public final void u(int i, int i2) {
        int iP = p(this.c + (i - 1));
        int iP2 = p(this.c + (i2 - 1));
        while (i > 0) {
            int i3 = iP + 1;
            int iMin = Math.min(i, Math.min(i3, iP2 + 1));
            Object[] objArr = this.e;
            int i4 = iP2 - iMin;
            int i5 = iP - iMin;
            b7.e(objArr, objArr, i4 + 1, i5 + 1, i3);
            iP = n(i5);
            iP2 = n(i4);
            i -= iMin;
        }
    }

    public final void v(int i, int i2) {
        int iP = p(this.c + i2);
        int iP2 = p(this.c + i);
        int size = size();
        while (true) {
            size -= i2;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.e;
            i2 = Math.min(size, Math.min(objArr.length - iP, objArr.length - iP2));
            Object[] objArr2 = this.e;
            int i3 = iP + i2;
            b7.e(objArr2, objArr2, iP2, iP, i3);
            iP = p(i3);
            iP2 = p(iP2 + i2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public a() {
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        s();
        h(size() + collection.size());
        c(p(this.c + size()), collection);
        return true;
    }
}
