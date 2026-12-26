package mark.via.common.widget;

import android.animation.ObjectAnimator;
import android.os.Build;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import defpackage.ej0;
import defpackage.eq3;
import defpackage.nm3;
import defpackage.py1;
import defpackage.sn3;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class GestureTouchEvent {
    public final View a;
    public final b b;
    public final int c;
    public final int d;
    public State e = State.IGNORED;
    public View f;
    public boolean g;
    public int h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public float p;
    public boolean q;
    public int r;
    public int s;
    public int t;
    public long u;
    public ObjectAnimator v;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public enum State {
        IGNORED,
        DETECTING,
        AWAITING_HORIZONTAL,
        HORIZONTAL,
        VERTICAL_PENDING,
        VERTICAL_DRAGGING
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.values().length];
            a = iArr;
            try {
                iArr[State.DETECTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[State.AWAITING_HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[State.HORIZONTAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[State.VERTICAL_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[State.VERTICAL_DRAGGING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        boolean a();

        void b();

        void c(View view, int i);

        boolean d(View view);

        void e(boolean z);

        int f(View view);

        boolean g();

        void h(int i);

        void i(float f);

        void j(boolean z);

        boolean k(View view);

        int l();

        float m();
    }

    public GestureTouchEvent(View view, b bVar) {
        if (view == null || bVar == null) {
            py1.a("indicator and callback must not be null");
            throw null;
        }
        this.a = view;
        this.b = bVar;
        this.c = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.d = sn3.f(view.getContext(), 4.0f);
        view.setVisibility(0);
    }

    public static boolean f(View view, float f) {
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        View rootView = view.getRootView();
        eq3 eq3VarY = nm3.y(rootView);
        int i = eq3VarY == null ? 0 : eq3VarY.f(eq3.m.e()).d;
        if (i == 0) {
            return false;
        }
        int[] iArr = new int[2];
        rootView.getLocationOnScreen(iArr);
        return f >= ((float) ((iArr[1] + rootView.getHeight()) - i));
    }

    public final void a() {
        this.e = State.IGNORED;
        this.f = null;
        this.g = false;
        this.q = false;
    }

    public final void b(View view, MotionEvent motionEvent, float f, float f2) {
        float f3 = f - this.i;
        float f4 = f2 - this.j;
        if (Math.abs(f3) >= Math.abs(f4)) {
            c(view, motionEvent, f, f2);
            return;
        }
        if (Math.abs(f3) > this.c || Math.abs(f4) > this.c) {
            if (!this.g || !this.b.k(view)) {
                a();
                return;
            }
            b bVar = this.b;
            if (f4 >= 0.0f ? bVar.m() > 0.0f : bVar.m() < 1.0f) {
                o(f2);
                d(f, f2);
            } else {
                this.e = State.VERTICAL_PENDING;
                this.m = f;
                this.n = f2;
            }
        }
    }

    public final void c(View view, MotionEvent motionEvent, float f, float f2) {
        float f3 = f - this.i;
        float f4 = f2 - this.j;
        if (this.e != State.DETECTING || Math.abs(f3) > this.d || Math.abs(f4) > this.d) {
            int i = f3 > 0.0f ? 1 : 2;
            if ((this.h & i) != i) {
                a();
                return;
            }
            if (!this.b.d(view)) {
                this.e = State.AWAITING_HORIZONTAL;
                this.k = f;
                this.l = f2;
                this.u = motionEvent.getEventTime();
                return;
            }
            float fMax = Math.max(1L, motionEvent.getEventTime() - this.u);
            float f5 = (f - this.k) / fMax;
            if (Math.abs(f5) <= Math.abs((f2 - this.l) / fMax) || Math.abs(f5) <= 0.5f || Math.abs(f3) <= Math.abs(f4) + this.d) {
                a();
            } else {
                n(view, i, f3);
            }
        }
    }

    public final void d(float f, float f2) {
        int iL = this.b.l();
        float f3 = f2 - this.l;
        if (iL > 0) {
            b bVar = this.b;
            bVar.i(bVar.m() - (f3 / iL));
            if (f3 != 0.0f) {
                b bVar2 = this.b;
                if (f3 >= 0.0f ? bVar2.m() <= 0.0f : bVar2.m() >= 1.0f) {
                    boolean z = this.b.m() <= 0.0f;
                    this.b.e(z);
                    if (!z && !this.b.g()) {
                        a();
                        return;
                    } else {
                        this.e = State.VERTICAL_PENDING;
                        this.m = f;
                        this.n = f2;
                    }
                }
            }
        }
        this.l = f2;
    }

    public final void e() {
        ObjectAnimator objectAnimatorOfFloat;
        float fAbs;
        int iAbs = Math.abs(this.s);
        int i = this.r;
        if (iAbs < i) {
            fAbs = i == 0 ? 0.0f : Math.abs(this.s) / this.r;
            View view = this.a;
            Property property = View.TRANSLATION_X;
            int i2 = this.t;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, this.s + i2, i2);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
            this.b.h(this.s <= 0 ? 2 : 1);
            fAbs = 1.0f;
        }
        this.v = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration((long) (fAbs * 300.0f));
        objectAnimatorOfFloat.start();
    }

    public final void g(View view, MotionEvent motionEvent) {
        State state;
        if (this.f != view || (state = this.e) == State.IGNORED) {
            return;
        }
        if ((state == State.VERTICAL_PENDING || state == State.VERTICAL_DRAGGING) && !this.b.k(view)) {
            j();
            return;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i = a.a[this.e.ordinal()];
        if (i == 1) {
            b(view, motionEvent, rawX, rawY);
            return;
        }
        if (i == 2) {
            c(view, motionEvent, rawX, rawY);
            return;
        }
        if (i == 3) {
            p(rawX);
            return;
        }
        if (i != 4) {
            if (i != 5) {
                return;
            }
            d(rawX, rawY);
        } else if (!l(rawX, rawY)) {
            q(rawX, rawY);
        } else {
            o(rawY);
            d(rawX, rawY);
        }
    }

    public void h(View view, MotionEvent motionEvent) {
        if (view == null || motionEvent == null) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m(view, motionEvent);
            return;
        }
        if (actionMasked == 1) {
            i();
            return;
        }
        if (actionMasked == 2) {
            g(view, motionEvent);
            return;
        }
        if (actionMasked != 3) {
            if (actionMasked != 5) {
                return;
            }
            j();
            return;
        }
        State state = this.e;
        if ((state == State.VERTICAL_DRAGGING || state == State.VERTICAL_PENDING) && ej0.l()) {
            i();
        } else {
            j();
        }
    }

    public final void i() {
        State state = this.e;
        if (state == State.HORIZONTAL) {
            e();
        } else if (state == State.VERTICAL_DRAGGING) {
            float f = this.p;
            this.b.j(f >= 1.0f || (f > 0.0f && this.b.m() < 0.5f));
        }
        a();
    }

    public void j() {
        if (this.q) {
            this.b.j(this.o);
        }
        k();
        a();
    }

    public final void k() {
        ObjectAnimator objectAnimator = this.v;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.v = null;
        }
        this.s = 0;
        this.a.setAlpha(1.0f);
        this.a.setTranslationX(0.0f);
    }

    public final boolean l(float f, float f2) {
        float f3 = f - this.m;
        float f4 = f2 - this.n;
        if (this.b.m() >= 1.0f) {
            if (f4 <= 0.0f) {
                return false;
            }
        } else if (f4 >= 0.0f) {
            return false;
        }
        return Math.abs(f4) > ((float) this.c) && Math.abs(f4) > Math.abs(f3);
    }

    public final void m(View view, MotionEvent motionEvent) {
        k();
        this.f = view;
        this.i = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        this.j = rawY;
        float f = this.i;
        this.k = f;
        this.l = rawY;
        this.m = f;
        this.n = rawY;
        this.u = motionEvent.getEventTime();
        this.h = this.b.f(view);
        boolean z = this.b.k(view) && !f(view, this.j);
        this.g = z;
        this.q = false;
        this.e = (this.h != 0 || z) ? State.DETECTING : State.IGNORED;
    }

    public final void n(View view, int i, float f) {
        int iMax = Math.max(this.a.getWidth(), this.a.getMeasuredWidth());
        if (iMax <= 0) {
            a();
            return;
        }
        this.e = State.HORIZONTAL;
        this.r = (iMax * 4) / 5;
        this.t = f > 0.0f ? -10 : view.getWidth() + iMax + 10;
        this.s = 0;
        this.b.c(this.a, i);
        this.a.setTranslationX(this.t);
        p(this.i + f);
    }

    public final void o(float f) {
        this.e = State.VERTICAL_DRAGGING;
        if (!this.q) {
            this.o = this.b.a();
            this.p = this.b.m();
            this.q = true;
        }
        float f2 = this.n;
        this.l = f2 + Math.copySign(this.c, f - f2);
        this.b.b();
    }

    public final void p(float f) {
        int i = (((int) (f - this.k)) * 8) / 10;
        this.k = f;
        int i2 = this.s;
        int i3 = i2 + i;
        int i4 = this.r;
        if (i3 > i4 && i > 0) {
            i = i4 - i2;
        } else if (i2 + i < (-i4) && i < 0) {
            i = (-i4) - i2;
        }
        if ((i2 > 0 && i2 + i <= 0) || (i2 < 0 && i2 + i >= 0)) {
            i = 0;
        }
        int i5 = i2 + i;
        this.s = i5;
        this.a.setTranslationX(this.t + i5);
    }

    public final void q(float f, float f2) {
        float fM = this.b.m();
        float f3 = this.n;
        if (fM >= 1.0f) {
            if (f2 >= f3) {
                return;
            }
        } else if (f2 <= f3) {
            return;
        }
        this.m = f;
        this.n = f2;
    }
}
