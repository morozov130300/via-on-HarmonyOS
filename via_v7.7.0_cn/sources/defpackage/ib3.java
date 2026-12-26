package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ib3 implements fv2 {
    public final fv2 a;
    public final y61 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Iterator {
        public final Iterator c;
        public int e = -1;
        public Object m;

        public a() {
            this.c = ib3.this.a.iterator();
        }

        public final void a() {
            if (this.c.hasNext()) {
                Object next = this.c.next();
                if (((Boolean) ib3.this.b.invoke(next)).booleanValue()) {
                    this.e = 1;
                    this.m = next;
                    return;
                }
            }
            this.e = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.e == -1) {
                a();
            }
            return this.e == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.e == -1) {
                a();
            }
            if (this.e == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.m;
            this.m = null;
            this.e = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ib3(fv2 fv2Var, y61 y61Var) {
        fv2Var.getClass();
        y61Var.getClass();
        this.a = fv2Var;
        this.b = y61Var;
    }

    @Override // defpackage.fv2
    public Iterator iterator() {
        return new a();
    }
}
