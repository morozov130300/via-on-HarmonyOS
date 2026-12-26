package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class y33 extends RecyclerView.n {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    public y33(int i) {
        this.c = i;
        this.b = i;
        this.d = i;
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void g(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        rect.set(this.c, this.a, this.d, this.b);
        int iI0 = recyclerView.i0(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (iI0 == -1 || adapter == null) {
            return;
        }
        if (iI0 == 0) {
            rect.top += this.e;
        }
        if (iI0 == adapter.g() - 1) {
            rect.bottom += this.f;
        }
    }

    public void l(int i) {
        this.f = i;
    }

    public y33(int i, int i2) {
        this.c = i2;
        this.b = i;
        this.d = i2;
        this.a = i;
    }
}
