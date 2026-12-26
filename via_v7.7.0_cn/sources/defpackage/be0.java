package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class be0 implements c5 {
    public final Context a;
    public final f5.e b;
    public final List c = new ArrayList();
    public final h5 d = new h5();
    public final List e = new ArrayList();
    public int f = -1;
    public int g = 1;

    public be0(Context context, f5.e eVar) {
        this.a = context;
        this.b = eVar;
    }

    @Override // defpackage.c5
    public void a() {
        d5 d5VarD = d();
        if (d5VarD != null) {
            d5VarD.a();
            d5VarD.w();
        }
    }

    @Override // defpackage.c5
    public boolean b(int i) {
        int i2;
        int size = this.e.size();
        if (i < 0 || i >= size) {
            return false;
        }
        int i3 = this.f;
        if (i == i3) {
            if (i3 > 0) {
                i2 = i3 - 1;
            } else {
                i2 = i3 < size - 1 ? i3 + 1 : -1;
            }
            j(i2);
        }
        int i4 = this.f;
        if (i < i4) {
            this.f = i4 - 1;
        }
        ((d5) this.e.remove(i)).g();
        v(i);
        return true;
    }

    @Override // defpackage.c5
    public List c() {
        return this.e;
    }

    @Override // defpackage.c5
    public d5 d() {
        return k(this.f);
    }

    @Override // defpackage.c5
    public int e(int i) {
        int size = this.e.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((d5) this.e.get(i2)).getId() == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.c5
    public void f() {
        d5 d5VarD = d();
        if (d5VarD != null) {
            d5VarD.f();
            d5VarD.x();
        }
    }

    @Override // defpackage.c5
    public void g() {
        this.d.L();
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((d5) it.next()).g();
        }
        this.e.clear();
    }

    @Override // defpackage.c5
    public d5 h(fa3 fa3Var, int i, boolean z) {
        if (i < 0) {
            i += this.e.size() + 1;
        }
        if (i < 0 || i > this.e.size()) {
            return null;
        }
        int i2 = this.g;
        this.g = i2 + 1;
        de0 de0VarA = new de0.b(i2).c(this.d).b(this.a).e(this.b).d(fa3Var).a();
        this.e.add(i, de0VarA);
        t(i);
        int i3 = this.f;
        if (i <= i3) {
            this.f = i3 + 1;
        }
        if (z) {
            j(i);
            return de0VarA;
        }
        de0VarA.j();
        return de0VarA;
    }

    @Override // defpackage.c5
    public int i() {
        return this.e.size();
    }

    @Override // defpackage.c5
    public boolean j(int i) {
        int i2;
        if (i == this.f) {
            return false;
        }
        d5 d5VarD = d();
        if (d5VarD != null) {
            i2 = this.f;
            d5VarD.j();
            s(i2);
        } else {
            i2 = -1;
        }
        this.f = i;
        if (i < 0 || i >= this.e.size()) {
            w(i2, this.f);
            return false;
        }
        ((d5) this.e.get(i)).y();
        s(this.f);
        w(i2, this.f);
        return true;
    }

    @Override // defpackage.c5
    public d5 k(int i) {
        if (i < 0 || i >= this.e.size()) {
            return null;
        }
        return (d5) this.e.get(i);
    }

    @Override // defpackage.c5
    public int l() {
        return this.f;
    }

    @Override // defpackage.c5
    public void m(oz1 oz1Var) {
        this.c.remove(oz1Var);
    }

    @Override // defpackage.c5
    public void n(oz1 oz1Var) {
        this.c.add(oz1Var);
    }

    @Override // defpackage.c5
    public void o(g5 g5Var) {
        this.d.J(g5Var);
    }

    @Override // defpackage.c5
    public d5 p(int i) {
        return k(e(i));
    }

    @Override // defpackage.c5
    public boolean q(int i, int i2) {
        if (i == i2 || i >= this.e.size() || i < 0 || i2 < 0 || i2 >= this.e.size()) {
            return false;
        }
        List list = this.e;
        list.add(i2, list.remove(i));
        int i3 = this.f;
        if (i == i3) {
            this.f = i2;
            i3 = i2;
        } else if ((i >= i3 || i2 >= i3) && (i <= i3 || i2 <= i3)) {
            i3 += i < i2 ? -1 : 1;
            this.f = i3;
        }
        u(i, i2, i3);
        return true;
    }

    @Override // defpackage.c5
    public f5 r(int i) {
        for (d5 d5Var : this.e) {
            if (d5Var.o() != null && i == d5Var.o().getId()) {
                return d5Var.o();
            }
        }
        return null;
    }

    public final void s(int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((oz1) it.next()).x((d5) this.e.get(i), i);
        }
    }

    public final void t(int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((oz1) it.next()).y((d5) this.e.get(i), i);
        }
    }

    public final void u(int i, int i2, int i3) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((oz1) it.next()).D(i, i2, i3);
        }
    }

    public final void v(int i) {
        if (i < 0 || i > this.e.size()) {
            return;
        }
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((oz1) it.next()).E(i);
        }
    }

    public final void w(int i, int i2) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((oz1) it.next()).R(i, i2);
        }
    }
}
