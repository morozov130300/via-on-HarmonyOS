package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rm1 extends RecyclerView.Adapter {
    public final RecyclerView.Adapter d;
    public int e = 1;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends RecyclerView.d0 {
        public static final int v = sn3.j();
        public static final int w = sn3.j();
        public ProgressBar u;

        public a(View view) {
            super(view);
            this.u = (ProgressBar) view.findViewById(w);
        }

        public static a Q(Context context) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, sn3.f(context, 48.0f)));
            frameLayout.setId(v);
            ProgressBar progressBar = new ProgressBar(context);
            progressBar.setId(w);
            progressBar.setIndeterminate(false);
            progressBar.setIndeterminateDrawable(s20.e(context, mb2.j));
            frameLayout.addView(progressBar, -1, -1);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(progressBar.getLayoutParams());
            layoutParams.gravity = 17;
            progressBar.setLayoutParams(layoutParams);
            return new a(frameLayout);
        }

        public final void R(int i) {
            this.u.setVisibility(i == 0 ? 0 : 8);
        }
    }

    public rm1(RecyclerView.Adapter adapter) {
        this.d = adapter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean A(RecyclerView.d0 d0Var) {
        return d0Var instanceof a ? super.A(d0Var) : this.d.A(d0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void B(RecyclerView.d0 d0Var) {
        if (d0Var instanceof a) {
            super.B(d0Var);
        } else {
            this.d.B(d0Var);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void C(RecyclerView.d0 d0Var) {
        if (d0Var instanceof a) {
            super.C(d0Var);
        } else {
            this.d.C(d0Var);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void D(RecyclerView.d0 d0Var) {
        if (d0Var instanceof a) {
            super.D(d0Var);
        } else {
            this.d.D(d0Var);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void E(RecyclerView.i iVar) {
        super.E(iVar);
        this.d.E(iVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void G(RecyclerView.i iVar) {
        super.G(iVar);
        this.d.G(iVar);
    }

    public final boolean H() {
        return this.e != 2;
    }

    public void I(int i) {
        int i2 = this.e;
        if (i2 == i) {
            return;
        }
        boolean z = i2 != 2;
        boolean z2 = i != 2;
        this.e = i;
        if (z == z2) {
            m(this.d.g());
            return;
        }
        RecyclerView.Adapter adapter = this.d;
        if (z) {
            u(adapter.g());
        } else {
            o(adapter.g());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int g() {
        return this.d.g() + (H() ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long h(int i) {
        return i >= this.d.g() ? super.h(i) : this.d.h(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int i(int i) {
        if (i == this.d.g()) {
            return 1;
        }
        return this.d.i(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void x(RecyclerView.d0 d0Var, int i, List list) {
        if (!(d0Var instanceof a)) {
            this.d.x(d0Var, i, list);
        } else {
            super.x(d0Var, i, list);
            ((a) d0Var).R(this.e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.d0 y(ViewGroup viewGroup, int i) {
        return i == 1 ? a.Q(viewGroup.getContext()) : this.d.y(viewGroup, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void w(RecyclerView.d0 d0Var, int i) {
    }
}
