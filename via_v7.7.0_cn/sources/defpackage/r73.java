package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class r73 extends FrameLayout {
    public float c;
    public float e;
    public int m;
    public qm3 n;
    public float o;
    public float p;
    public View q;
    public int r;
    public boolean s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public final List x;
    public b y;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(int i, float f);

        boolean b(int i);

        void c(int i);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b implements a {
        public final Fragment a;
        public Fragment b;
        public float c;
        public boolean d = false;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        @Override // r73.a
        public void a(int i, float f) {
            if (this.d) {
                return;
            }
            if (f >= 1.0f) {
                e();
                return;
            }
            View viewX0 = this.b.X0();
            if (viewX0 == null) {
                return;
            }
            if (this.b.l1()) {
                this.d = true;
                f(viewX0);
            } else {
                if (viewX0.getVisibility() != 0) {
                    viewX0.setVisibility(0);
                }
                viewX0.setTranslationX(this.c * (1.0f - f));
            }
        }

        @Override // r73.a
        public boolean b(int i) {
            Fragment fragment = this.a;
            if (fragment != null && !FragmentUtils.e(fragment)) {
                Fragment fragment2 = this.b;
                if (fragment2 != null) {
                    View viewX0 = fragment2.X0();
                    if (viewX0 != null && viewX0.getVisibility() != 0) {
                        viewX0.setTranslationX(this.c);
                        viewX0.setVisibility(0);
                    }
                    return true;
                }
                List listA0 = this.a.I0().A0();
                if (listA0.size() <= 1) {
                    return false;
                }
                for (int iIndexOf = listA0.indexOf(this.a) - 1; iIndexOf >= 0; iIndexOf--) {
                    Fragment fragment3 = (Fragment) listA0.get(iIndexOf);
                    if (fragment3 != null && fragment3.X0() != null) {
                        fragment3.X0().setVisibility(0);
                        float dimension = fragment3.O0().getDimension(kb2.r);
                        this.c = Math.copySign(Math.max(fragment3.X0().getWidth() * 0.3f, Math.abs(dimension)), dimension);
                        this.b = fragment3;
                        break;
                    }
                }
                if (this.b != null) {
                    return true;
                }
            }
            return false;
        }

        @Override // r73.a
        public void c(int i) {
            Fragment fragment;
            if (this.d || i != 0 || (fragment = this.b) == null || fragment.X0() == null) {
                return;
            }
            boolean zL1 = this.b.l1();
            Fragment fragment2 = this.b;
            if (zL1) {
                f(fragment2.X0());
            } else {
                fragment2.X0().setVisibility(8);
                this.b.X0().setTranslationX(0.0f);
            }
        }

        public final void e() {
            if (this.d) {
                return;
            }
            this.d = true;
            Fragment fragment = this.b;
            if (fragment != null && fragment.X0() != null) {
                nm3.c(this.b.X0()).b();
                this.b.X0().setTranslationX(0.0f);
            }
            Fragment fragment2 = this.a;
            if (fragment2 == null || fragment2.e1() || this.a.I0().V0()) {
                return;
            }
            this.a.I0().e1();
        }

        public final void f(View view) {
            if (view.getTranslationX() == 0.0f) {
                return;
            }
            nm3.c(view).g(0.0f).d(120L).e(new DecelerateInterpolator()).f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends qm3.c {
        public c() {
        }

        @Override // qm3.c
        public int a(View view, int i, int i2) {
            if ((r73.this.u & 1) != 0) {
                return Math.min(view.getWidth(), Math.max(i, 0));
            }
            if ((r73.this.u & 2) != 0) {
                return Math.min(0, Math.max(i, -view.getWidth()));
            }
            return 0;
        }

        @Override // qm3.c
        public int d(View view) {
            return 1;
        }

        @Override // qm3.c
        public void h(int i, int i2) {
            super.h(i, i2);
            if ((r73.this.r & i) != 0) {
                r73.this.u = i;
                r73.this.t = i2;
            }
        }

        @Override // qm3.c
        public void j(int i) {
            super.j(i);
            if (i == 0) {
                r73.this.t = -1;
            }
            r73.this.w(i);
        }

        @Override // qm3.c
        public void k(View view, int i, int i2, int i3, int i4) {
            super.k(view, i, i2, i3, i4);
            int i5 = r73.this.u & 1;
            r73 r73Var = r73.this;
            if (i5 != 0) {
                r73Var.o = Math.abs(i / r73Var.getWidth());
            } else if ((r73Var.u & 2) != 0) {
                r73 r73Var2 = r73.this;
                r73Var2.o = Math.abs(i / r73Var2.q.getWidth());
            }
            r73.this.invalidate();
            r73 r73Var3 = r73.this;
            r73Var3.v(r73Var3.n.u());
        }

        @Override // qm3.c
        public void l(View view, float f, float f2) {
            int i = 1;
            int i2 = r73.this.o > r73.this.c ? 1 : 0;
            if ((r73.this.u & 1) != 0) {
                i2 |= (f <= 300.0f || f <= Math.abs(f2) || r73.this.o <= (r73.this.c * 2.0f) / 5.0f) ? 0 : 1;
            } else if ((r73.this.u & 2) != 0) {
                i2 |= (f >= -300.0f || f >= (-Math.abs(f2)) || r73.this.o <= (r73.this.c * 2.0f) / 5.0f) ? 0 : 1;
                i = -1;
            } else {
                i = 0;
            }
            if (r73.this.n.I(i2 != 0 ? i * (view.getWidth() + 10) : 0, view.getTop())) {
                nm3.P(r73.this);
            }
        }

        @Override // qm3.c
        public boolean m(View view, int i) {
            if (view.getTranslationX() != 0.0f || i != r73.this.t || !r73.this.n.w(r73.this.r, i)) {
                return false;
            }
            if ((r73.this.r & 1) == 1 && r73.this.n.w(1, i)) {
                r73.this.u = 1;
            } else if ((r73.this.r & 2) == 2 && r73.this.n.w(2, i)) {
                r73.this.u = 2;
            }
            r73 r73Var = r73.this;
            return r73Var.x(r73Var.u);
        }
    }

    public r73(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = 0.46f;
        this.e = -1.0f;
        this.m = 0;
        this.s = true;
        this.v = 64;
        this.w = false;
        this.x = new ArrayList();
        t();
    }

    private void settlePredictiveBackWithDragHelper(boolean z) {
        int left = this.q.getLeft() + Math.round(this.q.getTranslationX());
        this.q.setTranslationX(0.0f);
        View view = this.q;
        view.offsetLeftAndRight(left - view.getLeft());
        this.w = false;
        int width = z ? this.q.getWidth() + 10 : 0;
        qm3 qm3Var = this.n;
        View view2 = this.q;
        if (qm3Var.K(view2, width, view2.getTop())) {
            nm3.P(this);
            return;
        }
        b bVar = this.y;
        if (z) {
            bVar.e();
        } else {
            bVar.c(0);
        }
    }

    public final void A() {
        int width = getWidth();
        int i = this.m;
        if (i > 0) {
            this.n.G(i);
        } else if (i != -2 && i != -1) {
            this.n.G((int) ((getResources().getDisplayMetrics().density * 20.0f) + 0.5f));
        } else if (width > 0) {
            this.n.G(i == -2 ? width : width / 2);
        }
        float f = this.e;
        if (f < 0.0f || width <= 0) {
            return;
        }
        this.c = Math.min(f / width, 0.46f);
    }

    public void B(float f) {
        if (!this.w || this.q == null) {
            return;
        }
        this.o = Math.max(0.0f, Math.min(0.999f, f));
        View view = this.q;
        view.setTranslationX(view.getWidth() * this.o);
        float f2 = this.o;
        this.p = 1.0f - f2;
        this.y.a(1, f2);
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        this.p = Math.max(0.0f, Math.min(1.0f, 1.0f - this.o));
        if (this.n.k(true)) {
            nm3.P(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (this.v == 0) {
            return super.drawChild(canvas, view, j);
        }
        boolean z = view == this.q;
        boolean zDrawChild = super.drawChild(canvas, view, j);
        if (z && this.p > 0.0f && (this.w || this.n.u() != 0)) {
            s(canvas, view);
        }
        return zDrawChild;
    }

    public void n(a aVar) {
        this.x.add(aVar);
    }

    public void o(Fragment fragment, View view) {
        addView(view);
        this.q = view;
        b bVar = new b(fragment);
        this.y = bVar;
        n(bVar);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (this.w || (!this.s && this.n.u() == 0)) ? super.onInterceptTouchEvent(motionEvent) : this.n.J(motionEvent);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        A();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.w || (!this.s && this.n.u() == 0)) {
            return super.onTouchEvent(motionEvent);
        }
        this.n.A(motionEvent);
        return true;
    }

    public void p(View view) {
        addView(view);
        this.q = view;
    }

    public void q() {
        if (!this.w || this.q == null) {
            return;
        }
        settlePredictiveBackWithDragHelper(false);
    }

    public void r() {
        if (this.w) {
            settlePredictiveBackWithDragHelper(true);
        }
    }

    public final void s(Canvas canvas, View view) {
        int i = ((int) (this.v * this.p)) << 24;
        int iSave = canvas.save();
        float left = view.getLeft() + view.getTranslationX();
        float right = view.getRight() + view.getTranslationX();
        int i2 = this.u;
        if ((i2 & 1) != 0) {
            canvas.clipRect(0.0f, 0.0f, left, getHeight());
        } else if ((i2 & 2) != 0) {
            canvas.clipRect(right, 0.0f, getRight(), getHeight());
        }
        canvas.drawColor(i);
        canvas.restoreToCount(iSave);
    }

    public void setDimAmount(float f) {
        if (f > 1.0f || f < 0.0f) {
            py1.a("DimAmount value should be between 0 and 1.0");
        } else {
            this.v = (int) (f * 255.0f);
        }
    }

    public void setEdgeOrientation(int i) {
        this.r = i;
        this.n.H(i);
    }

    public void setEdgeSize(int i) {
        this.m = i;
        A();
    }

    public void setGestureEnabled(boolean z) {
        this.s = z;
    }

    public void setScrollThresholdPercent(float f) {
        if (f >= 1.0f || f <= 0.0f) {
            py1.a("Threshold percent should be between 0 and 1.0");
        } else {
            this.c = f;
            this.e = -1.0f;
        }
    }

    public void setScrollThresholdSize(float f) {
        if (f < 0.0f) {
            py1.a("Threshold size should be greater than 0");
        } else {
            this.e = f;
            A();
        }
    }

    public final void t() {
        this.n = qm3.l(this, 0.18f, new c());
        setEdgeOrientation(so1.b(getContext()) ? 2 : 1);
    }

    public boolean u() {
        return this.s;
    }

    public final void v(int i) {
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(i, this.o);
        }
    }

    public final void w(int i) {
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((a) it.next()).c(i);
        }
    }

    public final boolean x(int i) {
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            if (!((a) it.next()).b(i)) {
                return false;
            }
        }
        return true;
    }

    public void y() {
        View view;
        if (!this.w || (view = this.q) == null) {
            return;
        }
        nm3.c(view).b();
        this.q.setTranslationX(0.0f);
        this.o = 0.0f;
        this.p = 1.0f;
        this.w = false;
        this.y.c(0);
        invalidate();
    }

    public boolean z() {
        View view;
        if (this.y == null || (view = this.q) == null || this.w || view.getTranslationX() != 0.0f || this.n.u() != 0) {
            return false;
        }
        this.u = 1;
        if (!this.y.b(1)) {
            return false;
        }
        this.w = true;
        B(0.0f);
        return true;
    }

    public r73(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public r73(Context context) {
        this(context, null);
    }
}
