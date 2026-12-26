package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qj2 implements Iterable {
    public c c;
    public c e;
    public final WeakHashMap m = new WeakHashMap();
    public int n = 0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends e {
        public a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // qj2.e
        public c b(c cVar) {
            return cVar.n;
        }

        @Override // qj2.e
        public c c(c cVar) {
            return cVar.m;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b extends e {
        public b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // qj2.e
        public c b(c cVar) {
            return cVar.m;
        }

        @Override // qj2.e
        public c c(c cVar) {
            return cVar.n;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c implements Map.Entry {
        public final Object c;
        public final Object e;
        public c m;
        public c n;

        public c(Object obj, Object obj2) {
            this.c = obj;
            this.e = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.c.equals(cVar.c) && this.e.equals(cVar.e);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.c;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.e;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.c.hashCode() ^ this.e.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.c + "=" + this.e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends f implements Iterator {
        public c c;
        public boolean e = true;

        public d() {
        }

        @Override // qj2.f
        public void a(c cVar) {
            c cVar2 = this.c;
            if (cVar == cVar2) {
                c cVar3 = cVar2.n;
                this.c = cVar3;
                this.e = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.e) {
                this.e = false;
                c cVar = qj2.this.c;
                this.c = cVar;
                return cVar;
            }
            c cVar2 = this.c;
            c cVar3 = cVar2 != null ? cVar2.m : null;
            this.c = cVar3;
            return cVar3;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.e) {
                return qj2.this.c != null;
            }
            c cVar = this.c;
            return (cVar == null || cVar.m == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class e extends f implements Iterator {
        public c c;
        public c e;

        public e(c cVar, c cVar2) {
            this.c = cVar2;
            this.e = cVar;
        }

        @Override // qj2.f
        public void a(c cVar) {
            c cVar2 = this.c;
            if (cVar2 == cVar && cVar == this.e) {
                cVar2 = null;
                this.e = null;
                this.c = null;
            }
            if (cVar2 == cVar) {
                this.c = b(cVar2);
            }
            if (this.e == cVar) {
                this.e = e();
            }
        }

        public abstract c b(c cVar);

        public abstract c c(c cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.e;
            this.e = e();
            return cVar;
        }

        public final c e() {
            c cVar = this.e;
            c cVar2 = this.c;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.e != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class f {
        public abstract void a(c cVar);
    }

    public Map.Entry c() {
        return this.c;
    }

    public Iterator descendingIterator() {
        b bVar = new b(this.e, this.c);
        this.m.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qj2)) {
            return false;
        }
        qj2 qj2Var = (qj2) obj;
        if (size() != qj2Var.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = qj2Var.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public c f(Object obj) {
        c cVar = this.c;
        while (cVar != null && !cVar.c.equals(obj)) {
            cVar = cVar.m;
        }
        return cVar;
    }

    public d g() {
        d dVar = new d();
        this.m.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry h() {
        return this.e;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.c, this.e);
        this.m.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public c k(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.n++;
        c cVar2 = this.e;
        if (cVar2 == null) {
            this.c = cVar;
            this.e = cVar;
            return cVar;
        }
        cVar2.m = cVar;
        cVar.n = cVar2;
        this.e = cVar;
        return cVar;
    }

    public Object n(Object obj, Object obj2) {
        c cVarF = f(obj);
        if (cVarF != null) {
            return cVarF.e;
        }
        k(obj, obj2);
        return null;
    }

    public Object o(Object obj) {
        c cVarF = f(obj);
        if (cVarF == null) {
            return null;
        }
        this.n--;
        if (!this.m.isEmpty()) {
            Iterator it = this.m.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(cVarF);
            }
        }
        c cVar = cVarF.n;
        c cVar2 = cVarF.m;
        if (cVar != null) {
            cVar.m = cVar2;
        } else {
            this.c = cVar2;
        }
        c cVar3 = cVarF.m;
        if (cVar3 != null) {
            cVar3.n = cVar;
        } else {
            this.e = cVar;
        }
        cVarF.m = null;
        cVarF.n = null;
        return cVarF.e;
    }

    public int size() {
        return this.n;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
