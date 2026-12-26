package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hb3 implements fv2, co0 {
    public final fv2 a;
    public final int b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Iterator {
        public int c;
        public final Iterator e;

        public a(hb3 hb3Var) {
            this.c = hb3Var.b;
            this.e = hb3Var.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.c > 0 && this.e.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            int i = this.c;
            if (i == 0) {
                throw new NoSuchElementException();
            }
            this.c = i - 1;
            return this.e.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public hb3(fv2 fv2Var, int i) {
        fv2Var.getClass();
        this.a = fv2Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // defpackage.co0
    public fv2 a(int i) {
        return i >= this.b ? this : new hb3(this.a, i);
    }

    @Override // defpackage.fv2
    public Iterator iterator() {
        return new a(this);
    }
}
