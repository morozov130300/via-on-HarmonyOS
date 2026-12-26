package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.customview.view.AbsSavedState;
import defpackage.av;
import defpackage.bg2;
import defpackage.d1;
import defpackage.du1;
import defpackage.eb2;
import defpackage.f82;
import defpackage.g0;
import defpackage.h0;
import defpackage.hc2;
import defpackage.l51;
import defpackage.lb2;
import defpackage.lt1;
import defpackage.mf3;
import defpackage.mo0;
import defpackage.nm3;
import defpackage.ny1;
import defpackage.pm3;
import defpackage.py1;
import defpackage.su1;
import defpackage.xu;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] K0 = {R.attr.nestedScrollingEnabled};
    public static final boolean L0 = false;
    public static final boolean M0;
    public static final boolean N0;
    public static final boolean O0;
    public static final boolean P0;
    public static final boolean Q0;
    public static final Class[] R0;
    public static final Interpolator S0;
    public s A;
    public du1 A0;
    public boolean B;
    public final int[] B0;
    public boolean C;
    public final int[] C0;
    public boolean D;
    public final int[] D0;
    public boolean E;
    public final List E0;
    public int F;
    public Runnable F0;
    public boolean G;
    public boolean G0;
    public boolean H;
    public int H0;
    public boolean I;
    public int I0;
    public int J;
    public final androidx.recyclerview.widget.t.b J0;
    public boolean K;
    public final AccessibilityManager L;
    public List M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public k R;
    public EdgeEffect S;
    public EdgeEffect T;
    public EdgeEffect U;
    public EdgeEffect V;
    public l W;
    public int a0;
    public int b0;
    public final x c;
    public VelocityTracker c0;
    public int d0;
    public final v e;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public r i0;
    public final int j0;
    public final int k0;
    public float l0;
    public SavedState m;
    public float m0;
    public androidx.recyclerview.widget.a n;
    public boolean n0;
    public androidx.recyclerview.widget.c o;
    public final c0 o0;
    public final androidx.recyclerview.widget.t p;
    public androidx.recyclerview.widget.h p0;
    public boolean q;
    public androidx.recyclerview.widget.h.b q0;
    public final Runnable r;
    public final a0 r0;
    public final Rect s;
    public t s0;
    public final Rect t;
    public List t0;
    public final RectF u;
    public boolean u0;
    public Adapter v;
    public boolean v0;
    public o w;
    public l.b w0;
    public final List x;
    public boolean x0;
    public final ArrayList y;
    public androidx.recyclerview.widget.o y0;
    public final ArrayList z;
    public final int[] z0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.E || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.B) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.H) {
                recyclerView2.G = true;
            } else {
                recyclerView2.y();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a0 {
        public SparseArray b;
        public int m;
        public long n;
        public int o;
        public int p;
        public int q;
        public int a = -1;
        public int c = 0;
        public int d = 0;
        public int e = 1;
        public int f = 0;
        public boolean g = false;
        public boolean h = false;
        public boolean i = false;
        public boolean j = false;
        public boolean k = false;
        public boolean l = false;

        public void a(int i) {
            if ((this.e & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.e));
        }

        public int b() {
            return this.h ? this.c - this.d : this.f;
        }

        public int c() {
            return this.a;
        }

        public boolean d() {
            return this.a != -1;
        }

        public boolean e() {
            return this.h;
        }

        public void f(Adapter adapter) {
            this.e = 1;
            this.f = adapter.g();
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public boolean g() {
            return this.l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.a + ", mData=" + this.b + ", mItemCount=" + this.f + ", mIsMeasuring=" + this.j + ", mPreviousLayoutItemCount=" + this.c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.d + ", mStructureChanged=" + this.g + ", mInPreLayout=" + this.h + ", mRunSimpleAnimations=" + this.k + ", mRunPredictiveAnimations=" + this.l + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = RecyclerView.this.W;
            if (lVar != null) {
                lVar.v();
            }
            RecyclerView.this.x0 = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class b0 {
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c0 implements Runnable {
        public int c;
        public int e;
        public OverScroller m;
        public Interpolator n;
        public boolean o;
        public boolean p;

        public c0() {
            Interpolator interpolator = RecyclerView.S0;
            this.n = interpolator;
            this.o = false;
            this.p = false;
            this.m = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        public final int a(int i, int i2) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        public void b(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.e = 0;
            this.c = 0;
            Interpolator interpolator = this.n;
            Interpolator interpolator2 = RecyclerView.S0;
            if (interpolator != interpolator2) {
                this.n = interpolator2;
                this.m = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.m.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            d();
        }

        public final void c() {
            RecyclerView.this.removeCallbacks(this);
            nm3.Q(RecyclerView.this, this);
        }

        public void d() {
            if (this.o) {
                this.p = true;
            } else {
                c();
            }
        }

        public void e(int i, int i2, int i3, Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = a(i, i2);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.S0;
            }
            if (this.n != interpolator) {
                this.n = interpolator;
                this.m = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.e = 0;
            this.c = 0;
            RecyclerView.this.setScrollState(2);
            this.m.startScroll(0, 0, i, i2, i4);
            if (Build.VERSION.SDK_INT < 23) {
                this.m.computeScrollOffset();
            }
            d();
        }

        public void f() {
            RecyclerView.this.removeCallbacks(this);
            this.m.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.w == null) {
                f();
                return;
            }
            this.p = false;
            this.o = true;
            recyclerView.y();
            OverScroller overScroller = this.m;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i4 = currX - this.c;
                int i5 = currY - this.e;
                this.c = currX;
                this.e = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.D0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.J(i4, i5, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.D0;
                    i4 -= iArr2[0];
                    i5 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.x(i4, i5);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.v != null) {
                    int[] iArr3 = recyclerView3.D0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.p1(i4, i5, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.D0;
                    int i6 = iArr4[0];
                    int i7 = iArr4[1];
                    i4 -= i6;
                    i5 -= i7;
                    z zVar = recyclerView4.w.g;
                    if (zVar != null && !zVar.g() && zVar.h()) {
                        int iB = RecyclerView.this.r0.b();
                        if (iB == 0) {
                            zVar.r();
                        } else if (zVar.f() >= iB) {
                            zVar.p(iB - 1);
                            zVar.j(i6, i7);
                        } else {
                            zVar.j(i6, i7);
                        }
                    }
                    i2 = i7;
                    i = i6;
                } else {
                    i = 0;
                    i2 = 0;
                }
                int i8 = i4;
                int i9 = i5;
                if (!RecyclerView.this.y.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.D0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.K(i, i2, i8, i9, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.D0;
                int i10 = i8 - iArr6[0];
                int i11 = i9 - iArr6[1];
                if (i != 0 || i2 != 0) {
                    recyclerView6.M(i, i2);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i10 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i11 != 0));
                z zVar2 = RecyclerView.this.w.g;
                if ((zVar2 == null || !zVar2.g()) && z) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i10 < 0) {
                            i3 = -currVelocity;
                        } else {
                            i3 = i10 > 0 ? currVelocity : 0;
                        }
                        if (i11 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i11 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.e(i3, currVelocity);
                    }
                    if (RecyclerView.O0) {
                        RecyclerView.this.q0.b();
                    }
                } else {
                    d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.h hVar = recyclerView7.p0;
                    if (hVar != null) {
                        hVar.f(recyclerView7, i, i2);
                    }
                }
            }
            z zVar3 = RecyclerView.this.w.g;
            if (zVar3 != null && zVar3.g()) {
                zVar3.j(0, 0);
            }
            this.o = false;
            if (this.p) {
                c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.C1(1);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements androidx.recyclerview.widget.t.b {
        public d() {
        }

        @Override // androidx.recyclerview.widget.t.b
        public void a(d0 d0Var) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.w.n1(d0Var.a, recyclerView.e);
        }

        @Override // androidx.recyclerview.widget.t.b
        public void b(d0 d0Var, l.c cVar, l.c cVar2) {
            RecyclerView.this.p(d0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.t.b
        public void c(d0 d0Var, l.c cVar, l.c cVar2) {
            RecyclerView.this.e.J(d0Var);
            RecyclerView.this.r(d0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.t.b
        public void d(d0 d0Var, l.c cVar, l.c cVar2) {
            d0Var.J(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.N) {
                if (recyclerView.W.b(d0Var, d0Var, cVar, cVar2)) {
                    RecyclerView.this.U0();
                }
            } else if (recyclerView.W.d(d0Var, cVar, cVar2)) {
                RecyclerView.this.U0();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class d0 {
        public static final List t = Collections.EMPTY_LIST;
        public final View a;
        public WeakReference b;
        public int j;
        public RecyclerView r;
        public Adapter s;
        public int c = -1;
        public int d = -1;
        public long e = -1;
        public int f = -1;
        public int g = -1;
        public d0 h = null;
        public d0 i = null;
        public List k = null;
        public List l = null;
        public int m = 0;
        public v n = null;
        public boolean o = false;
        public int p = 0;
        public int q = -1;

        public d0(View view) {
            if (view != null) {
                this.a = view;
            } else {
                py1.a("itemView may not be null");
                throw null;
            }
        }

        public boolean A() {
            return (this.j & 256) != 0;
        }

        public boolean B() {
            return (this.j & 2) != 0;
        }

        public boolean C() {
            return (this.j & 2) != 0;
        }

        public void D(int i, boolean z) {
            if (this.d == -1) {
                this.d = this.c;
            }
            int i2 = this.g;
            if (i2 == -1) {
                i2 = this.c;
                this.g = i2;
            }
            if (z) {
                this.g = i2 + i;
            }
            this.c += i;
            if (this.a.getLayoutParams() != null) {
                ((p) this.a.getLayoutParams()).c = true;
            }
        }

        public void E(RecyclerView recyclerView) {
            int i = this.q;
            if (i != -1) {
                this.p = i;
            } else {
                this.p = nm3.t(this.a);
            }
            recyclerView.s1(this, 4);
        }

        public void F(RecyclerView recyclerView) {
            recyclerView.s1(this, this.p);
            this.p = 0;
        }

        public void G() {
            this.j = 0;
            this.c = -1;
            this.d = -1;
            this.e = -1L;
            this.g = -1;
            this.m = 0;
            this.h = null;
            this.i = null;
            d();
            this.p = 0;
            this.q = -1;
            RecyclerView.v(this);
        }

        public void H() {
            if (this.d == -1) {
                this.d = this.c;
            }
        }

        public void I(int i, int i2) {
            this.j = (i & i2) | (this.j & (~i2));
        }

        public final void J(boolean z) {
            int i = this.m;
            int i2 = z ? i - 1 : i + 1;
            this.m = i2;
            if (i2 < 0) {
                this.m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.j |= 16;
            } else if (z && i2 == 0) {
                this.j &= -17;
            }
        }

        public void K(v vVar, boolean z) {
            this.n = vVar;
            this.o = z;
        }

        public boolean L() {
            return (this.j & 16) != 0;
        }

        public boolean M() {
            return (this.j & 128) != 0;
        }

        public void N() {
            this.n.J(this);
        }

        public boolean O() {
            return (this.j & 32) != 0;
        }

        public void a(Object obj) {
            if (obj == null) {
                b(1024);
            } else if ((1024 & this.j) == 0) {
                g();
                this.k.add(obj);
            }
        }

        public void b(int i) {
            this.j = i | this.j;
        }

        public void c() {
            this.d = -1;
            this.g = -1;
        }

        public void d() {
            List list = this.k;
            if (list != null) {
                list.clear();
            }
            this.j &= -1025;
        }

        public void e() {
            this.j &= -33;
        }

        public void f() {
            this.j &= -257;
        }

        public final void g() {
            if (this.k == null) {
                ArrayList arrayList = new ArrayList();
                this.k = arrayList;
                this.l = Collections.unmodifiableList(arrayList);
            }
        }

        public boolean h() {
            return (this.j & 16) == 0 && nm3.D(this.a);
        }

        public void i(int i, int i2, boolean z) {
            b(8);
            D(i2, z);
            this.c = i;
        }

        public final int j() {
            RecyclerView recyclerView = this.r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.g0(this);
        }

        public final int k() {
            return m();
        }

        public final Adapter l() {
            return this.s;
        }

        public final int m() {
            RecyclerView recyclerView;
            Adapter adapter;
            int iG0;
            if (this.s == null || (recyclerView = this.r) == null || (adapter = recyclerView.getAdapter()) == null || (iG0 = this.r.g0(this)) == -1) {
                return -1;
            }
            return adapter.f(this.s, this, iG0);
        }

        public final long n() {
            return this.e;
        }

        public final int o() {
            return this.f;
        }

        public final int p() {
            int i = this.g;
            return i == -1 ? this.c : i;
        }

        public final int q() {
            return this.d;
        }

        public List r() {
            if ((this.j & 1024) != 0) {
                return t;
            }
            List list = this.k;
            return (list == null || list.size() == 0) ? t : this.l;
        }

        public boolean s(int i) {
            return (i & this.j) != 0;
        }

        public boolean t() {
            return (this.j & 512) != 0 || w();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.c + " id=" + this.e + ", oldPos=" + this.d + ", pLpos:" + this.g);
            if (z()) {
                sb.append(" scrap ");
                sb.append(this.o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (w()) {
                sb.append(" invalid");
            }
            if (!v()) {
                sb.append(" unbound");
            }
            if (C()) {
                sb.append(" update");
            }
            if (y()) {
                sb.append(" removed");
            }
            if (M()) {
                sb.append(" ignored");
            }
            if (A()) {
                sb.append(" tmpDetached");
            }
            if (!x()) {
                sb.append(" not recyclable(" + this.m + ")");
            }
            if (t()) {
                sb.append(" undefined adapter position");
            }
            if (this.a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public boolean u() {
            return (this.a.getParent() == null || this.a.getParent() == this.r) ? false : true;
        }

        public boolean v() {
            return (this.j & 1) != 0;
        }

        public boolean w() {
            return (this.j & 4) != 0;
        }

        public final boolean x() {
            return (this.j & 16) == 0 && !nm3.D(this.a);
        }

        public boolean y() {
            return (this.j & 8) != 0;
        }

        public boolean z() {
            return this.n != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements androidx.recyclerview.widget.c.b {
        public e() {
        }

        @Override // androidx.recyclerview.widget.c.b
        public View a(int i) {
            return RecyclerView.this.getChildAt(i);
        }

        @Override // androidx.recyclerview.widget.c.b
        public void b(View view) {
            d0 d0VarL0 = RecyclerView.l0(view);
            if (d0VarL0 != null) {
                d0VarL0.E(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.c.b
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.c.b
        public void d() {
            int iC = c();
            for (int i = 0; i < iC; i++) {
                View viewA = a(i);
                RecyclerView.this.D(viewA);
                viewA.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.c.b
        public int e(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.c.b
        public d0 f(View view) {
            return RecyclerView.l0(view);
        }

        @Override // androidx.recyclerview.widget.c.b
        public void g(int i) {
            d0 d0VarL0;
            View viewA = a(i);
            if (viewA != null && (d0VarL0 = RecyclerView.l0(viewA)) != null) {
                if (d0VarL0.A() && !d0VarL0.M()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + d0VarL0 + RecyclerView.this.T());
                }
                d0VarL0.b(256);
            }
            RecyclerView.this.detachViewFromParent(i);
        }

        @Override // androidx.recyclerview.widget.c.b
        public void h(View view) {
            d0 d0VarL0 = RecyclerView.l0(view);
            if (d0VarL0 != null) {
                d0VarL0.F(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.c.b
        public void i(View view, int i) {
            RecyclerView.this.addView(view, i);
            RecyclerView.this.C(view);
        }

        @Override // androidx.recyclerview.widget.c.b
        public void j(int i) {
            View childAt = RecyclerView.this.getChildAt(i);
            if (childAt != null) {
                RecyclerView.this.D(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i);
        }

        @Override // androidx.recyclerview.widget.c.b
        public void k(View view, int i, ViewGroup.LayoutParams layoutParams) {
            d0 d0VarL0 = RecyclerView.l0(view);
            if (d0VarL0 != null) {
                if (!d0VarL0.A() && !d0VarL0.M()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + d0VarL0 + RecyclerView.this.T());
                }
                d0VarL0.f();
            }
            RecyclerView.this.attachViewToParent(view, i, layoutParams);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class f implements androidx.recyclerview.widget.a.InterfaceC0014a {
        public f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0014a
        public void a(int i, int i2) {
            RecyclerView.this.K0(i, i2);
            RecyclerView.this.u0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0014a
        public void b(androidx.recyclerview.widget.a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0014a
        public void c(int i, int i2, Object obj) {
            RecyclerView.this.G1(i, i2, obj);
            RecyclerView.this.v0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0014a
        public void d(androidx.recyclerview.widget.a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0014a
        public d0 e(int i) {
            d0 d0VarE0 = RecyclerView.this.e0(i, true);
            if (d0VarE0 == null || RecyclerView.this.o.n(d0VarE0.a)) {
                return null;
            }
            return d0VarE0;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0014a
        public void f(int i, int i2) {
            RecyclerView.this.L0(i, i2, false);
            RecyclerView.this.u0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0014a
        public void g(int i, int i2) {
            RecyclerView.this.J0(i, i2);
            RecyclerView.this.u0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0014a
        public void h(int i, int i2) {
            RecyclerView.this.L0(i, i2, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.u0 = true;
            recyclerView.r0.d += i2;
        }

        public void i(androidx.recyclerview.widget.a.b bVar) {
            int i = bVar.a;
            if (i == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.w.S0(recyclerView, bVar.b, bVar.d);
                return;
            }
            if (i == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.w.V0(recyclerView2, bVar.b, bVar.d);
            } else if (i == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.w.X0(recyclerView3, bVar.b, bVar.d, bVar.c);
            } else {
                if (i != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.w.U0(recyclerView4, bVar.b, bVar.d, 1);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class g {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Adapter.StateRestorationPolicy.values().length];
            a = iArr;
            try {
                iArr[Adapter.StateRestorationPolicy.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class h extends Observable {
        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).l(i, i2, 1);
            }
        }

        public void d(int i, int i2) {
            e(i, i2, null);
        }

        public void e(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).g(i, i2, obj);
            }
        }

        public void f(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).h(i, i2);
            }
        }

        public void g(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).m(i, i2);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface j {
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class k {
        public EdgeEffect a(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class m implements l.b {
        public m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l.b
        public void a(d0 d0Var) {
            d0Var.J(true);
            if (d0Var.h != null && d0Var.i == null) {
                d0Var.h = null;
            }
            d0Var.i = null;
            if (d0Var.L() || RecyclerView.this.d1(d0Var.a) || !d0Var.A()) {
                return;
            }
            RecyclerView.this.removeDetachedView(d0Var.a, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface q {
        void b(View view);

        void d(View view);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class r {
        public abstract boolean a(int i, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface s {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean c(RecyclerView recyclerView, MotionEvent motionEvent);

        void e(boolean z);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class u {
        public SparseArray a = new SparseArray();
        public int b = 0;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static class a {
            public final ArrayList a = new ArrayList();
            public int b = 5;
            public long c = 0;
            public long d = 0;
        }

        public void a() {
            this.b++;
        }

        public void b() {
            for (int i = 0; i < this.a.size(); i++) {
                ((a) this.a.valueAt(i)).a.clear();
            }
        }

        public void c() {
            this.b--;
        }

        public void d(int i, long j) {
            a aVarG = g(i);
            aVarG.d = j(aVarG.d, j);
        }

        public void e(int i, long j) {
            a aVarG = g(i);
            aVarG.c = j(aVarG.c, j);
        }

        public d0 f(int i) {
            a aVar = (a) this.a.get(i);
            if (aVar == null || aVar.a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = aVar.a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((d0) arrayList.get(size)).u()) {
                    return (d0) arrayList.remove(size);
                }
            }
            return null;
        }

        public final a g(int i) {
            a aVar = (a) this.a.get(i);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.a.put(i, aVar2);
            return aVar2;
        }

        public void h(Adapter adapter, Adapter adapter2, boolean z) {
            if (adapter != null) {
                c();
            }
            if (!z && this.b == 0) {
                b();
            }
            if (adapter2 != null) {
                a();
            }
        }

        public void i(d0 d0Var) {
            int iO = d0Var.o();
            ArrayList arrayList = g(iO).a;
            if (((a) this.a.get(iO)).b <= arrayList.size()) {
                return;
            }
            d0Var.G();
            arrayList.add(d0Var);
        }

        public long j(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        public boolean k(int i, long j, long j2) {
            long j3 = g(i).d;
            return j3 == 0 || j + j3 < j2;
        }

        public boolean l(int i, long j, long j2) {
            long j3 = g(i).c;
            return j3 == 0 || j + j3 < j2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface w {
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class x extends i {
        public x() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            RecyclerView.this.s(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.r0.g = true;
            recyclerView.X0(true);
            if (RecyclerView.this.n.p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void g(int i, int i2, Object obj) {
            RecyclerView.this.s(null);
            if (RecyclerView.this.n.r(i, i2, obj)) {
                n();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void h(int i, int i2) {
            RecyclerView.this.s(null);
            if (RecyclerView.this.n.s(i, i2)) {
                n();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void l(int i, int i2, int i3) {
            RecyclerView.this.s(null);
            if (RecyclerView.this.n.t(i, i2, i3)) {
                n();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void m(int i, int i2) {
            RecyclerView.this.s(null);
            if (RecyclerView.this.n.u(i, i2)) {
                n();
            }
        }

        public void n() {
            if (RecyclerView.N0) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.C && recyclerView.B) {
                    nm3.Q(recyclerView, recyclerView.r);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.K = true;
            recyclerView2.requestLayout();
        }
    }

    static {
        M0 = Build.VERSION.SDK_INT >= 23;
        N0 = true;
        O0 = true;
        P0 = false;
        Q0 = false;
        Class cls = Integer.TYPE;
        R0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        S0 = new c();
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.c = new x();
        this.e = new v();
        this.p = new androidx.recyclerview.widget.t();
        this.r = new a();
        this.s = new Rect();
        this.t = new Rect();
        this.u = new RectF();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.F = 0;
        this.N = false;
        this.O = false;
        this.P = 0;
        this.Q = 0;
        this.R = new k();
        this.W = new androidx.recyclerview.widget.d();
        this.a0 = 0;
        this.b0 = -1;
        this.l0 = Float.MIN_VALUE;
        this.m0 = Float.MIN_VALUE;
        this.n0 = true;
        this.o0 = new c0();
        this.q0 = O0 ? new androidx.recyclerview.widget.h.b() : null;
        this.r0 = new a0();
        this.u0 = false;
        this.v0 = false;
        this.w0 = new m();
        this.x0 = false;
        this.z0 = new int[2];
        this.B0 = new int[2];
        this.C0 = new int[2];
        this.D0 = new int[2];
        this.E0 = new ArrayList();
        this.F0 = new b();
        this.H0 = 0;
        this.I0 = 0;
        this.J0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.h0 = viewConfiguration.getScaledTouchSlop();
        this.l0 = pm3.b(viewConfiguration, context);
        this.m0 = pm3.c(viewConfiguration, context);
        this.j0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.k0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.W.y(this.w0);
        u0();
        w0();
        v0();
        if (nm3.t(this) == 0) {
            nm3.c0(this, 1);
        }
        this.L = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.o(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hc2.a, i2, 0);
        nm3.W(this, context, hc2.a, attributeSet, typedArrayObtainStyledAttributes, i2, 0);
        String string = typedArrayObtainStyledAttributes.getString(hc2.j);
        if (typedArrayObtainStyledAttributes.getInt(hc2.d, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.q = typedArrayObtainStyledAttributes.getBoolean(hc2.c, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(hc2.e, false);
        this.D = z2;
        if (z2) {
            x0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(hc2.h), typedArrayObtainStyledAttributes.getDrawable(hc2.i), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(hc2.f), typedArrayObtainStyledAttributes.getDrawable(hc2.g));
        }
        typedArrayObtainStyledAttributes.recycle();
        z(context, string, attributeSet, i2, 0);
        int[] iArr = K0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, 0);
        nm3.W(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i2, 0);
        boolean z3 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z3);
    }

    public static RecyclerView a0(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView recyclerViewA0 = a0(viewGroup.getChildAt(i2));
            if (recyclerViewA0 != null) {
                return recyclerViewA0;
            }
        }
        return null;
    }

    private du1 getScrollingChildHelper() {
        du1 du1Var = this.A0;
        if (du1Var != null) {
            return du1Var;
        }
        du1 du1Var2 = new du1(this);
        this.A0 = du1Var2;
        return du1Var2;
    }

    public static d0 l0(View view) {
        if (view == null) {
            return null;
        }
        return ((p) view.getLayoutParams()).a;
    }

    public static void n0(View view, Rect rect) {
        p pVar = (p) view.getLayoutParams();
        Rect rect2 = pVar.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
    }

    public static void v(d0 d0Var) {
        WeakReference weakReference = d0Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == d0Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            d0Var.b = null;
        }
    }

    public void A(int i2, int i3) {
        setMeasuredDimension(o.o(i2, getPaddingLeft() + getPaddingRight(), nm3.x(this)), o.o(i3, getPaddingTop() + getPaddingBottom(), nm3.w(this)));
    }

    public boolean A0() {
        AccessibilityManager accessibilityManager = this.L;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean A1(int i2, int i3) {
        return getScrollingChildHelper().p(i2, i3);
    }

    public final boolean B(int i2, int i3) {
        Z(this.z0);
        int[] iArr = this.z0;
        return (iArr[0] == i2 && iArr[1] == i3) ? false : true;
    }

    public boolean B0() {
        return this.P > 0;
    }

    public void B1(boolean z2) {
        int i2 = this.F;
        if (i2 < 1) {
            this.F = 1;
            i2 = 1;
        }
        if (!z2 && !this.H) {
            this.G = false;
        }
        if (i2 == 1) {
            if (z2 && this.G && !this.H && this.w != null && this.v != null) {
                F();
            }
            if (!this.H) {
                this.G = false;
            }
        }
        this.F--;
    }

    public void C(View view) {
        d0 d0VarL0 = l0(view);
        M0(view);
        Adapter adapter = this.v;
        if (adapter != null && d0VarL0 != null) {
            adapter.B(d0VarL0);
        }
        List list = this.M;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((q) this.M.get(size)).d(view);
            }
        }
    }

    public final boolean C0(View view, View view2, int i2) {
        int i3;
        int i4;
        int i5;
        if (view2 == null || view2 == this || view2 == view || W(view2) == null) {
            return false;
        }
        if (view == null || W(view) == null) {
            return true;
        }
        this.s.set(0, 0, view.getWidth(), view.getHeight());
        this.t.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.s);
        offsetDescendantRectToMyCoords(view2, this.t);
        byte b2 = -1;
        int i6 = this.w.a0() == 1 ? -1 : 1;
        Rect rect = this.s;
        int i7 = rect.left;
        Rect rect2 = this.t;
        int i8 = rect2.left;
        if ((i7 < i8 || (i3 = rect.right) <= i8) && (i3 = rect.right) < rect2.right) {
            i4 = 1;
        } else {
            int i9 = rect2.right;
            i4 = ((i3 > i9 || i7 >= i9) && i7 > i8) ? -1 : 0;
        }
        int i10 = rect.top;
        int i11 = rect2.top;
        if ((i10 < i11 || (i5 = rect.bottom) <= i11) && (i5 = rect.bottom) < rect2.bottom) {
            b2 = 1;
        } else {
            int i12 = rect2.bottom;
            if ((i5 <= i12 && i10 < i12) || i10 <= i11) {
                b2 = 0;
            }
        }
        if (i2 == 1) {
            return b2 < 0 || (b2 == 0 && i4 * i6 < 0);
        }
        if (i2 == 2) {
            return b2 > 0 || (b2 == 0 && i4 * i6 > 0);
        }
        if (i2 == 17) {
            return i4 < 0;
        }
        if (i2 == 33) {
            return b2 < 0;
        }
        if (i2 == 66) {
            return i4 > 0;
        }
        if (i2 == 130) {
            return b2 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i2 + T());
    }

    public void C1(int i2) {
        getScrollingChildHelper().r(i2);
    }

    public void D(View view) {
        d0 d0VarL0 = l0(view);
        N0(view);
        Adapter adapter = this.v;
        if (adapter != null && d0VarL0 != null) {
            adapter.C(d0VarL0);
        }
        List list = this.M;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((q) this.M.get(size)).b(view);
            }
        }
    }

    public void D0(int i2) {
        if (this.w == null) {
            return;
        }
        setScrollState(2);
        this.w.y1(i2);
        awakenScrollBars();
    }

    public void D1() {
        setScrollState(0);
        E1();
    }

    public final void E() {
        int i2 = this.J;
        this.J = 0;
        if (i2 == 0 || !A0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        h0.b(accessibilityEventObtain, i2);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    public void E0() {
        int iJ = this.o.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            ((p) this.o.i(i2).getLayoutParams()).c = true;
        }
        this.e.s();
    }

    public final void E1() {
        this.o0.f();
        o oVar = this.w;
        if (oVar != null) {
            oVar.L1();
        }
    }

    public void F() {
        if (this.v == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.w == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.r0.j = false;
        boolean z2 = this.G0 && !(this.H0 == getWidth() && this.I0 == getHeight());
        this.H0 = 0;
        this.I0 = 0;
        this.G0 = false;
        if (this.r0.e == 1) {
            G();
            this.w.A1(this);
            H();
        } else if (this.n.q() || z2 || this.w.p0() != getWidth() || this.w.X() != getHeight()) {
            this.w.A1(this);
            H();
        } else {
            this.w.A1(this);
        }
        I();
    }

    public void F0() {
        int iJ = this.o.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            d0 d0VarL0 = l0(this.o.i(i2));
            if (d0VarL0 != null && !d0VarL0.M()) {
                d0VarL0.b(6);
            }
        }
        E0();
        this.e.t();
    }

    public void F1(Adapter adapter, boolean z2) {
        setLayoutFrozen(false);
        r1(adapter, true, z2);
        X0(true);
        requestLayout();
    }

    public final void G() {
        this.r0.a(1);
        U(this.r0);
        this.r0.j = false;
        z1();
        this.p.f();
        O0();
        W0();
        m1();
        a0 a0Var = this.r0;
        a0Var.i = a0Var.k && this.v0;
        this.v0 = false;
        this.u0 = false;
        a0Var.h = a0Var.l;
        a0Var.f = this.v.g();
        Z(this.z0);
        if (this.r0.k) {
            int iG = this.o.g();
            for (int i2 = 0; i2 < iG; i2++) {
                d0 d0VarL0 = l0(this.o.f(i2));
                if (!d0VarL0.M() && (!d0VarL0.w() || this.v.k())) {
                    this.p.e(d0VarL0, this.W.u(this.r0, d0VarL0, l.e(d0VarL0), d0VarL0.r()));
                    if (this.r0.i && d0VarL0.B() && !d0VarL0.y() && !d0VarL0.M() && !d0VarL0.w()) {
                        this.p.c(h0(d0VarL0), d0VarL0);
                    }
                }
            }
        }
        if (this.r0.l) {
            n1();
            a0 a0Var2 = this.r0;
            boolean z2 = a0Var2.g;
            a0Var2.g = false;
            this.w.Y0(this.e, a0Var2);
            this.r0.g = z2;
            for (int i3 = 0; i3 < this.o.g(); i3++) {
                d0 d0VarL1 = l0(this.o.f(i3));
                if (!d0VarL1.M() && !this.p.i(d0VarL1)) {
                    int iE = l.e(d0VarL1);
                    boolean zS = d0VarL1.s(8192);
                    if (!zS) {
                        iE |= 4096;
                    }
                    l.c cVarU = this.W.u(this.r0, d0VarL1, iE, d0VarL1.r());
                    if (zS) {
                        Z0(d0VarL1, cVarU);
                    } else {
                        this.p.a(d0VarL1, cVarU);
                    }
                }
            }
            w();
        } else {
            w();
        }
        P0();
        B1(false);
        this.r0.e = 2;
    }

    public final void G0(int i2, int i3, MotionEvent motionEvent, int i4) {
        o oVar = this.w;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.H) {
            return;
        }
        int[] iArr = this.D0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zL = oVar.l();
        boolean zM = this.w.m();
        A1(zM ? (zL ? 1 : 0) | 2 : zL ? 1 : 0, i4);
        if (J(zL ? i2 : 0, zM ? i3 : 0, this.D0, this.B0, i4)) {
            int[] iArr2 = this.D0;
            i2 -= iArr2[0];
            i3 -= iArr2[1];
        }
        o1(zL ? i2 : 0, zM ? i3 : 0, motionEvent, i4);
        androidx.recyclerview.widget.h hVar = this.p0;
        if (hVar != null && (i2 != 0 || i3 != 0)) {
            hVar.f(this, i2, i3);
        }
        C1(i4);
    }

    public void G1(int i2, int i3, Object obj) {
        int i4;
        int iJ = this.o.j();
        int i5 = i2 + i3;
        for (int i6 = 0; i6 < iJ; i6++) {
            View viewI = this.o.i(i6);
            d0 d0VarL0 = l0(viewI);
            if (d0VarL0 != null && !d0VarL0.M() && (i4 = d0VarL0.c) >= i2 && i4 < i5) {
                d0VarL0.b(2);
                d0VarL0.a(obj);
                ((p) viewI.getLayoutParams()).c = true;
            }
        }
        this.e.M(i2, i3);
    }

    public final void H() {
        z1();
        O0();
        this.r0.a(6);
        this.n.j();
        this.r0.f = this.v.g();
        this.r0.d = 0;
        if (this.m != null && this.v.d()) {
            Parcelable parcelable = this.m.m;
            if (parcelable != null) {
                this.w.d1(parcelable);
            }
            this.m = null;
        }
        a0 a0Var = this.r0;
        a0Var.h = false;
        this.w.Y0(this.e, a0Var);
        a0 a0Var2 = this.r0;
        a0Var2.g = false;
        a0Var2.k = a0Var2.k && this.W != null;
        a0Var2.e = 4;
        P0();
        B1(false);
    }

    public void H0(int i2) {
        int iG = this.o.g();
        for (int i3 = 0; i3 < iG; i3++) {
            this.o.f(i3).offsetLeftAndRight(i2);
        }
    }

    public final void I() {
        this.r0.a(4);
        z1();
        O0();
        a0 a0Var = this.r0;
        a0Var.e = 1;
        if (a0Var.k) {
            for (int iG = this.o.g() - 1; iG >= 0; iG--) {
                d0 d0VarL0 = l0(this.o.f(iG));
                if (!d0VarL0.M()) {
                    long jH0 = h0(d0VarL0);
                    l.c cVarT = this.W.t(this.r0, d0VarL0);
                    d0 d0VarG = this.p.g(jH0);
                    if (d0VarG == null || d0VarG.M()) {
                        this.p.d(d0VarL0, cVarT);
                    } else {
                        boolean zH = this.p.h(d0VarG);
                        boolean zH2 = this.p.h(d0VarL0);
                        if (zH && d0VarG == d0VarL0) {
                            this.p.d(d0VarL0, cVarT);
                        } else {
                            l.c cVarN = this.p.n(d0VarG);
                            this.p.d(d0VarL0, cVarT);
                            l.c cVarM = this.p.m(d0VarL0);
                            if (cVarN == null) {
                                r0(jH0, d0VarL0, d0VarG);
                            } else {
                                q(d0VarG, d0VarL0, cVarN, cVarM, zH, zH2);
                            }
                        }
                    }
                }
            }
            this.p.o(this.J0);
        }
        this.w.m1(this.e);
        a0 a0Var2 = this.r0;
        a0Var2.c = a0Var2.f;
        this.N = false;
        this.O = false;
        a0Var2.k = false;
        a0Var2.l = false;
        this.w.h = false;
        ArrayList arrayList = this.e.b;
        if (arrayList != null) {
            arrayList.clear();
        }
        o oVar = this.w;
        if (oVar.n) {
            oVar.m = 0;
            oVar.n = false;
            this.e.K();
        }
        this.w.Z0(this.r0);
        P0();
        B1(false);
        this.p.f();
        int[] iArr = this.z0;
        if (B(iArr[0], iArr[1])) {
            M(0, 0);
        }
        a1();
        k1();
    }

    public void I0(int i2) {
        int iG = this.o.g();
        for (int i3 = 0; i3 < iG; i3++) {
            this.o.f(i3).offsetTopAndBottom(i2);
        }
    }

    public boolean J(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().d(i2, i3, iArr, iArr2, i4);
    }

    public void J0(int i2, int i3) {
        int iJ = this.o.j();
        for (int i4 = 0; i4 < iJ; i4++) {
            d0 d0VarL0 = l0(this.o.i(i4));
            if (d0VarL0 != null && !d0VarL0.M() && d0VarL0.c >= i2) {
                d0VarL0.D(i3, false);
                this.r0.g = true;
            }
        }
        this.e.u(i2, i3);
        requestLayout();
    }

    public final void K(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().e(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    public void K0(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int iJ = this.o.j();
        if (i2 < i3) {
            i6 = -1;
            i5 = i2;
            i4 = i3;
        } else {
            i4 = i2;
            i5 = i3;
            i6 = 1;
        }
        for (int i8 = 0; i8 < iJ; i8++) {
            d0 d0VarL0 = l0(this.o.i(i8));
            if (d0VarL0 != null && (i7 = d0VarL0.c) >= i5 && i7 <= i4) {
                if (i7 == i2) {
                    d0VarL0.D(i3 - i2, false);
                } else {
                    d0VarL0.D(i6, false);
                }
                this.r0.g = true;
            }
        }
        this.e.v(i2, i3);
        requestLayout();
    }

    public void L(int i2) {
        o oVar = this.w;
        if (oVar != null) {
            oVar.f1(i2);
        }
        S0(i2);
        t tVar = this.s0;
        if (tVar != null) {
            tVar.a(this, i2);
        }
        List list = this.t0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((t) this.t0.get(size)).a(this, i2);
            }
        }
    }

    public void L0(int i2, int i3, boolean z2) {
        int i4 = i2 + i3;
        int iJ = this.o.j();
        for (int i5 = 0; i5 < iJ; i5++) {
            d0 d0VarL0 = l0(this.o.i(i5));
            if (d0VarL0 != null && !d0VarL0.M()) {
                int i6 = d0VarL0.c;
                if (i6 >= i4) {
                    d0VarL0.D(-i3, z2);
                    this.r0.g = true;
                } else if (i6 >= i2) {
                    d0VarL0.i(i2 - 1, -i3, z2);
                    this.r0.g = true;
                }
            }
        }
        this.e.w(i2, i3, z2);
        requestLayout();
    }

    public void M(int i2, int i3) {
        this.Q++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i2, scrollY - i3);
        T0(i2, i3);
        t tVar = this.s0;
        if (tVar != null) {
            tVar.b(this, i2, i3);
        }
        List list = this.t0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((t) this.t0.get(size)).b(this, i2, i3);
            }
        }
        this.Q--;
    }

    public void N() {
        int i2;
        int size = this.E0.size();
        while (true) {
            size--;
            List list = this.E0;
            if (size < 0) {
                list.clear();
                return;
            }
            d0 d0Var = (d0) list.get(size);
            if (d0Var.a.getParent() == this && !d0Var.M() && (i2 = d0Var.q) != -1) {
                nm3.c0(d0Var.a, i2);
                d0Var.q = -1;
            }
        }
    }

    public final boolean O(MotionEvent motionEvent) {
        s sVar = this.A;
        if (sVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return Y(motionEvent);
        }
        sVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.A = null;
        }
        return true;
    }

    public void O0() {
        this.P++;
    }

    public void P() {
        if (this.V != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.R.a(this, 3);
        this.V = edgeEffectA;
        if (this.q) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void P0() {
        Q0(true);
    }

    public void Q() {
        if (this.S != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.R.a(this, 0);
        this.S = edgeEffectA;
        if (this.q) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void Q0(boolean z2) {
        int i2 = this.P - 1;
        this.P = i2;
        if (i2 < 1) {
            this.P = 0;
            if (z2) {
                E();
                N();
            }
        }
    }

    public void R() {
        if (this.U != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.R.a(this, 2);
        this.U = edgeEffectA;
        if (this.q) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void R0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.b0) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.b0 = motionEvent.getPointerId(i2);
            int x2 = (int) (motionEvent.getX(i2) + 0.5f);
            this.f0 = x2;
            this.d0 = x2;
            int y2 = (int) (motionEvent.getY(i2) + 0.5f);
            this.g0 = y2;
            this.e0 = y2;
        }
    }

    public void S() {
        if (this.T != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.R.a(this, 1);
        this.T = edgeEffectA;
        if (this.q) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public String T() {
        return " " + super.toString() + ", adapter:" + this.v + ", layout:" + this.w + ", context:" + getContext();
    }

    public final void U(a0 a0Var) {
        if (getScrollState() != 2) {
            a0Var.p = 0;
            a0Var.q = 0;
        } else {
            OverScroller overScroller = this.o0.m;
            a0Var.p = overScroller.getFinalX() - overScroller.getCurrX();
            a0Var.q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    public void U0() {
        if (this.x0 || !this.B) {
            return;
        }
        nm3.Q(this, this.F0);
        this.x0 = true;
    }

    public View V(float f2, float f3) {
        for (int iG = this.o.g() - 1; iG >= 0; iG--) {
            View viewF = this.o.f(iG);
            float translationX = viewF.getTranslationX();
            float translationY = viewF.getTranslationY();
            if (f2 >= viewF.getLeft() + translationX && f2 <= viewF.getRight() + translationX && f3 >= viewF.getTop() + translationY && f3 <= viewF.getBottom() + translationY) {
                return viewF;
            }
        }
        return null;
    }

    public final boolean V0() {
        return this.W != null && this.w.M1();
    }

    public View W(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final void W0() {
        boolean z2;
        if (this.N) {
            this.n.y();
            if (this.O) {
                this.w.T0(this);
            }
        }
        boolean zV0 = V0();
        androidx.recyclerview.widget.a aVar = this.n;
        if (zV0) {
            aVar.w();
        } else {
            aVar.j();
        }
        boolean z3 = this.u0 || this.v0;
        this.r0.k = this.E && this.W != null && ((z2 = this.N) || z3 || this.w.h) && (!z2 || this.v.k());
        a0 a0Var = this.r0;
        a0Var.l = a0Var.k && z3 && !this.N && V0();
    }

    public d0 X(View view) {
        View viewW = W(view);
        if (viewW == null) {
            return null;
        }
        return k0(viewW);
    }

    public void X0(boolean z2) {
        this.O = z2 | this.O;
        this.N = true;
        F0();
    }

    public final boolean Y(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.z.size();
        for (int i2 = 0; i2 < size; i2++) {
            s sVar = (s) this.z.get(i2);
            if (sVar.c(this, motionEvent) && action != 3) {
                this.A = sVar;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    public final void Y0(float f2, float f3, float f4, float f5) {
        boolean z2;
        boolean z3 = true;
        if (f3 >= 0.0f) {
            if (f3 > 0.0f) {
                R();
                mo0.a(this.U, f3 / getWidth(), f4 / getHeight());
            } else {
                z2 = false;
            }
            if (f5 < 0.0f) {
                S();
                mo0.a(this.T, (-f5) / getHeight(), f2 / getWidth());
            } else if (f5 > 0.0f) {
                P();
                mo0.a(this.V, f5 / getHeight(), 1.0f - (f2 / getWidth()));
            } else {
                z3 = z2;
            }
            if (z3 && f3 == 0.0f && f5 == 0.0f) {
                return;
            }
            nm3.P(this);
        }
        Q();
        mo0.a(this.S, (-f3) / getWidth(), 1.0f - (f4 / getHeight()));
        z2 = true;
        if (f5 < 0.0f) {
            S();
            mo0.a(this.T, (-f5) / getHeight(), f2 / getWidth());
        } else if (f5 > 0.0f) {
            P();
            mo0.a(this.V, f5 / getHeight(), 1.0f - (f2 / getWidth()));
        } else {
            z3 = z2;
        }
        if (z3) {
        }
        nm3.P(this);
    }

    public final void Z(int[] iArr) {
        int iG = this.o.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < iG; i4++) {
            d0 d0VarL0 = l0(this.o.f(i4));
            if (!d0VarL0.M()) {
                int iP = d0VarL0.p();
                if (iP < i2) {
                    i2 = iP;
                }
                if (iP > i3) {
                    i3 = iP;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    public void Z0(d0 d0Var, l.c cVar) {
        d0Var.I(0, 8192);
        if (this.r0.i && d0Var.B() && !d0Var.y() && !d0Var.M()) {
            this.p.c(h0(d0Var), d0Var);
        }
        this.p.e(d0Var, cVar);
    }

    public final void a1() {
        View viewFindViewById;
        if (!this.n0 || this.v == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!Q0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.o.n(focusedChild)) {
                    return;
                }
            } else if (this.o.g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewB0 = null;
        d0 d0VarD0 = (this.r0.n == -1 || !this.v.k()) ? null : d0(this.r0.n);
        if (d0VarD0 != null && !this.o.n(d0VarD0.a) && d0VarD0.a.hasFocusable()) {
            viewB0 = d0VarD0.a;
        } else if (this.o.g() > 0) {
            viewB0 = b0();
        }
        if (viewB0 != null) {
            int i2 = this.r0.o;
            if (i2 != -1 && (viewFindViewById = viewB0.findViewById(i2)) != null && viewFindViewById.isFocusable()) {
                viewB0 = viewFindViewById;
            }
            viewB0.requestFocus();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i2, int i3) {
        o oVar = this.w;
        if (oVar == null || !oVar.G0(this, arrayList, i2, i3)) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    public final View b0() {
        d0 d0VarC0;
        a0 a0Var = this.r0;
        int i2 = a0Var.m;
        if (i2 == -1) {
            i2 = 0;
        }
        int iB = a0Var.b();
        for (int i3 = i2; i3 < iB; i3++) {
            d0 d0VarC1 = c0(i3);
            if (d0VarC1 == null) {
                break;
            }
            if (d0VarC1.a.hasFocusable()) {
                return d0VarC1.a;
            }
        }
        int iMin = Math.min(iB, i2);
        do {
            iMin--;
            if (iMin < 0 || (d0VarC0 = c0(iMin)) == null) {
                return null;
            }
        } while (!d0VarC0.a.hasFocusable());
        return d0VarC0.a;
    }

    public final void b1() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.S;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.S.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.T;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.T.isFinished();
        }
        EdgeEffect edgeEffect3 = this.U;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.U.isFinished();
        }
        EdgeEffect edgeEffect4 = this.V;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.V.isFinished();
        }
        if (zIsFinished) {
            nm3.P(this);
        }
    }

    public d0 c0(int i2) {
        d0 d0Var = null;
        if (this.N) {
            return null;
        }
        int iJ = this.o.j();
        for (int i3 = 0; i3 < iJ; i3++) {
            d0 d0VarL0 = l0(this.o.i(i3));
            if (d0VarL0 != null && !d0VarL0.y() && g0(d0VarL0) == i2) {
                if (!this.o.n(d0VarL0.a)) {
                    return d0VarL0;
                }
                d0Var = d0VarL0;
            }
        }
        return d0Var;
    }

    public void c1() {
        l lVar = this.W;
        if (lVar != null) {
            lVar.k();
        }
        o oVar = this.w;
        if (oVar != null) {
            oVar.l1(this.e);
            this.w.m1(this.e);
        }
        this.e.c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof p) && this.w.n((p) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        o oVar = this.w;
        if (oVar != null && oVar.l()) {
            return this.w.r(this.r0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        o oVar = this.w;
        if (oVar != null && oVar.l()) {
            return this.w.s(this.r0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        o oVar = this.w;
        if (oVar != null && oVar.l()) {
            return this.w.t(this.r0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        o oVar = this.w;
        if (oVar != null && oVar.m()) {
            return this.w.u(this.r0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        o oVar = this.w;
        if (oVar != null && oVar.m()) {
            return this.w.v(this.r0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        o oVar = this.w;
        if (oVar != null && oVar.m()) {
            return this.w.w(this.r0);
        }
        return 0;
    }

    public d0 d0(long j2) {
        Adapter adapter = this.v;
        d0 d0Var = null;
        if (adapter != null && adapter.k()) {
            int iJ = this.o.j();
            for (int i2 = 0; i2 < iJ; i2++) {
                d0 d0VarL0 = l0(this.o.i(i2));
                if (d0VarL0 != null && !d0VarL0.y() && d0VarL0.n() == j2) {
                    if (!this.o.n(d0VarL0.a)) {
                        return d0VarL0;
                    }
                    d0Var = d0VarL0;
                }
            }
        }
        return d0Var;
    }

    public boolean d1(View view) {
        z1();
        boolean zR = this.o.r(view);
        if (zR) {
            d0 d0VarL0 = l0(view);
            this.e.J(d0VarL0);
            this.e.C(d0VarL0);
        }
        B1(!zR);
        return zR;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return getScrollingChildHelper().a(f2, f3, z2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().b(f2, f3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i2, i3, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().f(i2, i3, i4, i5, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z2;
        super.draw(canvas);
        int size = this.y.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            ((n) this.y.get(i2)).k(canvas, this, this.r0);
        }
        EdgeEffect edgeEffect = this.S;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.q ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.S;
            z2 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.T;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.q) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.T;
            z2 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.U;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.q ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.U;
            z2 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.V;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.q) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.V;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 |= z3;
            canvas.restoreToCount(iSave4);
        }
        if ((z2 || this.W == null || this.y.size() <= 0 || !this.W.p()) ? z2 : true) {
            nm3.P(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public void e(int i2, int i3) {
        if (i2 < 0) {
            Q();
            if (this.S.isFinished()) {
                this.S.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            R();
            if (this.U.isFinished()) {
                this.U.onAbsorb(i2);
            }
        }
        if (i3 < 0) {
            S();
            if (this.T.isFinished()) {
                this.T.onAbsorb(-i3);
            }
        } else if (i3 > 0) {
            P();
            if (this.V.isFinished()) {
                this.V.onAbsorb(i3);
            }
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        nm3.P(this);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    public d0 e0(int i2, boolean z2) {
        int iJ = this.o.j();
        d0 d0Var = null;
        for (int i3 = 0; i3 < iJ; i3++) {
            d0 d0VarL0 = l0(this.o.i(i3));
            if (d0VarL0 != null && !d0VarL0.y()) {
                if (z2) {
                    if (d0VarL0.c != i2) {
                        continue;
                    } else {
                        if (this.o.n(d0VarL0.a)) {
                            return d0VarL0;
                        }
                        d0Var = d0VarL0;
                    }
                } else if (d0VarL0.p() != i2) {
                    continue;
                } else {
                    if (this.o.n(d0VarL0.a)) {
                        return d0VarL0;
                    }
                    d0Var = d0VarL0;
                }
            }
        }
        return d0Var;
    }

    public void e1(n nVar) {
        o oVar = this.w;
        if (oVar != null) {
            oVar.h("Cannot remove item decoration during a scroll  or layout");
        }
        this.y.remove(nVar);
        if (this.y.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        E0();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean f0(int i2, int i3) {
        o oVar = this.w;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.H) {
            return false;
        }
        int iL = oVar.l();
        boolean zM = this.w.m();
        if (iL == 0 || Math.abs(i2) < this.j0) {
            i2 = 0;
        }
        if (!zM || Math.abs(i3) < this.j0) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        float f2 = i2;
        float f3 = i3;
        if (!dispatchNestedPreFling(f2, f3)) {
            boolean z2 = iL != 0 || zM;
            dispatchNestedFling(f2, f3, z2);
            r rVar = this.i0;
            if (rVar != null && rVar.a(i2, i3)) {
                return true;
            }
            if (z2) {
                if (zM) {
                    iL = (iL == true ? 1 : 0) | 2;
                }
                A1(iL, 1);
                int i4 = this.k0;
                int iMax = Math.max(-i4, Math.min(i2, i4));
                int i5 = this.k0;
                this.o0.b(iMax, Math.max(-i5, Math.min(i3, i5)));
                return true;
            }
        }
        return false;
    }

    public void f1(q qVar) {
        List list = this.M;
        if (list == null) {
            return;
        }
        list.remove(qVar);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i2) {
        View viewK0;
        boolean z2;
        View viewR0 = this.w.R0(view, i2);
        if (viewR0 != null) {
            return viewR0;
        }
        boolean z3 = (this.v == null || this.w == null || B0() || this.H) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z3 && (i2 == 2 || i2 == 1)) {
            if (this.w.m()) {
                int i3 = i2 == 2 ? 130 : 33;
                z2 = focusFinder.findNextFocus(this, view, i3) == null;
                if (P0) {
                    i2 = i3;
                }
            } else {
                z2 = false;
            }
            if (!z2 && this.w.l()) {
                int i4 = (this.w.a0() == 1) ^ (i2 == 2) ? 66 : 17;
                boolean z4 = focusFinder.findNextFocus(this, view, i4) == null;
                if (P0) {
                    i2 = i4;
                }
                z2 = z4;
            }
            if (z2) {
                y();
                if (W(view) == null) {
                    return null;
                }
                z1();
                this.w.K0(view, i2, this.e, this.r0);
                B1(false);
            }
            viewK0 = focusFinder.findNextFocus(this, view, i2);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i2);
            if (viewFindNextFocus == null && z3) {
                y();
                if (W(view) == null) {
                    return null;
                }
                z1();
                viewK0 = this.w.K0(view, i2, this.e, this.r0);
                B1(false);
            } else {
                viewK0 = viewFindNextFocus;
            }
        }
        if (viewK0 == null || viewK0.hasFocusable()) {
            return C0(view, viewK0, i2) ? viewK0 : super.focusSearch(view, i2);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i2);
        }
        j1(viewK0, null);
        return view;
    }

    public int g0(d0 d0Var) {
        if (d0Var.s(524) || !d0Var.v()) {
            return -1;
        }
        return this.n.e(d0Var.c);
    }

    public void g1(s sVar) {
        this.z.remove(sVar);
        if (this.A == sVar) {
            this.A = null;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        o oVar = this.w;
        if (oVar != null) {
            return oVar.E();
        }
        ny1.a("RecyclerView has no LayoutManager", T());
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        o oVar = this.w;
        if (oVar != null) {
            return oVar.F(getContext(), attributeSet);
        }
        ny1.a("RecyclerView has no LayoutManager", T());
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public Adapter getAdapter() {
        return this.v;
    }

    @Override // android.view.View
    public int getBaseline() {
        o oVar = this.w;
        return oVar != null ? oVar.H() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        return super.getChildDrawingOrder(i2, i3);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.q;
    }

    public androidx.recyclerview.widget.o getCompatAccessibilityDelegate() {
        return this.y0;
    }

    public k getEdgeEffectFactory() {
        return this.R;
    }

    public l getItemAnimator() {
        return this.W;
    }

    public int getItemDecorationCount() {
        return this.y.size();
    }

    public o getLayoutManager() {
        return this.w;
    }

    public int getMaxFlingVelocity() {
        return this.k0;
    }

    public int getMinFlingVelocity() {
        return this.j0;
    }

    public long getNanoTime() {
        if (O0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public r getOnFlingListener() {
        return this.i0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.n0;
    }

    public u getRecycledViewPool() {
        return this.e.i();
    }

    public int getScrollState() {
        return this.a0;
    }

    public long h0(d0 d0Var) {
        return this.v.k() ? d0Var.n() : d0Var.c;
    }

    public void h1(t tVar) {
        List list = this.t0;
        if (list != null) {
            list.remove(tVar);
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public int i0(View view) {
        d0 d0VarL0 = l0(view);
        if (d0VarL0 != null) {
            return d0VarL0.j();
        }
        return -1;
    }

    public void i1() {
        d0 d0Var;
        int iG = this.o.g();
        for (int i2 = 0; i2 < iG; i2++) {
            View viewF = this.o.f(i2);
            d0 d0VarK0 = k0(viewF);
            if (d0VarK0 != null && (d0Var = d0VarK0.i) != null) {
                View view = d0Var.a;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.B;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.H;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public final void j(d0 d0Var) {
        View view = d0Var.a;
        boolean z2 = view.getParent() == this;
        this.e.J(k0(view));
        if (d0Var.A()) {
            this.o.c(view, -1, view.getLayoutParams(), true);
            return;
        }
        androidx.recyclerview.widget.c cVar = this.o;
        if (z2) {
            cVar.k(view);
        } else {
            cVar.b(view, true);
        }
    }

    public int j0(View view) {
        d0 d0VarL0 = l0(view);
        if (d0VarL0 != null) {
            return d0VarL0.p();
        }
        return -1;
    }

    public final void j1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.s.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof p) {
            p pVar = (p) layoutParams;
            if (!pVar.c) {
                Rect rect = pVar.b;
                Rect rect2 = this.s;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.s);
            offsetRectIntoDescendantCoords(view, this.s);
        }
        this.w.t1(this, view, this.s, !this.E, view2 == null);
    }

    public void k(n nVar) {
        l(nVar, -1);
    }

    public d0 k0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return l0(view);
        }
        l51.a("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final void k1() {
        a0 a0Var = this.r0;
        a0Var.n = -1L;
        a0Var.m = -1;
        a0Var.o = -1;
    }

    public void l(n nVar, int i2) {
        o oVar = this.w;
        if (oVar != null) {
            oVar.h("Cannot add item decoration during a scroll  or layout");
        }
        if (this.y.isEmpty()) {
            setWillNotDraw(false);
        }
        ArrayList arrayList = this.y;
        if (i2 < 0) {
            arrayList.add(nVar);
        } else {
            arrayList.add(i2, nVar);
        }
        E0();
        requestLayout();
    }

    public final void l1() {
        VelocityTracker velocityTracker = this.c0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        C1(0);
        b1();
    }

    public void m(q qVar) {
        List arrayList = this.M;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.M = arrayList;
        }
        arrayList.add(qVar);
    }

    public void m0(View view, Rect rect) {
        n0(view, rect);
    }

    public final void m1() {
        int iJ;
        View focusedChild = (this.n0 && hasFocus() && this.v != null) ? getFocusedChild() : null;
        d0 d0VarX = focusedChild != null ? X(focusedChild) : null;
        if (d0VarX == null) {
            k1();
            return;
        }
        this.r0.n = this.v.k() ? d0VarX.n() : -1L;
        a0 a0Var = this.r0;
        if (this.N) {
            iJ = -1;
        } else {
            iJ = d0VarX.y() ? d0VarX.d : d0VarX.j();
        }
        a0Var.m = iJ;
        this.r0.o = o0(d0VarX.a);
    }

    public void n(s sVar) {
        this.z.add(sVar);
    }

    public void n1() {
        int iJ = this.o.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            d0 d0VarL0 = l0(this.o.i(i2));
            if (!d0VarL0.M()) {
                d0VarL0.H();
            }
        }
    }

    public void o(t tVar) {
        List arrayList = this.t0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.t0 = arrayList;
        }
        arrayList.add(tVar);
    }

    public final int o0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    public boolean o1(int i2, int i3, MotionEvent motionEvent, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        y();
        if (this.v != null) {
            int[] iArr = this.D0;
            iArr[0] = 0;
            iArr[1] = 0;
            p1(i2, i3, iArr);
            int[] iArr2 = this.D0;
            int i9 = iArr2[0];
            int i10 = iArr2[1];
            i7 = i2 - i9;
            i8 = i3 - i10;
            i6 = i10;
            i5 = i9;
        } else {
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
        }
        if (!this.y.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.D0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        K(i5, i6, i7, i8, this.B0, i4, iArr3);
        int[] iArr4 = this.D0;
        int i11 = iArr4[0];
        int i12 = i7 - i11;
        int i13 = iArr4[1];
        int i14 = i8 - i13;
        boolean z2 = (i11 == 0 && i13 == 0) ? false : true;
        int i15 = this.f0;
        int[] iArr5 = this.B0;
        int i16 = iArr5[0];
        this.f0 = i15 - i16;
        int i17 = this.g0;
        int i18 = iArr5[1];
        this.g0 = i17 - i18;
        int[] iArr6 = this.C0;
        iArr6[0] = iArr6[0] + i16;
        iArr6[1] = iArr6[1] + i18;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !lt1.a(motionEvent, 8194)) {
                Y0(motionEvent.getX(), i12, motionEvent.getY(), i14);
            }
            x(i2, i3);
        }
        if (i5 != 0 || i6 != 0) {
            M(i5, i6);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z2 && i5 == 0 && i6 == 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.P = 0;
        this.B = true;
        this.E = this.E && !isLayoutRequested();
        o oVar = this.w;
        if (oVar != null) {
            oVar.A(this);
        }
        this.x0 = false;
        if (O0) {
            ThreadLocal threadLocal = androidx.recyclerview.widget.h.o;
            androidx.recyclerview.widget.h hVar = (androidx.recyclerview.widget.h) threadLocal.get();
            this.p0 = hVar;
            if (hVar == null) {
                this.p0 = new androidx.recyclerview.widget.h();
                Display displayQ = nm3.q(this);
                if (isInEditMode() || displayQ == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayQ.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                androidx.recyclerview.widget.h hVar2 = this.p0;
                hVar2.m = (long) (1.0E9f / refreshRate);
                threadLocal.set(hVar2);
            }
            this.p0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        androidx.recyclerview.widget.h hVar;
        super.onDetachedFromWindow();
        l lVar = this.W;
        if (lVar != null) {
            lVar.k();
        }
        D1();
        this.B = false;
        o oVar = this.w;
        if (oVar != null) {
            oVar.B(this, this.e);
        }
        this.E0.clear();
        removeCallbacks(this.F0);
        this.p.j();
        if (!O0 || (hVar = this.p0) == null) {
            return;
        }
        hVar.j(this);
        this.p0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.y.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((n) this.y.get(i2)).i(canvas, this, this.r0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        float axisValue;
        if (this.w != null && !this.H && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.w.m() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.w.l() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.w.m()) {
                    f2 = -axisValue2;
                } else if (this.w.l()) {
                    axisValue = axisValue2;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                }
            } else {
                f2 = 0.0f;
            }
            if (f2 != 0.0f || axisValue != 0.0f) {
                G0((int) (axisValue * this.l0), (int) (f2 * this.m0), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        if (this.H) {
            return false;
        }
        this.A = null;
        if (Y(motionEvent)) {
            u();
            return true;
        }
        o oVar = this.w;
        if (oVar == null) {
            return false;
        }
        boolean zL = oVar.l();
        boolean zM = this.w.m();
        VelocityTracker velocityTrackerObtain = this.c0;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.c0 = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.I) {
                this.I = false;
            }
            this.b0 = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.f0 = x2;
            this.d0 = x2;
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.g0 = y2;
            this.e0 = y2;
            if (this.a0 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                C1(1);
            }
            int[] iArr = this.C0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i2 = zL;
            if (zM) {
                i2 = (zL ? 1 : 0) | 2;
            }
            A1(i2, 0);
        } else if (actionMasked == 1) {
            this.c0.clear();
            C1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.b0);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.b0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.a0 != 1) {
                int i3 = x3 - this.d0;
                int i4 = y3 - this.e0;
                if (!zL || Math.abs(i3) <= this.h0) {
                    z2 = false;
                } else {
                    this.f0 = x3;
                    z2 = true;
                }
                if (zM && Math.abs(i4) > this.h0) {
                    this.g0 = y3;
                    z2 = true;
                }
                if (z2) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            u();
        } else if (actionMasked == 5) {
            this.b0 = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f0 = x4;
            this.d0 = x4;
            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.g0 = y4;
            this.e0 = y4;
        } else if (actionMasked == 6) {
            R0(motionEvent);
        }
        return this.a0 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        mf3.a("RV OnLayout");
        F();
        mf3.b();
        this.E = true;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        o oVar = this.w;
        if (oVar == null) {
            A(i2, i3);
            return;
        }
        boolean z2 = false;
        if (oVar.t0()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.w.a1(this.e, this.r0, i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z2 = true;
            }
            this.G0 = z2;
            if (z2 || this.v == null) {
                return;
            }
            if (this.r0.e == 1) {
                G();
            }
            this.w.B1(i2, i3);
            this.r0.j = true;
            H();
            this.w.E1(i2, i3);
            if (this.w.H1()) {
                this.w.B1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.r0.j = true;
                H();
                this.w.E1(i2, i3);
            }
            this.H0 = getMeasuredWidth();
            this.I0 = getMeasuredHeight();
            return;
        }
        if (this.C) {
            this.w.a1(this.e, this.r0, i2, i3);
            return;
        }
        if (this.K) {
            z1();
            O0();
            W0();
            P0();
            a0 a0Var = this.r0;
            if (a0Var.l) {
                a0Var.h = true;
            } else {
                this.n.j();
                this.r0.h = false;
            }
            this.K = false;
            B1(false);
        } else if (this.r0.l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        Adapter adapter = this.v;
        a0 a0Var2 = this.r0;
        if (adapter != null) {
            a0Var2.f = adapter.g();
        } else {
            a0Var2.f = 0;
        }
        z1();
        this.w.a1(this.e, this.r0, i2, i3);
        B1(false);
        this.r0.h = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (B0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.m = savedState;
        super.onRestoreInstanceState(savedState.a());
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.m;
        if (savedState2 != null) {
            savedState.b(savedState2);
            return savedState;
        }
        o oVar = this.w;
        if (oVar != null) {
            savedState.m = oVar.e1();
            return savedState;
        }
        savedState.m = null;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        y0();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00da A[PHI: r1
  0x00da: PHI (r1v45 int) = (r1v26 int), (r1v49 int) binds: [B:41:0x00c5, B:46:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        if (this.H || this.I) {
            return false;
        }
        if (O(motionEvent)) {
            u();
            return true;
        }
        o oVar = this.w;
        if (oVar == null) {
            return false;
        }
        boolean zL = oVar.l();
        boolean zM = this.w.m();
        if (this.c0 == null) {
            this.c0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.C0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.C0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.c0.addMovement(motionEventObtain);
                this.c0.computeCurrentVelocity(1000, this.k0);
                float f2 = zL ? -this.c0.getXVelocity(this.b0) : 0.0f;
                float f3 = zM ? -this.c0.getYVelocity(this.b0) : 0.0f;
                if ((f2 == 0.0f && f3 == 0.0f) || !f0((int) f2, (int) f3)) {
                    setScrollState(0);
                }
                l1();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.b0);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.b0 + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.f0 - x2;
                int iMax2 = this.g0 - y2;
                if (this.a0 != 1) {
                    if (zL) {
                        int i2 = this.h0;
                        iMax = iMax > 0 ? Math.max(0, iMax - i2) : Math.min(0, iMax + i2);
                        if (iMax != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    if (zM) {
                        int i3 = this.h0;
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i3) : Math.min(0, iMax2 + i3);
                        if (iMax2 != 0) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        setScrollState(1);
                    }
                }
                int i4 = iMax;
                int i5 = iMax2;
                if (this.a0 == 1) {
                    int[] iArr3 = this.D0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    if (J(zL ? i4 : 0, zM ? i5 : 0, iArr3, this.B0, 0)) {
                        int[] iArr4 = this.D0;
                        i4 -= iArr4[0];
                        i5 -= iArr4[1];
                        int[] iArr5 = this.C0;
                        int i6 = iArr5[0];
                        int[] iArr6 = this.B0;
                        iArr5[0] = i6 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.B0;
                    this.f0 = x2 - iArr7[0];
                    this.g0 = y2 - iArr7[1];
                    if (o1(zL ? i4 : 0, zM ? i5 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    androidx.recyclerview.widget.h hVar = this.p0;
                    if (hVar != null && (i4 != 0 || i5 != 0)) {
                        hVar.f(this, i4, i5);
                    }
                }
            } else if (actionMasked == 3) {
                u();
            } else if (actionMasked == 5) {
                this.b0 = motionEvent.getPointerId(actionIndex);
                int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f0 = x3;
                this.d0 = x3;
                int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.g0 = y3;
                this.e0 = y3;
            } else if (actionMasked == 6) {
                R0(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.b0 = motionEvent.getPointerId(0);
        int x4 = (int) (motionEvent.getX() + 0.5f);
        this.f0 = x4;
        this.d0 = x4;
        int y4 = (int) (motionEvent.getY() + 0.5f);
        this.g0 = y4;
        this.e0 = y4;
        int i7 = zL;
        if (zM) {
            i7 = (zL ? 1 : 0) | 2;
        }
        A1(i7, 0);
        this.c0.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public void p(d0 d0Var, l.c cVar, l.c cVar2) {
        d0Var.J(false);
        if (this.W.a(d0Var, cVar, cVar2)) {
            U0();
        }
    }

    public final String p0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    public void p1(int i2, int i3, int[] iArr) {
        z1();
        O0();
        mf3.a("RV Scroll");
        U(this.r0);
        int iX1 = i2 != 0 ? this.w.x1(i2, this.e, this.r0) : 0;
        int iZ1 = i3 != 0 ? this.w.z1(i3, this.e, this.r0) : 0;
        mf3.b();
        i1();
        P0();
        B1(false);
        if (iArr != null) {
            iArr[0] = iX1;
            iArr[1] = iZ1;
        }
    }

    public final void q(d0 d0Var, d0 d0Var2, l.c cVar, l.c cVar2, boolean z2, boolean z3) {
        d0Var.J(false);
        if (z2) {
            j(d0Var);
        }
        if (d0Var != d0Var2) {
            if (z3) {
                j(d0Var2);
            }
            d0Var.h = d0Var2;
            j(d0Var);
            this.e.J(d0Var);
            d0Var2.J(false);
            d0Var2.i = d0Var;
        }
        if (this.W.b(d0Var, d0Var2, cVar, cVar2)) {
            U0();
        }
    }

    public Rect q0(View view) {
        p pVar = (p) view.getLayoutParams();
        if (!pVar.c) {
            return pVar.b;
        }
        if (this.r0.e() && (pVar.b() || pVar.d())) {
            return pVar.b;
        }
        Rect rect = pVar.b;
        rect.set(0, 0, 0, 0);
        int size = this.y.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.s.set(0, 0, 0, 0);
            ((n) this.y.get(i2)).g(this.s, view, this, this.r0);
            int i3 = rect.left;
            Rect rect2 = this.s;
            rect.left = i3 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        pVar.c = false;
        return rect;
    }

    public void q1(int i2) {
        if (this.H) {
            return;
        }
        D1();
        o oVar = this.w;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.y1(i2);
            awakenScrollBars();
        }
    }

    public void r(d0 d0Var, l.c cVar, l.c cVar2) {
        j(d0Var);
        d0Var.J(false);
        if (this.W.c(d0Var, cVar, cVar2)) {
            U0();
        }
    }

    public final void r0(long j2, d0 d0Var, d0 d0Var2) {
        int iG = this.o.g();
        for (int i2 = 0; i2 < iG; i2++) {
            d0 d0VarL0 = l0(this.o.f(i2));
            if (d0VarL0 != d0Var && h0(d0VarL0) == j2) {
                Adapter adapter = this.v;
                if (adapter == null || !adapter.k()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + d0VarL0 + " \n View Holder 2:" + d0Var + T());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + d0VarL0 + " \n View Holder 2:" + d0Var + T());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + d0Var2 + " cannot be found but it is necessary for " + d0Var + T());
    }

    public final void r1(Adapter adapter, boolean z2, boolean z3) {
        Adapter adapter2 = this.v;
        if (adapter2 != null) {
            adapter2.G(this.c);
            this.v.z(this);
        }
        if (!z2 || z3) {
            c1();
        }
        this.n.y();
        Adapter adapter3 = this.v;
        this.v = adapter;
        if (adapter != null) {
            adapter.E(this.c);
            adapter.v(this);
        }
        o oVar = this.w;
        if (oVar != null) {
            oVar.F0(adapter3, this.v);
        }
        this.e.x(adapter3, this.v, z2);
        this.r0.g = true;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z2) {
        d0 d0VarL0 = l0(view);
        if (d0VarL0 != null) {
            if (d0VarL0.A()) {
                d0VarL0.f();
            } else if (!d0VarL0.M()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + d0VarL0 + T());
            }
        }
        view.clearAnimation();
        D(view);
        super.removeDetachedView(view, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.w.c1(this, this.r0, view, view2) && view2 != null) {
            j1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.w.s1(this, view, rect, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z2) {
        int size = this.z.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((s) this.z.get(i2)).e(z2);
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.F != 0 || this.H) {
            this.G = true;
        } else {
            super.requestLayout();
        }
    }

    public void s(String str) {
        if (B0()) {
            if (str == null) {
                ny1.a("Cannot call this method while RecyclerView is computing a layout or scrolling", T());
                return;
            } else {
                xu.a(str);
                return;
            }
        }
        if (this.Q > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + T()));
        }
    }

    public boolean s0() {
        return !this.E || this.N || this.n.p();
    }

    public boolean s1(d0 d0Var, int i2) {
        if (!B0()) {
            nm3.c0(d0Var.a, i2);
            return true;
        }
        d0Var.q = i2;
        this.E0.add(d0Var);
        return false;
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        o oVar = this.w;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.H) {
            return;
        }
        boolean zL = oVar.l();
        boolean zM = this.w.m();
        if (zL || zM) {
            if (!zL) {
                i2 = 0;
            }
            if (!zM) {
                i3 = 0;
            }
            o1(i2, i3, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (t1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.o oVar) {
        this.y0 = oVar;
        nm3.Y(this, oVar);
    }

    public void setAdapter(Adapter adapter) {
        setLayoutFrozen(false);
        r1(adapter, false, true);
        X0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(j jVar) {
        if (jVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z2) {
        if (z2 != this.q) {
            y0();
        }
        this.q = z2;
        super.setClipToPadding(z2);
        if (this.E) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(k kVar) {
        f82.b(kVar);
        this.R = kVar;
        y0();
    }

    public void setHasFixedSize(boolean z2) {
        this.C = z2;
    }

    public void setItemAnimator(l lVar) {
        l lVar2 = this.W;
        if (lVar2 != null) {
            lVar2.k();
            this.W.y(null);
        }
        this.W = lVar;
        if (lVar != null) {
            lVar.y(this.w0);
        }
    }

    public void setItemViewCacheSize(int i2) {
        this.e.G(i2);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z2) {
        suppressLayout(z2);
    }

    public void setLayoutManager(o oVar) {
        if (oVar == this.w) {
            return;
        }
        D1();
        if (this.w != null) {
            l lVar = this.W;
            if (lVar != null) {
                lVar.k();
            }
            this.w.l1(this.e);
            this.w.m1(this.e);
            this.e.c();
            if (this.B) {
                this.w.B(this, this.e);
            }
            this.w.F1(null);
            this.w = null;
        } else {
            this.e.c();
        }
        this.o.o();
        this.w = oVar;
        if (oVar != null) {
            if (oVar.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(oVar);
                String strT = oVar.b.T();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(strT);
                throw new IllegalArgumentException(sb.toString());
            }
            oVar.F1(this);
            if (this.B) {
                this.w.A(this);
            }
        }
        this.e.K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            py1.a("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        getScrollingChildHelper().m(z2);
    }

    public void setOnFlingListener(r rVar) {
        this.i0 = rVar;
    }

    @Deprecated
    public void setOnScrollListener(t tVar) {
        this.s0 = tVar;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.n0 = z2;
    }

    public void setRecycledViewPool(u uVar) {
        this.e.E(uVar);
    }

    public void setScrollState(int i2) {
        if (i2 == this.a0) {
            return;
        }
        this.a0 = i2;
        if (i2 != 2) {
            E1();
        }
        L(i2);
    }

    public void setScrollingTouchSlop(int i2) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 != 0) {
            if (i2 == 1) {
                this.h0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
        }
        this.h0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(b0 b0Var) {
        this.e.F(b0Var);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().o(i2);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z2) {
        if (z2 != this.H) {
            s("Do not suppressLayout in layout or scroll");
            if (z2) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.H = true;
                this.I = true;
                D1();
                return;
            }
            this.H = false;
            if (this.G && this.w != null && this.v != null) {
                requestLayout();
            }
            this.G = false;
        }
    }

    public boolean t(d0 d0Var) {
        l lVar = this.W;
        return lVar == null || lVar.g(d0Var, d0Var.r());
    }

    public final boolean t0() {
        int iG = this.o.g();
        for (int i2 = 0; i2 < iG; i2++) {
            d0 d0VarL0 = l0(this.o.f(i2));
            if (d0VarL0 != null && !d0VarL0.M() && d0VarL0.B()) {
                return true;
            }
        }
        return false;
    }

    public boolean t1(AccessibilityEvent accessibilityEvent) {
        if (!B0()) {
            return false;
        }
        int iA = accessibilityEvent != null ? h0.a(accessibilityEvent) : 0;
        this.J |= iA != 0 ? iA : 0;
        return true;
    }

    public final void u() {
        l1();
        setScrollState(0);
    }

    public void u0() {
        this.n = new androidx.recyclerview.widget.a(new f());
    }

    public void u1(int i2, int i3) {
        v1(i2, i3, null);
    }

    public final void v0() {
        if (nm3.u(this) == 0) {
            nm3.d0(this, 8);
        }
    }

    public void v1(int i2, int i3, Interpolator interpolator) {
        w1(i2, i3, interpolator, Integer.MIN_VALUE);
    }

    public void w() {
        int iJ = this.o.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            d0 d0VarL0 = l0(this.o.i(i2));
            if (!d0VarL0.M()) {
                d0VarL0.c();
            }
        }
        this.e.d();
    }

    public final void w0() {
        this.o = new androidx.recyclerview.widget.c(new e());
    }

    public void w1(int i2, int i3, Interpolator interpolator, int i4) {
        x1(i2, i3, interpolator, i4, false);
    }

    public void x(int i2, int i3) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.S;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            zIsFinished = false;
        } else {
            this.S.onRelease();
            zIsFinished = this.S.isFinished();
        }
        EdgeEffect edgeEffect2 = this.U;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.U.onRelease();
            zIsFinished |= this.U.isFinished();
        }
        EdgeEffect edgeEffect3 = this.T;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.T.onRelease();
            zIsFinished |= this.T.isFinished();
        }
        EdgeEffect edgeEffect4 = this.V;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.V.onRelease();
            zIsFinished |= this.V.isFinished();
        }
        if (zIsFinished) {
            nm3.P(this);
        }
    }

    public void x0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            av.a("Trying to set fast scroller without both required drawables.", T());
        } else {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.g(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(lb2.a), resources.getDimensionPixelSize(lb2.c), resources.getDimensionPixelOffset(lb2.b));
        }
    }

    public void x1(int i2, int i3, Interpolator interpolator, int i4, boolean z2) {
        o oVar = this.w;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.H) {
            return;
        }
        if (!oVar.l()) {
            i2 = 0;
        }
        if (!this.w.m()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        if (i4 != Integer.MIN_VALUE && i4 <= 0) {
            scrollBy(i2, i3);
            return;
        }
        if (z2) {
            int i5 = i2 != 0 ? 1 : 0;
            if (i3 != 0) {
                i5 |= 2;
            }
            A1(i5, 1);
        }
        this.o0.e(i2, i3, i4, interpolator);
    }

    public void y() {
        if (!this.E || this.N) {
            mf3.a("RV FullInvalidate");
            F();
            mf3.b();
            return;
        }
        if (this.n.p()) {
            if (!this.n.o(4) || this.n.o(11)) {
                if (this.n.p()) {
                    mf3.a("RV FullInvalidate");
                    F();
                    mf3.b();
                    return;
                }
                return;
            }
            mf3.a("RV PartialInvalidate");
            z1();
            O0();
            this.n.w();
            if (!this.G) {
                if (t0()) {
                    F();
                } else {
                    this.n.i();
                }
            }
            B1(true);
            P0();
            mf3.b();
        }
    }

    public void y0() {
        this.V = null;
        this.T = null;
        this.U = null;
        this.S = null;
    }

    public void y1(int i2) {
        if (this.H) {
            return;
        }
        o oVar = this.w;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.J1(this, this.r0, i2);
        }
    }

    public final void z(Context context, String str, AttributeSet attributeSet, int i2, int i3) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strP0 = p0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strP0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(o.class);
                try {
                    constructor = clsAsSubclass.getConstructor(R0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i2), Integer.valueOf(i3)};
                } catch (NoSuchMethodException e2) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e3) {
                        e3.initCause(e2);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strP0, e3);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((o) constructor.newInstance(objArr));
            } catch (ClassCastException e4) {
                bg2.a(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", strP0, e4);
            } catch (ClassNotFoundException e5) {
                bg2.a(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", strP0, e5);
            } catch (IllegalAccessException e6) {
                bg2.a(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", strP0, e6);
            } catch (InstantiationException e7) {
                bg2.a(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", strP0, e7);
            } catch (InvocationTargetException e8) {
                bg2.a(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", strP0, e8);
            }
        }
    }

    public void z0() {
        if (this.y.size() == 0) {
            return;
        }
        o oVar = this.w;
        if (oVar != null) {
            oVar.h("Cannot invalidate item decorations during a scroll or layout");
        }
        E0();
        requestLayout();
    }

    public void z1() {
        int i2 = this.F + 1;
        this.F = i2;
        if (i2 != 1 || this.H) {
            return;
        }
        this.G = false;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class p extends ViewGroup.MarginLayoutParams {
        public d0 a;
        public final Rect b;
        public boolean c;
        public boolean d;

        public p(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public int a() {
            return this.a.p();
        }

        public boolean b() {
            return this.a.B();
        }

        public boolean c() {
            return this.a.y();
        }

        public boolean d() {
            return this.a.w();
        }

        public p(int i, int i2) {
            super(i, i2);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public p(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public p(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }

        public p(p pVar) {
            super((ViewGroup.LayoutParams) pVar);
            this.b = new Rect();
            this.c = true;
            this.d = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public Parcelable m;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.m = parcel.readParcelable(classLoader == null ? o.class.getClassLoader() : classLoader);
        }

        public void b(SavedState savedState) {
            this.m = savedState.m;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.m, 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class z {
        public RecyclerView b;
        public o c;
        public boolean d;
        public boolean e;
        public View f;
        public boolean h;
        public int a = -1;
        public final a g = new a(0, 0);

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public interface b {
            PointF a(int i);
        }

        public PointF a(int i) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).a(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i) {
            return this.b.w.D(i);
        }

        public int c() {
            return this.b.w.K();
        }

        public int d(View view) {
            return this.b.j0(view);
        }

        public o e() {
            return this.c;
        }

        public int f() {
            return this.a;
        }

        public boolean g() {
            return this.d;
        }

        public boolean h() {
            return this.e;
        }

        public void i(PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        public void j(int i, int i2) {
            PointF pointFA;
            RecyclerView recyclerView = this.b;
            if (this.a == -1 || recyclerView == null) {
                r();
            }
            if (this.d && this.f == null && this.c != null && (pointFA = a(this.a)) != null) {
                float f = pointFA.x;
                if (f != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.p1((int) Math.signum(f), (int) Math.signum(pointFA.y), null);
                }
            }
            this.d = false;
            View view = this.f;
            if (view != null) {
                if (d(view) == this.a) {
                    o(this.f, recyclerView.r0, this.g);
                    this.g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f = null;
                }
            }
            if (this.e) {
                l(i, i2, recyclerView.r0, this.g);
                boolean zA = this.g.a();
                this.g.c(recyclerView);
                if (zA && this.e) {
                    this.d = true;
                    recyclerView.o0.d();
                }
            }
        }

        public void k(View view) {
            if (d(view) == f()) {
                this.f = view;
            }
        }

        public abstract void l(int i, int i2, a0 a0Var, a aVar);

        public abstract void m();

        public abstract void n();

        public abstract void o(View view, a0 a0Var, a aVar);

        public void p(int i) {
            this.a = i;
        }

        public void q(RecyclerView recyclerView, o oVar) {
            recyclerView.o0.f();
            if (this.h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.b = recyclerView;
            this.c = oVar;
            int i = this.a;
            if (i == -1) {
                py1.a("Invalid target position");
                return;
            }
            recyclerView.r0.a = i;
            this.e = true;
            this.d = true;
            this.f = b(f());
            m();
            this.b.o0.d();
            this.h = true;
        }

        public final void r() {
            if (this.e) {
                this.e = false;
                n();
                this.b.r0.a = -1;
                this.f = null;
                this.a = -1;
                this.d = false;
                this.c.g1(this);
                this.c = null;
                this.b = null;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static class a {
            public int a;
            public int b;
            public int c;
            public int d;
            public Interpolator e;
            public boolean f;
            public int g;

            public a(int i, int i2, int i3, Interpolator interpolator) {
                this.d = -1;
                this.f = false;
                this.g = 0;
                this.a = i;
                this.b = i2;
                this.c = i3;
                this.e = interpolator;
            }

            public boolean a() {
                return this.d >= 0;
            }

            public void b(int i) {
                this.d = i;
            }

            public void c(RecyclerView recyclerView) {
                int i = this.d;
                if (i >= 0) {
                    this.d = -1;
                    recyclerView.D0(i);
                    this.f = false;
                } else {
                    if (!this.f) {
                        this.g = 0;
                        return;
                    }
                    e();
                    recyclerView.o0.e(this.a, this.b, this.c, this.e);
                    int i2 = this.g + 1;
                    this.g = i2;
                    if (i2 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f = false;
                }
            }

            public void d(int i, int i2, int i3, Interpolator interpolator) {
                this.a = i;
                this.b = i2;
                this.c = i3;
                this.e = interpolator;
                this.f = true;
            }

            public final void e() {
                if (this.e != null && this.c < 1) {
                    xu.a("If you provide an interpolator, you must set a positive duration");
                } else {
                    if (this.c >= 1) {
                        return;
                    }
                    xu.a("Scroll duration must be a positive number");
                }
            }

            public a(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class Adapter {
        public final h a = new h();
        public boolean b = false;
        public StateRestorationPolicy c = StateRestorationPolicy.ALLOW;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public enum StateRestorationPolicy {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public boolean A(d0 d0Var) {
            return false;
        }

        public void E(i iVar) {
            this.a.registerObserver(iVar);
        }

        public void F(boolean z) {
            if (j()) {
                xu.a("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            } else {
                this.b = z;
            }
        }

        public void G(i iVar) {
            this.a.unregisterObserver(iVar);
        }

        public final void c(d0 d0Var, int i) {
            boolean z = d0Var.s == null;
            if (z) {
                d0Var.c = i;
                if (k()) {
                    d0Var.e = h(i);
                }
                d0Var.I(1, 519);
                mf3.a("RV OnBindView");
            }
            d0Var.s = this;
            x(d0Var, i, d0Var.r());
            if (z) {
                d0Var.d();
                ViewGroup.LayoutParams layoutParams = d0Var.a.getLayoutParams();
                if (layoutParams instanceof p) {
                    ((p) layoutParams).c = true;
                }
                mf3.b();
            }
        }

        public boolean d() {
            int i = g.a[this.c.ordinal()];
            return i != 1 && (i != 2 || g() > 0);
        }

        public final d0 e(ViewGroup viewGroup, int i) {
            try {
                mf3.a("RV CreateView");
                d0 d0VarY = y(viewGroup, i);
                if (d0VarY.a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                d0VarY.f = i;
                mf3.b();
                return d0VarY;
            } catch (Throwable th) {
                mf3.b();
                throw th;
            }
        }

        public int f(Adapter adapter, d0 d0Var, int i) {
            if (adapter == this) {
                return i;
            }
            return -1;
        }

        public abstract int g();

        public long h(int i) {
            return -1L;
        }

        public int i(int i) {
            return 0;
        }

        public final boolean j() {
            return this.a.a();
        }

        public final boolean k() {
            return this.b;
        }

        public final void l() {
            this.a.b();
        }

        public final void m(int i) {
            this.a.d(i, 1);
        }

        public final void n(int i, Object obj) {
            this.a.e(i, 1, obj);
        }

        public final void o(int i) {
            this.a.f(i, 1);
        }

        public final void p(int i, int i2) {
            this.a.c(i, i2);
        }

        public final void q(int i, int i2) {
            this.a.d(i, i2);
        }

        public final void r(int i, int i2, Object obj) {
            this.a.e(i, i2, obj);
        }

        public final void s(int i, int i2) {
            this.a.f(i, i2);
        }

        public final void t(int i, int i2) {
            this.a.g(i, i2);
        }

        public final void u(int i) {
            this.a.g(i, 1);
        }

        public abstract void w(d0 d0Var, int i);

        public void x(d0 d0Var, int i, List list) {
            w(d0Var, i);
        }

        public abstract d0 y(ViewGroup viewGroup, int i);

        public void B(d0 d0Var) {
        }

        public void C(d0 d0Var) {
        }

        public void D(d0 d0Var) {
        }

        public void v(RecyclerView recyclerView) {
        }

        public void z(RecyclerView recyclerView) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class l {
        public b a = null;
        public ArrayList b = new ArrayList();
        public long c = 120;
        public long d = 120;
        public long e = 250;
        public long f = 250;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public interface a {
            void a();
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public interface b {
            void a(d0 d0Var);
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static class c {
            public int a;
            public int b;
            public int c;
            public int d;

            public c a(d0 d0Var) {
                return b(d0Var, 0);
            }

            public c b(d0 d0Var, int i) {
                View view = d0Var.a;
                this.a = view.getLeft();
                this.b = view.getTop();
                this.c = view.getRight();
                this.d = view.getBottom();
                return this;
            }
        }

        public static int e(d0 d0Var) {
            int i = d0Var.j;
            int i2 = i & 14;
            if (d0Var.w()) {
                return 4;
            }
            if ((i & 4) == 0) {
                int iQ = d0Var.q();
                int iJ = d0Var.j();
                if (iQ != -1 && iJ != -1 && iQ != iJ) {
                    return i2 | 2048;
                }
            }
            return i2;
        }

        public void A(long j) {
            this.d = j;
        }

        public abstract boolean a(d0 d0Var, c cVar, c cVar2);

        public abstract boolean b(d0 d0Var, d0 d0Var2, c cVar, c cVar2);

        public abstract boolean c(d0 d0Var, c cVar, c cVar2);

        public abstract boolean d(d0 d0Var, c cVar, c cVar2);

        public abstract boolean f(d0 d0Var);

        public boolean g(d0 d0Var, List list) {
            return f(d0Var);
        }

        public final void h(d0 d0Var) {
            s(d0Var);
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(d0Var);
            }
        }

        public final void i() {
            int size = this.b.size();
            ArrayList arrayList = this.b;
            if (size <= 0) {
                arrayList.clear();
            } else {
                su1.a(arrayList.get(0));
                throw null;
            }
        }

        public abstract void j(d0 d0Var);

        public abstract void k();

        public long l() {
            return this.c;
        }

        public long m() {
            return this.f;
        }

        public long n() {
            return this.e;
        }

        public long o() {
            return this.d;
        }

        public abstract boolean p();

        public final boolean q(a aVar) {
            boolean zP = p();
            if (aVar != null) {
                if (!zP) {
                    aVar.a();
                    return zP;
                }
                this.b.add(aVar);
            }
            return zP;
        }

        public c r() {
            return new c();
        }

        public c t(a0 a0Var, d0 d0Var) {
            return r().a(d0Var);
        }

        public c u(a0 a0Var, d0 d0Var, int i, List list) {
            return r().a(d0Var);
        }

        public abstract void v();

        public void w(long j) {
            this.c = j;
        }

        public void x(long j) {
            this.f = j;
        }

        public void y(b bVar) {
            this.a = bVar;
        }

        public void z(long j) {
            this.e = j;
        }

        public void s(d0 d0Var) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class o {
        public androidx.recyclerview.widget.c a;
        public RecyclerView b;
        public final androidx.recyclerview.widget.s.b c;
        public final androidx.recyclerview.widget.s.b d;
        public androidx.recyclerview.widget.s e;
        public androidx.recyclerview.widget.s f;
        public z g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
        public boolean l;
        public int m;
        public boolean n;
        public int o;
        public int p;
        public int q;
        public int r;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements androidx.recyclerview.widget.s.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.s.b
            public View a(int i) {
                return o.this.J(i);
            }

            @Override // androidx.recyclerview.widget.s.b
            public int b(View view) {
                return o.this.R(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.s.b
            public int c() {
                return o.this.f0();
            }

            @Override // androidx.recyclerview.widget.s.b
            public int d() {
                return o.this.p0() - o.this.g0();
            }

            @Override // androidx.recyclerview.widget.s.b
            public int e(View view) {
                return o.this.U(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).rightMargin;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class b implements androidx.recyclerview.widget.s.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.s.b
            public View a(int i) {
                return o.this.J(i);
            }

            @Override // androidx.recyclerview.widget.s.b
            public int b(View view) {
                return o.this.V(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.s.b
            public int c() {
                return o.this.h0();
            }

            @Override // androidx.recyclerview.widget.s.b
            public int d() {
                return o.this.X() - o.this.e0();
            }

            @Override // androidx.recyclerview.widget.s.b
            public int e(View view) {
                return o.this.P(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).bottomMargin;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public interface c {
            void a(int i, int i2);
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public static class d {
            public int a;
            public int b;
            public boolean c;
            public boolean d;
        }

        public o() {
            a aVar = new a();
            this.c = aVar;
            b bVar = new b();
            this.d = bVar;
            this.e = new androidx.recyclerview.widget.s(aVar);
            this.f = new androidx.recyclerview.widget.s(bVar);
            this.h = false;
            this.i = false;
            this.j = false;
            this.k = true;
            this.l = true;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001b  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int L(int i, int i2, int i3, int i4, boolean z) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 >= 0) {
                    i2 = 1073741824;
                } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                    i2 = 0;
                    i4 = 0;
                } else {
                    i4 = iMax;
                }
            } else if (i4 >= 0) {
                i2 = 1073741824;
            } else {
                if (i4 != -1) {
                    if (i4 == -2) {
                        i2 = (i2 == Integer.MIN_VALUE || i2 == 1073741824) ? Integer.MIN_VALUE : 0;
                    } else {
                        i2 = 0;
                        i4 = 0;
                    }
                }
                i4 = iMax;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        public static d j0(Context context, AttributeSet attributeSet, int i, int i2) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hc2.a, i, i2);
            dVar.a = typedArrayObtainStyledAttributes.getInt(hc2.b, 1);
            dVar.b = typedArrayObtainStyledAttributes.getInt(hc2.l, 1);
            dVar.c = typedArrayObtainStyledAttributes.getBoolean(hc2.k, false);
            dVar.d = typedArrayObtainStyledAttributes.getBoolean(hc2.m, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static int o(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        public static boolean x0(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public void A(RecyclerView recyclerView) {
            this.i = true;
            H0(recyclerView);
        }

        public void A0(View view, int i, int i2, int i3, int i4) {
            p pVar = (p) view.getLayoutParams();
            Rect rect = pVar.b;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) pVar).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) pVar).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) pVar).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
        }

        public void A1(RecyclerView recyclerView) {
            B1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public void B(RecyclerView recyclerView, v vVar) {
            this.i = false;
            J0(recyclerView, vVar);
        }

        public void B0(View view, int i, int i2) {
            p pVar = (p) view.getLayoutParams();
            Rect rectQ0 = this.b.q0(view);
            int i3 = i + rectQ0.left + rectQ0.right;
            int i4 = i2 + rectQ0.top + rectQ0.bottom;
            int iL = L(p0(), q0(), f0() + g0() + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin + i3, ((ViewGroup.MarginLayoutParams) pVar).width, l());
            int iL2 = L(X(), Y(), h0() + e0() + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) pVar).height, m());
            if (G1(view, iL, iL2, pVar)) {
                view.measure(iL, iL2);
            }
        }

        public void B1(int i, int i2) {
            this.q = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.o = mode;
            if (mode == 0 && !RecyclerView.M0) {
                this.q = 0;
            }
            this.r = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.p = mode2;
            if (mode2 != 0 || RecyclerView.M0) {
                return;
            }
            this.r = 0;
        }

        public View C(View view) {
            View viewW;
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || (viewW = recyclerView.W(view)) == null || this.a.n(viewW)) {
                return null;
            }
            return viewW;
        }

        public void C0(int i, int i2) {
            View viewJ = J(i);
            if (viewJ != null) {
                y(i);
                i(viewJ, i2);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.b.toString());
            }
        }

        public void C1(int i, int i2) {
            this.b.setMeasuredDimension(i, i2);
        }

        public View D(int i) {
            int iK = K();
            for (int i2 = 0; i2 < iK; i2++) {
                View viewJ = J(i2);
                d0 d0VarL0 = RecyclerView.l0(viewJ);
                if (d0VarL0 != null && d0VarL0.p() == i && !d0VarL0.M() && (this.b.r0.e() || !d0VarL0.y())) {
                    return viewJ;
                }
            }
            return null;
        }

        public void D0(int i) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.H0(i);
            }
        }

        public void D1(Rect rect, int i, int i2) {
            C1(o(i, rect.width() + f0() + g0(), d0()), o(i2, rect.height() + h0() + e0(), c0()));
        }

        public abstract p E();

        public void E0(int i) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.I0(i);
            }
        }

        public void E1(int i, int i2) {
            int iK = K();
            if (iK == 0) {
                this.b.A(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < iK; i7++) {
                View viewJ = J(i7);
                Rect rect = this.b.s;
                Q(viewJ, rect);
                int i8 = rect.left;
                if (i8 < i5) {
                    i5 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i4) {
                    i4 = i11;
                }
            }
            this.b.s.set(i5, i6, i3, i4);
            D1(this.b.s, i, i2);
        }

        public p F(Context context, AttributeSet attributeSet) {
            return new p(context, attributeSet);
        }

        public void F1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.b = null;
                this.a = null;
                this.q = 0;
                this.r = 0;
            } else {
                this.b = recyclerView;
                this.a = recyclerView.o;
                this.q = recyclerView.getWidth();
                this.r = recyclerView.getHeight();
            }
            this.o = 1073741824;
            this.p = 1073741824;
        }

        public p G(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof p) {
                return new p((p) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new p((ViewGroup.MarginLayoutParams) layoutParams) : new p(layoutParams);
        }

        public boolean G0(RecyclerView recyclerView, ArrayList arrayList, int i, int i2) {
            return false;
        }

        public boolean G1(View view, int i, int i2, p pVar) {
            return (!view.isLayoutRequested() && this.k && x0(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) pVar).width) && x0(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public int H() {
            return -1;
        }

        public boolean H1() {
            return false;
        }

        public int I(View view) {
            return ((p) view.getLayoutParams()).b.bottom;
        }

        public boolean I1(View view, int i, int i2, p pVar) {
            return (this.k && x0(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) pVar).width) && x0(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public View J(int i) {
            androidx.recyclerview.widget.c cVar = this.a;
            if (cVar != null) {
                return cVar.f(i);
            }
            return null;
        }

        public void J0(RecyclerView recyclerView, v vVar) {
            I0(recyclerView);
        }

        public abstract void J1(RecyclerView recyclerView, a0 a0Var, int i);

        public int K() {
            androidx.recyclerview.widget.c cVar = this.a;
            if (cVar != null) {
                return cVar.g();
            }
            return 0;
        }

        public abstract View K0(View view, int i, v vVar, a0 a0Var);

        public void K1(z zVar) {
            z zVar2 = this.g;
            if (zVar2 != null && zVar != zVar2 && zVar2.h()) {
                this.g.r();
            }
            this.g = zVar;
            zVar.q(this.b, this);
        }

        public void L0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.b;
            M0(recyclerView.e, recyclerView.r0, accessibilityEvent);
        }

        public void L1() {
            z zVar = this.g;
            if (zVar != null) {
                zVar.r();
            }
        }

        public final int[] M(View view, Rect rect) {
            int iF0 = f0();
            int iH0 = h0();
            int iP0 = p0() - g0();
            int iX = X() - e0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - iF0;
            int iMin = Math.min(0, i);
            int i2 = top - iH0;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iP0;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iX);
            if (a0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        public void M0(v vVar, a0 a0Var, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            Adapter adapter = this.b.v;
            if (adapter != null) {
                accessibilityEvent.setItemCount(adapter.g());
            }
        }

        public abstract boolean M1();

        public boolean N() {
            RecyclerView recyclerView = this.b;
            return recyclerView != null && recyclerView.q;
        }

        public void N0(d1 d1Var) {
            RecyclerView recyclerView = this.b;
            O0(recyclerView.e, recyclerView.r0, d1Var);
        }

        public int O(v vVar, a0 a0Var) {
            return -1;
        }

        public void O0(v vVar, a0 a0Var, d1 d1Var) {
            if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
                d1Var.a(8192);
                d1Var.h0(true);
            }
            if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
                d1Var.a(4096);
                d1Var.h0(true);
            }
            d1Var.V(d1.b.a(l0(vVar, a0Var), O(vVar, a0Var), w0(vVar, a0Var), m0(vVar, a0Var)));
        }

        public int P(View view) {
            return view.getBottom() + I(view);
        }

        public void P0(View view, d1 d1Var) {
            d0 d0VarL0 = RecyclerView.l0(view);
            if (d0VarL0 == null || d0VarL0.y() || this.a.n(d0VarL0.a)) {
                return;
            }
            RecyclerView recyclerView = this.b;
            Q0(recyclerView.e, recyclerView.r0, view, d1Var);
        }

        public void Q(View view, Rect rect) {
            RecyclerView.n0(view, rect);
        }

        public int R(View view) {
            return view.getLeft() - b0(view);
        }

        public View R0(View view, int i) {
            return null;
        }

        public int S(View view) {
            Rect rect = ((p) view.getLayoutParams()).b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int T(View view) {
            Rect rect = ((p) view.getLayoutParams()).b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int U(View view) {
            return view.getRight() + k0(view);
        }

        public int V(View view) {
            return view.getTop() - n0(view);
        }

        public View W() {
            View focusedChild;
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int X() {
            return this.r;
        }

        public void X0(RecyclerView recyclerView, int i, int i2, Object obj) {
            W0(recyclerView, i, i2);
        }

        public int Y() {
            return this.p;
        }

        public abstract void Y0(v vVar, a0 a0Var);

        public int Z() {
            RecyclerView recyclerView = this.b;
            Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.g();
            }
            return 0;
        }

        public int a0() {
            return nm3.v(this.b);
        }

        public void a1(v vVar, a0 a0Var, int i, int i2) {
            this.b.A(i, i2);
        }

        public int b0(View view) {
            return ((p) view.getLayoutParams()).b.left;
        }

        public boolean b1(RecyclerView recyclerView, View view, View view2) {
            return y0() || recyclerView.B0();
        }

        public void c(View view) {
            d(view, -1);
        }

        public int c0() {
            return nm3.w(this.b);
        }

        public boolean c1(RecyclerView recyclerView, a0 a0Var, View view, View view2) {
            return b1(recyclerView, view, view2);
        }

        public void d(View view, int i) {
            g(view, i, true);
        }

        public int d0() {
            return nm3.x(this.b);
        }

        public abstract void d1(Parcelable parcelable);

        public void e(View view) {
            f(view, -1);
        }

        public int e0() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public abstract Parcelable e1();

        public void f(View view, int i) {
            g(view, i, false);
        }

        public int f0() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public final void g(View view, int i, boolean z) {
            d0 d0VarL0 = RecyclerView.l0(view);
            if (z || d0VarL0.y()) {
                this.b.p.b(d0VarL0);
            } else {
                this.b.p.p(d0VarL0);
            }
            p pVar = (p) view.getLayoutParams();
            if (d0VarL0.O() || d0VarL0.z()) {
                if (d0VarL0.z()) {
                    d0VarL0.N();
                } else {
                    d0VarL0.e();
                }
                this.a.c(view, i, view.getLayoutParams(), false);
            } else {
                ViewParent parent = view.getParent();
                RecyclerView recyclerView = this.b;
                androidx.recyclerview.widget.c cVar = this.a;
                if (parent == recyclerView) {
                    int iM = cVar.m(view);
                    if (i == -1) {
                        i = this.a.g();
                    }
                    if (iM == -1) {
                        throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.T());
                    }
                    if (iM != i) {
                        this.b.w.C0(iM, i);
                    }
                } else {
                    cVar.a(view, i, false);
                    pVar.c = true;
                    z zVar = this.g;
                    if (zVar != null && zVar.h()) {
                        this.g.k(view);
                    }
                }
            }
            if (pVar.d) {
                d0VarL0.a.invalidate();
                pVar.d = false;
            }
        }

        public int g0() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public void g1(z zVar) {
            if (this.g == zVar) {
                this.g = null;
            }
        }

        public void h(String str) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.s(str);
            }
        }

        public int h0() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public boolean h1(int i, Bundle bundle) {
            RecyclerView recyclerView = this.b;
            return i1(recyclerView.e, recyclerView.r0, i, bundle);
        }

        public void i(View view, int i) {
            j(view, i, (p) view.getLayoutParams());
        }

        public int i0(View view) {
            return ((p) view.getLayoutParams()).a();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0044 A[PHI: r8
  0x0044: PHI (r8v8 int) = (r8v4 int), (r8v12 int) binds: [B:24:0x0063, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean i1(v vVar, a0 a0Var, int i, Bundle bundle) {
            int iX;
            int iP0;
            int i2;
            int i3;
            RecyclerView recyclerView = this.b;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                iX = recyclerView.canScrollVertically(1) ? (X() - h0()) - e0() : 0;
                if (this.b.canScrollHorizontally(1)) {
                    iP0 = (p0() - f0()) - g0();
                    i2 = iX;
                    i3 = iP0;
                } else {
                    i2 = iX;
                    i3 = 0;
                }
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                iX = recyclerView.canScrollVertically(-1) ? -((X() - h0()) - e0()) : 0;
                if (this.b.canScrollHorizontally(-1)) {
                    iP0 = -((p0() - f0()) - g0());
                    i2 = iX;
                    i3 = iP0;
                } else {
                    i2 = iX;
                    i3 = 0;
                }
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.b.x1(i3, i2, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void j(View view, int i, p pVar) {
            d0 d0VarL0 = RecyclerView.l0(view);
            boolean zY = d0VarL0.y();
            RecyclerView recyclerView = this.b;
            if (zY) {
                recyclerView.p.b(d0VarL0);
            } else {
                recyclerView.p.p(d0VarL0);
            }
            this.a.c(view, i, pVar, d0VarL0.y());
        }

        public boolean j1(View view, int i, Bundle bundle) {
            RecyclerView recyclerView = this.b;
            return k1(recyclerView.e, recyclerView.r0, view, i, bundle);
        }

        public void k(View view, Rect rect) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.q0(view));
            }
        }

        public int k0(View view) {
            return ((p) view.getLayoutParams()).b.right;
        }

        public boolean k1(v vVar, a0 a0Var, View view, int i, Bundle bundle) {
            return false;
        }

        public abstract boolean l();

        public int l0(v vVar, a0 a0Var) {
            return -1;
        }

        public void l1(v vVar) {
            for (int iK = K() - 1; iK >= 0; iK--) {
                if (!RecyclerView.l0(J(iK)).M()) {
                    o1(iK, vVar);
                }
            }
        }

        public abstract boolean m();

        public int m0(v vVar, a0 a0Var) {
            return 0;
        }

        public void m1(v vVar) {
            int iJ = vVar.j();
            for (int i = iJ - 1; i >= 0; i--) {
                View viewN = vVar.n(i);
                d0 d0VarL0 = RecyclerView.l0(viewN);
                if (!d0VarL0.M()) {
                    d0VarL0.J(false);
                    if (d0VarL0.A()) {
                        this.b.removeDetachedView(viewN, false);
                    }
                    l lVar = this.b.W;
                    if (lVar != null) {
                        lVar.j(d0VarL0);
                    }
                    d0VarL0.J(true);
                    vVar.y(viewN);
                }
            }
            vVar.e();
            if (iJ > 0) {
                this.b.invalidate();
            }
        }

        public boolean n(p pVar) {
            return pVar != null;
        }

        public int n0(View view) {
            return ((p) view.getLayoutParams()).b.top;
        }

        public void n1(View view, v vVar) {
            q1(view);
            vVar.B(view);
        }

        public void o0(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((p) view.getLayoutParams()).b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.b.u;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void o1(int i, v vVar) {
            View viewJ = J(i);
            r1(i);
            vVar.B(viewJ);
        }

        public abstract void p(int i, int i2, a0 a0Var, c cVar);

        public int p0() {
            return this.q;
        }

        public boolean p1(Runnable runnable) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public int q0() {
            return this.o;
        }

        public void q1(View view) {
            this.a.p(view);
        }

        public abstract int r(a0 a0Var);

        public boolean r0() {
            int iK = K();
            for (int i = 0; i < iK; i++) {
                ViewGroup.LayoutParams layoutParams = J(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void r1(int i) {
            if (J(i) != null) {
                this.a.q(i);
            }
        }

        public abstract int s(a0 a0Var);

        public boolean s0() {
            return this.i;
        }

        public boolean s1(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return t1(recyclerView, view, rect, z, false);
        }

        public abstract int t(a0 a0Var);

        public abstract boolean t0();

        public boolean t1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] iArrM = M(view, rect);
            int i = iArrM[0];
            int i2 = iArrM[1];
            if ((z2 && !u0(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.u1(i, i2);
            }
            return true;
        }

        public abstract int u(a0 a0Var);

        public final boolean u0(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iF0 = f0();
            int iH0 = h0();
            int iP0 = p0() - g0();
            int iX = X() - e0();
            Rect rect = this.b.s;
            Q(focusedChild, rect);
            return rect.left - i < iP0 && rect.right - i > iF0 && rect.top - i2 < iX && rect.bottom - i2 > iH0;
        }

        public void u1() {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public abstract int v(a0 a0Var);

        public final boolean v0() {
            return this.l;
        }

        public void v1() {
            this.h = true;
        }

        public abstract int w(a0 a0Var);

        public boolean w0(v vVar, a0 a0Var) {
            return false;
        }

        public final void w1(v vVar, int i, View view) {
            d0 d0VarL0 = RecyclerView.l0(view);
            if (d0VarL0.M()) {
                return;
            }
            if (d0VarL0.w() && !d0VarL0.y() && !this.b.v.k()) {
                r1(i);
                vVar.C(d0VarL0);
            } else {
                y(i);
                vVar.D(view);
                this.b.p.k(d0VarL0);
            }
        }

        public void x(v vVar) {
            for (int iK = K() - 1; iK >= 0; iK--) {
                w1(vVar, iK, J(iK));
            }
        }

        public abstract int x1(int i, v vVar, a0 a0Var);

        public void y(int i) {
            z(i, J(i));
        }

        public boolean y0() {
            z zVar = this.g;
            return zVar != null && zVar.h();
        }

        public abstract void y1(int i);

        public final void z(int i, View view) {
            this.a.d(i);
        }

        public boolean z0(View view, boolean z, boolean z2) {
            boolean z3 = this.e.b(view, 24579) && this.f.b(view, 24579);
            return z ? z3 : !z3;
        }

        public abstract int z1(int i, v vVar, a0 a0Var);

        public void H0(RecyclerView recyclerView) {
        }

        public void I0(RecyclerView recyclerView) {
        }

        public void T0(RecyclerView recyclerView) {
        }

        public void Z0(a0 a0Var) {
        }

        public void f1(int i) {
        }

        public void F0(Adapter adapter, Adapter adapter2) {
        }

        public void q(int i, c cVar) {
        }

        public void S0(RecyclerView recyclerView, int i, int i2) {
        }

        public void V0(RecyclerView recyclerView, int i, int i2) {
        }

        public void W0(RecyclerView recyclerView, int i, int i2) {
        }

        public void Q0(v vVar, a0 a0Var, View view, d1 d1Var) {
        }

        public void U0(RecyclerView recyclerView, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class v {
        public final ArrayList a;
        public ArrayList b;
        public final ArrayList c;
        public final List d;
        public int e;
        public int f;
        public u g;

        public v() {
            ArrayList arrayList = new ArrayList();
            this.a = arrayList;
            this.b = null;
            this.c = new ArrayList();
            this.d = Collections.unmodifiableList(arrayList);
            this.e = 2;
            this.f = 2;
        }

        public void A(int i) {
            a((d0) this.c.get(i), true);
            this.c.remove(i);
        }

        public void B(View view) {
            d0 d0VarL0 = RecyclerView.l0(view);
            if (d0VarL0.A()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (d0VarL0.z()) {
                d0VarL0.N();
            } else if (d0VarL0.O()) {
                d0VarL0.e();
            }
            C(d0VarL0);
            if (RecyclerView.this.W == null || d0VarL0.x()) {
                return;
            }
            RecyclerView.this.W.j(d0VarL0);
        }

        public void C(d0 d0Var) {
            boolean z;
            boolean z2 = false;
            boolean z3 = true;
            if (d0Var.z() || d0Var.a.getParent() != null) {
                StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(d0Var.z());
                sb.append(" isAttached:");
                sb.append(d0Var.a.getParent() != null);
                sb.append(RecyclerView.this.T());
                throw new IllegalArgumentException(sb.toString());
            }
            if (d0Var.A()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + d0Var + RecyclerView.this.T());
            }
            if (d0Var.M()) {
                av.a("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.", RecyclerView.this.T());
                return;
            }
            boolean zH = d0Var.h();
            Adapter adapter = RecyclerView.this.v;
            if ((adapter != null && zH && adapter.A(d0Var)) || d0Var.x()) {
                if (this.f <= 0 || d0Var.s(526)) {
                    z = false;
                } else {
                    int size = this.c.size();
                    if (size >= this.f && size > 0) {
                        A(0);
                        size--;
                    }
                    if (RecyclerView.O0 && size > 0 && !RecyclerView.this.q0.d(d0Var.c)) {
                        int i = size - 1;
                        while (i >= 0) {
                            if (!RecyclerView.this.q0.d(((d0) this.c.get(i)).c)) {
                                break;
                            } else {
                                i--;
                            }
                        }
                        size = i + 1;
                    }
                    this.c.add(size, d0Var);
                    z = true;
                }
                if (z) {
                    z2 = z;
                    z3 = false;
                } else {
                    a(d0Var, true);
                    z2 = z;
                }
            } else {
                z3 = false;
            }
            RecyclerView.this.p.q(d0Var);
            if (z2 || z3 || !zH) {
                return;
            }
            d0Var.s = null;
            d0Var.r = null;
        }

        public void D(View view) {
            d0 d0VarL0 = RecyclerView.l0(view);
            if (!d0VarL0.s(12) && d0VarL0.B() && !RecyclerView.this.t(d0VarL0)) {
                if (this.b == null) {
                    this.b = new ArrayList();
                }
                d0VarL0.K(this, true);
                this.b.add(d0VarL0);
                return;
            }
            if (d0VarL0.w() && !d0VarL0.y() && !RecyclerView.this.v.k()) {
                av.a("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.", RecyclerView.this.T());
            } else {
                d0VarL0.K(this, false);
                this.a.add(d0VarL0);
            }
        }

        public void E(u uVar) {
            u uVar2 = this.g;
            if (uVar2 != null) {
                uVar2.c();
            }
            this.g = uVar;
            if (uVar == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.g.a();
        }

        public void G(int i) {
            this.e = i;
            K();
        }

        public final boolean H(d0 d0Var, int i, int i2, long j) {
            d0Var.s = null;
            d0Var.r = RecyclerView.this;
            int iO = d0Var.o();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != Long.MAX_VALUE && !this.g.k(iO, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.v.c(d0Var, i);
            this.g.d(d0Var.o(), RecyclerView.this.getNanoTime() - nanoTime);
            b(d0Var);
            if (!RecyclerView.this.r0.e()) {
                return true;
            }
            d0Var.g = i2;
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:67:0x0147  */
        /* JADX WARN: Code duplicated, block: B:73:0x0173  */
        /* JADX WARN: Code duplicated, block: B:75:0x0179  */
        /* JADX WARN: Code duplicated, block: B:84:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:85:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:87:0x01b2  */
        /* JADX WARN: Code duplicated, block: B:88:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:91:0x01c6 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:93:0x01c9  */
        public d0 I(int i, boolean z, long j) {
            d0 d0VarE;
            boolean z2;
            d0 d0Var;
            boolean z3;
            ViewGroup.LayoutParams layoutParams;
            RecyclerView recyclerView;
            p pVar;
            int iM;
            RecyclerView recyclerViewA0;
            if (i < 0 || i >= RecyclerView.this.r0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + RecyclerView.this.r0.b() + RecyclerView.this.T());
            }
            if (RecyclerView.this.r0.e()) {
                d0VarE = h(i);
                z2 = d0VarE != null;
                if (d0VarE == null && (d0VarE = m(i, z)) != null) {
                    if (L(d0VarE)) {
                        z2 = true;
                    } else {
                        if (!z) {
                            d0VarE.b(4);
                            if (d0VarE.z()) {
                                RecyclerView.this.removeDetachedView(d0VarE.a, false);
                                d0VarE.N();
                            } else if (d0VarE.O()) {
                                d0VarE.e();
                            }
                            C(d0VarE);
                        }
                        d0VarE = null;
                    }
                }
                if (d0VarE == null) {
                    iM = RecyclerView.this.n.m(i);
                    if (iM >= 0 || iM >= RecyclerView.this.v.g()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iM + ").state:" + RecyclerView.this.r0.b() + RecyclerView.this.T());
                    }
                    int i2 = RecyclerView.this.v.i(iM);
                    if (RecyclerView.this.v.k() && (d0VarE = l(RecyclerView.this.v.h(iM), i2, z)) != null) {
                        d0VarE.c = iM;
                        z2 = true;
                    }
                    if (d0VarE == null) {
                        d0 d0VarF = i().f(i2);
                        if (d0VarF != null) {
                            d0VarF.G();
                            if (RecyclerView.L0) {
                                r(d0VarF);
                            }
                        }
                        d0VarE = d0VarF;
                    }
                    if (d0VarE == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j != Long.MAX_VALUE && !this.g.l(i2, nanoTime, j)) {
                            return null;
                        }
                        RecyclerView recyclerView2 = RecyclerView.this;
                        d0VarE = recyclerView2.v.e(recyclerView2, i2);
                        if (RecyclerView.O0 && (recyclerViewA0 = RecyclerView.a0(d0VarE.a)) != null) {
                            d0VarE.b = new WeakReference(recyclerViewA0);
                        }
                        this.g.e(i2, RecyclerView.this.getNanoTime() - nanoTime);
                    }
                }
                d0Var = d0VarE;
                z3 = z2;
                if (z3 && !RecyclerView.this.r0.e() && d0Var.s(8192)) {
                    d0Var.I(0, 8192);
                    if (RecyclerView.this.r0.k) {
                        int iE = l.e(d0Var) | 4096;
                        RecyclerView recyclerView3 = RecyclerView.this;
                        RecyclerView.this.Z0(d0Var, recyclerView3.W.u(recyclerView3.r0, d0Var, iE, d0Var.r()));
                    }
                }
                if (RecyclerView.this.r0.e() || !d0Var.v()) {
                    boolean zH = (d0Var.v() || d0Var.C() || d0Var.w()) ? H(d0Var, RecyclerView.this.n.m(i), i, j) : false;
                    layoutParams = d0Var.a.getLayoutParams();
                    recyclerView = RecyclerView.this;
                    if (layoutParams == null) {
                        pVar = (p) recyclerView.generateDefaultLayoutParams();
                        d0Var.a.setLayoutParams(pVar);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        pVar = (p) layoutParams;
                    } else {
                        pVar = (p) RecyclerView.this.generateLayoutParams(layoutParams);
                        d0Var.a.setLayoutParams(pVar);
                    }
                    pVar.a = d0Var;
                    pVar.d = !z3 && zH;
                    return d0Var;
                }
                d0Var.g = i;
                layoutParams = d0Var.a.getLayoutParams();
                recyclerView = RecyclerView.this;
                if (layoutParams == null) {
                    pVar = (p) recyclerView.generateDefaultLayoutParams();
                    d0Var.a.setLayoutParams(pVar);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    pVar = (p) RecyclerView.this.generateLayoutParams(layoutParams);
                    d0Var.a.setLayoutParams(pVar);
                } else {
                    pVar = (p) layoutParams;
                }
                pVar.a = d0Var;
                pVar.d = !z3 && zH;
                return d0Var;
            }
            d0VarE = null;
            if (d0VarE == null) {
                if (L(d0VarE)) {
                    if (!z) {
                        d0VarE.b(4);
                        if (d0VarE.z()) {
                            RecyclerView.this.removeDetachedView(d0VarE.a, false);
                            d0VarE.N();
                        } else if (d0VarE.O()) {
                            d0VarE.e();
                        }
                        C(d0VarE);
                    }
                    d0VarE = null;
                } else {
                    z2 = true;
                }
            }
            if (d0VarE == null) {
                iM = RecyclerView.this.n.m(i);
                if (iM >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iM + ").state:" + RecyclerView.this.r0.b() + RecyclerView.this.T());
            }
            d0Var = d0VarE;
            z3 = z2;
            if (z3) {
                d0Var.I(0, 8192);
                if (RecyclerView.this.r0.k) {
                    int iE2 = l.e(d0Var) | 4096;
                    RecyclerView recyclerView4 = RecyclerView.this;
                    RecyclerView.this.Z0(d0Var, recyclerView4.W.u(recyclerView4.r0, d0Var, iE2, d0Var.r()));
                }
            }
            if (RecyclerView.this.r0.e()) {
                if (d0Var.v()) {
                }
            } else {
                if (d0Var.v()) {
                }
            }
            layoutParams = d0Var.a.getLayoutParams();
            recyclerView = RecyclerView.this;
            if (layoutParams == null) {
                pVar = (p) recyclerView.generateDefaultLayoutParams();
                d0Var.a.setLayoutParams(pVar);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                pVar = (p) RecyclerView.this.generateLayoutParams(layoutParams);
                d0Var.a.setLayoutParams(pVar);
            } else {
                pVar = (p) layoutParams;
            }
            pVar.a = d0Var;
            pVar.d = !z3 && zH;
            return d0Var;
        }

        public void J(d0 d0Var) {
            if (d0Var.o) {
                this.b.remove(d0Var);
            } else {
                this.a.remove(d0Var);
            }
            d0Var.n = null;
            d0Var.o = false;
            d0Var.e();
        }

        public void K() {
            o oVar = RecyclerView.this.w;
            this.f = this.e + (oVar != null ? oVar.m : 0);
            for (int size = this.c.size() - 1; size >= 0 && this.c.size() > this.f; size--) {
                A(size);
            }
        }

        public boolean L(d0 d0Var) {
            if (d0Var.y()) {
                return RecyclerView.this.r0.e();
            }
            int i = d0Var.c;
            if (i < 0 || i >= RecyclerView.this.v.g()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + d0Var + RecyclerView.this.T());
            }
            if (RecyclerView.this.r0.e() || RecyclerView.this.v.i(d0Var.c) == d0Var.o()) {
                return !RecyclerView.this.v.k() || d0Var.n() == RecyclerView.this.v.h(d0Var.c);
            }
            return false;
        }

        public void M(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                d0 d0Var = (d0) this.c.get(size);
                if (d0Var != null && (i3 = d0Var.c) >= i && i3 < i4) {
                    d0Var.b(2);
                    A(size);
                }
            }
        }

        public void a(d0 d0Var, boolean z) {
            RecyclerView.v(d0Var);
            View view = d0Var.a;
            androidx.recyclerview.widget.o oVar = RecyclerView.this.y0;
            if (oVar != null) {
                g0 g0VarN = oVar.n();
                nm3.Y(view, g0VarN instanceof androidx.recyclerview.widget.o.a ? ((androidx.recyclerview.widget.o.a) g0VarN).n(view) : null);
            }
            if (z) {
                g(d0Var);
            }
            d0Var.s = null;
            d0Var.r = null;
            i().i(d0Var);
        }

        public final void b(d0 d0Var) {
            if (RecyclerView.this.A0()) {
                View view = d0Var.a;
                if (nm3.t(view) == 0) {
                    nm3.c0(view, 1);
                }
                androidx.recyclerview.widget.o oVar = RecyclerView.this.y0;
                if (oVar == null) {
                    return;
                }
                g0 g0VarN = oVar.n();
                if (g0VarN instanceof androidx.recyclerview.widget.o.a) {
                    ((androidx.recyclerview.widget.o.a) g0VarN).o(view);
                }
                nm3.Y(view, g0VarN);
            }
        }

        public void c() {
            this.a.clear();
            z();
        }

        public void d() {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                ((d0) this.c.get(i)).c();
            }
            int size2 = this.a.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((d0) this.a.get(i2)).c();
            }
            ArrayList arrayList = this.b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((d0) this.b.get(i3)).c();
                }
            }
        }

        public void e() {
            this.a.clear();
            ArrayList arrayList = this.b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i) {
            if (i >= 0 && i < RecyclerView.this.r0.b()) {
                return !RecyclerView.this.r0.e() ? i : RecyclerView.this.n.m(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.r0.b() + RecyclerView.this.T());
        }

        public void g(d0 d0Var) {
            RecyclerView.this.getClass();
            int size = RecyclerView.this.x.size();
            RecyclerView recyclerView = RecyclerView.this;
            if (size > 0) {
                su1.a(recyclerView.x.get(0));
                throw null;
            }
            Adapter adapter = recyclerView.v;
            if (adapter != null) {
                adapter.D(d0Var);
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (recyclerView2.r0 != null) {
                recyclerView2.p.q(d0Var);
            }
        }

        public d0 h(int i) {
            int size;
            int iM;
            ArrayList arrayList = this.b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    d0 d0Var = (d0) this.b.get(i2);
                    if (!d0Var.O() && d0Var.p() == i) {
                        d0Var.b(32);
                        return d0Var;
                    }
                }
                if (RecyclerView.this.v.k() && (iM = RecyclerView.this.n.m(i)) > 0 && iM < RecyclerView.this.v.g()) {
                    long jH = RecyclerView.this.v.h(iM);
                    for (int i3 = 0; i3 < size; i3++) {
                        d0 d0Var2 = (d0) this.b.get(i3);
                        if (!d0Var2.O() && d0Var2.n() == jH) {
                            d0Var2.b(32);
                            return d0Var2;
                        }
                    }
                }
            }
            return null;
        }

        public u i() {
            u uVar = this.g;
            if (uVar != null) {
                return uVar;
            }
            u uVar2 = new u();
            this.g = uVar2;
            return uVar2;
        }

        public int j() {
            return this.a.size();
        }

        public List k() {
            return this.d;
        }

        public d0 l(long j, int i, boolean z) {
            for (int size = this.a.size() - 1; size >= 0; size--) {
                d0 d0Var = (d0) this.a.get(size);
                if (d0Var.n() == j && !d0Var.O()) {
                    if (i == d0Var.o()) {
                        d0Var.b(32);
                        if (d0Var.y() && !RecyclerView.this.r0.e()) {
                            d0Var.I(2, 14);
                        }
                        return d0Var;
                    }
                    if (!z) {
                        this.a.remove(size);
                        RecyclerView.this.removeDetachedView(d0Var.a, false);
                        y(d0Var.a);
                    }
                }
            }
            int size2 = this.c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                d0 d0Var2 = (d0) this.c.get(size2);
                if (d0Var2.n() == j && !d0Var2.u()) {
                    if (i == d0Var2.o()) {
                        if (!z) {
                            this.c.remove(size2);
                        }
                        return d0Var2;
                    }
                    if (!z) {
                        A(size2);
                        return null;
                    }
                }
            }
        }

        public d0 m(int i, boolean z) {
            View viewE;
            int size = this.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                d0 d0Var = (d0) this.a.get(i2);
                if (!d0Var.O() && d0Var.p() == i && !d0Var.w() && (RecyclerView.this.r0.h || !d0Var.y())) {
                    d0Var.b(32);
                    return d0Var;
                }
            }
            if (z || (viewE = RecyclerView.this.o.e(i)) == null) {
                int size2 = this.c.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    d0 d0Var2 = (d0) this.c.get(i3);
                    if (!d0Var2.w() && d0Var2.p() == i && !d0Var2.u()) {
                        if (!z) {
                            this.c.remove(i3);
                        }
                        return d0Var2;
                    }
                }
                return null;
            }
            d0 d0VarL0 = RecyclerView.l0(viewE);
            RecyclerView.this.o.s(viewE);
            int iM = RecyclerView.this.o.m(viewE);
            if (iM != -1) {
                RecyclerView.this.o.d(iM);
                D(viewE);
                d0VarL0.b(8224);
                return d0VarL0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + d0VarL0 + RecyclerView.this.T());
        }

        public View n(int i) {
            return ((d0) this.a.get(i)).a;
        }

        public View o(int i) {
            return p(i, false);
        }

        public View p(int i, boolean z) {
            return I(i, z, Long.MAX_VALUE).a;
        }

        public final void q(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        public final void r(d0 d0Var) {
            View view = d0Var.a;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        public void s() {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                p pVar = (p) ((d0) this.c.get(i)).a.getLayoutParams();
                if (pVar != null) {
                    pVar.c = true;
                }
            }
        }

        public void t() {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                d0 d0Var = (d0) this.c.get(i);
                if (d0Var != null) {
                    d0Var.b(6);
                    d0Var.a(null);
                }
            }
            Adapter adapter = RecyclerView.this.v;
            if (adapter == null || !adapter.k()) {
                z();
            }
        }

        public void u(int i, int i2) {
            int size = this.c.size();
            for (int i3 = 0; i3 < size; i3++) {
                d0 d0Var = (d0) this.c.get(i3);
                if (d0Var != null && d0Var.c >= i) {
                    d0Var.D(i2, false);
                }
            }
        }

        public void v(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.c.size();
            for (int i7 = 0; i7 < size; i7++) {
                d0 d0Var = (d0) this.c.get(i7);
                if (d0Var != null && (i6 = d0Var.c) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        d0Var.D(i2 - i, false);
                    } else {
                        d0Var.D(i3, false);
                    }
                }
            }
        }

        public void w(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                d0 d0Var = (d0) this.c.get(size);
                if (d0Var != null) {
                    int i4 = d0Var.c;
                    if (i4 >= i3) {
                        d0Var.D(-i2, z);
                    } else if (i4 >= i) {
                        d0Var.b(8);
                        A(size);
                    }
                }
            }
        }

        public void x(Adapter adapter, Adapter adapter2, boolean z) {
            c();
            i().h(adapter, adapter2, z);
        }

        public void y(View view) {
            d0 d0VarL0 = RecyclerView.l0(view);
            d0VarL0.n = null;
            d0VarL0.o = false;
            d0VarL0.e();
            C(d0VarL0);
        }

        public void z() {
            for (int size = this.c.size() - 1; size >= 0; size--) {
                A(size);
            }
            this.c.clear();
            if (RecyclerView.O0) {
                RecyclerView.this.q0.b();
            }
        }

        public void F(b0 b0Var) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class y implements s {
        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void e(boolean z) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        }
    }

    public void M0(View view) {
    }

    public void N0(View view) {
    }

    public void S0(int i2) {
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        o oVar = this.w;
        if (oVar != null) {
            return oVar.G(layoutParams);
        }
        ny1.a("RecyclerView has no LayoutManager", T());
        return null;
    }

    @Deprecated
    public void setRecyclerListener(w wVar) {
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class i {
        public abstract void a();

        public void g(int i, int i2, Object obj) {
            e(i, i2);
        }

        public abstract void h(int i, int i2);

        public abstract void l(int i, int i2, int i3);

        public abstract void m(int i, int i2);

        public void e(int i, int i2) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class n {
        public void f(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void g(Rect rect, View view, RecyclerView recyclerView, a0 a0Var) {
            f(rect, ((p) view.getLayoutParams()).a(), recyclerView);
        }

        public void i(Canvas canvas, RecyclerView recyclerView, a0 a0Var) {
            h(canvas, recyclerView);
        }

        public void k(Canvas canvas, RecyclerView recyclerView, a0 a0Var) {
            j(canvas, recyclerView);
        }

        public void h(Canvas canvas, RecyclerView recyclerView) {
        }

        public void j(Canvas canvas, RecyclerView recyclerView) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class t {
        public void a(RecyclerView recyclerView, int i) {
        }

        public void b(RecyclerView recyclerView, int i, int i2) {
        }
    }

    public void T0(int i2, int i3) {
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, eb2.a);
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
