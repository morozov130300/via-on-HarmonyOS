package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class s implements Iterator {
    public int c;
    public Object e;

    public abstract void a();

    public final void b() {
        this.c = 2;
    }

    public final void c(Object obj) {
        this.e = obj;
        this.c = 1;
    }

    public final boolean d() {
        this.c = 3;
        a();
        return this.c == 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i = this.c;
        if (i == 0) {
            return d();
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        py1.a("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i = this.c;
        if (i == 1) {
            this.c = 0;
            return this.e;
        }
        if (i == 2 || !d()) {
            throw new NoSuchElementException();
        }
        this.c = 0;
        return this.e;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
