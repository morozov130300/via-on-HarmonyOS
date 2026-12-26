package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rt3 implements xt3, pt3 {
    public final Map c = new HashMap();

    public final List a() {
        return new ArrayList(this.c.keySet());
    }

    @Override // defpackage.xt3
    public final xt3 c() {
        rt3 rt3Var = new rt3();
        for (Map.Entry entry : this.c.entrySet()) {
            boolean z = entry.getValue() instanceof pt3;
            Map map = rt3Var.c;
            if (z) {
                map.put((String) entry.getKey(), (xt3) entry.getValue());
            } else {
                map.put((String) entry.getKey(), ((xt3) entry.getValue()).c());
            }
        }
        return rt3Var;
    }

    @Override // defpackage.xt3
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rt3) {
            return this.c.equals(((rt3) obj).c);
        }
        return false;
    }

    @Override // defpackage.xt3
    public final String f() {
        return "[object Object]";
    }

    @Override // defpackage.xt3
    public final Boolean g() {
        return Boolean.TRUE;
    }

    @Override // defpackage.xt3
    public final Iterator h() {
        return kt3.b(this.c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.pt3
    public final boolean k(String str) {
        return this.c.containsKey(str);
    }

    @Override // defpackage.xt3
    public xt3 n(String str, f54 f54Var, List list) {
        return "toString".equals(str) ? new eu3(toString()) : kt3.a(this, new eu3(str), f54Var, list);
    }

    @Override // defpackage.pt3
    public final xt3 o(String str) {
        return this.c.containsKey(str) ? (xt3) this.c.get(str) : xt3.d;
    }

    @Override // defpackage.pt3
    public final void p(String str, xt3 xt3Var) {
        Map map = this.c;
        if (xt3Var == null) {
            map.remove(str);
        } else {
            map.put(str, xt3Var);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        if (!this.c.isEmpty()) {
            for (String str : this.c.keySet()) {
                sb.append(String.format("%s: %s,", str, this.c.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
