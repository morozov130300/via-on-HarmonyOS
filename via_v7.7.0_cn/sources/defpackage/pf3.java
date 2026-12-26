package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pf3 implements fv2 {
    public final fv2 a;
    public final y61 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Iterator {
        public final Iterator c;

        public a() {
            this.c = pf3.this.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.c.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return pf3.this.b.invoke(this.c.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public pf3(fv2 fv2Var, y61 y61Var) {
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
