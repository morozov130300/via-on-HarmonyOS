package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class q extends RecyclerView.l {
    public boolean g = true;

    public abstract boolean B(RecyclerView.d0 d0Var);

    public abstract boolean C(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2, int i, int i2, int i3, int i4);

    public abstract boolean D(RecyclerView.d0 d0Var, int i, int i2, int i3, int i4);

    public abstract boolean E(RecyclerView.d0 d0Var);

    public final void F(RecyclerView.d0 d0Var) {
        N(d0Var);
        h(d0Var);
    }

    public final void G(RecyclerView.d0 d0Var) {
        O(d0Var);
    }

    public final void H(RecyclerView.d0 d0Var, boolean z) {
        P(d0Var, z);
        h(d0Var);
    }

    public final void I(RecyclerView.d0 d0Var, boolean z) {
        Q(d0Var, z);
    }

    public final void J(RecyclerView.d0 d0Var) {
        R(d0Var);
        h(d0Var);
    }

    public final void K(RecyclerView.d0 d0Var) {
        S(d0Var);
    }

    public final void L(RecyclerView.d0 d0Var) {
        T(d0Var);
        h(d0Var);
    }

    public final void M(RecyclerView.d0 d0Var) {
        U(d0Var);
    }

    public void V(boolean z) {
        this.g = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean a(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i;
        int i2;
        return (cVar == null || ((i = cVar.a) == (i2 = cVar2.a) && cVar.b == cVar2.b)) ? B(d0Var) : D(d0Var, i, cVar.b, i2, cVar2.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean b(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i;
        int i2 = cVar.a;
        int i3 = cVar.b;
        if (d0Var2.M()) {
            i = cVar.a;
        } else {
            i = cVar2.a;
            cVar = cVar2;
        }
        return C(d0Var, d0Var2, i2, i3, i, cVar.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean c(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i = cVar.a;
        int i2 = cVar.b;
        View view = d0Var.a;
        int left = cVar2 == null ? view.getLeft() : cVar2.a;
        int top = cVar2 == null ? view.getTop() : cVar2.b;
        if (d0Var.y() || (i == left && i2 == top)) {
            return E(d0Var);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return D(d0Var, i, i2, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean d(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i = cVar.a;
        int i2 = cVar2.a;
        if (i != i2 || cVar.b != cVar2.b) {
            return D(d0Var, i, cVar.b, i2, cVar2.b);
        }
        J(d0Var);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean f(RecyclerView.d0 d0Var) {
        return !this.g || d0Var.w();
    }

    public void N(RecyclerView.d0 d0Var) {
    }

    public void O(RecyclerView.d0 d0Var) {
    }

    public void R(RecyclerView.d0 d0Var) {
    }

    public void S(RecyclerView.d0 d0Var) {
    }

    public void T(RecyclerView.d0 d0Var) {
    }

    public void U(RecyclerView.d0 d0Var) {
    }

    public void P(RecyclerView.d0 d0Var, boolean z) {
    }

    public void Q(RecyclerView.d0 d0Var, boolean z) {
    }
}
