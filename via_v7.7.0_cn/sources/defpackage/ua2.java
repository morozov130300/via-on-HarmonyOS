package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ua2 {
    public final Class a;
    public final Class b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public @interface a {
    }

    public ua2(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static ua2 a(Class cls, Class cls2) {
        return new ua2(cls, cls2);
    }

    public static ua2 b(Class cls) {
        return new ua2(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ua2.class != obj.getClass()) {
            return false;
        }
        ua2 ua2Var = (ua2) obj;
        if (this.b.equals(ua2Var.b)) {
            return this.a.equals(ua2Var.a);
        }
        return false;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public String toString() {
        if (this.a == a.class) {
            return this.b.getName();
        }
        return "@" + this.a.getName() + " " + this.b.getName();
    }
}
