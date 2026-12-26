package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class f54 {
    public final f54 a;
    public final lu3 b;
    public final Map c = new HashMap();
    public final Map d = new HashMap();

    public f54(f54 f54Var, lu3 lu3Var) {
        this.a = f54Var;
        this.b = lu3Var;
    }

    public final f54 a() {
        return new f54(this, this.b);
    }

    public final xt3 b(xt3 xt3Var) {
        return this.b.a(this, xt3Var);
    }

    public final xt3 c(rs3 rs3Var) {
        xt3 xt3VarA = xt3.d;
        Iterator itW = rs3Var.w();
        while (itW.hasNext()) {
            xt3VarA = this.b.a(this, rs3Var.u(((Integer) itW.next()).intValue()));
            if (xt3VarA instanceof zs3) {
                break;
            }
        }
        return xt3VarA;
    }

    public final xt3 d(String str) {
        if (this.c.containsKey(str)) {
            return (xt3) this.c.get(str);
        }
        f54 f54Var = this.a;
        if (f54Var != null) {
            return f54Var.d(str);
        }
        bv.a("%s is not defined", new Object[]{str});
        return null;
    }

    public final void e(String str, xt3 xt3Var) {
        if (this.d.containsKey(str)) {
            return;
        }
        Map map = this.c;
        if (xt3Var == null) {
            map.remove(str);
        } else {
            map.put(str, xt3Var);
        }
    }

    public final void f(String str, xt3 xt3Var) {
        e(str, xt3Var);
        this.d.put(str, Boolean.TRUE);
    }

    public final void g(String str, xt3 xt3Var) {
        f54 f54Var;
        if (!this.c.containsKey(str) && (f54Var = this.a) != null && f54Var.h(str)) {
            this.a.g(str, xt3Var);
            return;
        }
        if (this.d.containsKey(str)) {
            return;
        }
        Map map = this.c;
        if (xt3Var == null) {
            map.remove(str);
        } else {
            map.put(str, xt3Var);
        }
    }

    public final boolean h(String str) {
        if (this.c.containsKey(str)) {
            return true;
        }
        f54 f54Var = this.a;
        if (f54Var != null) {
            return f54Var.h(str);
        }
        return false;
    }
}
