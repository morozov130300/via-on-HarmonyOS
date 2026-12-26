package kotlin.collections.builders;

import defpackage.ai1;
import defpackage.b7;
import defpackage.jm1;
import defpackage.kz;
import defpackage.t;
import defpackage.xe0;
import defpackage.xu;
import defpackage.z;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ListBuilder<E> extends z implements List<E>, RandomAccess, Serializable {
    public static final a c = new a(null);
    public static final ListBuilder e;
    private E[] backing;
    private boolean isReadOnly;
    private int length;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements ListIterator {
        public final ListBuilder c;
        public int e;
        public int m;
        public int n;

        public b(ListBuilder listBuilder, int i) {
            listBuilder.getClass();
            this.c = listBuilder;
            this.e = i;
            this.m = -1;
            this.n = ((AbstractList) listBuilder).modCount;
        }

        public final void a() {
            if (((AbstractList) this.c).modCount != this.n) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            a();
            ListBuilder listBuilder = this.c;
            int i = this.e;
            this.e = i + 1;
            listBuilder.add(i, obj);
            this.m = -1;
            this.n = ((AbstractList) this.c).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.e < this.c.length;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.e > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            a();
            if (this.e >= this.c.length) {
                throw new NoSuchElementException();
            }
            int i = this.e;
            this.e = i + 1;
            this.m = i;
            return this.c.backing[this.m];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.e;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            a();
            int i = this.e;
            if (i <= 0) {
                throw new NoSuchElementException();
            }
            int i2 = i - 1;
            this.e = i2;
            this.m = i2;
            return this.c.backing[this.m];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.e - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            a();
            int i = this.m;
            if (i == -1) {
                xu.a("Call next() or previous() before removing element from the iterator.");
                return;
            }
            this.c.remove(i);
            this.e = this.m;
            this.m = -1;
            this.n = ((AbstractList) this.c).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            a();
            int i = this.m;
            if (i != -1) {
                this.c.set(i, obj);
            } else {
                xu.a("Call next() or previous() before replacing element from the iterator.");
            }
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        e = listBuilder;
    }

    public ListBuilder(int i) {
        this.backing = (E[]) jm1.d(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(int i, Collection collection, int i2) {
        p();
        o(i, i2);
        Iterator<E> it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.backing[i + i3] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(int i, Object obj) {
        p();
        o(i, 1);
        ((E[]) this.backing)[i] = obj;
    }

    private final void g() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean h(List list) {
        return jm1.h(this.backing, 0, this.length, list);
    }

    private final void p() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object s(int i) {
        p();
        E[] eArr = this.backing;
        E e2 = eArr[i];
        b7.e(eArr, eArr, i, i + 1, this.length);
        jm1.f(this.backing, this.length - 1);
        this.length--;
        return e2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(int i, int i2) {
        if (i2 > 0) {
            p();
        }
        E[] eArr = this.backing;
        b7.e(eArr, eArr, i, i + i2, this.length);
        E[] eArr2 = this.backing;
        int i3 = this.length;
        jm1.g(eArr2, i3 - i2, i3);
        this.length -= i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int u(int i, int i2, Collection collection, boolean z) {
        E[] eArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            eArr = this.backing;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(eArr[i5]) == z) {
                E[] eArr2 = this.backing;
                i3++;
                eArr2[i4 + i] = eArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        b7.e(eArr, eArr, i + i4, i2 + i, this.length);
        E[] eArr3 = this.backing;
        int i7 = this.length;
        jm1.g(eArr3, i7 - i6, i7);
        if (i6 > 0) {
            p();
        }
        this.length -= i6;
        return i6;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedCollection(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, E e2) {
        g();
        t.Companion.c(i, this.length);
        f(i, e2);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        collection.getClass();
        g();
        t.Companion.c(i, this.length);
        int size = collection.size();
        c(i, collection, size);
        return size > 0;
    }

    public final List<E> build() {
        g();
        this.isReadOnly = true;
        return this.length > 0 ? this : e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        g();
        t(0, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && h((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        t.Companion.b(i, this.length);
        return this.backing[i];
    }

    @Override // defpackage.z
    public int getSize() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return jm1.i(this.backing, 0, this.length);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i = 0; i < this.length; i++) {
            if (ai1.a(this.backing[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    public final void k(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.backing;
        if (i > eArr.length) {
            this.backing = (E[]) jm1.e(this.backing, t.Companion.e(eArr.length, i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i = this.length - 1; i >= 0; i--) {
            if (ai1.a(this.backing[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i) {
        t.Companion.c(i, this.length);
        return new b(this, i);
    }

    public final void n(int i) {
        k(this.length + i);
    }

    public final void o(int i, int i2) {
        n(i2);
        E[] eArr = this.backing;
        b7.e(eArr, eArr, i + i2, i, this.length);
        this.length += i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        g();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        collection.getClass();
        g();
        return u(0, this.length, collection, false) > 0;
    }

    @Override // defpackage.z
    public E removeAt(int i) {
        g();
        t.Companion.b(i, this.length);
        return (E) s(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        collection.getClass();
        g();
        return u(0, this.length, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i, E e2) {
        g();
        t.Companion.b(i, this.length);
        E[] eArr = this.backing;
        E e3 = eArr[i];
        eArr[i] = e2;
        return e3;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<E> subList(int i, int i2) {
        t.Companion.d(i, i2, this.length);
        return new BuilderSubList(this.backing, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        int length = tArr.length;
        int i = this.length;
        E[] eArr = this.backing;
        if (length >= i) {
            b7.e(eArr, tArr, 0, 0, i);
            return (T[]) kz.f(this.length, tArr);
        }
        T[] tArr2 = (T[]) Arrays.copyOfRange(eArr, 0, i, tArr.getClass());
        tArr2.getClass();
        return tArr2;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return jm1.j(this.backing, 0, this.length, this);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public a() {
        }
    }

    public ListBuilder() {
        this(0, 1, null);
    }

    public /* synthetic */ ListBuilder(int i, int i2, xe0 xe0Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e2) {
        g();
        f(this.length, e2);
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class BuilderSubList<E> extends z implements List<E>, RandomAccess, Serializable {
        private E[] backing;
        private int length;
        private final int offset;
        private final BuilderSubList<E> parent;
        private final ListBuilder<E> root;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static final class a implements ListIterator {
            public final BuilderSubList c;
            public int e;
            public int m;
            public int n;

            public a(BuilderSubList builderSubList, int i) {
                builderSubList.getClass();
                this.c = builderSubList;
                this.e = i;
                this.m = -1;
                this.n = ((AbstractList) builderSubList).modCount;
            }

            public final void a() {
                if (((AbstractList) this.c.root).modCount != this.n) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                a();
                BuilderSubList builderSubList = this.c;
                int i = this.e;
                this.e = i + 1;
                builderSubList.add(i, obj);
                this.m = -1;
                this.n = ((AbstractList) this.c).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.e < this.c.length;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.e > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                a();
                if (this.e >= this.c.length) {
                    throw new NoSuchElementException();
                }
                int i = this.e;
                this.e = i + 1;
                this.m = i;
                return this.c.backing[this.c.offset + this.m];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.e;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                a();
                int i = this.e;
                if (i <= 0) {
                    throw new NoSuchElementException();
                }
                int i2 = i - 1;
                this.e = i2;
                this.m = i2;
                return this.c.backing[this.c.offset + this.m];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.e - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                a();
                int i = this.m;
                if (i == -1) {
                    xu.a("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                this.c.remove(i);
                this.e = this.m;
                this.m = -1;
                this.n = ((AbstractList) this.c).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                a();
                int i = this.m;
                if (i != -1) {
                    this.c.set(i, obj);
                } else {
                    xu.a("Call next() or previous() before replacing element from the iterator.");
                }
            }
        }

        public BuilderSubList(E[] eArr, int i, int i2, BuilderSubList<E> builderSubList, ListBuilder<E> listBuilder) {
            eArr.getClass();
            listBuilder.getClass();
            this.backing = eArr;
            this.offset = i;
            this.length = i2;
            this.parent = builderSubList;
            this.root = listBuilder;
            ((AbstractList) this).modCount = ((AbstractList) listBuilder).modCount;
        }

        private final void o() {
            ((AbstractList) this).modCount++;
        }

        private final Object writeReplace() throws NotSerializableException {
            if (n()) {
                return new SerializedCollection(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i, E e) {
            h();
            g();
            t.Companion.c(i, this.length);
            f(this.offset + i, e);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i, Collection<? extends E> collection) {
            collection.getClass();
            h();
            g();
            t.Companion.c(i, this.length);
            int size = collection.size();
            c(this.offset + i, collection, size);
            return size > 0;
        }

        public final void c(int i, Collection collection, int i2) {
            o();
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.c(i, collection, i2);
            } else {
                this.root.c(i, collection, i2);
            }
            this.backing = (E[]) ((ListBuilder) this.root).backing;
            this.length += i2;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            h();
            g();
            s(this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            g();
            if (obj != this) {
                return (obj instanceof List) && k((List) obj);
            }
            return true;
        }

        public final void f(int i, Object obj) {
            o();
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.f(i, obj);
            } else {
                this.root.f(i, obj);
            }
            this.backing = (E[]) ((ListBuilder) this.root).backing;
            this.length++;
        }

        public final void g() {
            if (((AbstractList) this.root).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i) {
            g();
            t.Companion.b(i, this.length);
            return this.backing[this.offset + i];
        }

        @Override // defpackage.z
        public int getSize() {
            g();
            return this.length;
        }

        public final void h() {
            if (n()) {
                throw new UnsupportedOperationException();
            }
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            g();
            return jm1.i(this.backing, this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            g();
            for (int i = 0; i < this.length; i++) {
                if (ai1.a(this.backing[this.offset + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            g();
            return this.length == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<E> iterator() {
            return listIterator(0);
        }

        public final boolean k(List list) {
            return jm1.h(this.backing, this.offset, this.length, list);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            g();
            for (int i = this.length - 1; i >= 0; i--) {
                if (ai1.a(this.backing[this.offset + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int i) {
            g();
            t.Companion.c(i, this.length);
            return new a(this, i);
        }

        public final boolean n() {
            return ((ListBuilder) this.root).isReadOnly;
        }

        public final Object p(int i) {
            o();
            BuilderSubList<E> builderSubList = this.parent;
            Object objP = builderSubList != null ? builderSubList.p(i) : this.root.s(i);
            this.length--;
            return objP;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            h();
            g();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                remove(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection<?> collection) {
            collection.getClass();
            h();
            g();
            return t(this.offset, this.length, collection, false) > 0;
        }

        @Override // defpackage.z
        public E removeAt(int i) {
            h();
            g();
            t.Companion.b(i, this.length);
            return (E) p(this.offset + i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection<?> collection) {
            collection.getClass();
            h();
            g();
            return t(this.offset, this.length, collection, true) > 0;
        }

        public final void s(int i, int i2) {
            if (i2 > 0) {
                o();
            }
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.s(i, i2);
            } else {
                this.root.t(i, i2);
            }
            this.length -= i2;
        }

        @Override // java.util.AbstractList, java.util.List
        public E set(int i, E e) {
            h();
            g();
            t.Companion.b(i, this.length);
            E[] eArr = this.backing;
            int i2 = this.offset;
            E e2 = eArr[i2 + i];
            eArr[i2 + i] = e;
            return e2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<E> subList(int i, int i2) {
            t.Companion.d(i, i2, this.length);
            return new BuilderSubList(this.backing, this.offset + i, i2 - i, this, this.root);
        }

        public final int t(int i, int i2, Collection collection, boolean z) {
            BuilderSubList<E> builderSubList = this.parent;
            int iT = builderSubList != null ? builderSubList.t(i, i2, collection, z) : this.root.u(i, i2, collection, z);
            if (iT > 0) {
                o();
            }
            this.length -= iT;
            return iT;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public <T> T[] toArray(T[] tArr) {
            tArr.getClass();
            g();
            int length = tArr.length;
            int i = this.length;
            E[] eArr = this.backing;
            if (length >= i) {
                int i2 = this.offset;
                b7.e(eArr, tArr, 0, i2, i + i2);
                return (T[]) kz.f(this.length, tArr);
            }
            int i3 = this.offset;
            T[] tArr2 = (T[]) Arrays.copyOfRange(eArr, i3, i + i3, tArr.getClass());
            tArr2.getClass();
            return tArr2;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            g();
            return jm1.j(this.backing, this.offset, this.length, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(E e) {
            h();
            g();
            f(this.offset + this.length, e);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends E> collection) {
            collection.getClass();
            h();
            g();
            int size = collection.size();
            c(this.offset + this.length, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            g();
            E[] eArr = this.backing;
            int i = this.offset;
            return b7.g(eArr, i, this.length + i);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        collection.getClass();
        g();
        int size = collection.size();
        c(this.length, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return b7.g(this.backing, 0, this.length);
    }
}
