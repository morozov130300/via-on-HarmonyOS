package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i92 {
    public final String a;

    public i92(String str) {
        this.a = str;
    }

    public static i92 b(String str) {
        return new i92(str);
    }

    public Object a(ng2 ng2Var) {
        return ng2Var.a(this);
    }

    public Object c(ng2 ng2Var) {
        Object objA = a(ng2Var);
        if (objA != null) {
            return objA;
        }
        di2.a(this.a);
        return null;
    }

    public void d(ng2 ng2Var, Object obj) {
        ng2Var.b(this, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((i92) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "Prop{name='" + this.a + "'}";
    }
}
