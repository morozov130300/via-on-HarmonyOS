package mark.via.common.widget;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutPagerManager extends LinearLayoutManager {
    public int I;

    public LinearLayoutPagerManager(Context context, int i, int i2, boolean z) {
        super(context, i, z);
        this.I = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E() {
        return P2(super.E());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p G(ViewGroup.LayoutParams layoutParams) {
        return P2(super.G(layoutParams));
    }

    public final int N2() {
        return Math.round((o2() == 0 ? p0() : X()) / this.I);
    }

    public void O2(int i) {
        if (i == this.I) {
            return;
        }
        this.I = i;
        u1();
    }

    public final RecyclerView.p P2(RecyclerView.p pVar) {
        int iN2 = N2();
        if (o2() == 0) {
            ((ViewGroup.MarginLayoutParams) pVar).width = iN2;
            return pVar;
        }
        ((ViewGroup.MarginLayoutParams) pVar).height = iN2;
        return pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean n(RecyclerView.p pVar) {
        return super.n(pVar) && ((ViewGroup.MarginLayoutParams) pVar).width == N2();
    }
}
