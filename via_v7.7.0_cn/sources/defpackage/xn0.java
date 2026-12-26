package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xn0 extends FrameLayout {
    public qm3 c;
    public int e;
    public float m;
    public b n;
    public boolean o;
    public boolean p;
    public boolean q;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(float f, boolean z);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends qm3.c {
        public float a;
        public float b;
        public float c;

        public c() {
        }

        @Override // qm3.c
        public int a(View view, int i, int i2) {
            boolean zI = xn0.this.i();
            xn0 xn0Var = xn0.this;
            if (!zI) {
                return Math.max(xn0Var.getPaddingLeft() - xn0.this.e, Math.min(xn0.this.getPaddingLeft() + xn0.this.e, i));
            }
            this.c = Math.max((-xn0Var.e) * this.a, Math.min(xn0.this.e * this.b, this.c + i2));
            int paddingLeft = xn0.this.getPaddingLeft();
            float f = this.c;
            return paddingLeft + ((int) (f / (f < 0.0f ? this.a : this.b)));
        }

        @Override // qm3.c
        public int d(View view) {
            return 1;
        }

        @Override // qm3.c
        public void i(View view, int i) {
            xn0 xn0Var = xn0.this;
            this.a = xn0Var.g(xn0Var.o) ? 1.6f : 1.0f;
            xn0 xn0Var2 = xn0.this;
            this.b = xn0Var2.g(xn0Var2.o ^ true) ? 1.6f : 1.0f;
            int left = view.getLeft() - xn0.this.getPaddingLeft();
            this.c = left * (left < 0 ? this.a : this.b);
        }

        @Override // qm3.c
        public void k(View view, int i, int i2, int i3, int i4) {
            super.k(view, i, i2, i3, i4);
            xn0 xn0Var = xn0.this;
            xn0Var.m = ((i - xn0Var.getPaddingLeft()) / xn0.this.e) / 0.8f;
            if (xn0.this.o) {
                xn0 xn0Var2 = xn0.this;
                xn0Var2.m = -xn0Var2.m;
            }
            if (xn0.this.n != null && xn0.this.i()) {
                xn0.this.n.a(xn0.this.m, false);
            }
            xn0.this.invalidate();
        }

        @Override // qm3.c
        public void l(View view, float f, float f2) {
            if (xn0.this.n != null) {
                xn0.this.n.a(xn0.this.m, true);
            }
            xn0.this.c.I(xn0.this.getPaddingLeft(), xn0.this.getPaddingTop());
            xn0.this.invalidate();
        }

        @Override // qm3.c
        public boolean m(View view, int i) {
            return true;
        }
    }

    public xn0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 300;
        this.o = false;
        this.p = true;
        this.q = false;
        h();
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.c.k(true)) {
            nm3.P(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.q) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (actionMasked == 1) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean g(boolean z) {
        return false;
    }

    public final void h() {
        this.o = so1.b(getContext());
        this.c = qm3.m(this, new c());
    }

    public boolean i() {
        return this.c.u() == 1;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.p ? super.onInterceptTouchEvent(motionEvent) : this.c.J(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.p) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 3) {
            this.m = 0.0f;
        }
        this.c.A(motionEvent);
        return true;
    }

    public void setDragDistance(int i) {
        this.e = i;
    }

    public void setDragListener(b bVar) {
        this.n = bVar;
    }

    public void setDraggale(boolean z) {
        this.p = z;
    }

    public void setInterceptTouchEvent(boolean z) {
        this.q = z;
    }

    public xn0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public xn0(Context context) {
        this(context, null);
    }
}
