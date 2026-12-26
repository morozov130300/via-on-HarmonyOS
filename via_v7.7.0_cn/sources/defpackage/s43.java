package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class s43 {
    public final int a;
    public final s43 b;
    public Map c;
    public s43 d;
    public Set e;

    public s43(int i) {
        this.c = new HashMap();
        this.d = null;
        this.e = null;
        this.a = i;
        this.b = i == 0 ? this : null;
    }

    public void a(String str) {
        Set treeSet = this.e;
        if (treeSet == null) {
            treeSet = new TreeSet();
            this.e = treeSet;
        }
        treeSet.add(str);
    }

    public void b(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            a((String) it.next());
        }
    }

    public s43 c(Character ch) {
        s43 s43VarJ = j(ch);
        if (s43VarJ != null) {
            return s43VarJ;
        }
        s43 s43Var = new s43(this.a + 1);
        this.c.put(ch, s43Var);
        return s43Var;
    }

    public Collection d() {
        Set set = this.e;
        return set == null ? Collections.EMPTY_LIST : set;
    }

    public s43 e() {
        return this.d;
    }

    public Collection f() {
        return this.c.values();
    }

    public Collection g() {
        return this.c.keySet();
    }

    public s43 h(Character ch) {
        return i(ch, false);
    }

    public final s43 i(Character ch, boolean z) {
        s43 s43Var;
        s43 s43Var2 = (s43) this.c.get(ch);
        return (z || s43Var2 != null || (s43Var = this.b) == null) ? s43Var2 : s43Var;
    }

    public s43 j(Character ch) {
        return i(ch, true);
    }

    public void k(s43 s43Var) {
        this.d = s43Var;
    }

    public s43() {
        this(0);
    }
}
