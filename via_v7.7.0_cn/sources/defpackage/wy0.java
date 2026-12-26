package defpackage;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Interpolator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wy0 {
    public static long n = 1500;
    public static final int[] o = {R.attr.state_pressed};
    public static final int[] p = new int[0];
    public static int q = 20;
    public static int r = 32;
    public static int s = 4;
    public static int t = 4;
    public static int u = -2139062144;
    public static int v = -16537100;
    public static int w = 72;
    public static int x = 24;
    public static int y = 36;
    public static int z = R.style.Animation.Dialog;
    public final View a;
    public final float b;
    public float c;
    public final Rect d;
    public Drawable e;
    public final c f;
    public int g;
    public final d h;
    public boolean i;
    public float j;
    public boolean k;
    public boolean l;
    public boolean m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final float a;
        public final c b;
        public Drawable f;
        public boolean j;
        public boolean e = true;
        public int g = wy0.u;
        public int h = wy0.v;
        public int c = b(wy0.q);
        public int d = b(wy0.r);
        public float i = 0.0f;

        public b(c cVar) {
            this.b = cVar;
            this.a = cVar.getFastScrollableView().getContext().getResources().getDisplayMetrics().density;
        }

        public wy0 a() {
            if (this.f == null) {
                this.f = c();
            }
            return new wy0(this.b, this.c, this.d, this.f, this.e, this.i, this.j);
        }

        public int b(float f) {
            return (int) ((f * this.a) + 0.5f);
        }

        public final Drawable c() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(this.h);
            float f = this.c / 2.0f;
            int iB = b(wy0.t);
            int iB2 = (this.c - iB) - b(wy0.s);
            gradientDrawable.setCornerRadius(f);
            stateListDrawable.addState(wy0.o, new InsetDrawable((Drawable) gradientDrawable, iB2, iB, iB, iB));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(this.g);
            gradientDrawable2.setCornerRadius(f);
            stateListDrawable.addState(wy0.p, new InsetDrawable((Drawable) gradientDrawable2, iB2, iB, iB, iB));
            return stateListDrawable;
        }

        public b d(boolean z) {
            this.j = z;
            return this;
        }

        public b e(float f) {
            this.i = f;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        int a();

        void b(MotionEvent motionEvent);

        int c();

        int d();

        wy0 getFastScrollDelegate();

        View getFastScrollableView();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class d implements Runnable {
        public static final float[] r = {255.0f};
        public static final float[] s = {0.0f};
        public float[] m;
        public View n;
        public long p;
        public final Interpolator o = new Interpolator(1, 2);
        public int q = 0;
        public final int c = ViewConfiguration.getScrollDefaultDelay();
        public final int e = ViewConfiguration.getScrollBarFadeDuration();

        public d(ViewConfiguration viewConfiguration, View view) {
            this.n = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            if (jCurrentAnimationTimeMillis >= this.p) {
                int i = (int) jCurrentAnimationTimeMillis;
                Interpolator interpolator = this.o;
                interpolator.setKeyFrame(0, i, r);
                interpolator.setKeyFrame(1, i + this.e, s);
                this.q = 2;
                this.n.invalidate();
            }
        }
    }

    public wy0(c cVar, int i, int i2, Drawable drawable, boolean z2, float f, boolean z3) {
        this.k = false;
        this.l = false;
        this.m = false;
        View fastScrollableView = cVar.getFastScrollableView();
        this.a = fastScrollableView;
        fastScrollableView.setVerticalScrollBarEnabled(false);
        Context context = fastScrollableView.getContext();
        this.j = f;
        this.b = context.getResources().getDisplayMetrics().density;
        this.g = f(r);
        this.d = new Rect(0, 0, i, i2);
        this.e = drawable;
        this.f = cVar;
        this.h = new d(ViewConfiguration.get(context), fastScrollableView);
        this.i = z2;
        this.m = z3;
    }

    public boolean c() {
        return d(n);
    }

    public boolean d(long j) {
        this.a.postInvalidateOnAnimation();
        if (this.k) {
            return false;
        }
        if (this.h.q == 0) {
            j = Math.max(750L, j);
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() + j;
        d dVar = this.h;
        dVar.p = jCurrentAnimationTimeMillis;
        dVar.q = 1;
        this.a.removeCallbacks(dVar);
        this.a.postDelayed(this.h, jCurrentAnimationTimeMillis - AnimationUtils.currentAnimationTimeMillis());
        return false;
    }

    public void e(Canvas canvas) {
        k(canvas);
    }

    public final int f(float f) {
        return (int) ((this.b * f) + 0.5f);
    }

    public final boolean g() {
        return false;
    }

    public boolean h() {
        return this.k;
    }

    public void i() {
        g();
    }

    public void j() {
        this.a.removeCallbacks(this.h);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final void k(Canvas canvas) {
        boolean z2;
        if (!this.k) {
            d dVar = this.h;
            int i = dVar.q;
            if (i == 0) {
                return;
            }
            if (i == 2) {
                float[] fArr = dVar.m;
                z2 = true;
                if (fArr == null) {
                    fArr = new float[1];
                    dVar.m = fArr;
                }
                if (dVar.o.timeToValues(fArr) == Interpolator.Result.FREEZE_END) {
                    dVar.q = 0;
                } else {
                    this.e.setAlpha(Math.round(fArr[0]));
                }
            } else {
                this.e.setAlpha(255);
            }
            if (x(0)) {
                int scrollY = this.a.getScrollY();
                int scrollX = this.a.getScrollX();
                Drawable drawable = this.e;
                Rect rect = this.d;
                drawable.setBounds(rect.left + scrollX, rect.top + scrollY, rect.right + scrollX, rect.bottom + scrollY);
                this.e.draw(canvas);
            }
            if (z2) {
                this.a.invalidate();
            }
        }
        this.e.setAlpha(255);
        z2 = false;
        if (x(0)) {
            int scrollY2 = this.a.getScrollY();
            int scrollX2 = this.a.getScrollX();
            Drawable drawable2 = this.e;
            Rect rect2 = this.d;
            drawable2.setBounds(rect2.left + scrollX2, rect2.top + scrollY2, rect2.right + scrollX2, rect2.bottom + scrollY2);
            this.e.draw(canvas);
        }
        if (z2) {
            this.a.invalidate();
        }
    }

    public boolean l(MotionEvent motionEvent) {
        return m(motionEvent);
    }

    public final boolean m(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            return o(motionEvent);
        }
        return false;
    }

    public boolean n(MotionEvent motionEvent) {
        return o(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    public final boolean o(MotionEvent motionEvent) {
        int iRound;
        int actionMasked = motionEvent.getActionMasked();
        float y2 = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                if (this.k) {
                    r(false);
                    this.k = false;
                    c();
                    if (actionMasked == 1 && !this.l) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(0);
                        this.f.b(motionEventObtain);
                        this.f.b(motionEvent);
                        motionEventObtain.recycle();
                    }
                }
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    if (this.k) {
                        r(false);
                        this.k = false;
                        c();
                        if (actionMasked == 1) {
                            MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                            motionEventObtain2.setAction(0);
                            this.f.b(motionEventObtain2);
                            this.f.b(motionEvent);
                            motionEventObtain2.recycle();
                        }
                    }
                }
            } else if (this.k && (iRound = Math.round(y2 - this.c)) != 0) {
                if (this.l) {
                    x(iRound);
                    this.c = y2;
                } else {
                    float fAbs = Math.abs(iRound);
                    float f = this.j;
                    if (fAbs > f) {
                        x((int) (iRound > 0 ? iRound - f : iRound + f));
                        this.l = true;
                        this.c = y2;
                    }
                }
            }
        } else {
            if (this.h.q == 0) {
                this.k = false;
                return false;
            }
            if (!this.k) {
                this.l = false;
                x(0);
                float x2 = motionEvent.getX();
                Rect rect = this.d;
                if (y2 >= rect.top && y2 <= rect.bottom && x2 >= rect.left && x2 <= rect.right) {
                    this.k = true;
                    this.c = y2;
                    this.f.b(motionEvent);
                    MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent);
                    motionEventObtain3.setAction(3);
                    this.f.b(motionEventObtain3);
                    motionEventObtain3.recycle();
                    r(true);
                    y(0, true);
                    this.a.removeCallbacks(this.h);
                }
            }
        }
        if (!this.k) {
            return false;
        }
        this.a.invalidate();
        this.a.getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    public void p(View view, int i) {
        if (i == 0 && this.a.isAttachedToWindow()) {
            g();
        }
    }

    public void q(int i) {
        if (i == 0) {
            g();
        }
    }

    public final void r(boolean z2) {
        this.e.setState(z2 ? o : p);
        this.a.invalidate();
    }

    public void s(boolean z2) {
        if (this.m == z2) {
            return;
        }
        this.m = z2;
        x(0);
    }

    public void t(Drawable drawable) {
        if (drawable == null) {
            py1.a("drawable == null");
        } else {
            this.e = drawable;
            x(0);
        }
    }

    public void u(boolean z2) {
        if (this.i != z2) {
            this.i = z2;
            x(0);
        }
    }

    public void v(int i, int i2) {
        Rect rect = this.d;
        rect.left = rect.right - f(i);
        this.g = f(i2);
        x(0);
    }

    public void w(int i) {
        this.j = Math.max(0, i);
    }

    public final boolean x(int i) {
        return y(i, false);
    }

    public final boolean y(int i, boolean z2) {
        int iA = this.f.a();
        if (iA <= 0) {
            return false;
        }
        int iD = this.f.d();
        int iC = this.f.c();
        int i2 = iA - iC;
        int height = this.a.getHeight();
        if (i2 <= height) {
            return false;
        }
        float f = i2;
        float f2 = (iD * 1.0f) / f;
        float f3 = (iC * 1.0f) / iA;
        int iWidth = this.d.width();
        boolean z3 = this.m;
        Rect rect = this.d;
        if (z3) {
            rect.left = 0;
            rect.right = iWidth;
        } else {
            rect.right = this.a.getWidth();
            Rect rect2 = this.d;
            rect2.left = rect2.right - iWidth;
        }
        boolean z4 = this.i;
        int iMax = this.g;
        if (z4) {
            iMax = Math.max(iMax, Math.round(Math.min(f3, 0.25f) * height));
        }
        Rect rect3 = this.d;
        rect3.bottom = rect3.top + iMax;
        int i3 = height - iMax;
        float f4 = i3;
        int iRound = Math.round(f2 * f4);
        Rect rect4 = this.d;
        rect4.offsetTo(rect4.left, iRound);
        if (i == 0) {
            return true;
        }
        int i4 = iRound + i;
        if (i4 <= i3) {
            i3 = i4 < 0 ? 0 : i4;
        }
        int iRound2 = Math.round(f * ((i3 * 1.0f) / f4)) - iD;
        View view = this.a;
        if (view instanceof AbsListView) {
            ((AbsListView) view).smoothScrollBy(iRound2, 0);
            return true;
        }
        view.scrollBy(0, iRound2);
        return true;
    }
}
