package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hs3 {
    public gs3 a;
    public gs3 b;
    public final List c;

    public hs3() {
        this.a = new gs3("", 0L, null);
        this.b = new gs3("", 0L, null);
        this.c = new ArrayList();
    }

    public final gs3 a() {
        return this.a;
    }

    public final gs3 b() {
        return this.b;
    }

    public final List c() {
        return this.c;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        hs3 hs3Var = new hs3(this.a.clone());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            hs3Var.c.add(((gs3) it.next()).clone());
        }
        return hs3Var;
    }

    public final void d(gs3 gs3Var) {
        this.a = gs3Var;
        this.b = gs3Var.clone();
        this.c.clear();
    }

    public final void e(String str, long j, Map map) {
        this.c.add(new gs3(str, j, map));
    }

    public final void f(gs3 gs3Var) {
        this.b = gs3Var;
    }

    public hs3(gs3 gs3Var) {
        this.a = gs3Var;
        this.b = gs3Var.clone();
        this.c = new ArrayList();
    }
}
