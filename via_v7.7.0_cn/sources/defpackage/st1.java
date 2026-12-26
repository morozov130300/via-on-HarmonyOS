package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class st1 extends RecyclerView.Adapter {
    public static final String f = "st1";
    public List d;
    public final ch3 e = new nh0();

    public st1(List list) {
        this.d = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean A(RecyclerView.d0 d0Var) {
        return I(d0Var).l(d0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void B(RecyclerView.d0 d0Var) {
        I(d0Var).m(d0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void C(RecyclerView.d0 d0Var) {
        I(d0Var).n(d0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void D(RecyclerView.d0 d0Var) {
        I(d0Var).o(d0Var);
    }

    public List H() {
        return this.d;
    }

    public final hi1 I(RecyclerView.d0 d0Var) {
        return this.e.getType(d0Var.o()).b();
    }

    public final int J(int i, Object obj) {
        int iB = this.e.b(obj.getClass());
        if (iB >= 0) {
            return iB + this.e.getType(iB).c().a(i, obj);
        }
        throw new IndexOutOfBoundsException("Can not find type for ".concat(obj.getClass().getName()));
    }

    public void K(ah3 ah3Var) {
        this.e.c(ah3Var);
    }

    public void L(Class cls, hi1 hi1Var) {
        N(cls);
        K(new ah3(cls, hi1Var, new rf0()));
    }

    public void M(List list) {
        this.d = list;
    }

    public final void N(Class cls) {
        if (this.e.a(cls)) {
            Log.w(f, "The type " + cls.getSimpleName() + " you originally registered is now overwritten.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int g() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long h(int i) {
        return this.e.getType(i(i)).b().a(this.d.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int i(int i) {
        return J(i, this.d.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void w(RecyclerView.d0 d0Var, int i) {
        x(d0Var, i, Collections.EMPTY_LIST);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void x(RecyclerView.d0 d0Var, int i, List list) {
        I(d0Var).g(d0Var, this.d.get(i), list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.d0 y(ViewGroup viewGroup, int i) {
        return this.e.getType(i).b().h(viewGroup.getContext(), viewGroup);
    }
}
