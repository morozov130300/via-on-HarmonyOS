package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class v91 implements fv2 {
    public final w61 a;
    public final y61 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Iterator {
        public Object c;
        public int e = -2;

        public a() {
        }

        public final void a() {
            Object objInvoke;
            int i = this.e;
            v91 v91Var = v91.this;
            if (i == -2) {
                objInvoke = v91Var.a.invoke();
            } else {
                y61 y61Var = v91Var.b;
                Object obj = this.c;
                obj.getClass();
                objInvoke = y61Var.invoke(obj);
            }
            this.c = objInvoke;
            this.e = objInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.e < 0) {
                a();
            }
            return this.e == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.e < 0) {
                a();
            }
            if (this.e == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.c;
            obj.getClass();
            this.e = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public v91(w61 w61Var, y61 y61Var) {
        w61Var.getClass();
        y61Var.getClass();
        this.a = w61Var;
        this.b = y61Var;
    }

    @Override // defpackage.fv2
    public Iterator iterator() {
        return new a();
    }
}
