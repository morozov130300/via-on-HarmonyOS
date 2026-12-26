package defpackage;

import io.noties.markwon.core.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jg2 implements wq1.a {
    public final List a;
    public final List b;
    public final Set c = new HashSet(3);

    public jg2(List list) {
        this.a = list;
        this.b = new ArrayList(list.size());
    }

    public static wq1 c(List list, Class cls) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wq1 wq1Var = (wq1) it.next();
            if (cls.isAssignableFrom(wq1Var.getClass())) {
                return wq1Var;
            }
        }
        return null;
    }

    @Override // wq1.a
    public wq1 a(Class cls) {
        return d(cls);
    }

    public final void b(wq1 wq1Var) {
        if (this.b.contains(wq1Var)) {
            return;
        }
        boolean zContains = this.c.contains(wq1Var);
        Set set = this.c;
        if (zContains) {
            ig2.a("Cyclic dependency chain found: ", set);
            return;
        }
        set.add(wq1Var);
        wq1Var.d(this);
        this.c.remove(wq1Var);
        if (this.b.contains(wq1Var)) {
            return;
        }
        boolean zIsAssignableFrom = a.class.isAssignableFrom(wq1Var.getClass());
        List list = this.b;
        if (zIsAssignableFrom) {
            list.add(0, wq1Var);
        } else {
            list.add(wq1Var);
        }
    }

    public final wq1 d(Class cls) {
        wq1 wq1VarC = c(this.b, cls);
        if (wq1VarC != null) {
            return wq1VarC;
        }
        wq1 wq1VarC2 = c(this.a, cls);
        if (wq1VarC2 != null) {
            b(wq1VarC2);
            return wq1VarC2;
        }
        throw new IllegalStateException("Requested plugin is not added: " + cls.getName() + ", plugins: " + this.a);
    }

    public List e() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            b((wq1) it.next());
        }
        return this.b;
    }
}
