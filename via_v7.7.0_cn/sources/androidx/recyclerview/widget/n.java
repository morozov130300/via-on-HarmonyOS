package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends r {
    public m d;
    public m e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends k {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.k, androidx.recyclerview.widget.RecyclerView.z
        public void o(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
            n nVar = n.this;
            int[] iArrC = nVar.c(nVar.a.getLayoutManager(), view);
            int i = iArrC[0];
            int i2 = iArrC[1];
            int iW = w(Math.max(Math.abs(i), Math.abs(i2)));
            if (iW > 0) {
                aVar.d(i, i2, iW, this.j);
            }
        }

        @Override // androidx.recyclerview.widget.k
        public float v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.k
        public int x(int i) {
            return Math.min(100, super.x(i));
        }
    }

    @Override // androidx.recyclerview.widget.r
    public int[] c(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.l()) {
            iArr[0] = k(view, m(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.m()) {
            iArr[1] = k(view, o(oVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.r
    public RecyclerView.z d(RecyclerView.o oVar) {
        if (oVar instanceof RecyclerView.z.b) {
            return new a(this.a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.r
    public View f(RecyclerView.o oVar) {
        if (oVar.m()) {
            return l(oVar, o(oVar));
        }
        if (oVar.l()) {
            return l(oVar, m(oVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.r
    public int g(RecyclerView.o oVar, int i, int i2) {
        m mVarN;
        int iZ = oVar.Z();
        if (iZ == 0 || (mVarN = n(oVar)) == null) {
            return -1;
        }
        int iK = oVar.K();
        View view = null;
        View view2 = null;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < iK; i5++) {
            View viewJ = oVar.J(i5);
            if (viewJ != null) {
                int iK2 = k(viewJ, mVarN);
                if (iK2 <= 0 && iK2 > i3) {
                    view2 = viewJ;
                    i3 = iK2;
                }
                if (iK2 >= 0 && iK2 < i4) {
                    view = viewJ;
                    i4 = iK2;
                }
            }
        }
        boolean zP = p(oVar, i, i2);
        if (zP && view != null) {
            return oVar.i0(view);
        }
        if (!zP && view2 != null) {
            return oVar.i0(view2);
        }
        if (zP) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iI0 = oVar.i0(view) + (q(oVar) == zP ? -1 : 1);
        if (iI0 < 0 || iI0 >= iZ) {
            return -1;
        }
        return iI0;
    }

    public final int k(View view, m mVar) {
        return (mVar.g(view) + (mVar.e(view) / 2)) - (mVar.m() + (mVar.n() / 2));
    }

    public final View l(RecyclerView.o oVar, m mVar) {
        int iK = oVar.K();
        View view = null;
        if (iK == 0) {
            return null;
        }
        int iM = mVar.m() + (mVar.n() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iK; i2++) {
            View viewJ = oVar.J(i2);
            int iAbs = Math.abs((mVar.g(viewJ) + (mVar.e(viewJ) / 2)) - iM);
            if (iAbs < i) {
                view = viewJ;
                i = iAbs;
            }
        }
        return view;
    }

    public final m m(RecyclerView.o oVar) {
        m mVar = this.e;
        if (mVar != null && mVar.a == oVar) {
            return mVar;
        }
        m mVarA = m.a(oVar);
        this.e = mVarA;
        return mVarA;
    }

    public final m n(RecyclerView.o oVar) {
        if (oVar.m()) {
            return o(oVar);
        }
        if (oVar.l()) {
            return m(oVar);
        }
        return null;
    }

    public final m o(RecyclerView.o oVar) {
        m mVar = this.d;
        if (mVar != null && mVar.a == oVar) {
            return mVar;
        }
        m mVarC = m.c(oVar);
        this.d = mVarC;
        return mVarC;
    }

    public final boolean p(RecyclerView.o oVar, int i, int i2) {
        if (oVar.l()) {
            return i > 0;
        }
        return i2 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean q(RecyclerView.o oVar) {
        PointF pointFA;
        int iZ = oVar.Z();
        if (!(oVar instanceof RecyclerView.z.b) || (pointFA = ((RecyclerView.z.b) oVar).a(iZ - 1)) == null) {
            return false;
        }
        return pointFA.x < 0.0f || pointFA.y < 0.0f;
    }
}
