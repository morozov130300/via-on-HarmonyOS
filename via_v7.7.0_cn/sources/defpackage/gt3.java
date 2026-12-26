package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class gt3 implements xt3, pt3 {
    public final String c;
    public final Map e = new HashMap();

    public gt3(String str) {
        this.c = str;
    }

    public abstract xt3 a(f54 f54Var, List list);

    public final String b() {
        return this.c;
    }

    @Override // defpackage.xt3
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gt3)) {
            return false;
        }
        gt3 gt3Var = (gt3) obj;
        String str = this.c;
        if (str != null) {
            return str.equals(gt3Var.c);
        }
        return false;
    }

    @Override // defpackage.xt3
    public final String f() {
        return this.c;
    }

    @Override // defpackage.xt3
    public final Boolean g() {
        return Boolean.TRUE;
    }

    @Override // defpackage.xt3
    public final Iterator h() {
        return kt3.b(this.e);
    }

    public final int hashCode() {
        String str = this.c;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // defpackage.pt3
    public final boolean k(String str) {
        return this.e.containsKey(str);
    }

    @Override // defpackage.xt3
    public final xt3 n(String str, f54 f54Var, List list) {
        return "toString".equals(str) ? new eu3(this.c) : kt3.a(this, new eu3(str), f54Var, list);
    }

    @Override // defpackage.pt3
    public final xt3 o(String str) {
        return this.e.containsKey(str) ? (xt3) this.e.get(str) : xt3.d;
    }

    @Override // defpackage.pt3
    public final void p(String str, xt3 xt3Var) {
        Map map = this.e;
        if (xt3Var == null) {
            map.remove(str);
        } else {
            map.put(str, xt3Var);
        }
    }

    @Override // defpackage.xt3
    public xt3 c() {
        return this;
    }
}
