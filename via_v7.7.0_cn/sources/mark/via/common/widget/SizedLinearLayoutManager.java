package mark.via.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class SizedLinearLayoutManager extends LinearLayoutManager {
    public int I;
    public int J;
    public int K;
    public int L;

    public SizedLinearLayoutManager(Context context) {
        super(context);
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void C1(int i, int i2) {
        int i3 = this.K;
        if (i3 <= 0 || i2 >= i3) {
            i3 = i2;
        }
        int i4 = this.J;
        if (i4 > 0 && i2 > i4) {
            i3 = i4;
        }
        int i5 = this.L;
        if (i5 <= 0 || i >= i5) {
            i5 = i;
        }
        int i6 = this.I;
        if (i6 > 0 && i > i6) {
            i5 = i6;
        }
        super.C1(i5, i3);
    }

    public void N2(int i) {
        this.J = i;
    }

    public void O2(int i) {
        this.K = i;
    }

    public SizedLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = 0;
    }
}
