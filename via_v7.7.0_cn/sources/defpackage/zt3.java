package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zt3 implements xt3 {
    public final String c;
    public final ArrayList e;

    public zt3(String str, List list) {
        this.c = str;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        arrayList.addAll(list);
    }

    public final String a() {
        return this.c;
    }

    public final ArrayList b() {
        return this.e;
    }

    @Override // defpackage.xt3
    public final Double e() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zt3)) {
            return false;
        }
        zt3 zt3Var = (zt3) obj;
        String str = this.c;
        String str2 = zt3Var.c;
        if (str == null ? str2 == null : str.equals(str2)) {
            return this.e.equals(zt3Var.e);
        }
        return false;
    }

    @Override // defpackage.xt3
    public final String f() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // defpackage.xt3
    public final Boolean g() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // defpackage.xt3
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        String str = this.c;
        return ((str != null ? str.hashCode() : 0) * 31) + this.e.hashCode();
    }

    @Override // defpackage.xt3
    public final xt3 n(String str, f54 f54Var, List list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    @Override // defpackage.xt3
    public final xt3 c() {
        return this;
    }
}
