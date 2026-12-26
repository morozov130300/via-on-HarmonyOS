package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class uy1 {
    public boolean a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public w61 c;

    public uy1(boolean z) {
        this.a = z;
    }

    public final void a(uw uwVar) {
        uwVar.getClass();
        this.b.add(uwVar);
    }

    public final w61 b() {
        return this.c;
    }

    public abstract void d();

    public void e(v9 v9Var) {
        v9Var.getClass();
    }

    public void f(v9 v9Var) {
        v9Var.getClass();
    }

    public final boolean g() {
        return this.a;
    }

    public final void h() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((uw) it.next()).cancel();
        }
    }

    public final void i(uw uwVar) {
        uwVar.getClass();
        this.b.remove(uwVar);
    }

    public final void j(boolean z) {
        this.a = z;
        w61 w61Var = this.c;
        if (w61Var != null) {
            w61Var.invoke();
        }
    }

    public final void k(w61 w61Var) {
        this.c = w61Var;
    }

    public void c() {
    }
}
