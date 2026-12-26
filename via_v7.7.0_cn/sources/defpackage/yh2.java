package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yh2 extends z {
    public final List c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements ListIterator {
        public final ListIterator c;

        public a(int i) {
            this.c = yh2.this.c.listIterator(rz.C(yh2.this, i));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.c.add(obj);
            this.c.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.c.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.c.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.c.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return rz.B(yh2.this, this.c.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.c.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return rz.B(yh2.this, this.c.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.c.remove();
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.c.set(obj);
        }
    }

    public yh2(List list) {
        list.getClass();
        this.c = list;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        this.c.add(rz.C(this, i), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.c.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        return this.c.get(rz.A(this, i));
    }

    @Override // defpackage.z
    public int getSize() {
        return this.c.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.z
    public Object removeAt(int i) {
        return this.c.remove(rz.A(this, i));
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        return this.c.set(rz.A(this, i), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i) {
        return new a(i);
    }
}
