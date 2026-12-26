package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import defpackage.wu;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.o implements i.InterfaceC0017i, RecyclerView.z.b {
    public int A;
    public int B;
    public boolean C;
    public SavedState D;
    public final a E;
    public final b F;
    public int G;
    public int[] H;
    public int s;
    public c t;
    public m u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public m a;
        public int b;
        public int c;
        public boolean d;
        public boolean e;

        public a() {
            e();
        }

        public void a() {
            boolean z = this.d;
            m mVar = this.a;
            this.c = z ? mVar.i() : mVar.m();
        }

        public void b(View view, int i) {
            boolean z = this.d;
            m mVar = this.a;
            if (z) {
                this.c = mVar.d(view) + this.a.o();
            } else {
                this.c = mVar.g(view);
            }
            this.b = i;
        }

        public void c(View view, int i) {
            int iO = this.a.o();
            if (iO >= 0) {
                b(view, i);
                return;
            }
            this.b = i;
            boolean z = this.d;
            m mVar = this.a;
            if (z) {
                int i2 = (mVar.i() - iO) - this.a.d(view);
                this.c = this.a.i() - i2;
                if (i2 > 0) {
                    int iE = this.c - this.a.e(view);
                    int iM = this.a.m();
                    int iMin = iE - (iM + Math.min(this.a.g(view) - iM, 0));
                    if (iMin < 0) {
                        this.c += Math.min(i2, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG = mVar.g(view);
            int iM2 = iG - this.a.m();
            this.c = iG;
            if (iM2 > 0) {
                int i3 = (this.a.i() - Math.min(0, (this.a.i() - iO) - this.a.d(view))) - (iG + this.a.e(view));
                if (i3 < 0) {
                    this.c -= Math.min(iM2, -i3);
                }
            }
        }

        public boolean d(View view, RecyclerView.a0 a0Var) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return !pVar.c() && pVar.a() >= 0 && pVar.a() < a0Var.b();
        }

        public void e() {
            this.b = -1;
            this.c = Integer.MIN_VALUE;
            this.d = false;
            this.e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public int a;
        public boolean b;
        public boolean c;
        public boolean d;

        public void a() {
            this.a = 0;
            this.b = false;
            this.c = false;
            this.d = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c {
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int k;
        public boolean m;
        public boolean a = true;
        public int h = 0;
        public int i = 0;
        public boolean j = false;
        public List l = null;

        public void a() {
            b(null);
        }

        public void b(View view) {
            View viewF = f(view);
            if (viewF == null) {
                this.d = -1;
            } else {
                this.d = ((RecyclerView.p) viewF.getLayoutParams()).a();
            }
        }

        public boolean c(RecyclerView.a0 a0Var) {
            int i = this.d;
            return i >= 0 && i < a0Var.b();
        }

        public View d(RecyclerView.v vVar) {
            if (this.l != null) {
                return e();
            }
            View viewO = vVar.o(this.d);
            this.d += this.e;
            return viewO;
        }

        public final View e() {
            int size = this.l.size();
            for (int i = 0; i < size; i++) {
                View view = ((RecyclerView.d0) this.l.get(i)).a;
                RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
                if (!pVar.c() && this.d == pVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public View f(View view) {
            int iA;
            int size = this.l.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = ((RecyclerView.d0) this.l.get(i2)).a;
                RecyclerView.p pVar = (RecyclerView.p) view3.getLayoutParams();
                if (view3 != view && !pVar.c() && (iA = (pVar.a() - this.d) * this.e) >= 0 && iA < i) {
                    if (iA == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i = iA;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.s = 1;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        RecyclerView.o.d dVarJ0 = RecyclerView.o.j0(context, attributeSet, i, i2);
        C2(dVarJ0.a);
        D2(dVarJ0.c);
        E2(dVarJ0.d);
    }

    public int A2(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (K() == 0 || i == 0) {
            return 0;
        }
        U1();
        this.t.a = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        I2(i2, iAbs, true, a0Var);
        c cVar = this.t;
        int iV1 = cVar.g + V1(vVar, cVar, a0Var, false);
        if (iV1 < 0) {
            return 0;
        }
        if (iAbs > iV1) {
            i = i2 * iV1;
        }
        this.u.r(-i);
        this.t.k = i;
        return i;
    }

    public void B2(int i, int i2) {
        this.A = i;
        this.B = i2;
        SavedState savedState = this.D;
        if (savedState != null) {
            savedState.b();
        }
        u1();
    }

    public void C2(int i) {
        if (i != 0 && i != 1) {
            wu.a("invalid orientation:", i);
            return;
        }
        h(null);
        if (i != this.s || this.u == null) {
            m mVarB = m.b(this, i);
            this.u = mVarB;
            this.E.a = mVarB;
            this.s = i;
            u1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View D(int i) {
        int iK = K();
        if (iK == 0) {
            return null;
        }
        int iI0 = i - i0(J(0));
        if (iI0 >= 0 && iI0 < iK) {
            View viewJ = J(iI0);
            if (i0(viewJ) == i) {
                return viewJ;
            }
        }
        return super.D(i);
    }

    public void D2(boolean z) {
        h(null);
        if (z == this.w) {
            return;
        }
        this.w = z;
        u1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E() {
        return new RecyclerView.p(-2, -2);
    }

    public void E2(boolean z) {
        h(null);
        if (this.y == z) {
            return;
        }
        this.y = z;
        u1();
    }

    public final boolean F2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar) {
        View viewI2;
        boolean z = false;
        if (K() == 0) {
            return false;
        }
        View viewW = W();
        if (viewW != null && aVar.d(viewW, a0Var)) {
            aVar.c(viewW, i0(viewW));
            return true;
        }
        boolean z2 = this.v;
        boolean z3 = this.y;
        if (z2 != z3 || (viewI2 = i2(vVar, a0Var, aVar.d, z3)) == null) {
            return false;
        }
        aVar.b(viewI2, i0(viewI2));
        if (!a0Var.e() && M1()) {
            int iG = this.u.g(viewI2);
            int iD = this.u.d(viewI2);
            int iM = this.u.m();
            int i = this.u.i();
            boolean z4 = iD <= iM && iG < iM;
            if (iG >= i && iD > i) {
                z = true;
            }
            if (z4 || z) {
                if (aVar.d) {
                    iM = i;
                }
                aVar.c = iM;
            }
        }
        return true;
    }

    public final boolean G2(RecyclerView.a0 a0Var, a aVar) {
        int i;
        if (!a0Var.e() && (i = this.A) != -1) {
            if (i >= 0 && i < a0Var.b()) {
                aVar.b = this.A;
                SavedState savedState = this.D;
                if (savedState != null && savedState.a()) {
                    boolean z = this.D.m;
                    aVar.d = z;
                    m mVar = this.u;
                    if (z) {
                        aVar.c = mVar.i() - this.D.e;
                    } else {
                        aVar.c = mVar.m() + this.D.e;
                    }
                    return true;
                }
                if (this.B != Integer.MIN_VALUE) {
                    boolean z2 = this.x;
                    aVar.d = z2;
                    m mVar2 = this.u;
                    if (z2) {
                        aVar.c = mVar2.i() - this.B;
                    } else {
                        aVar.c = mVar2.m() + this.B;
                    }
                    return true;
                }
                View viewD = D(this.A);
                if (viewD == null) {
                    if (K() > 0) {
                        aVar.d = (this.A < i0(J(0))) == this.x;
                    }
                    aVar.a();
                } else {
                    if (this.u.e(viewD) > this.u.n()) {
                        aVar.a();
                        return true;
                    }
                    int iG = this.u.g(viewD) - this.u.m();
                    m mVar3 = this.u;
                    if (iG < 0) {
                        aVar.c = mVar3.m();
                        aVar.d = false;
                        return true;
                    }
                    if (mVar3.i() - this.u.d(viewD) < 0) {
                        aVar.c = this.u.i();
                        aVar.d = true;
                        return true;
                    }
                    boolean z3 = aVar.d;
                    m mVar4 = this.u;
                    aVar.c = z3 ? mVar4.d(viewD) + this.u.o() : mVar4.g(viewD);
                }
                return true;
            }
            this.A = -1;
            this.B = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean H1() {
        return (Y() == 1073741824 || q0() == 1073741824 || !r0()) ? false : true;
    }

    public final void H2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar) {
        if (G2(a0Var, aVar) || F2(vVar, a0Var, aVar)) {
            return;
        }
        aVar.a();
        aVar.b = this.y ? a0Var.b() - 1 : 0;
    }

    public final void I2(int i, int i2, boolean z, RecyclerView.a0 a0Var) {
        int iM;
        this.t.m = y2();
        this.t.f = i;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        N1(a0Var, iArr);
        int iMax = Math.max(0, this.H[0]);
        int iMax2 = Math.max(0, this.H[1]);
        boolean z2 = i == 1;
        c cVar = this.t;
        int i3 = z2 ? iMax2 : iMax;
        cVar.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        cVar.i = iMax;
        if (z2) {
            cVar.h = i3 + this.u.j();
            View viewL2 = l2();
            c cVar2 = this.t;
            cVar2.e = this.x ? -1 : 1;
            int iI0 = i0(viewL2);
            c cVar3 = this.t;
            cVar2.d = iI0 + cVar3.e;
            cVar3.b = this.u.d(viewL2);
            iM = this.u.d(viewL2) - this.u.i();
        } else {
            View viewM2 = m2();
            this.t.h += this.u.m();
            c cVar4 = this.t;
            cVar4.e = this.x ? 1 : -1;
            int iI1 = i0(viewM2);
            c cVar5 = this.t;
            cVar4.d = iI1 + cVar5.e;
            cVar5.b = this.u.g(viewM2);
            iM = (-this.u.g(viewM2)) + this.u.m();
        }
        c cVar6 = this.t;
        cVar6.c = i2;
        if (z) {
            cVar6.c = i2 - iM;
        }
        cVar6.g = iM;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void J0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.J0(recyclerView, vVar);
        if (this.C) {
            l1(vVar);
            vVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void J1(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
        k kVar = new k(recyclerView.getContext());
        kVar.p(i);
        K1(kVar);
    }

    public final void J2(int i, int i2) {
        this.t.c = this.u.i() - i2;
        c cVar = this.t;
        cVar.e = this.x ? -1 : 1;
        cVar.d = i;
        cVar.f = 1;
        cVar.b = i2;
        cVar.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View K0(View view, int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int iS1;
        z2();
        if (K() == 0 || (iS1 = S1(i)) == Integer.MIN_VALUE) {
            return null;
        }
        U1();
        I2(iS1, (int) (this.u.n() * 0.33333334f), false, a0Var);
        c cVar = this.t;
        cVar.g = Integer.MIN_VALUE;
        cVar.a = false;
        V1(vVar, cVar, a0Var, true);
        View viewH2 = iS1 == -1 ? h2() : g2();
        View viewM2 = iS1 == -1 ? m2() : l2();
        if (!viewM2.hasFocusable()) {
            return viewH2;
        }
        if (viewH2 == null) {
            return null;
        }
        return viewM2;
    }

    public final void K2(a aVar) {
        J2(aVar.b, aVar.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void L0(AccessibilityEvent accessibilityEvent) {
        super.L0(accessibilityEvent);
        if (K() > 0) {
            accessibilityEvent.setFromIndex(a2());
            accessibilityEvent.setToIndex(d2());
        }
    }

    public final void L2(int i, int i2) {
        this.t.c = i2 - this.u.m();
        c cVar = this.t;
        cVar.d = i;
        cVar.e = this.x ? 1 : -1;
        cVar.f = -1;
        cVar.b = i2;
        cVar.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean M1() {
        return this.D == null && this.v == this.y;
    }

    public final void M2(a aVar) {
        L2(aVar.b, aVar.c);
    }

    public void N1(RecyclerView.a0 a0Var, int[] iArr) {
        int i;
        int iN2 = n2(a0Var);
        if (this.t.f == -1) {
            i = 0;
        } else {
            i = iN2;
            iN2 = 0;
        }
        iArr[0] = iN2;
        iArr[1] = i;
    }

    public void O1(RecyclerView.a0 a0Var, c cVar, RecyclerView.o.c cVar2) {
        int i = cVar.d;
        if (i < 0 || i >= a0Var.b()) {
            return;
        }
        cVar2.a(i, Math.max(0, cVar.g));
    }

    public final int P1(RecyclerView.a0 a0Var) {
        if (K() == 0) {
            return 0;
        }
        U1();
        return p.a(a0Var, this.u, Z1(!this.z, true), Y1(!this.z, true), this, this.z);
    }

    public final int Q1(RecyclerView.a0 a0Var) {
        if (K() == 0) {
            return 0;
        }
        U1();
        return p.b(a0Var, this.u, Z1(!this.z, true), Y1(!this.z, true), this, this.z, this.x);
    }

    public final int R1(RecyclerView.a0 a0Var) {
        if (K() == 0) {
            return 0;
        }
        U1();
        return p.c(a0Var, this.u, Z1(!this.z, true), Y1(!this.z, true), this, this.z);
    }

    public int S1(int i) {
        if (i == 1) {
            return (this.s != 1 && p2()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.s != 1 && p2()) ? -1 : 1;
        }
        if (i == 17) {
            return this.s == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.s == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.s == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.s == 0 ? 1 : Integer.MIN_VALUE;
    }

    public c T1() {
        return new c();
    }

    public void U1() {
        if (this.t == null) {
            this.t = T1();
        }
    }

    public int V1(RecyclerView.v vVar, c cVar, RecyclerView.a0 a0Var, boolean z) {
        int i = cVar.c;
        int i2 = cVar.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                cVar.g = i2 + i;
            }
            u2(vVar, cVar);
        }
        int i3 = cVar.c + cVar.h;
        b bVar = this.F;
        while (true) {
            if ((!cVar.m && i3 <= 0) || !cVar.c(a0Var)) {
                break;
            }
            bVar.a();
            r2(vVar, a0Var, cVar, bVar);
            if (!bVar.b) {
                cVar.b += bVar.a * cVar.f;
                if (!bVar.c || cVar.l != null || !a0Var.e()) {
                    int i4 = cVar.c;
                    int i5 = bVar.a;
                    cVar.c = i4 - i5;
                    i3 -= i5;
                }
                int i6 = cVar.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + bVar.a;
                    cVar.g = i7;
                    int i8 = cVar.c;
                    if (i8 < 0) {
                        cVar.g = i7 + i8;
                    }
                    u2(vVar, cVar);
                }
                if (z && bVar.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.c;
    }

    public int W1() {
        View viewF2 = f2(0, K(), true, false);
        if (viewF2 == null) {
            return -1;
        }
        return i0(viewF2);
    }

    public final View X1() {
        return e2(0, K());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int iJ2;
        int i5;
        View viewD;
        int iG;
        int i6;
        int i7 = -1;
        if (!(this.D == null && this.A == -1) && a0Var.b() == 0) {
            l1(vVar);
            return;
        }
        SavedState savedState = this.D;
        if (savedState != null && savedState.a()) {
            this.A = this.D.c;
        }
        U1();
        this.t.a = false;
        z2();
        View viewW = W();
        a aVar = this.E;
        if (!aVar.e || this.A != -1 || this.D != null) {
            aVar.e();
            a aVar2 = this.E;
            aVar2.d = this.x ^ this.y;
            H2(vVar, a0Var, aVar2);
            this.E.e = true;
        } else if (viewW != null && (this.u.g(viewW) >= this.u.i() || this.u.d(viewW) <= this.u.m())) {
            this.E.c(viewW, i0(viewW));
        }
        c cVar = this.t;
        cVar.f = cVar.k >= 0 ? 1 : -1;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        N1(a0Var, iArr);
        int iMax = Math.max(0, this.H[0]) + this.u.m();
        int iMax2 = Math.max(0, this.H[1]) + this.u.j();
        if (a0Var.e() && (i5 = this.A) != -1 && this.B != Integer.MIN_VALUE && (viewD = D(i5)) != null) {
            boolean z = this.x;
            m mVar = this.u;
            if (z) {
                i6 = mVar.i() - this.u.d(viewD);
                iG = this.B;
            } else {
                iG = mVar.g(viewD) - this.u.m();
                i6 = this.B;
            }
            int i8 = i6 - iG;
            if (i8 > 0) {
                iMax += i8;
            } else {
                iMax2 -= i8;
            }
        }
        a aVar3 = this.E;
        boolean z2 = aVar3.d;
        boolean z3 = this.x;
        if (!z2 ? !z3 : z3) {
            i7 = 1;
        }
        t2(vVar, a0Var, aVar3, i7);
        x(vVar);
        this.t.m = y2();
        this.t.j = a0Var.e();
        this.t.i = 0;
        a aVar4 = this.E;
        if (aVar4.d) {
            M2(aVar4);
            c cVar2 = this.t;
            cVar2.h = iMax;
            V1(vVar, cVar2, a0Var, false);
            c cVar3 = this.t;
            i2 = cVar3.b;
            int i9 = cVar3.d;
            int i10 = cVar3.c;
            if (i10 > 0) {
                iMax2 += i10;
            }
            K2(this.E);
            c cVar4 = this.t;
            cVar4.h = iMax2;
            cVar4.d += cVar4.e;
            V1(vVar, cVar4, a0Var, false);
            c cVar5 = this.t;
            i = cVar5.b;
            int i11 = cVar5.c;
            if (i11 > 0) {
                L2(i9, i2);
                c cVar6 = this.t;
                cVar6.h = i11;
                V1(vVar, cVar6, a0Var, false);
                i2 = this.t.b;
            }
        } else {
            K2(aVar4);
            c cVar7 = this.t;
            cVar7.h = iMax2;
            V1(vVar, cVar7, a0Var, false);
            c cVar8 = this.t;
            i = cVar8.b;
            int i12 = cVar8.d;
            int i13 = cVar8.c;
            if (i13 > 0) {
                iMax += i13;
            }
            M2(this.E);
            c cVar9 = this.t;
            cVar9.h = iMax;
            cVar9.d += cVar9.e;
            V1(vVar, cVar9, a0Var, false);
            c cVar10 = this.t;
            i2 = cVar10.b;
            int i14 = cVar10.c;
            if (i14 > 0) {
                J2(i12, i);
                c cVar11 = this.t;
                cVar11.h = i14;
                V1(vVar, cVar11, a0Var, false);
                i = this.t.b;
            }
        }
        if (K() > 0) {
            if (this.x ^ this.y) {
                int iJ3 = j2(i, vVar, a0Var, true);
                i3 = i2 + iJ3;
                i4 = i + iJ3;
                iJ2 = k2(i3, vVar, a0Var, false);
            } else {
                int iK2 = k2(i2, vVar, a0Var, true);
                i3 = i2 + iK2;
                i4 = i + iK2;
                iJ2 = j2(i4, vVar, a0Var, false);
            }
            i2 = i3 + iJ2;
            i = i4 + iJ2;
        }
        s2(vVar, a0Var, i2, i);
        if (a0Var.e()) {
            this.E.e();
        } else {
            this.u.s();
        }
        this.v = this.y;
    }

    public View Y1(boolean z, boolean z2) {
        return this.x ? f2(0, K(), z, z2) : f2(K() - 1, -1, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Z0(RecyclerView.a0 a0Var) {
        super.Z0(a0Var);
        this.D = null;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.E.e();
    }

    public View Z1(boolean z, boolean z2) {
        return this.x ? f2(K() - 1, -1, z, z2) : f2(0, K(), z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF a(int i) {
        if (K() == 0) {
            return null;
        }
        int i2 = (i < i0(J(0))) != this.x ? -1 : 1;
        return this.s == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public int a2() {
        View viewF2 = f2(0, K(), false, true);
        if (viewF2 == null) {
            return -1;
        }
        return i0(viewF2);
    }

    @Override // androidx.recyclerview.widget.i.InterfaceC0017i
    public void b(View view, View view2, int i, int i2) {
        h("Cannot drop a view during a scroll or layout calculation");
        U1();
        z2();
        int iI0 = i0(view);
        int iI1 = i0(view2);
        byte b2 = iI0 < iI1 ? (byte) 1 : (byte) -1;
        if (this.x) {
            m mVar = this.u;
            if (b2 == 1) {
                B2(iI1, mVar.i() - (this.u.g(view2) + this.u.e(view)));
                return;
            } else {
                B2(iI1, mVar.i() - this.u.d(view2));
                return;
            }
        }
        m mVar2 = this.u;
        if (b2 == -1) {
            B2(iI1, mVar2.g(view2));
        } else {
            B2(iI1, mVar2.d(view2) - this.u.e(view));
        }
    }

    public int b2() {
        View viewF2 = f2(K() - 1, -1, true, false);
        if (viewF2 == null) {
            return -1;
        }
        return i0(viewF2);
    }

    public final View c2() {
        return e2(K() - 1, -1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void d1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.D = savedState;
            if (this.A != -1) {
                savedState.b();
            }
            u1();
        }
    }

    public int d2() {
        View viewF2 = f2(K() - 1, -1, false, true);
        if (viewF2 == null) {
            return -1;
        }
        return i0(viewF2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable e1() {
        if (this.D != null) {
            return new SavedState(this.D);
        }
        SavedState savedState = new SavedState();
        if (K() <= 0) {
            savedState.b();
            return savedState;
        }
        U1();
        boolean z = this.v ^ this.x;
        savedState.m = z;
        if (z) {
            View viewL2 = l2();
            savedState.e = this.u.i() - this.u.d(viewL2);
            savedState.c = i0(viewL2);
            return savedState;
        }
        View viewM2 = m2();
        savedState.c = i0(viewM2);
        savedState.e = this.u.g(viewM2) - this.u.m();
        return savedState;
    }

    public View e2(int i, int i2) {
        int i3;
        int i4;
        U1();
        if (i2 <= i && i2 >= i) {
            return J(i);
        }
        if (this.u.g(J(i)) < this.u.m()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.s == 0 ? this.e.a(i, i2, i3, i4) : this.f.a(i, i2, i3, i4);
    }

    public View f2(int i, int i2, boolean z, boolean z2) {
        U1();
        int i3 = z ? 24579 : 320;
        int i4 = z2 ? 320 : 0;
        return this.s == 0 ? this.e.a(i, i2, i3, i4) : this.f.a(i, i2, i3, i4);
    }

    public final View g2() {
        return this.x ? X1() : c2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void h(String str) {
        if (this.D == null) {
            super.h(str);
        }
    }

    public final View h2() {
        return this.x ? c2() : X1();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    public View i2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z, boolean z2) {
        int i;
        int iK;
        int i2;
        U1();
        int iK2 = K();
        if (z2) {
            iK = K() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iK2;
            iK = 0;
            i2 = 1;
        }
        int iB = a0Var.b();
        int iM = this.u.m();
        int i3 = this.u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iK != i) {
            View viewJ = J(iK);
            int iI0 = i0(viewJ);
            int iG = this.u.g(viewJ);
            int iD = this.u.d(viewJ);
            if (iI0 >= 0 && iI0 < iB) {
                if (!((RecyclerView.p) viewJ.getLayoutParams()).c()) {
                    boolean z3 = iD <= iM && iG < iM;
                    boolean z4 = iG >= i3 && iD > i3;
                    if (!z3 && !z4) {
                        return viewJ;
                    }
                    if (z) {
                        if (z4) {
                            view2 = viewJ;
                        } else if (view == null) {
                            view = viewJ;
                        }
                    } else if (z3) {
                        view2 = viewJ;
                    } else if (view == null) {
                        view = viewJ;
                    }
                } else if (view3 == null) {
                    view3 = viewJ;
                }
            }
            iK += i2;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    public final int j2(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int i2;
        int i3 = this.u.i() - i;
        if (i3 <= 0) {
            return 0;
        }
        int i4 = -A2(-i3, vVar, a0Var);
        int i5 = i + i4;
        if (!z || (i2 = this.u.i() - i5) <= 0) {
            return i4;
        }
        this.u.r(i2);
        return i2 + i4;
    }

    public final int k2(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int iM;
        int iM2 = i - this.u.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i2 = -A2(iM2, vVar, a0Var);
        int i3 = i + i2;
        if (!z || (iM = i3 - this.u.m()) <= 0) {
            return i2;
        }
        this.u.r(-iM);
        return i2 - iM;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean l() {
        return this.s == 0;
    }

    public final View l2() {
        return J(this.x ? 0 : K() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean m() {
        return this.s == 1;
    }

    public final View m2() {
        return J(this.x ? K() - 1 : 0);
    }

    public int n2(RecyclerView.a0 a0Var) {
        if (a0Var.d()) {
            return this.u.n();
        }
        return 0;
    }

    public int o2() {
        return this.s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void p(int i, int i2, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        if (this.s != 0) {
            i = i2;
        }
        if (K() == 0 || i == 0) {
            return;
        }
        U1();
        I2(i > 0 ? 1 : -1, Math.abs(i), true, a0Var);
        O1(a0Var, this.t, cVar);
    }

    public boolean p2() {
        return a0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void q(int i, RecyclerView.o.c cVar) {
        boolean z;
        int i2;
        SavedState savedState = this.D;
        if (savedState == null || !savedState.a()) {
            z2();
            z = this.x;
            i2 = this.A;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.D;
            z = savedState2.m;
            i2 = savedState2.c;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.G && i2 >= 0 && i2 < i; i4++) {
            cVar.a(i2, 0);
            i2 += i3;
        }
    }

    public boolean q2() {
        return this.z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int r(RecyclerView.a0 a0Var) {
        return P1(a0Var);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    public void r2(RecyclerView.v vVar, RecyclerView.a0 a0Var, c cVar, b bVar) {
        int iF;
        int i;
        int iF0;
        int i2;
        int iF2;
        View viewD = cVar.d(vVar);
        if (viewD == null) {
            bVar.b = true;
            return;
        }
        RecyclerView.p pVar = (RecyclerView.p) viewD.getLayoutParams();
        List list = cVar.l;
        boolean z = this.x;
        if (list == null) {
            if (z == (cVar.f == -1)) {
                e(viewD);
            } else {
                f(viewD, 0);
            }
        } else {
            if (z == (cVar.f == -1)) {
                c(viewD);
            } else {
                d(viewD, 0);
            }
        }
        B0(viewD, 0, 0);
        bVar.a = this.u.e(viewD);
        if (this.s == 1) {
            if (p2()) {
                iF2 = p0() - g0();
                iF0 = iF2 - this.u.f(viewD);
            } else {
                iF0 = f0();
                iF2 = this.u.f(viewD) + iF0;
            }
            int i3 = cVar.f;
            int i4 = cVar.b;
            if (i3 == -1) {
                i2 = i4 - bVar.a;
                iF = i4;
                i = iF2;
            } else {
                i = iF2;
                iF = bVar.a + i4;
                i2 = i4;
            }
            A0(viewD, iF0, i2, i, iF);
            if (pVar.c() || pVar.b()) {
                bVar.c = true;
            }
            bVar.d = viewD.hasFocusable();
        }
        int iH0 = h0();
        iF = this.u.f(viewD) + iH0;
        int i5 = cVar.f;
        int i6 = cVar.b;
        if (i5 == -1) {
            i = i6;
            iF0 = i6 - bVar.a;
        } else {
            i = bVar.a + i6;
            iF0 = i6;
        }
        i2 = iH0;
        A0(viewD, iF0, i2, i, iF);
        if (pVar.c()) {
            bVar.c = true;
        } else {
            bVar.c = true;
        }
        bVar.d = viewD.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.a0 a0Var) {
        return Q1(a0Var);
    }

    public final void s2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i, int i2) {
        if (!a0Var.g() || K() == 0 || a0Var.e() || !M1()) {
            return;
        }
        List listK = vVar.k();
        int size = listK.size();
        int iI0 = i0(J(0));
        int iE = 0;
        int iE2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView.d0 d0Var = (RecyclerView.d0) listK.get(i3);
            if (!d0Var.y()) {
                boolean z = d0Var.p() < iI0;
                boolean z2 = this.x;
                m mVar = this.u;
                if (z != z2) {
                    iE += mVar.e(d0Var.a);
                } else {
                    iE2 += mVar.e(d0Var.a);
                }
            }
        }
        this.t.l = listK;
        if (iE > 0) {
            L2(i0(m2()), i);
            c cVar = this.t;
            cVar.h = iE;
            cVar.c = 0;
            cVar.a();
            V1(vVar, this.t, a0Var, false);
        }
        if (iE2 > 0) {
            J2(i0(l2()), i2);
            c cVar2 = this.t;
            cVar2.h = iE2;
            cVar2.c = 0;
            cVar2.a();
            V1(vVar, this.t, a0Var, false);
        }
        this.t.l = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int t(RecyclerView.a0 a0Var) {
        return R1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean t0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int u(RecyclerView.a0 a0Var) {
        return P1(a0Var);
    }

    public final void u2(RecyclerView.v vVar, c cVar) {
        if (!cVar.a || cVar.m) {
            return;
        }
        int i = cVar.g;
        int i2 = cVar.i;
        if (cVar.f == -1) {
            w2(vVar, i, i2);
        } else {
            x2(vVar, i, i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.a0 a0Var) {
        return Q1(a0Var);
    }

    public final void v2(RecyclerView.v vVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                o1(i, vVar);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                o1(i3, vVar);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.a0 a0Var) {
        return R1(a0Var);
    }

    public final void w2(RecyclerView.v vVar, int i, int i2) {
        int iK = K();
        if (i < 0) {
            return;
        }
        int iH = (this.u.h() - i) + i2;
        if (this.x) {
            for (int i3 = 0; i3 < iK; i3++) {
                View viewJ = J(i3);
                if (this.u.g(viewJ) < iH || this.u.q(viewJ) < iH) {
                    v2(vVar, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = iK - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View viewJ2 = J(i5);
            if (this.u.g(viewJ2) < iH || this.u.q(viewJ2) < iH) {
                v2(vVar, i4, i5);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int x1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 1) {
            return 0;
        }
        return A2(i, vVar, a0Var);
    }

    public final void x2(RecyclerView.v vVar, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int iK = K();
        if (!this.x) {
            for (int i4 = 0; i4 < iK; i4++) {
                View viewJ = J(i4);
                if (this.u.d(viewJ) > i3 || this.u.p(viewJ) > i3) {
                    v2(vVar, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = iK - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View viewJ2 = J(i6);
            if (this.u.d(viewJ2) > i3 || this.u.p(viewJ2) > i3) {
                v2(vVar, i5, i6);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void y1(int i) {
        this.A = i;
        this.B = Integer.MIN_VALUE;
        SavedState savedState = this.D;
        if (savedState != null) {
            savedState.b();
        }
        u1();
    }

    public boolean y2() {
        return this.u.k() == 0 && this.u.h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 0) {
            return 0;
        }
        return A2(i, vVar, a0Var);
    }

    public final void z2() {
        if (this.s == 1 || !p2()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int c;
        public int e;
        public boolean m;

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
            this.m = parcel.readInt() == 1;
        }

        public boolean a() {
            return this.c >= 0;
        }

        public void b() {
            this.c = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.c);
            parcel.writeInt(this.e);
            parcel.writeInt(this.m ? 1 : 0);
        }

        public SavedState() {
        }

        public SavedState(SavedState savedState) {
            this.c = savedState.c;
            this.e = savedState.e;
            this.m = savedState.m;
        }
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.s = 1;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        C2(i);
        D2(z);
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public void t2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar, int i) {
    }
}
