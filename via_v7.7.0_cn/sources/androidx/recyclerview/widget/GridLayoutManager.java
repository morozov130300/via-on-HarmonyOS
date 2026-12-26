package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import defpackage.d1;
import defpackage.wu;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean I;
    public int J;
    public int[] K;
    public View[] L;
    public final SparseIntArray M;
    public final SparseIntArray N;
    public c O;
    public final Rect P;
    public boolean Q;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i, int i2) {
            return i % i2;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i) {
            return 1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class c {
        public final SparseIntArray a = new SparseIntArray();
        public final SparseIntArray b = new SparseIntArray();
        public boolean c = false;
        public boolean d = false;

        public static int a(SparseIntArray sparseIntArray, int i) {
            int size = sparseIntArray.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (sparseIntArray.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i4);
        }

        public int b(int i, int i2) {
            if (!this.d) {
                return d(i, i2);
            }
            int i3 = this.b.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iD = d(i, i2);
            this.b.put(i, iD);
            return iD;
        }

        public int c(int i, int i2) {
            if (!this.c) {
                return e(i, i2);
            }
            int i3 = this.a.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iE = e(i, i2);
            this.a.put(i, iE);
            return iE;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002e  */
        /* JADX WARN: Code duplicated, block: B:15:0x0035  */
        /* JADX WARN: Code duplicated, block: B:16:0x0039 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x003b  */
        /* JADX WARN: Code duplicated, block: B:21:0x0044  */
        /* JADX WARN: Code duplicated, block: B:26:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
        public int d(int i, int i2) {
            int i3;
            int iC;
            int i4;
            int iF;
            int iF2;
            int iA;
            if (this.d && (iA = a(this.b, i)) != -1) {
                i4 = this.b.get(iA);
                i3 = iA + 1;
                iC = c(iA, i2) + f(iA);
                i4 = iC == i2 ? i4 + 1 : 0;
                iF = f(i);
                while (i3 < i) {
                    iF2 = f(i3);
                    iC += iF2;
                    if (iC == i2) {
                        i4++;
                        iC = 0;
                    } else if (iC > i2) {
                        i4++;
                        iC = iF2;
                    }
                    i3++;
                }
                if (iC + iF > i2) {
                    return i4 + 1;
                }
                return i4;
            }
            i3 = 0;
            iC = 0;
            iF = f(i);
            while (i3 < i) {
                iF2 = f(i3);
                iC += iF2;
                if (iC == i2) {
                    i4++;
                    iC = 0;
                } else if (iC > i2) {
                    i4++;
                    iC = iF2;
                }
                i3++;
            }
            if (iC + iF > i2) {
                return i4 + 1;
            }
            return i4;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0024  */
        /* JADX WARN: Code duplicated, block: B:14:0x002b  */
        /* JADX WARN: Code duplicated, block: B:15:0x002d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x002f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public int e(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.f(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.c
                if (r2 == 0) goto L20
                android.util.SparseIntArray r2 = r5.a
                int r2 = a(r2, r6)
                if (r2 < 0) goto L20
                android.util.SparseIntArray r3 = r5.a
                int r3 = r3.get(r2)
                int r4 = r5.f(r2)
                int r3 = r3 + r4
                goto L30
            L20:
                r2 = 0
                r3 = 0
            L22:
                if (r2 >= r6) goto L33
                int r4 = r5.f(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L2d
                r3 = 0
                goto L30
            L2d:
                if (r3 <= r7) goto L30
                r3 = r4
            L30:
                int r2 = r2 + 1
                goto L22
            L33:
                int r0 = r0 + r3
                if (r0 > r7) goto L37
                return r3
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.e(int, int):int");
        }

        public abstract int f(int i);

        public void g() {
            this.b.clear();
        }

        public void h() {
            this.a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        e3(RecyclerView.o.j0(context, attributeSet, i, i2).b);
    }

    public static int[] Q2(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void D1(Rect rect, int i, int i2) {
        int iO;
        int iO2;
        if (this.K == null) {
            super.D1(rect, i, i2);
        }
        int iF0 = f0() + g0();
        int iH0 = h0() + e0();
        if (this.s == 1) {
            iO2 = RecyclerView.o.o(i2, rect.height() + iH0, c0());
            int[] iArr = this.K;
            iO = RecyclerView.o.o(i, iArr[iArr.length - 1] + iF0, d0());
        } else {
            iO = RecyclerView.o.o(i, rect.width() + iF0, d0());
            int[] iArr2 = this.K;
            iO2 = RecyclerView.o.o(i2, iArr2[iArr2.length - 1] + iH0, c0());
        }
        C1(iO, iO2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E() {
        return this.s == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void E2(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.E2(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p F(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p G(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0110  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View K0(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.v r26, androidx.recyclerview.widget.RecyclerView.a0 r27) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.K0(android.view.View, int, androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public boolean M1() {
        return this.D == null && !this.I;
    }

    public final void N2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (z) {
            i3 = i;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = i - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View view = this.L[i2];
            b bVar = (b) view.getLayoutParams();
            int iA3 = a3(vVar, a0Var, i0(view));
            bVar.f = iA3;
            bVar.e = i5;
            i5 += iA3;
            i2 += i4;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int O(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 1) {
            return this.J;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return Y2(vVar, a0Var, a0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void O1(RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, RecyclerView.o.c cVar2) {
        int iF = this.J;
        for (int i = 0; i < this.J && cVar.c(a0Var) && iF > 0; i++) {
            int i2 = cVar.d;
            cVar2.a(i2, Math.max(0, cVar.g));
            iF -= this.O.f(i2);
            cVar.d += cVar.e;
        }
    }

    public final void O2() {
        int iK = K();
        for (int i = 0; i < iK; i++) {
            b bVar = (b) J(i).getLayoutParams();
            int iA = bVar.a();
            this.M.put(iA, bVar.f());
            this.N.put(iA, bVar.e());
        }
    }

    public final void P2(int i) {
        this.K = Q2(this.K, this.J, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Q0(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, d1 d1Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.P0(view, d1Var);
            return;
        }
        b bVar = (b) layoutParams;
        int iY2 = Y2(vVar, a0Var, bVar.a());
        if (this.s == 0) {
            d1Var.W(d1.c.a(bVar.e(), bVar.f(), iY2, 1, false, false));
        } else {
            d1Var.W(d1.c.a(iY2, 1, bVar.e(), bVar.f(), false, false));
        }
    }

    public final void R2() {
        this.M.clear();
        this.N.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void S0(RecyclerView recyclerView, int i, int i2) {
        this.O.h();
        this.O.g();
    }

    public final int S2(RecyclerView.a0 a0Var) {
        if (K() != 0 && a0Var.b() != 0) {
            U1();
            boolean zQ2 = q2();
            View viewZ1 = Z1(!zQ2, true);
            View viewY1 = Y1(!zQ2, true);
            if (viewZ1 != null && viewY1 != null) {
                int iB = this.O.b(i0(viewZ1), this.J);
                int iB2 = this.O.b(i0(viewY1), this.J);
                int iMax = this.x ? Math.max(0, ((this.O.b(a0Var.b() - 1, this.J) + 1) - Math.max(iB, iB2)) - 1) : Math.max(0, Math.min(iB, iB2));
                if (zQ2) {
                    return Math.round((iMax * (Math.abs(this.u.d(viewY1) - this.u.g(viewZ1)) / ((this.O.b(i0(viewY1), this.J) - this.O.b(i0(viewZ1), this.J)) + 1))) + (this.u.m() - this.u.g(viewZ1)));
                }
                return iMax;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void T0(RecyclerView recyclerView) {
        this.O.h();
        this.O.g();
    }

    public final int T2(RecyclerView.a0 a0Var) {
        if (K() != 0 && a0Var.b() != 0) {
            U1();
            View viewZ1 = Z1(!q2(), true);
            View viewY1 = Y1(!q2(), true);
            if (viewZ1 != null && viewY1 != null) {
                if (!q2()) {
                    return this.O.b(a0Var.b() - 1, this.J) + 1;
                }
                return (int) (((this.u.d(viewY1) - this.u.g(viewZ1)) / ((this.O.b(i0(viewY1), this.J) - this.O.b(i0(viewZ1), this.J)) + 1)) * (this.O.b(a0Var.b() - 1, this.J) + 1));
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void U0(RecyclerView recyclerView, int i, int i2, int i3) {
        this.O.h();
        this.O.g();
    }

    public final void U2(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i) {
        boolean z = i == 1;
        int iZ2 = Z2(vVar, a0Var, aVar.b);
        if (z) {
            while (iZ2 > 0) {
                int i2 = aVar.b;
                if (i2 <= 0) {
                    return;
                }
                int i3 = i2 - 1;
                aVar.b = i3;
                iZ2 = Z2(vVar, a0Var, i3);
            }
            return;
        }
        int iB = a0Var.b() - 1;
        int i4 = aVar.b;
        while (i4 < iB) {
            int i5 = i4 + 1;
            int iZ3 = Z2(vVar, a0Var, i5);
            if (iZ3 <= iZ2) {
                break;
            }
            i4 = i5;
            iZ2 = iZ3;
        }
        aVar.b = i4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void V0(RecyclerView recyclerView, int i, int i2) {
        this.O.h();
        this.O.g();
    }

    public final void V2() {
        View[] viewArr = this.L;
        if (viewArr == null || viewArr.length != this.J) {
            this.L = new View[this.J];
        }
    }

    public int W2(int i, int i2) {
        if (this.s != 1 || !p2()) {
            int[] iArr = this.K;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.K;
        int i3 = this.J;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.O.h();
        this.O.g();
    }

    public int X2() {
        return this.J;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (a0Var.e()) {
            O2();
        }
        super.Y0(vVar, a0Var);
        R2();
    }

    public final int Y2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i) {
        if (!a0Var.e()) {
            return this.O.b(i, this.J);
        }
        int iF = vVar.f(i);
        if (iF != -1) {
            return this.O.b(iF, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void Z0(RecyclerView.a0 a0Var) {
        super.Z0(a0Var);
        this.I = false;
    }

    public final int Z2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i) {
        if (!a0Var.e()) {
            return this.O.c(i, this.J);
        }
        int i2 = this.N.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iF = vVar.f(i);
        if (iF != -1) {
            return this.O.c(iF, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    public final int a3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i) {
        if (!a0Var.e()) {
            return this.O.f(i);
        }
        int i2 = this.M.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iF = vVar.f(i);
        if (iF != -1) {
            return this.O.f(iF);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    public final void b3(float f, int i) {
        P2(Math.max(Math.round(f * this.J), i));
    }

    public final void c3(View view, int i, boolean z) {
        int iL;
        int iL2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iW2 = W2(bVar.e, bVar.f);
        if (this.s == 1) {
            iL2 = RecyclerView.o.L(iW2, i, i3, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iL = RecyclerView.o.L(this.u.n(), Y(), i2, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iL3 = RecyclerView.o.L(iW2, i, i2, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iL4 = RecyclerView.o.L(this.u.n(), q0(), i3, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iL = iL3;
            iL2 = iL4;
        }
        d3(view, iL2, iL, z);
    }

    public final void d3(View view, int i, int i2, boolean z) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        if (z ? I1(view, i, i2, pVar) : G1(view, i, i2, pVar)) {
            view.measure(i, i2);
        }
    }

    public void e3(int i) {
        if (i == this.J) {
            return;
        }
        this.I = true;
        if (i < 1) {
            wu.a("Span count should be at least 1. Provided ", i);
            return;
        }
        this.J = i;
        this.O.h();
        u1();
    }

    public void f3(c cVar) {
        this.O = cVar;
    }

    public final void g3() {
        int iX;
        int iH0;
        if (o2() == 1) {
            iX = p0() - g0();
            iH0 = f0();
        } else {
            iX = X() - e0();
            iH0 = h0();
        }
        P2(iX - iH0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View i2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z, boolean z2) {
        int i;
        int iK;
        int iK2 = K();
        int i2 = 1;
        if (z2) {
            iK = K() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iK2;
            iK = 0;
        }
        int iB = a0Var.b();
        U1();
        int iM = this.u.m();
        int i3 = this.u.i();
        View view = null;
        View view2 = null;
        while (iK != i) {
            View viewJ = J(iK);
            int iI0 = i0(viewJ);
            if (iI0 >= 0 && iI0 < iB && Z2(vVar, a0Var, iI0) == 0) {
                if (((RecyclerView.p) viewJ.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewJ;
                    }
                } else {
                    if (this.u.g(viewJ) < i3 && this.u.d(viewJ) >= iM) {
                        return viewJ;
                    }
                    if (view == null) {
                        view = viewJ;
                    }
                }
            }
            iK += i2;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int l0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 0) {
            return this.J;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return Y2(vVar, a0Var, a0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean n(RecyclerView.p pVar) {
        return pVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void r2(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i;
        int iF0;
        int i2;
        int iH0;
        int iF;
        int iL;
        int iL2;
        View viewD;
        GridLayoutManager gridLayoutManager = this;
        int iL3 = gridLayoutManager.u.l();
        boolean z = iL3 != 1073741824;
        int i3 = gridLayoutManager.K() > 0 ? gridLayoutManager.K[gridLayoutManager.J] : 0;
        if (z) {
            gridLayoutManager.g3();
        }
        boolean z2 = cVar.e == 1;
        int iZ2 = gridLayoutManager.J;
        if (!z2) {
            iZ2 = gridLayoutManager.Z2(vVar, a0Var, cVar.d) + gridLayoutManager.a3(vVar, a0Var, cVar.d);
        }
        int i4 = 0;
        while (i4 < gridLayoutManager.J && cVar.c(a0Var) && iZ2 > 0) {
            int i5 = cVar.d;
            int iA3 = gridLayoutManager.a3(vVar, a0Var, i5);
            if (iA3 > gridLayoutManager.J) {
                throw new IllegalArgumentException("Item at position " + i5 + " requires " + iA3 + " spans but GridLayoutManager has only " + gridLayoutManager.J + " spans.");
            }
            iZ2 -= iA3;
            if (iZ2 < 0 || (viewD = cVar.d(vVar)) == null) {
                break;
            }
            gridLayoutManager.L[i4] = viewD;
            i4++;
        }
        if (i4 == 0) {
            bVar.b = true;
            return;
        }
        gridLayoutManager.N2(vVar, a0Var, i4, z2);
        float f = 0.0f;
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            View view = gridLayoutManager.L[i7];
            if (cVar.l == null) {
                if (z2) {
                    gridLayoutManager.e(view);
                } else {
                    gridLayoutManager.f(view, 0);
                }
            } else if (z2) {
                gridLayoutManager.c(view);
            } else {
                gridLayoutManager.d(view, 0);
            }
            gridLayoutManager.k(view, gridLayoutManager.P);
            gridLayoutManager.c3(view, iL3, false);
            int iE = gridLayoutManager.u.e(view);
            if (iE > i6) {
                i6 = iE;
            }
            float f2 = (gridLayoutManager.u.f(view) * 1.0f) / ((b) view.getLayoutParams()).f;
            if (f2 > f) {
                f = f2;
            }
        }
        if (z) {
            gridLayoutManager.b3(f, i3);
            i6 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                View view2 = gridLayoutManager.L[i8];
                gridLayoutManager.c3(view2, 1073741824, true);
                int iE2 = gridLayoutManager.u.e(view2);
                if (iE2 > i6) {
                    i6 = iE2;
                }
            }
        }
        for (int i9 = 0; i9 < i4; i9++) {
            View view3 = gridLayoutManager.L[i9];
            if (gridLayoutManager.u.e(view3) != i6) {
                b bVar2 = (b) view3.getLayoutParams();
                Rect rect = bVar2.b;
                int i10 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                int i11 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                int iW2 = gridLayoutManager.W2(bVar2.e, bVar2.f);
                if (gridLayoutManager.s == 1) {
                    iL2 = RecyclerView.o.L(iW2, 1073741824, i11, ((ViewGroup.MarginLayoutParams) bVar2).width, false);
                    iL = View.MeasureSpec.makeMeasureSpec(i6 - i10, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6 - i11, 1073741824);
                    iL = RecyclerView.o.L(iW2, 1073741824, i10, ((ViewGroup.MarginLayoutParams) bVar2).height, false);
                    iL2 = iMakeMeasureSpec;
                }
                gridLayoutManager.d3(view3, iL2, iL, true);
            }
        }
        bVar.a = i6;
        int i12 = gridLayoutManager.s;
        int i13 = cVar.f;
        if (i12 == 1) {
            i2 = cVar.b;
            if (i13 == -1) {
                iH0 = i2 - i6;
            } else {
                iH0 = i2;
                i2 = i6 + i2;
            }
            iF0 = 0;
            i = 0;
        } else {
            int i14 = cVar.b;
            if (i13 == -1) {
                iF0 = i14 - i6;
                i = i14;
            } else {
                i = i6 + i14;
                iF0 = i14;
            }
            i2 = 0;
            iH0 = 0;
        }
        int iF2 = i;
        int i15 = 0;
        while (true) {
            View[] viewArr = gridLayoutManager.L;
            if (i15 >= i4) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            int i16 = i2;
            View view4 = viewArr[i15];
            b bVar3 = (b) view4.getLayoutParams();
            if (gridLayoutManager.s == 1) {
                if (gridLayoutManager.p2()) {
                    iF2 = gridLayoutManager.K[gridLayoutManager.J - bVar3.e] + gridLayoutManager.f0();
                    iF0 = iF2 - gridLayoutManager.u.f(view4);
                } else {
                    iF0 = gridLayoutManager.f0() + gridLayoutManager.K[bVar3.e];
                    iF2 = gridLayoutManager.u.f(view4) + iF0;
                }
                iF = i16;
            } else {
                iH0 = gridLayoutManager.h0() + gridLayoutManager.K[bVar3.e];
                iF = gridLayoutManager.u.f(view4) + iH0;
            }
            gridLayoutManager.A0(view4, iF0, iH0, iF2, iF);
            i2 = iF;
            if (bVar3.c() || bVar3.b()) {
                bVar.c = true;
            }
            bVar.d = view4.hasFocusable() | bVar.d;
            i15++;
            gridLayoutManager = this;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.a0 a0Var) {
        return this.Q ? S2(a0Var) : super.s(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int t(RecyclerView.a0 a0Var) {
        return this.Q ? T2(a0Var) : super.t(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void t2(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i) {
        super.t2(vVar, a0Var, aVar, i);
        g3();
        if (a0Var.b() > 0 && !a0Var.e()) {
            U2(vVar, a0Var, aVar, i);
        }
        V2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.a0 a0Var) {
        return this.Q ? S2(a0Var) : super.v(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.a0 a0Var) {
        return this.Q ? T2(a0Var) : super.w(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int x1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        g3();
        V2();
        return super.x1(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int z1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        g3();
        V2();
        return super.z1(i, vVar, a0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b extends RecyclerView.p {
        public int e;
        public int f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.e = -1;
            this.f = 0;
        }

        public int e() {
            return this.e;
        }

        public int f() {
            return this.f;
        }

        public b(int i, int i2) {
            super(i, i2);
            this.e = -1;
            this.f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.e = -1;
            this.f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.e = -1;
            this.f = 0;
        }
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        e3(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        e3(i);
    }
}
