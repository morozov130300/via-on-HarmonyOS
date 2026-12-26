package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class l22 {
    public final Object a;
    public final Object b;

    public l22(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public static l22 a(Object obj, Object obj2) {
        return new l22(obj, obj2);
    }

    public Object b() {
        return this.a;
    }

    public Object c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l22.class != obj.getClass()) {
            return false;
        }
        l22 l22Var = (l22) obj;
        Object obj2 = this.a;
        Object obj3 = l22Var.a;
        if (obj2 == null) {
            if (obj3 != null) {
                return false;
            }
        } else if (!obj2.equals(obj3)) {
            return false;
        }
        Object obj4 = this.b;
        Object obj5 = l22Var.b;
        if (obj4 == null) {
            if (obj5 != null) {
                return false;
            }
        } else if (!obj4.equals(obj5)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.a;
        int iHashCode = ((obj == null ? 0 : obj.hashCode()) + 31) * 31;
        Object obj2 = this.b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "first = " + this.a + " , second = " + this.b;
    }
}
