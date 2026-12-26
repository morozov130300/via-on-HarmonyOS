package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import defpackage.gi1;
import defpackage.lb2;
import defpackage.nm3;
import defpackage.py1;
import defpackage.y91;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class i extends RecyclerView.n implements RecyclerView.q {
    public Rect B;
    public long C;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public e m;
    public int o;
    public int q;
    public RecyclerView r;
    public VelocityTracker t;
    public List u;
    public List v;
    public y91 y;
    public f z;
    public final List a = new ArrayList();
    public final float[] b = new float[2];
    public RecyclerView.d0 c = null;
    public int l = -1;
    public int n = 0;
    public List p = new ArrayList();
    public final Runnable s = new a();
    public View w = null;
    public int x = -1;
    public final RecyclerView.s A = new b();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            if (iVar.c == null || !iVar.E()) {
                return;
            }
            i iVar2 = i.this;
            RecyclerView.d0 d0Var = iVar2.c;
            if (d0Var != null) {
                iVar2.z(d0Var);
            }
            i iVar3 = i.this;
            iVar3.r.removeCallbacks(iVar3.s);
            nm3.Q(i.this.r, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements RecyclerView.s {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
            i.this.y.a(motionEvent);
            VelocityTracker velocityTracker = i.this.t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (i.this.l == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(i.this.l);
            if (iFindPointerIndex >= 0) {
                i.this.o(actionMasked, motionEvent, iFindPointerIndex);
            }
            i iVar = i.this;
            RecyclerView.d0 d0Var = iVar.c;
            if (d0Var == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        iVar.L(motionEvent, iVar.o, iFindPointerIndex);
                        i.this.z(d0Var);
                        i iVar2 = i.this;
                        iVar2.r.removeCallbacks(iVar2.s);
                        i.this.s.run();
                        i.this.r.invalidate();
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    i iVar3 = i.this;
                    if (pointerId == iVar3.l) {
                        iVar3.l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        i iVar4 = i.this;
                        iVar4.L(motionEvent, iVar4.o, actionIndex);
                        return;
                    }
                    return;
                }
                VelocityTracker velocityTracker2 = iVar.t;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
            i.this.F(null, 0);
            i.this.l = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            g gVarS;
            i.this.y.a(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                i.this.l = motionEvent.getPointerId(0);
                i.this.d = motionEvent.getX();
                i.this.e = motionEvent.getY();
                i.this.A();
                i iVar = i.this;
                if (iVar.c == null && (gVarS = iVar.s(motionEvent)) != null) {
                    i iVar2 = i.this;
                    iVar2.d -= gVarS.j;
                    iVar2.e -= gVarS.k;
                    iVar2.r(gVarS.e, true);
                    if (i.this.a.remove(gVarS.e.a)) {
                        i iVar3 = i.this;
                        iVar3.m.c(iVar3.r, gVarS.e);
                    }
                    i.this.F(gVarS.e, gVarS.f);
                    i iVar4 = i.this;
                    iVar4.L(motionEvent, iVar4.o, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                i iVar5 = i.this;
                iVar5.l = -1;
                iVar5.F(null, 0);
            } else {
                int i = i.this.l;
                if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                    i.this.o(actionMasked, motionEvent, iFindPointerIndex);
                }
            }
            VelocityTracker velocityTracker = i.this.t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return i.this.c != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void e(boolean z) {
            if (z) {
                i.this.F(null, 0);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends g {
        public final /* synthetic */ int o;
        public final /* synthetic */ RecyclerView.d0 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RecyclerView.d0 d0Var, int i, int i2, float f, float f2, float f3, float f4, int i3, RecyclerView.d0 d0Var2) {
            super(d0Var, i, i2, f, f2, f3, f4);
            this.o = i3;
            this.p = d0Var2;
        }

        @Override // androidx.recyclerview.widget.i.g, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.l) {
                return;
            }
            int i = this.o;
            i iVar = i.this;
            if (i <= 0) {
                iVar.m.c(iVar.r, this.p);
            } else {
                iVar.a.add(this.p.a);
                this.i = true;
                int i2 = this.o;
                if (i2 > 0) {
                    i.this.B(this, i2);
                }
            }
            i iVar2 = i.this;
            View view = iVar2.w;
            View view2 = this.p.a;
            if (view == view2) {
                iVar2.D(view2);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements Runnable {
        public final /* synthetic */ g c;
        public final /* synthetic */ int e;

        public d(g gVar, int i) {
            this.c = gVar;
            this.e = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = i.this.r;
            if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            g gVar = this.c;
            if (gVar.l || gVar.e.j() == -1) {
                return;
            }
            RecyclerView.l itemAnimator = i.this.r.getItemAnimator();
            if ((itemAnimator == null || !itemAnimator.q(null)) && !i.this.x()) {
                i.this.m.B(this.c.e, this.e);
            } else {
                i.this.r.post(this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class f extends GestureDetector.SimpleOnGestureListener {
        public boolean a = true;

        public f() {
        }

        public void a() {
            this.a = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewT;
            RecyclerView.d0 d0VarK0;
            if (!this.a || (viewT = i.this.t(motionEvent)) == null || (d0VarK0 = i.this.r.k0(viewT)) == null) {
                return;
            }
            i iVar = i.this;
            if (iVar.m.o(iVar.r, d0VarK0)) {
                int pointerId = motionEvent.getPointerId(0);
                int i = i.this.l;
                if (pointerId == i) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(iFindPointerIndex);
                    float y = motionEvent.getY(iFindPointerIndex);
                    i iVar2 = i.this;
                    iVar2.d = x;
                    iVar2.e = y;
                    iVar2.i = 0.0f;
                    iVar2.h = 0.0f;
                    if (iVar2.m.r()) {
                        i.this.F(d0VarK0, 2);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class h extends e {
        public int d;
        public int e;

        public h(int i, int i2) {
            this.d = i2;
            this.e = i;
        }

        public int C(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            return this.e;
        }

        public int D(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            return this.d;
        }

        @Override // androidx.recyclerview.widget.i.e
        public int k(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            return e.t(C(recyclerView, d0Var), D(recyclerView, d0Var));
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface InterfaceC0017i {
        void b(View view, View view2, int i, int i2);
    }

    public i(e eVar) {
        this.m = eVar;
    }

    private void G() {
        this.q = ViewConfiguration.get(this.r.getContext()).getScaledTouchSlop();
        this.r.k(this);
        this.r.n(this.A);
        this.r.m(this);
        I();
    }

    private void q() {
        this.r.e1(this);
        this.r.g1(this.A);
        this.r.f1(this);
        int size = this.p.size();
        while (true) {
            size--;
            List list = this.p;
            if (size < 0) {
                list.clear();
                this.w = null;
                this.x = -1;
                C();
                J();
                return;
            }
            g gVar = (g) list.get(0);
            gVar.a();
            this.m.c(this.r, gVar.e);
        }
    }

    public static boolean y(View view, float f2, float f3, float f4, float f5) {
        return f2 >= f4 && f2 <= f4 + ((float) view.getWidth()) && f3 >= f5 && f3 <= f5 + ((float) view.getHeight());
    }

    public void A() {
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.t = VelocityTracker.obtain();
    }

    public void B(g gVar, int i) {
        this.r.post(new d(gVar, i));
    }

    public final void C() {
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.t = null;
        }
    }

    public void D(View view) {
        if (view == this.w) {
            this.w = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    public boolean E() {
        int iP;
        int iP2;
        if (this.c == null) {
            this.C = Long.MIN_VALUE;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.C;
        long j2 = j == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j;
        RecyclerView.o layoutManager = this.r.getLayoutManager();
        Rect rect = this.B;
        if (rect == null) {
            rect = new Rect();
            this.B = rect;
        }
        layoutManager.k(this.c.a, rect);
        if (layoutManager.l()) {
            int i = (int) (this.j + this.h);
            int paddingLeft = (i - this.B.left) - this.r.getPaddingLeft();
            float f2 = this.h;
            if ((f2 >= 0.0f || paddingLeft >= 0) && (f2 <= 0.0f || (paddingLeft = ((i + this.c.a.getWidth()) + this.B.right) - (this.r.getWidth() - this.r.getPaddingRight())) <= 0)) {
                iP = 0;
            } else {
                iP = paddingLeft;
            }
        } else {
            iP = 0;
        }
        if (layoutManager.m()) {
            int i2 = (int) (this.k + this.i);
            iP2 = (i2 - this.B.top) - this.r.getPaddingTop();
            float f3 = this.i;
            if ((f3 >= 0.0f || iP2 >= 0) && (f3 <= 0.0f || (iP2 = ((i2 + this.c.a.getHeight()) + this.B.bottom) - (this.r.getHeight() - this.r.getPaddingBottom())) <= 0)) {
                iP2 = 0;
            }
        } else {
            iP2 = 0;
        }
        if (iP != 0) {
            iP = this.m.p(this.r, this.c.a.getWidth(), iP, this.r.getWidth(), j2);
        }
        int i3 = iP;
        if (iP2 != 0) {
            iP2 = this.m.p(this.r, this.c.a.getHeight(), iP2, this.r.getHeight(), j2);
        }
        if (i3 == 0 && iP2 == 0) {
            this.C = Long.MIN_VALUE;
            return false;
        }
        if (this.C == Long.MIN_VALUE) {
            this.C = jCurrentTimeMillis;
        }
        this.r.scrollBy(i3, iP2);
        return true;
    }

    public void F(RecyclerView.d0 d0Var, int i) {
        boolean z;
        boolean z2;
        float fSignum;
        float fSignum2;
        if (d0Var == this.c && i == this.n) {
            return;
        }
        this.C = Long.MIN_VALUE;
        int i2 = this.n;
        r(d0Var, true);
        this.n = i;
        if (i == 2) {
            if (d0Var == null) {
                py1.a("Must pass a ViewHolder when dragging");
                return;
            } else {
                this.w = d0Var.a;
                l();
            }
        }
        int i3 = (1 << ((i * 8) + 8)) - 1;
        RecyclerView.d0 d0Var2 = this.c;
        if (d0Var2 != null) {
            if (d0Var2.a.getParent() != null) {
                int iK = i2 == 2 ? 0 : K(d0Var2);
                C();
                int i4 = 4;
                if (iK == 1 || iK == 2) {
                    fSignum = Math.signum(this.i) * this.r.getHeight();
                    fSignum2 = 0.0f;
                } else {
                    fSignum2 = (iK == 4 || iK == 8 || iK == 16 || iK == 32) ? Math.signum(this.h) * this.r.getWidth() : 0.0f;
                    fSignum = 0.0f;
                }
                if (i2 == 2) {
                    i4 = 8;
                } else if (iK > 0) {
                    i4 = 2;
                }
                w(this.b);
                float[] fArr = this.b;
                float f2 = fArr[0];
                float f3 = fArr[1];
                z = false;
                c cVar = new c(d0Var2, i4, i2, f2, f3, fSignum2, fSignum, iK, d0Var2);
                cVar.b(this.m.g(this.r, i4, fSignum2 - f2, fSignum - f3));
                this.p.add(cVar);
                cVar.d();
                z2 = true;
            } else {
                z = false;
                D(d0Var2.a);
                this.m.c(this.r, d0Var2);
                z2 = false;
            }
            this.c = null;
        } else {
            z = false;
            z2 = false;
        }
        if (d0Var != null) {
            this.o = (this.m.f(this.r, d0Var) & i3) >> (this.n * 8);
            this.j = d0Var.a.getLeft();
            this.k = d0Var.a.getTop();
            this.c = d0Var;
            if (i == 2) {
                d0Var.a.performHapticFeedback(z ? 1 : 0);
            }
        }
        ViewParent parent = this.r.getParent();
        if (parent != null) {
            if (this.c != null) {
                z = true;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        if (!z2) {
            this.r.getLayoutManager().v1();
        }
        this.m.A(this.c, this.n);
        this.r.invalidate();
    }

    public void H(RecyclerView.d0 d0Var) {
        if (!this.m.o(this.r, d0Var)) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
            return;
        }
        if (d0Var.a.getParent() != this.r) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
            return;
        }
        A();
        this.i = 0.0f;
        this.h = 0.0f;
        F(d0Var, 2);
    }

    public final void I() {
        this.z = new f();
        this.y = new y91(this.r.getContext(), this.z);
    }

    public final void J() {
        f fVar = this.z;
        if (fVar != null) {
            fVar.a();
            this.z = null;
        }
        if (this.y != null) {
            this.y = null;
        }
    }

    public final int K(RecyclerView.d0 d0Var) {
        if (this.n == 2) {
            return 0;
        }
        int iK = this.m.k(this.r, d0Var);
        int iD = (this.m.d(iK, nm3.v(this.r)) & 65280) >> 8;
        if (iD == 0) {
            return 0;
        }
        int i = (iK & 65280) >> 8;
        if (Math.abs(this.h) > Math.abs(this.i)) {
            int iN = n(d0Var, iD);
            if (iN > 0) {
                return (i & iN) == 0 ? e.e(iN, nm3.v(this.r)) : iN;
            }
            int iP = p(d0Var, iD);
            if (iP > 0) {
                return iP;
            }
        } else {
            int iP2 = p(d0Var, iD);
            if (iP2 > 0) {
                return iP2;
            }
            int iN2 = n(d0Var, iD);
            if (iN2 > 0) {
                return (i & iN2) == 0 ? e.e(iN2, nm3.v(this.r)) : iN2;
            }
        }
        return 0;
    }

    public void L(MotionEvent motionEvent, int i, int i2) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float fMax = x - this.d;
        this.h = fMax;
        this.i = y - this.e;
        if ((i & 4) == 0) {
            fMax = Math.max(0.0f, fMax);
            this.h = fMax;
        }
        if ((i & 8) == 0) {
            this.h = Math.min(0.0f, fMax);
        }
        if ((i & 1) == 0) {
            this.i = Math.max(0.0f, this.i);
        }
        if ((i & 2) == 0) {
            this.i = Math.min(0.0f, this.i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void b(View view) {
        D(view);
        RecyclerView.d0 d0VarK0 = this.r.k0(view);
        if (d0VarK0 == null) {
            return;
        }
        RecyclerView.d0 d0Var = this.c;
        if (d0Var != null && d0VarK0 == d0Var) {
            F(null, 0);
            return;
        }
        r(d0VarK0, false);
        if (this.a.remove(d0VarK0.a)) {
            this.m.c(this.r, d0VarK0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void g(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        rect.setEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        float f2;
        float f3;
        this.x = -1;
        if (this.c != null) {
            w(this.b);
            float[] fArr = this.b;
            float f4 = fArr[0];
            f3 = fArr[1];
            f2 = f4;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        this.m.w(canvas, recyclerView, this.c, this.p, this.n, f2, f3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void k(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        float f2;
        float f3;
        if (this.c != null) {
            w(this.b);
            float[] fArr = this.b;
            float f4 = fArr[0];
            f3 = fArr[1];
            f2 = f4;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        this.m.x(canvas, recyclerView, this.c, this.p, this.n, f2, f3);
    }

    public void m(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            q();
        }
        this.r = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f = resources.getDimension(lb2.f);
            this.g = resources.getDimension(lb2.e);
            G();
        }
    }

    public final int n(RecyclerView.d0 d0Var, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null && this.l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.m.n(this.g));
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && fAbs >= this.m.l(this.f) && fAbs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float width = this.r.getWidth() * this.m.m(d0Var);
        if ((i & i2) == 0 || Math.abs(this.h) <= width) {
            return 0;
        }
        return i2;
    }

    public void o(int i, MotionEvent motionEvent, int i2) {
        RecyclerView.d0 d0VarV;
        int iF;
        if (this.c != null || i != 2 || this.n == 2 || !this.m.q() || this.r.getScrollState() == 1 || (d0VarV = v(motionEvent)) == null || (iF = (this.m.f(this.r, d0VarV) & 65280) >> 8) == 0) {
            return;
        }
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f2 = x - this.d;
        float f3 = y - this.e;
        float fAbs = Math.abs(f2);
        float fAbs2 = Math.abs(f3);
        int i3 = this.q;
        if (fAbs >= i3 || fAbs2 >= i3) {
            if (fAbs > fAbs2) {
                if (f2 < 0.0f && (iF & 4) == 0) {
                    return;
                }
                if (f2 > 0.0f && (iF & 8) == 0) {
                    return;
                }
            } else {
                if (f3 < 0.0f && (iF & 1) == 0) {
                    return;
                }
                if (f3 > 0.0f && (iF & 2) == 0) {
                    return;
                }
            }
            this.i = 0.0f;
            this.h = 0.0f;
            this.l = motionEvent.getPointerId(0);
            F(d0VarV, 1);
        }
    }

    public final int p(RecyclerView.d0 d0Var, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null && this.l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.m.n(this.g));
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && fAbs >= this.m.l(this.f) && fAbs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float height = this.r.getHeight() * this.m.m(d0Var);
        if ((i & i2) == 0 || Math.abs(this.i) <= height) {
            return 0;
        }
        return i2;
    }

    public void r(RecyclerView.d0 d0Var, boolean z) {
        for (int size = this.p.size() - 1; size >= 0; size--) {
            g gVar = (g) this.p.get(size);
            if (gVar.e == d0Var) {
                gVar.l |= z;
                if (!gVar.m) {
                    gVar.a();
                }
                this.p.remove(size);
                return;
            }
        }
    }

    public g s(MotionEvent motionEvent) {
        if (this.p.isEmpty()) {
            return null;
        }
        View viewT = t(motionEvent);
        for (int size = this.p.size() - 1; size >= 0; size--) {
            g gVar = (g) this.p.get(size);
            if (gVar.e.a == viewT) {
                return gVar;
            }
        }
        return null;
    }

    public View t(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.d0 d0Var = this.c;
        if (d0Var != null) {
            View view = d0Var.a;
            if (y(view, x, y, this.j + this.h, this.k + this.i)) {
                return view;
            }
        }
        for (int size = this.p.size() - 1; size >= 0; size--) {
            g gVar = (g) this.p.get(size);
            View view2 = gVar.e.a;
            if (y(view2, x, y, gVar.j, gVar.k)) {
                return view2;
            }
        }
        return this.r.V(x, y);
    }

    public final List u(RecyclerView.d0 d0Var) {
        RecyclerView.d0 d0Var2 = d0Var;
        List list = this.u;
        if (list == null) {
            this.u = new ArrayList();
            this.v = new ArrayList();
        } else {
            list.clear();
            this.v.clear();
        }
        int iH = this.m.h();
        int iRound = Math.round(this.j + this.h) - iH;
        int iRound2 = Math.round(this.k + this.i) - iH;
        int i = iH * 2;
        int width = d0Var2.a.getWidth() + iRound + i;
        int height = d0Var2.a.getHeight() + iRound2 + i;
        int i2 = (iRound + width) / 2;
        int i3 = (iRound2 + height) / 2;
        RecyclerView.o layoutManager = this.r.getLayoutManager();
        int iK = layoutManager.K();
        int i4 = 0;
        while (i4 < iK) {
            View viewJ = layoutManager.J(i4);
            if (viewJ != d0Var2.a && viewJ.getBottom() >= iRound2 && viewJ.getTop() <= height && viewJ.getRight() >= iRound && viewJ.getLeft() <= width) {
                RecyclerView.d0 d0VarK0 = this.r.k0(viewJ);
                if (this.m.a(this.r, this.c, d0VarK0)) {
                    int iAbs = Math.abs(i2 - ((viewJ.getLeft() + viewJ.getRight()) / 2));
                    int iAbs2 = Math.abs(i3 - ((viewJ.getTop() + viewJ.getBottom()) / 2));
                    int i5 = (iAbs * iAbs) + (iAbs2 * iAbs2);
                    int size = this.u.size();
                    int i6 = 0;
                    for (int i7 = 0; i7 < size && i5 > ((Integer) this.v.get(i7)).intValue(); i7++) {
                        i6++;
                    }
                    this.u.add(i6, d0VarK0);
                    this.v.add(i6, Integer.valueOf(i5));
                }
            }
            i4++;
            d0Var2 = d0Var;
        }
        return this.u;
    }

    public final RecyclerView.d0 v(MotionEvent motionEvent) {
        View viewT;
        RecyclerView.o layoutManager = this.r.getLayoutManager();
        int i = this.l;
        if (i == -1) {
            return null;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        float x = motionEvent.getX(iFindPointerIndex) - this.d;
        float y = motionEvent.getY(iFindPointerIndex) - this.e;
        float fAbs = Math.abs(x);
        float fAbs2 = Math.abs(y);
        int i2 = this.q;
        if (fAbs < i2 && fAbs2 < i2) {
            return null;
        }
        if (fAbs > fAbs2 && layoutManager.l()) {
            return null;
        }
        if ((fAbs2 <= fAbs || !layoutManager.m()) && (viewT = t(motionEvent)) != null) {
            return this.r.k0(viewT);
        }
        return null;
    }

    public final void w(float[] fArr) {
        if ((this.o & 12) != 0) {
            fArr[0] = (this.j + this.h) - this.c.a.getLeft();
        } else {
            fArr[0] = this.c.a.getTranslationX();
        }
        if ((this.o & 3) != 0) {
            fArr[1] = (this.k + this.i) - this.c.a.getTop();
        } else {
            fArr[1] = this.c.a.getTranslationY();
        }
    }

    public boolean x() {
        int size = this.p.size();
        for (int i = 0; i < size; i++) {
            if (!((g) this.p.get(i)).m) {
                return true;
            }
        }
        return false;
    }

    public void z(RecyclerView.d0 d0Var) {
        if (!this.r.isLayoutRequested() && this.n == 2) {
            float fJ = this.m.j(d0Var);
            int i = (int) (this.j + this.h);
            int i2 = (int) (this.k + this.i);
            if (Math.abs(i2 - d0Var.a.getTop()) >= d0Var.a.getHeight() * fJ || Math.abs(i - d0Var.a.getLeft()) >= d0Var.a.getWidth() * fJ) {
                List listU = u(d0Var);
                if (listU.size() == 0) {
                    return;
                }
                RecyclerView.d0 d0VarB = this.m.b(d0Var, listU, i, i2);
                if (d0VarB == null) {
                    this.u.clear();
                    this.v.clear();
                    return;
                }
                int iJ = d0VarB.j();
                int iJ2 = d0Var.j();
                if (this.m.y(this.r, d0Var, d0VarB)) {
                    this.m.z(this.r, d0Var, iJ2, d0VarB, iJ, i, i2);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class e {
        public static final Interpolator b = new a();
        public static final Interpolator c = new b();
        public int a = -1;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class b implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        }

        public static int e(int i, int i2) {
            int i3;
            int i4 = i & 789516;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 << 2;
            } else {
                int i6 = i4 << 1;
                i5 |= (-789517) & i6;
                i3 = (i6 & 789516) << 2;
            }
            return i5 | i3;
        }

        public static int s(int i, int i2) {
            return i2 << (i * 8);
        }

        public static int t(int i, int i2) {
            return s(2, i) | s(1, i2) | s(0, i2 | i);
        }

        public void A(RecyclerView.d0 d0Var, int i) {
            if (d0Var != null) {
                gi1.a.b(d0Var.a);
            }
        }

        public abstract void B(RecyclerView.d0 d0Var, int i);

        public boolean a(RecyclerView recyclerView, RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2) {
            return true;
        }

        public RecyclerView.d0 b(RecyclerView.d0 d0Var, List list, int i, int i2) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = d0Var.a.getWidth() + i;
            int height = i2 + d0Var.a.getHeight();
            int left2 = i - d0Var.a.getLeft();
            int top2 = i2 - d0Var.a.getTop();
            int size = list.size();
            RecyclerView.d0 d0Var2 = null;
            int i3 = -1;
            for (int i4 = 0; i4 < size; i4++) {
                RecyclerView.d0 d0Var3 = (RecyclerView.d0) list.get(i4);
                if (left2 > 0 && (right = d0Var3.a.getRight() - width) < 0 && d0Var3.a.getRight() > d0Var.a.getRight() && (iAbs4 = Math.abs(right)) > i3) {
                    d0Var2 = d0Var3;
                    i3 = iAbs4;
                }
                if (left2 < 0 && (left = d0Var3.a.getLeft() - i) > 0 && d0Var3.a.getLeft() < d0Var.a.getLeft() && (iAbs3 = Math.abs(left)) > i3) {
                    d0Var2 = d0Var3;
                    i3 = iAbs3;
                }
                if (top2 < 0 && (top = d0Var3.a.getTop() - i2) > 0 && d0Var3.a.getTop() < d0Var.a.getTop() && (iAbs2 = Math.abs(top)) > i3) {
                    d0Var2 = d0Var3;
                    i3 = iAbs2;
                }
                if (top2 > 0 && (bottom = d0Var3.a.getBottom() - height) < 0 && d0Var3.a.getBottom() > d0Var.a.getBottom() && (iAbs = Math.abs(bottom)) > i3) {
                    d0Var2 = d0Var3;
                    i3 = iAbs;
                }
            }
            return d0Var2;
        }

        public void c(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            gi1.a.a(d0Var.a);
        }

        public int d(int i, int i2) {
            int i3;
            int i4 = i & 3158064;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 >> 2;
            } else {
                int i6 = i4 >> 1;
                i5 |= (-3158065) & i6;
                i3 = (i6 & 3158064) >> 2;
            }
            return i5 | i3;
        }

        public final int f(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            return d(k(recyclerView, d0Var), nm3.v(recyclerView));
        }

        public long g(RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.l itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i == 8 ? 200L : 250L;
            }
            return i == 8 ? itemAnimator.n() : itemAnimator.o();
        }

        public int h() {
            return 0;
        }

        public final int i(RecyclerView recyclerView) {
            int i = this.a;
            if (i != -1) {
                return i;
            }
            int dimensionPixelSize = recyclerView.getResources().getDimensionPixelSize(lb2.d);
            this.a = dimensionPixelSize;
            return dimensionPixelSize;
        }

        public float j(RecyclerView.d0 d0Var) {
            return 0.5f;
        }

        public abstract int k(RecyclerView recyclerView, RecyclerView.d0 d0Var);

        public float m(RecyclerView.d0 d0Var) {
            return 0.5f;
        }

        public boolean o(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            return (f(recyclerView, d0Var) & 16711680) != 0;
        }

        public int p(RecyclerView recyclerView, int i, int i2, int i3, long j) {
            int iSignum = (int) (((int) (((int) Math.signum(i2)) * i(recyclerView) * c.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)))) * b.getInterpolation(j <= 2000 ? j / 2000.0f : 1.0f));
            if (iSignum == 0) {
                return i2 > 0 ? 1 : -1;
            }
            return iSignum;
        }

        public boolean q() {
            return true;
        }

        public boolean r() {
            return true;
        }

        public void u(Canvas canvas, RecyclerView recyclerView, RecyclerView.d0 d0Var, float f, float f2, int i, boolean z) {
            gi1.a.d(canvas, recyclerView, d0Var.a, f, f2, i, z);
        }

        public void v(Canvas canvas, RecyclerView recyclerView, RecyclerView.d0 d0Var, float f, float f2, int i, boolean z) {
            gi1.a.c(canvas, recyclerView, d0Var.a, f, f2, i, z);
        }

        public void w(Canvas canvas, RecyclerView recyclerView, RecyclerView.d0 d0Var, List list, int i, float f, float f2) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                g gVar = (g) list.get(i2);
                gVar.e();
                int iSave = canvas.save();
                u(canvas, recyclerView, gVar.e, gVar.j, gVar.k, gVar.f, false);
                canvas.restoreToCount(iSave);
            }
            if (d0Var != null) {
                int iSave2 = canvas.save();
                u(canvas, recyclerView, d0Var, f, f2, i, true);
                canvas.restoreToCount(iSave2);
            }
        }

        public void x(Canvas canvas, RecyclerView recyclerView, RecyclerView.d0 d0Var, List list, int i, float f, float f2) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                g gVar = (g) list.get(i2);
                int iSave = canvas.save();
                v(canvas, recyclerView, gVar.e, gVar.j, gVar.k, gVar.f, false);
                canvas.restoreToCount(iSave);
            }
            if (d0Var != null) {
                int iSave2 = canvas.save();
                v(canvas, recyclerView, d0Var, f, f2, i, true);
                canvas.restoreToCount(iSave2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                g gVar2 = (g) list.get(i3);
                boolean z2 = gVar2.m;
                if (z2 && !gVar2.i) {
                    list.remove(i3);
                } else if (!z2) {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        public abstract boolean y(RecyclerView recyclerView, RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2);

        /* JADX WARN: Multi-variable type inference failed */
        public void z(RecyclerView recyclerView, RecyclerView.d0 d0Var, int i, RecyclerView.d0 d0Var2, int i2, int i3, int i4) {
            RecyclerView.o layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof InterfaceC0017i) {
                ((InterfaceC0017i) layoutManager).b(d0Var.a, d0Var2.a, i3, i4);
                return;
            }
            if (layoutManager.l()) {
                if (layoutManager.R(d0Var2.a) <= recyclerView.getPaddingLeft()) {
                    recyclerView.q1(i2);
                }
                if (layoutManager.U(d0Var2.a) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.q1(i2);
                }
            }
            if (layoutManager.m()) {
                if (layoutManager.V(d0Var2.a) <= recyclerView.getPaddingTop()) {
                    recyclerView.q1(i2);
                }
                if (layoutManager.P(d0Var2.a) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.q1(i2);
                }
            }
        }

        public float l(float f) {
            return f;
        }

        public float n(float f) {
            return f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class g implements Animator.AnimatorListener {
        public final float a;
        public final float b;
        public final float c;
        public final float d;
        public final RecyclerView.d0 e;
        public final int f;
        public final ValueAnimator g;
        public final int h;
        public boolean i;
        public float j;
        public float k;
        public boolean l = false;
        public boolean m = false;
        public float n;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.this.c(valueAnimator.getAnimatedFraction());
            }
        }

        public g(RecyclerView.d0 d0Var, int i, int i2, float f, float f2, float f3, float f4) {
            this.f = i2;
            this.h = i;
            this.e = d0Var;
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new a());
            valueAnimatorOfFloat.setTarget(d0Var.a);
            valueAnimatorOfFloat.addListener(this);
            c(0.0f);
        }

        public void a() {
            this.g.cancel();
        }

        public void b(long j) {
            this.g.setDuration(j);
        }

        public void c(float f) {
            this.n = f;
        }

        public void d() {
            this.e.J(false);
            this.g.start();
        }

        public void e() {
            float f = this.a;
            float f2 = this.c;
            if (f == f2) {
                this.j = this.e.a.getTranslationX();
            } else {
                this.j = f + (this.n * (f2 - f));
            }
            float f3 = this.b;
            float f4 = this.d;
            if (f3 == f4) {
                this.k = this.e.a.getTranslationY();
            } else {
                this.k = f3 + (this.n * (f4 - f3));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            c(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.m) {
                this.e.J(true);
            }
            this.m = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void d(View view) {
    }

    public final void l() {
    }
}
