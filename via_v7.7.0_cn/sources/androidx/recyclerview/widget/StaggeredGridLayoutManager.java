package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.py1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.z.b {
    public BitSet B;
    public boolean G;
    public boolean H;
    public SavedState I;
    public int J;
    public int[] O;
    public d[] t;
    public m u;
    public m v;
    public int w;
    public int x;
    public final j y;
    public int s = -1;
    public boolean z = false;
    public boolean A = false;
    public int C = -1;
    public int D = Integer.MIN_VALUE;
    public LazySpanLookup E = new LazySpanLookup();
    public int F = 2;
    public final Rect K = new Rect();
    public final b L = new b();
    public boolean M = false;
    public boolean N = true;
    public final Runnable P = new a();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.T1();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b {
        public int a;
        public int b;
        public boolean c;
        public boolean d;
        public boolean e;
        public int[] f;

        public b() {
            c();
        }

        public void a() {
            boolean z = this.c;
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            this.b = z ? staggeredGridLayoutManager.u.i() : staggeredGridLayoutManager.u.m();
        }

        public void b(int i) {
            boolean z = this.c;
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            if (z) {
                this.b = staggeredGridLayoutManager.u.i() - i;
            } else {
                this.b = staggeredGridLayoutManager.u.m() + i;
            }
        }

        public void c() {
            this.a = -1;
            this.b = Integer.MIN_VALUE;
            this.c = false;
            this.d = false;
            this.e = false;
            int[] iArr = this.f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        public void d(d[] dVarArr) {
            int length = dVarArr.length;
            int[] iArr = this.f;
            if (iArr == null || iArr.length < length) {
                this.f = new int[StaggeredGridLayoutManager.this.t.length];
            }
            for (int i = 0; i < length; i++) {
                this.f[i] = dVarArr[i].p(Integer.MIN_VALUE);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d {
        public ArrayList a = new ArrayList();
        public int b = Integer.MIN_VALUE;
        public int c = Integer.MIN_VALUE;
        public int d = 0;
        public final int e;

        public d(int i) {
            this.e = i;
        }

        public void a(View view) {
            c cVarN = n(view);
            cVarN.e = this;
            this.a.add(view);
            this.c = Integer.MIN_VALUE;
            if (this.a.size() == 1) {
                this.b = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.d += StaggeredGridLayoutManager.this.u.e(view);
            }
        }

        public void b(boolean z, int i) {
            int iL = z ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (iL == Integer.MIN_VALUE) {
                return;
            }
            if (!z || iL >= StaggeredGridLayoutManager.this.u.i()) {
                if (z || iL <= StaggeredGridLayoutManager.this.u.m()) {
                    if (i != Integer.MIN_VALUE) {
                        iL += i;
                    }
                    this.c = iL;
                    this.b = iL;
                }
            }
        }

        public void c() {
            LazySpanLookup.FullSpanItem fullSpanItemF;
            ArrayList arrayList = this.a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            c cVarN = n(view);
            this.c = StaggeredGridLayoutManager.this.u.d(view);
            if (cVarN.f && (fullSpanItemF = StaggeredGridLayoutManager.this.E.f(cVarN.a())) != null && fullSpanItemF.e == 1) {
                this.c += fullSpanItemF.a(this.e);
            }
        }

        public void d() {
            LazySpanLookup.FullSpanItem fullSpanItemF;
            View view = (View) this.a.get(0);
            c cVarN = n(view);
            this.b = StaggeredGridLayoutManager.this.u.g(view);
            if (cVarN.f && (fullSpanItemF = StaggeredGridLayoutManager.this.E.f(cVarN.a())) != null && fullSpanItemF.e == -1) {
                this.b -= fullSpanItemF.a(this.e);
            }
        }

        public void e() {
            this.a.clear();
            q();
            this.d = 0;
        }

        public int f() {
            boolean z = StaggeredGridLayoutManager.this.z;
            ArrayList arrayList = this.a;
            return z ? i(arrayList.size() - 1, -1, true) : i(0, arrayList.size(), true);
        }

        public int g() {
            boolean z = StaggeredGridLayoutManager.this.z;
            ArrayList arrayList = this.a;
            return z ? i(0, arrayList.size(), true) : i(arrayList.size() - 1, -1, true);
        }

        public int h(int i, int i2, boolean z, boolean z2, boolean z3) {
            int iM = StaggeredGridLayoutManager.this.u.m();
            int i3 = StaggeredGridLayoutManager.this.u.i();
            int i4 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = (View) this.a.get(i);
                int iG = StaggeredGridLayoutManager.this.u.g(view);
                int iD = StaggeredGridLayoutManager.this.u.d(view);
                boolean z4 = false;
                boolean z5 = !z3 ? iG >= i3 : iG > i3;
                if (!z3 ? iD > iM : iD >= iM) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (z && z2) {
                        if (iG >= iM && iD <= i3) {
                            return StaggeredGridLayoutManager.this.i0(view);
                        }
                    } else {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.i0(view);
                        }
                        if (iG < iM || iD > i3) {
                            return StaggeredGridLayoutManager.this.i0(view);
                        }
                    }
                }
                i += i4;
            }
            return -1;
        }

        public int i(int i, int i2, boolean z) {
            return h(i, i2, false, false, z);
        }

        public int j() {
            return this.d;
        }

        public int k() {
            int i = this.c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            c();
            return this.c;
        }

        public int l(int i) {
            int i2 = this.c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            c();
            return this.c;
        }

        public View m(int i, int i2) {
            ArrayList arrayList = this.a;
            View view = null;
            if (i2 != -1) {
                int size = arrayList.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.z && staggeredGridLayoutManager.i0(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.z && staggeredGridLayoutManager2.i0(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                View view3 = (View) this.a.get(i3);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.z && staggeredGridLayoutManager3.i0(view3) <= i) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.z && staggeredGridLayoutManager4.i0(view3) >= i) || !view3.hasFocusable()) {
                    break;
                }
                i3++;
                view = view3;
            }
            return view;
        }

        public c n(View view) {
            return (c) view.getLayoutParams();
        }

        public int o() {
            int i = this.b;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            d();
            return this.b;
        }

        public int p(int i) {
            int i2 = this.b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            d();
            return this.b;
        }

        public void q() {
            this.b = Integer.MIN_VALUE;
            this.c = Integer.MIN_VALUE;
        }

        public void r(int i) {
            int i2 = this.b;
            if (i2 != Integer.MIN_VALUE) {
                this.b = i2 + i;
            }
            int i3 = this.c;
            if (i3 != Integer.MIN_VALUE) {
                this.c = i3 + i;
            }
        }

        public void s() {
            int size = this.a.size();
            View view = (View) this.a.remove(size - 1);
            c cVarN = n(view);
            cVarN.e = null;
            if (cVarN.c() || cVarN.b()) {
                this.d -= StaggeredGridLayoutManager.this.u.e(view);
            }
            if (size == 1) {
                this.b = Integer.MIN_VALUE;
            }
            this.c = Integer.MIN_VALUE;
        }

        public void t() {
            View view = (View) this.a.remove(0);
            c cVarN = n(view);
            cVarN.e = null;
            if (this.a.size() == 0) {
                this.c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.d -= StaggeredGridLayoutManager.this.u.e(view);
            }
            this.b = Integer.MIN_VALUE;
        }

        public void u(View view) {
            c cVarN = n(view);
            cVarN.e = this;
            this.a.add(0, view);
            this.b = Integer.MIN_VALUE;
            if (this.a.size() == 1) {
                this.c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.d += StaggeredGridLayoutManager.this.u.e(view);
            }
        }

        public void v(int i) {
            this.b = i;
            this.c = i;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.o.d dVarJ0 = RecyclerView.o.j0(context, attributeSet, i, i2);
        I2(dVarJ0.a);
        K2(dVarJ0.b);
        J2(dVarJ0.c);
        this.y = new j();
        b2();
    }

    private void F2() {
        if (this.w == 1 || !u2()) {
            this.A = this.z;
        } else {
            this.A = !this.z;
        }
    }

    private int V1(RecyclerView.a0 a0Var) {
        if (K() == 0) {
            return 0;
        }
        return p.a(a0Var, this.u, f2(!this.N), e2(!this.N), this, this.N);
    }

    private int W1(RecyclerView.a0 a0Var) {
        if (K() == 0) {
            return 0;
        }
        return p.b(a0Var, this.u, f2(!this.N), e2(!this.N), this, this.N, this.A);
    }

    private int X1(RecyclerView.a0 a0Var) {
        if (K() == 0) {
            return 0;
        }
        return p.c(a0Var, this.u, f2(!this.N), e2(!this.N), this, this.N);
    }

    private int Y1(int i) {
        if (i == 1) {
            return (this.w != 1 && u2()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.w != 1 && u2()) ? -1 : 1;
        }
        if (i == 17) {
            return this.w == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.w == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.w == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.w == 0 ? 1 : Integer.MIN_VALUE;
    }

    private void v2(View view, int i, int i2, boolean z) {
        k(view, this.K);
        c cVar = (c) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.K;
        int iS2 = S2(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.K;
        int iS3 = S2(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z ? I1(view, iS2, iS3, cVar) : G1(view, iS2, iS3, cVar)) {
            view.measure(iS2, iS3);
        }
    }

    public final void A2(View view) {
        for (int i = this.s - 1; i >= 0; i--) {
            this.t[i].u(view);
        }
    }

    public final void B2(RecyclerView.v vVar, j jVar) {
        if (!jVar.a || jVar.i) {
            return;
        }
        int i = jVar.b;
        int i2 = jVar.e;
        if (i == 0) {
            if (i2 == -1) {
                C2(vVar, jVar.g);
                return;
            } else {
                D2(vVar, jVar.f);
                return;
            }
        }
        if (i2 != -1) {
            int iO2 = o2(jVar.g) - jVar.g;
            int iMin = jVar.f;
            if (iO2 >= 0) {
                iMin += Math.min(iO2, jVar.b);
            }
            D2(vVar, iMin);
            return;
        }
        int i3 = jVar.f;
        int iN2 = i3 - n2(i3);
        int iMin2 = jVar.g;
        if (iN2 >= 0) {
            iMin2 -= Math.min(iN2, jVar.b);
        }
        C2(vVar, iMin2);
    }

    public final void C2(RecyclerView.v vVar, int i) {
        for (int iK = K() - 1; iK >= 0; iK--) {
            View viewJ = J(iK);
            if (this.u.g(viewJ) < i || this.u.q(viewJ) < i) {
                return;
            }
            c cVar = (c) viewJ.getLayoutParams();
            if (cVar.f) {
                for (int i2 = 0; i2 < this.s; i2++) {
                    if (this.t[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.s; i3++) {
                    this.t[i3].s();
                }
            } else if (cVar.e.a.size() == 1) {
                return;
            } else {
                cVar.e.s();
            }
            n1(viewJ, vVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void D0(int i) {
        super.D0(i);
        for (int i2 = 0; i2 < this.s; i2++) {
            this.t[i2].r(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void D1(Rect rect, int i, int i2) {
        int iO;
        int iO2;
        int iF0 = f0() + g0();
        int iH0 = h0() + e0();
        if (this.w == 1) {
            iO2 = RecyclerView.o.o(i2, rect.height() + iH0, c0());
            iO = RecyclerView.o.o(i, (this.x * this.s) + iF0, d0());
        } else {
            iO = RecyclerView.o.o(i, rect.width() + iF0, d0());
            iO2 = RecyclerView.o.o(i2, (this.x * this.s) + iH0, c0());
        }
        C1(iO, iO2);
    }

    public final void D2(RecyclerView.v vVar, int i) {
        while (K() > 0) {
            View viewJ = J(0);
            if (this.u.d(viewJ) > i || this.u.p(viewJ) > i) {
                return;
            }
            c cVar = (c) viewJ.getLayoutParams();
            if (cVar.f) {
                for (int i2 = 0; i2 < this.s; i2++) {
                    if (this.t[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.s; i3++) {
                    this.t[i3].t();
                }
            } else if (cVar.e.a.size() == 1) {
                return;
            } else {
                cVar.e.t();
            }
            n1(viewJ, vVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E() {
        return this.w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void E0(int i) {
        super.E0(i);
        for (int i2 = 0; i2 < this.s; i2++) {
            this.t[i2].r(i);
        }
    }

    public final void E2() {
        if (this.v.k() == 1073741824) {
            return;
        }
        int iK = K();
        float fMax = 0.0f;
        for (int i = 0; i < iK; i++) {
            View viewJ = J(i);
            float fE = this.v.e(viewJ);
            if (fE >= fMax) {
                if (((c) viewJ.getLayoutParams()).e()) {
                    fE = (fE * 1.0f) / this.s;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i2 = this.x;
        int iRound = Math.round(fMax * this.s);
        if (this.v.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.v.n());
        }
        Q2(iRound);
        if (this.x == i2) {
            return;
        }
        for (int i3 = 0; i3 < iK; i3++) {
            View viewJ2 = J(i3);
            c cVar = (c) viewJ2.getLayoutParams();
            if (!cVar.f) {
                if (u2() && this.w == 1) {
                    int i4 = this.s;
                    int i5 = cVar.e.e;
                    viewJ2.offsetLeftAndRight(((-((i4 - 1) - i5)) * this.x) - ((-((i4 - 1) - i5)) * i2));
                } else {
                    int i6 = cVar.e.e;
                    int i7 = this.x * i6;
                    int i8 = i6 * i2;
                    if (this.w == 1) {
                        viewJ2.offsetLeftAndRight(i7 - i8);
                    } else {
                        viewJ2.offsetTopAndBottom(i7 - i8);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p F(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void F0(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        this.E.b();
        for (int i = 0; i < this.s; i++) {
            this.t[i].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p G(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public int G2(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (K() == 0 || i == 0) {
            return 0;
        }
        z2(i, a0Var);
        int iC2 = c2(vVar, this.y, a0Var);
        if (this.y.b >= iC2) {
            i = i < 0 ? -iC2 : iC2;
        }
        this.u.r(-i);
        this.G = this.A;
        j jVar = this.y;
        jVar.b = 0;
        B2(vVar, jVar);
        return i;
    }

    public final void H2(int i) {
        j jVar = this.y;
        jVar.e = i;
        jVar.d = this.A != (i == -1) ? -1 : 1;
    }

    public void I2(int i) {
        if (i != 0 && i != 1) {
            py1.a("invalid orientation.");
            return;
        }
        h(null);
        if (i == this.w) {
            return;
        }
        this.w = i;
        m mVar = this.u;
        this.u = this.v;
        this.v = mVar;
        u1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void J0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.J0(recyclerView, vVar);
        p1(this.P);
        for (int i = 0; i < this.s; i++) {
            this.t[i].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void J1(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
        k kVar = new k(recyclerView.getContext());
        kVar.p(i);
        K1(kVar);
    }

    public void J2(boolean z) {
        h(null);
        SavedState savedState = this.I;
        if (savedState != null && savedState.r != z) {
            savedState.r = z;
        }
        this.z = z;
        u1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View K0(View view, int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        View viewC;
        View viewM;
        if (K() == 0 || (viewC = C(view)) == null) {
            return null;
        }
        F2();
        int iY1 = Y1(i);
        if (iY1 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewC.getLayoutParams();
        boolean z = cVar.f;
        d dVar = cVar.e;
        int iL2 = iY1 == 1 ? l2() : k2();
        P2(iL2, a0Var);
        H2(iY1);
        j jVar = this.y;
        jVar.c = jVar.d + iL2;
        jVar.b = (int) (this.u.n() * 0.33333334f);
        j jVar2 = this.y;
        jVar2.h = true;
        jVar2.a = false;
        c2(vVar, jVar2, a0Var);
        this.G = this.A;
        if (!z && (viewM = dVar.m(iL2, iY1)) != null && viewM != viewC) {
            return viewM;
        }
        if (y2(iY1)) {
            for (int i2 = this.s - 1; i2 >= 0; i2--) {
                View viewM2 = this.t[i2].m(iL2, iY1);
                if (viewM2 != null && viewM2 != viewC) {
                    return viewM2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.s; i3++) {
                View viewM3 = this.t[i3].m(iL2, iY1);
                if (viewM3 != null && viewM3 != viewC) {
                    return viewM3;
                }
            }
        }
        boolean z2 = (this.z ^ true) == (iY1 == -1);
        if (!z) {
            View viewD = D(z2 ? dVar.f() : dVar.g());
            if (viewD != null && viewD != viewC) {
                return viewD;
            }
        }
        if (y2(iY1)) {
            for (int i4 = this.s - 1; i4 >= 0; i4--) {
                if (i4 != dVar.e) {
                    d[] dVarArr = this.t;
                    View viewD2 = D(z2 ? dVarArr[i4].f() : dVarArr[i4].g());
                    if (viewD2 != null && viewD2 != viewC) {
                        return viewD2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.s; i5++) {
                d[] dVarArr2 = this.t;
                View viewD3 = D(z2 ? dVarArr2[i5].f() : dVarArr2[i5].g());
                if (viewD3 != null && viewD3 != viewC) {
                    return viewD3;
                }
            }
        }
        return null;
    }

    public void K2(int i) {
        h(null);
        if (i != this.s) {
            t2();
            this.s = i;
            this.B = new BitSet(this.s);
            this.t = new d[this.s];
            for (int i2 = 0; i2 < this.s; i2++) {
                this.t[i2] = new d(i2);
            }
            u1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void L0(AccessibilityEvent accessibilityEvent) {
        super.L0(accessibilityEvent);
        if (K() > 0) {
            View viewF2 = f2(false);
            View viewE2 = e2(false);
            if (viewF2 == null || viewE2 == null) {
                return;
            }
            int iI0 = i0(viewF2);
            int iI1 = i0(viewE2);
            if (iI0 < iI1) {
                accessibilityEvent.setFromIndex(iI0);
                accessibilityEvent.setToIndex(iI1);
            } else {
                accessibilityEvent.setFromIndex(iI1);
                accessibilityEvent.setToIndex(iI0);
            }
        }
    }

    public final void L2(int i, int i2) {
        for (int i3 = 0; i3 < this.s; i3++) {
            if (!this.t[i3].a.isEmpty()) {
                R2(this.t[i3], i, i2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean M1() {
        return this.I == null;
    }

    public final boolean M2(RecyclerView.a0 a0Var, b bVar) {
        bVar.a = this.G ? h2(a0Var.b()) : d2(a0Var.b());
        bVar.b = Integer.MIN_VALUE;
        return true;
    }

    public final void N1(View view) {
        for (int i = this.s - 1; i >= 0; i--) {
            this.t[i].a(view);
        }
    }

    public boolean N2(RecyclerView.a0 a0Var, b bVar) {
        int i;
        if (!a0Var.e() && (i = this.C) != -1) {
            if (i >= 0 && i < a0Var.b()) {
                SavedState savedState = this.I;
                if (savedState == null || savedState.c == -1 || savedState.m < 1) {
                    View viewD = D(this.C);
                    if (viewD != null) {
                        bVar.a = this.A ? l2() : k2();
                        if (this.D != Integer.MIN_VALUE) {
                            boolean z = bVar.c;
                            m mVar = this.u;
                            if (z) {
                                bVar.b = (mVar.i() - this.D) - this.u.d(viewD);
                            } else {
                                bVar.b = (mVar.m() + this.D) - this.u.g(viewD);
                            }
                            return true;
                        }
                        if (this.u.e(viewD) > this.u.n()) {
                            boolean z2 = bVar.c;
                            m mVar2 = this.u;
                            bVar.b = z2 ? mVar2.i() : mVar2.m();
                            return true;
                        }
                        int iG = this.u.g(viewD) - this.u.m();
                        if (iG < 0) {
                            bVar.b = -iG;
                            return true;
                        }
                        int i2 = this.u.i() - this.u.d(viewD);
                        if (i2 < 0) {
                            bVar.b = i2;
                            return true;
                        }
                        bVar.b = Integer.MIN_VALUE;
                    } else {
                        int i3 = this.C;
                        bVar.a = i3;
                        int i4 = this.D;
                        if (i4 == Integer.MIN_VALUE) {
                            bVar.c = S1(i3) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i4);
                        }
                        bVar.d = true;
                    }
                } else {
                    bVar.b = Integer.MIN_VALUE;
                    bVar.a = this.C;
                }
                return true;
            }
            this.C = -1;
            this.D = Integer.MIN_VALUE;
        }
        return false;
    }

    public final void O1(b bVar) {
        SavedState savedState = this.I;
        int i = savedState.m;
        if (i > 0) {
            if (i == this.s) {
                for (int i2 = 0; i2 < this.s; i2++) {
                    this.t[i2].e();
                    SavedState savedState2 = this.I;
                    int i3 = savedState2.n[i2];
                    if (i3 != Integer.MIN_VALUE) {
                        boolean z = savedState2.s;
                        m mVar = this.u;
                        i3 += z ? mVar.i() : mVar.m();
                    }
                    this.t[i2].v(i3);
                }
            } else {
                savedState.b();
                SavedState savedState3 = this.I;
                savedState3.c = savedState3.e;
            }
        }
        SavedState savedState4 = this.I;
        this.H = savedState4.t;
        J2(savedState4.r);
        F2();
        SavedState savedState5 = this.I;
        int i4 = savedState5.c;
        if (i4 != -1) {
            this.C = i4;
            bVar.c = savedState5.s;
        } else {
            bVar.c = this.A;
        }
        if (savedState5.o > 1) {
            LazySpanLookup lazySpanLookup = this.E;
            lazySpanLookup.a = savedState5.p;
            lazySpanLookup.b = savedState5.q;
        }
    }

    public void O2(RecyclerView.a0 a0Var, b bVar) {
        if (N2(a0Var, bVar) || M2(a0Var, bVar)) {
            return;
        }
        bVar.a();
        bVar.a = 0;
    }

    public boolean P1() {
        int iL = this.t[0].l(Integer.MIN_VALUE);
        for (int i = 1; i < this.s; i++) {
            if (this.t[i].l(Integer.MIN_VALUE) != iL) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    public final void P2(int i, RecyclerView.a0 a0Var) {
        int iN;
        int iN2;
        boolean zN;
        j jVar;
        int iC;
        j jVar2 = this.y;
        boolean z = false;
        jVar2.b = 0;
        jVar2.c = i;
        if (y0() && (iC = a0Var.c()) != -1) {
            boolean z2 = this.A;
            boolean z3 = iC < i;
            m mVar = this.u;
            if (z2 == z3) {
                iN = mVar.n();
            } else {
                iN2 = mVar.n();
                iN = 0;
            }
            zN = N();
            jVar = this.y;
            if (zN) {
                jVar.f = this.u.m() - iN2;
                this.y.g = this.u.i() + iN;
            } else {
                jVar.g = this.u.h() + iN;
                this.y.f = -iN2;
            }
            j jVar3 = this.y;
            jVar3.h = false;
            jVar3.a = true;
            if (this.u.k() == 0 && this.u.h() == 0) {
                z = true;
            }
            jVar3.i = z;
        }
        iN = 0;
        iN2 = 0;
        zN = N();
        jVar = this.y;
        if (zN) {
            jVar.f = this.u.m() - iN2;
            this.y.g = this.u.i() + iN;
        } else {
            jVar.g = this.u.h() + iN;
            this.y.f = -iN2;
        }
        j jVar4 = this.y;
        jVar4.h = false;
        jVar4.a = true;
        if (this.u.k() == 0) {
            z = true;
        }
        jVar4.i = z;
    }

    public boolean Q1() {
        int iP = this.t[0].p(Integer.MIN_VALUE);
        for (int i = 1; i < this.s; i++) {
            if (this.t[i].p(Integer.MIN_VALUE) != iP) {
                return false;
            }
        }
        return true;
    }

    public void Q2(int i) {
        this.x = i / this.s;
        this.J = View.MeasureSpec.makeMeasureSpec(i, this.v.k());
    }

    public final void R1(View view, c cVar, j jVar) {
        if (jVar.e == 1) {
            if (cVar.f) {
                N1(view);
                return;
            } else {
                cVar.e.a(view);
                return;
            }
        }
        if (cVar.f) {
            A2(view);
        } else {
            cVar.e.u(view);
        }
    }

    public final void R2(d dVar, int i, int i2) {
        int iJ = dVar.j();
        if (i == -1) {
            if (dVar.o() + iJ <= i2) {
                this.B.set(dVar.e, false);
            }
        } else if (dVar.k() - iJ >= i2) {
            this.B.set(dVar.e, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void S0(RecyclerView recyclerView, int i, int i2) {
        r2(i, i2, 1);
    }

    public final int S1(int i) {
        if (K() == 0) {
            return this.A ? 1 : -1;
        }
        return (i < k2()) != this.A ? -1 : 1;
    }

    public final int S2(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void T0(RecyclerView recyclerView) {
        this.E.b();
        u1();
    }

    public boolean T1() {
        int iK2;
        int iL2;
        if (K() == 0 || this.F == 0 || !s0()) {
            return false;
        }
        if (this.A) {
            iK2 = l2();
            iL2 = k2();
        } else {
            iK2 = k2();
            iL2 = l2();
        }
        if (iK2 == 0 && s2() != null) {
            this.E.b();
            v1();
            u1();
            return true;
        }
        if (!this.M) {
            return false;
        }
        int i = this.A ? -1 : 1;
        int i2 = iL2 + 1;
        LazySpanLookup.FullSpanItem fullSpanItemE = this.E.e(iK2, i2, i, true);
        if (fullSpanItemE == null) {
            this.M = false;
            this.E.d(i2);
            return false;
        }
        LazySpanLookup.FullSpanItem fullSpanItemE2 = this.E.e(iK2, fullSpanItemE.c, i * (-1), true);
        LazySpanLookup lazySpanLookup = this.E;
        if (fullSpanItemE2 == null) {
            lazySpanLookup.d(fullSpanItemE.c);
        } else {
            lazySpanLookup.d(fullSpanItemE2.c + 1);
        }
        v1();
        u1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void U0(RecyclerView recyclerView, int i, int i2, int i3) {
        r2(i, i2, 8);
    }

    public final boolean U1(d dVar) {
        boolean z;
        if (!this.A) {
            if (dVar.o() > this.u.m()) {
                z = dVar.n((View) dVar.a.get(0)).f;
                return !z;
            }
            return false;
        }
        if (dVar.k() < this.u.i()) {
            ArrayList arrayList = dVar.a;
            z = dVar.n((View) arrayList.get(arrayList.size() - 1)).f;
            return !z;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void V0(RecyclerView recyclerView, int i, int i2) {
        r2(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView recyclerView, int i, int i2, Object obj) {
        r2(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        x2(vVar, a0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Z0(RecyclerView.a0 a0Var) {
        super.Z0(a0Var);
        this.C = -1;
        this.D = Integer.MIN_VALUE;
        this.I = null;
        this.L.c();
    }

    public final LazySpanLookup.FullSpanItem Z1(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.m = new int[this.s];
        for (int i2 = 0; i2 < this.s; i2++) {
            fullSpanItem.m[i2] = i - this.t[i2].l(i);
        }
        return fullSpanItem;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF a(int i) {
        int iS1 = S1(i);
        PointF pointF = new PointF();
        if (iS1 == 0) {
            return null;
        }
        if (this.w == 0) {
            pointF.x = iS1;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iS1;
        return pointF;
    }

    public final LazySpanLookup.FullSpanItem a2(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.m = new int[this.s];
        for (int i2 = 0; i2 < this.s; i2++) {
            fullSpanItem.m[i2] = this.t[i2].p(i) - i;
        }
        return fullSpanItem;
    }

    public final void b2() {
        this.u = m.b(this, this.w);
        this.v = m.b(this, 1 - this.w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public final int c2(RecyclerView.v vVar, j jVar, RecyclerView.a0 a0Var) {
        int i;
        int i2;
        int iM2;
        d dVarQ2;
        int iP2;
        int iE;
        int iM;
        int iE2;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        StaggeredGridLayoutManager staggeredGridLayoutManager2 = this;
        ?? r8 = 0;
        staggeredGridLayoutManager2.B.set(0, staggeredGridLayoutManager2.s, true);
        if (staggeredGridLayoutManager2.y.i) {
            i = jVar.e;
            i2 = i == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = jVar.e;
            i2 = i == 1 ? jVar.g + jVar.b : jVar.f - jVar.b;
        }
        staggeredGridLayoutManager2.L2(i, i2);
        boolean z = staggeredGridLayoutManager2.A;
        m mVar = staggeredGridLayoutManager2.u;
        int i3 = z ? mVar.i() : mVar.m();
        boolean z2 = false;
        StaggeredGridLayoutManager staggeredGridLayoutManager3 = staggeredGridLayoutManager2;
        while (jVar.a(a0Var) && (staggeredGridLayoutManager3.y.i || !staggeredGridLayoutManager3.B.isEmpty())) {
            View viewB = jVar.b(vVar);
            c cVar = (c) viewB.getLayoutParams();
            int iA = cVar.a();
            int iG = staggeredGridLayoutManager3.E.g(iA);
            boolean z3 = iG == -1;
            if (z3) {
                dVarQ2 = cVar.f ? staggeredGridLayoutManager3.t[r8] : staggeredGridLayoutManager3.q2(jVar);
                staggeredGridLayoutManager3.E.n(iA, dVarQ2);
            } else {
                dVarQ2 = staggeredGridLayoutManager3.t[iG];
            }
            d dVar = dVarQ2;
            cVar.e = dVar;
            if (jVar.e == 1) {
                staggeredGridLayoutManager3.e(viewB);
            } else {
                staggeredGridLayoutManager3.f(viewB, r8);
            }
            staggeredGridLayoutManager3.w2(viewB, cVar, r8);
            int i4 = jVar.e;
            boolean z4 = cVar.f;
            if (i4 == 1) {
                iE = z4 ? staggeredGridLayoutManager3.m2(i3) : dVar.l(i3);
                iP2 = staggeredGridLayoutManager3.u.e(viewB) + iE;
                if (z3 && cVar.f) {
                    LazySpanLookup.FullSpanItem fullSpanItemZ1 = staggeredGridLayoutManager3.Z1(iE);
                    fullSpanItemZ1.e = -1;
                    fullSpanItemZ1.c = iA;
                    staggeredGridLayoutManager3.E.a(fullSpanItemZ1);
                }
            } else {
                iP2 = z4 ? staggeredGridLayoutManager3.p2(i3) : dVar.p(i3);
                iE = iP2 - staggeredGridLayoutManager3.u.e(viewB);
                if (z3 && cVar.f) {
                    LazySpanLookup.FullSpanItem fullSpanItemA2 = staggeredGridLayoutManager3.a2(iP2);
                    fullSpanItemA2.e = 1;
                    fullSpanItemA2.c = iA;
                    staggeredGridLayoutManager3.E.a(fullSpanItemA2);
                }
            }
            if (cVar.f && jVar.d == -1) {
                if (z3) {
                    staggeredGridLayoutManager3.M = true;
                } else {
                    if (!(jVar.e == 1 ? staggeredGridLayoutManager3.P1() : staggeredGridLayoutManager3.Q1())) {
                        LazySpanLookup.FullSpanItem fullSpanItemF = staggeredGridLayoutManager3.E.f(iA);
                        if (fullSpanItemF != null) {
                            fullSpanItemF.n = true;
                        }
                        staggeredGridLayoutManager3.M = true;
                    }
                }
            }
            staggeredGridLayoutManager3.R1(viewB, cVar, jVar);
            if (staggeredGridLayoutManager3.u2() && staggeredGridLayoutManager3.w == 1) {
                boolean z5 = cVar.f;
                m mVar2 = staggeredGridLayoutManager3.v;
                iE2 = z5 ? mVar2.i() : mVar2.i() - (((staggeredGridLayoutManager3.s - 1) - dVar.e) * staggeredGridLayoutManager3.x);
                iM = iE2 - staggeredGridLayoutManager3.v.e(viewB);
            } else {
                iM = cVar.f ? staggeredGridLayoutManager3.v.m() : (dVar.e * staggeredGridLayoutManager3.x) + staggeredGridLayoutManager3.v.m();
                iE2 = staggeredGridLayoutManager3.v.e(viewB) + iM;
            }
            int i5 = iE2;
            int i6 = iM;
            if (staggeredGridLayoutManager3.w == 1) {
                staggeredGridLayoutManager3.A0(viewB, i6, iE, i5, iP2);
                staggeredGridLayoutManager = this;
            } else {
                staggeredGridLayoutManager3.A0(viewB, iE, i6, iP2, i5);
                staggeredGridLayoutManager = staggeredGridLayoutManager3;
            }
            boolean z6 = cVar.f;
            j jVar2 = staggeredGridLayoutManager.y;
            if (z6) {
                staggeredGridLayoutManager.L2(jVar2.e, i2);
            } else {
                staggeredGridLayoutManager.R2(dVar, jVar2.e, i2);
            }
            staggeredGridLayoutManager.B2(vVar, staggeredGridLayoutManager.y);
            if (staggeredGridLayoutManager.y.h && viewB.hasFocusable()) {
                boolean z7 = cVar.f;
                BitSet bitSet = staggeredGridLayoutManager.B;
                if (z7) {
                    bitSet.clear();
                } else {
                    bitSet.set(dVar.e, false);
                }
            }
            z2 = true;
            r8 = 0;
            staggeredGridLayoutManager3 = staggeredGridLayoutManager;
        }
        if (!z2) {
            staggeredGridLayoutManager3.B2(vVar, staggeredGridLayoutManager3.y);
        }
        int i7 = staggeredGridLayoutManager3.y.e;
        m mVar3 = staggeredGridLayoutManager3.u;
        if (i7 == -1) {
            iM2 = staggeredGridLayoutManager3.u.m() - staggeredGridLayoutManager3.p2(mVar3.m());
        } else {
            iM2 = staggeredGridLayoutManager3.m2(mVar3.i()) - staggeredGridLayoutManager3.u.i();
        }
        if (iM2 > 0) {
            return Math.min(jVar.b, iM2);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void d1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.I = savedState;
            if (this.C != -1) {
                savedState.a();
                this.I.b();
            }
            u1();
        }
    }

    public final int d2(int i) {
        int iK = K();
        for (int i2 = 0; i2 < iK; i2++) {
            int iI0 = i0(J(i2));
            if (iI0 >= 0 && iI0 < i) {
                return iI0;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable e1() {
        int iP;
        int iM;
        int[] iArr;
        if (this.I != null) {
            return new SavedState(this.I);
        }
        SavedState savedState = new SavedState();
        savedState.r = this.z;
        savedState.s = this.G;
        savedState.t = this.H;
        LazySpanLookup lazySpanLookup = this.E;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.a) == null) {
            savedState.o = 0;
        } else {
            savedState.p = iArr;
            savedState.o = iArr.length;
            savedState.q = lazySpanLookup.b;
        }
        if (K() <= 0) {
            savedState.c = -1;
            savedState.e = -1;
            savedState.m = 0;
            return savedState;
        }
        savedState.c = this.G ? l2() : k2();
        savedState.e = g2();
        int i = this.s;
        savedState.m = i;
        savedState.n = new int[i];
        for (int i2 = 0; i2 < this.s; i2++) {
            boolean z = this.G;
            d[] dVarArr = this.t;
            if (z) {
                iP = dVarArr[i2].l(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.u.i();
                    iP -= iM;
                }
            } else {
                iP = dVarArr[i2].p(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.u.m();
                    iP -= iM;
                }
            }
            savedState.n[i2] = iP;
        }
        return savedState;
    }

    public View e2(boolean z) {
        int iM = this.u.m();
        int i = this.u.i();
        View view = null;
        for (int iK = K() - 1; iK >= 0; iK--) {
            View viewJ = J(iK);
            int iG = this.u.g(viewJ);
            int iD = this.u.d(viewJ);
            if (iD > iM && iG < i) {
                if (iD <= i || !z) {
                    return viewJ;
                }
                if (view == null) {
                    view = viewJ;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void f1(int i) {
        if (i == 0) {
            T1();
        }
    }

    public View f2(boolean z) {
        int iM = this.u.m();
        int i = this.u.i();
        int iK = K();
        View view = null;
        for (int i2 = 0; i2 < iK; i2++) {
            View viewJ = J(i2);
            int iG = this.u.g(viewJ);
            if (this.u.d(viewJ) > iM && iG < i) {
                if (iG >= iM || !z) {
                    return viewJ;
                }
                if (view == null) {
                    view = viewJ;
                }
            }
        }
        return view;
    }

    public int g2() {
        View viewE2 = this.A ? e2(true) : f2(true);
        if (viewE2 == null) {
            return -1;
        }
        return i0(viewE2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void h(String str) {
        if (this.I == null) {
            super.h(str);
        }
    }

    public final int h2(int i) {
        for (int iK = K() - 1; iK >= 0; iK--) {
            int iI0 = i0(J(iK));
            if (iI0 >= 0 && iI0 < i) {
                return iI0;
            }
        }
        return 0;
    }

    public final void i2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int i;
        int iM2 = m2(Integer.MIN_VALUE);
        if (iM2 != Integer.MIN_VALUE && (i = this.u.i() - iM2) > 0) {
            int i2 = i - (-G2(-i, vVar, a0Var));
            if (!z || i2 <= 0) {
                return;
            }
            this.u.r(i2);
        }
    }

    public final void j2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int iM;
        int iP2 = p2(Integer.MAX_VALUE);
        if (iP2 != Integer.MAX_VALUE && (iM = iP2 - this.u.m()) > 0) {
            int iG2 = iM - G2(iM, vVar, a0Var);
            if (!z || iG2 <= 0) {
                return;
            }
            this.u.r(-iG2);
        }
    }

    public int k2() {
        if (K() == 0) {
            return 0;
        }
        return i0(J(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean l() {
        return this.w == 0;
    }

    public int l2() {
        int iK = K();
        if (iK == 0) {
            return 0;
        }
        return i0(J(iK - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean m() {
        return this.w == 1;
    }

    public final int m2(int i) {
        int iL = this.t[0].l(i);
        for (int i2 = 1; i2 < this.s; i2++) {
            int iL2 = this.t[i2].l(i);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean n(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    public final int n2(int i) {
        int iP = this.t[0].p(i);
        for (int i2 = 1; i2 < this.s; i2++) {
            int iP2 = this.t[i2].p(i);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    public final int o2(int i) {
        int iL = this.t[0].l(i);
        for (int i2 = 1; i2 < this.s; i2++) {
            int iL2 = this.t[i2].l(i);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void p(int i, int i2, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        int iL;
        int iP;
        if (this.w != 0) {
            i = i2;
        }
        if (K() == 0 || i == 0) {
            return;
        }
        z2(i, a0Var);
        int[] iArr = this.O;
        if (iArr == null || iArr.length < this.s) {
            this.O = new int[this.s];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.s; i4++) {
            j jVar = this.y;
            if (jVar.d == -1) {
                iL = jVar.f;
                iP = this.t[i4].p(iL);
            } else {
                iL = this.t[i4].l(jVar.g);
                iP = this.y.g;
            }
            int i5 = iL - iP;
            if (i5 >= 0) {
                this.O[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.O, 0, i3);
        for (int i6 = 0; i6 < i3 && this.y.a(a0Var); i6++) {
            cVar.a(this.y.c, this.O[i6]);
            j jVar2 = this.y;
            jVar2.c += jVar2.d;
        }
    }

    public final int p2(int i) {
        int iP = this.t[0].p(i);
        for (int i2 = 1; i2 < this.s; i2++) {
            int iP2 = this.t[i2].p(i);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    public final d q2(j jVar) {
        int i;
        int i2;
        int i3;
        boolean zY2 = y2(jVar.e);
        int i4 = this.s;
        if (zY2) {
            i3 = i4 - 1;
            i2 = -1;
            i = -1;
        } else {
            i = i4;
            i2 = 1;
            i3 = 0;
        }
        int i5 = jVar.e;
        m mVar = this.u;
        d dVar = null;
        if (i5 == 1) {
            int iM = mVar.m();
            int i6 = Integer.MAX_VALUE;
            while (i3 != i) {
                d dVar2 = this.t[i3];
                int iL = dVar2.l(iM);
                if (iL < i6) {
                    dVar = dVar2;
                    i6 = iL;
                }
                i3 += i2;
            }
            return dVar;
        }
        int i7 = mVar.i();
        int i8 = Integer.MIN_VALUE;
        while (i3 != i) {
            d dVar3 = this.t[i3];
            int iP = dVar3.p(i7);
            if (iP > i8) {
                dVar = dVar3;
                i8 = iP;
            }
            i3 += i2;
        }
        return dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int r(RecyclerView.a0 a0Var) {
        return V1(a0Var);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    public final void r2(int i, int i2, int i3) {
        int i4;
        int i5;
        int iL2;
        int iL3 = this.A ? l2() : k2();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            this.E.h(i5);
            if (i3 != 1) {
                this.E.j(i, i2);
            } else if (i3 != 2) {
                this.E.k(i, i2);
            } else if (i3 == 8) {
                this.E.k(i, 1);
                this.E.j(i2, 1);
            }
            if (i4 <= iL3) {
                return;
            }
            if (this.A) {
                iL2 = k2();
            } else {
                iL2 = l2();
            }
            if (i5 <= iL2) {
                u1();
            }
        }
        i4 = i + i2;
        i5 = i;
        this.E.h(i5);
        if (i3 != 1) {
            this.E.j(i, i2);
        } else if (i3 != 2) {
            this.E.k(i, i2);
        } else if (i3 == 8) {
            this.E.k(i, 1);
            this.E.j(i2, 1);
        }
        if (i4 <= iL3) {
            return;
        }
        if (this.A) {
            iL2 = k2();
        } else {
            iL2 = l2();
        }
        if (i5 <= iL2) {
            u1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.a0 a0Var) {
        return W1(a0Var);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0 A[SYNTHETIC] */
    public View s2() {
        int i;
        View viewJ;
        boolean z;
        m mVar;
        int iG;
        int iG2;
        boolean z2;
        boolean z3;
        int iD;
        int iD2;
        int iK = K();
        int i2 = iK - 1;
        BitSet bitSet = new BitSet(this.s);
        bitSet.set(0, this.s, true);
        byte b2 = (this.w == 1 && u2()) ? (byte) 1 : (byte) -1;
        if (this.A) {
            iK = -1;
        } else {
            i2 = 0;
        }
        int i3 = i2 < iK ? 1 : -1;
        while (i2 != iK) {
            View viewJ2 = J(i2);
            c cVar = (c) viewJ2.getLayoutParams();
            if (!bitSet.get(cVar.e.e)) {
                if (!cVar.f && (i = i2 + i3) != iK) {
                    viewJ = J(i);
                    z = this.A;
                    mVar = this.u;
                    if (z) {
                        iD = mVar.d(viewJ2);
                        iD2 = this.u.d(viewJ);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.e.e - ((c) viewJ.getLayoutParams()).e.e < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (b2 < 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 != z3) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = mVar.g(viewJ2);
                        iG2 = this.u.g(viewJ);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.e.e - ((c) viewJ.getLayoutParams()).e.e < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (b2 < 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 != z3) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i2 += i3;
            } else if (!U1(cVar.e)) {
                bitSet.clear(cVar.e.e);
                if (!cVar.f) {
                    viewJ = J(i);
                    z = this.A;
                    mVar = this.u;
                    if (z) {
                        iD = mVar.d(viewJ2);
                        iD2 = this.u.d(viewJ);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.e.e - ((c) viewJ.getLayoutParams()).e.e < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (b2 < 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 != z3) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = mVar.g(viewJ2);
                        iG2 = this.u.g(viewJ);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.e.e - ((c) viewJ.getLayoutParams()).e.e < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (b2 < 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 != z3) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i2 += i3;
            }
            return viewJ2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int t(RecyclerView.a0 a0Var) {
        return X1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean t0() {
        return this.F != 0;
    }

    public void t2() {
        this.E.b();
        u1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int u(RecyclerView.a0 a0Var) {
        return V1(a0Var);
    }

    public boolean u2() {
        return a0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.a0 a0Var) {
        return W1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.a0 a0Var) {
        return X1(a0Var);
    }

    public final void w2(View view, c cVar, boolean z) {
        boolean z2 = cVar.f;
        int i = this.w;
        if (z2) {
            if (i == 1) {
                v2(view, this.J, RecyclerView.o.L(X(), Y(), h0() + e0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z);
                return;
            } else {
                v2(view, RecyclerView.o.L(p0(), q0(), f0() + g0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.J, z);
                return;
            }
        }
        if (i == 1) {
            v2(view, RecyclerView.o.L(this.x, q0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.o.L(X(), Y(), h0() + e0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z);
        } else {
            v2(view, RecyclerView.o.L(p0(), q0(), f0() + g0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.o.L(this.x, Y(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int x1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return G2(i, vVar, a0Var);
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    public final void x2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        boolean z2;
        SavedState savedState;
        b bVar = this.L;
        if (!(this.I == null && this.C == -1) && a0Var.b() == 0) {
            l1(vVar);
            bVar.c();
            return;
        }
        boolean z3 = (bVar.e && this.C == -1 && this.I == null) ? false : true;
        if (z3) {
            bVar.c();
            if (this.I != null) {
                O1(bVar);
            } else {
                F2();
                bVar.c = this.A;
            }
            O2(a0Var, bVar);
            bVar.e = true;
        }
        if (this.I == null && this.C == -1 && (bVar.c != this.G || u2() != this.H)) {
            this.E.b();
            bVar.d = true;
        }
        if (K() > 0 && ((savedState = this.I) == null || savedState.m < 1)) {
            if (bVar.d) {
                for (int i = 0; i < this.s; i++) {
                    this.t[i].e();
                    int i2 = bVar.b;
                    if (i2 != Integer.MIN_VALUE) {
                        this.t[i].v(i2);
                    }
                }
            } else if (z3 || this.L.f == null) {
                for (int i3 = 0; i3 < this.s; i3++) {
                    this.t[i3].b(this.A, bVar.b);
                }
                this.L.d(this.t);
            } else {
                for (int i4 = 0; i4 < this.s; i4++) {
                    d dVar = this.t[i4];
                    dVar.e();
                    dVar.v(this.L.f[i4]);
                }
            }
        }
        x(vVar);
        this.y.a = false;
        this.M = false;
        Q2(this.v.n());
        P2(bVar.a, a0Var);
        if (bVar.c) {
            H2(-1);
            c2(vVar, this.y, a0Var);
            H2(1);
            j jVar = this.y;
            jVar.c = bVar.a + jVar.d;
            c2(vVar, jVar, a0Var);
        } else {
            H2(1);
            c2(vVar, this.y, a0Var);
            H2(-1);
            j jVar2 = this.y;
            jVar2.c = bVar.a + jVar2.d;
            c2(vVar, jVar2, a0Var);
        }
        E2();
        if (K() > 0) {
            if (this.A) {
                i2(vVar, a0Var, true);
                j2(vVar, a0Var, false);
            } else {
                j2(vVar, a0Var, true);
                i2(vVar, a0Var, false);
            }
        }
        if (z && !a0Var.e() && this.F != 0 && K() > 0 && (this.M || s2() != null)) {
            p1(this.P);
            z2 = T1();
        }
        if (a0Var.e()) {
            this.L.c();
        }
        this.G = bVar.c;
        this.H = u2();
        if (z2) {
            this.L.c();
            x2(vVar, a0Var, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void y1(int i) {
        SavedState savedState = this.I;
        if (savedState != null && savedState.c != i) {
            savedState.a();
        }
        this.C = i;
        this.D = Integer.MIN_VALUE;
        u1();
    }

    public final boolean y2(int i) {
        if (this.w == 0) {
            return (i == -1) != this.A;
        }
        return ((i == -1) == this.A) == u2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return G2(i, vVar, a0Var);
    }

    public void z2(int i, RecyclerView.a0 a0Var) {
        int iK2;
        int i2;
        if (i > 0) {
            iK2 = l2();
            i2 = 1;
        } else {
            iK2 = k2();
            i2 = -1;
        }
        this.y.a = true;
        P2(iK2, a0Var);
        H2(i2);
        j jVar = this.y;
        jVar.c = iK2 + jVar.d;
        jVar.b = Math.abs(i);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c extends RecyclerView.p {
        public d e;
        public boolean f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public boolean e() {
            return this.f;
        }

        public c(int i, int i2) {
            super(i, i2);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class LazySpanLookup {
        public int[] a;
        public List b;

        public void a(FullSpanItem fullSpanItem) {
            List arrayList = this.b;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.b = arrayList;
            }
            int size = arrayList.size();
            int i = 0;
            while (true) {
                List list = this.b;
                if (i >= size) {
                    list.add(fullSpanItem);
                    return;
                }
                FullSpanItem fullSpanItem2 = (FullSpanItem) list.get(i);
                if (fullSpanItem2.c == fullSpanItem.c) {
                    this.b.remove(i);
                }
                if (fullSpanItem2.c >= fullSpanItem.c) {
                    this.b.add(i, fullSpanItem);
                    return;
                }
                i++;
            }
        }

        public void b() {
            int[] iArr = this.a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.b = null;
        }

        public void c(int i) {
            int[] iArr = this.a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int[] iArr3 = new int[o(i)];
                this.a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public int d(int i) {
            List list = this.b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((FullSpanItem) this.b.get(size)).c >= i) {
                        this.b.remove(size);
                    }
                }
            }
            return h(i);
        }

        public FullSpanItem e(int i, int i2, int i3, boolean z) {
            List list = this.b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.b.get(i4);
                int i5 = fullSpanItem.c;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || fullSpanItem.e == i3 || (z && fullSpanItem.n))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public FullSpanItem f(int i) {
            List list = this.b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.b.get(size);
                if (fullSpanItem.c == i) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public int g(int i) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        public int h(int i) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int i2 = i(i);
            int[] iArr2 = this.a;
            if (i2 == -1) {
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.a.length;
            }
            int iMin = Math.min(i2 + 1, iArr2.length);
            Arrays.fill(this.a, i, iMin, -1);
            return iMin;
        }

        public final int i(int i) {
            if (this.b == null) {
                return -1;
            }
            FullSpanItem fullSpanItemF = f(i);
            if (fullSpanItemF != null) {
                this.b.remove(fullSpanItemF);
            }
            int size = this.b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (((FullSpanItem) this.b.get(i2)).c >= i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = (FullSpanItem) this.b.get(i2);
            this.b.remove(i2);
            return fullSpanItem.c;
        }

        public void j(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            c(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.a, i, i3, -1);
            l(i, i2);
        }

        public void k(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            c(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            m(i, i2);
        }

        public final void l(int i, int i2) {
            List list = this.b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.b.get(size);
                int i3 = fullSpanItem.c;
                if (i3 >= i) {
                    fullSpanItem.c = i3 + i2;
                }
            }
        }

        public final void m(int i, int i2) {
            List list = this.b;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.b.get(size);
                int i4 = fullSpanItem.c;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.b.remove(size);
                    } else {
                        fullSpanItem.c = i4 - i2;
                    }
                }
            }
        }

        public void n(int i, d dVar) {
            c(i);
            this.a[i] = dVar.e;
        }

        public int o(int i) {
            int length = this.a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new a();
            public int c;
            public int e;
            public int[] m;
            public boolean n;

            /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
            public class a implements Parcelable.Creator {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i) {
                    return new FullSpanItem[i];
                }
            }

            public FullSpanItem(Parcel parcel) {
                this.c = parcel.readInt();
                this.e = parcel.readInt();
                this.n = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.m = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            public int a(int i) {
                int[] iArr = this.m;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.c + ", mGapDir=" + this.e + ", mHasUnwantedGapAfter=" + this.n + ", mGapPerSpan=" + Arrays.toString(this.m) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.c);
                parcel.writeInt(this.e);
                parcel.writeInt(this.n ? 1 : 0);
                int[] iArr = this.m;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.m);
                }
            }

            public FullSpanItem() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int c;
        public int e;
        public int m;
        public int[] n;
        public int o;
        public int[] p;
        public List q;
        public boolean r;
        public boolean s;
        public boolean t;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel) {
            this.c = parcel.readInt();
            this.e = parcel.readInt();
            int i = parcel.readInt();
            this.m = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.n = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.o = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.p = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.r = parcel.readInt() == 1;
            this.s = parcel.readInt() == 1;
            this.t = parcel.readInt() == 1;
            this.q = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public void a() {
            this.n = null;
            this.m = 0;
            this.c = -1;
            this.e = -1;
        }

        public void b() {
            this.n = null;
            this.m = 0;
            this.o = 0;
            this.p = null;
            this.q = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.c);
            parcel.writeInt(this.e);
            parcel.writeInt(this.m);
            if (this.m > 0) {
                parcel.writeIntArray(this.n);
            }
            parcel.writeInt(this.o);
            if (this.o > 0) {
                parcel.writeIntArray(this.p);
            }
            parcel.writeInt(this.r ? 1 : 0);
            parcel.writeInt(this.s ? 1 : 0);
            parcel.writeInt(this.t ? 1 : 0);
            parcel.writeList(this.q);
        }

        public SavedState() {
        }

        public SavedState(SavedState savedState) {
            this.m = savedState.m;
            this.c = savedState.c;
            this.e = savedState.e;
            this.n = savedState.n;
            this.o = savedState.o;
            this.p = savedState.p;
            this.r = savedState.r;
            this.s = savedState.s;
            this.t = savedState.t;
            this.q = savedState.q;
        }
    }
}
