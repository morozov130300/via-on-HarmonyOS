package mark.via.settings.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.cb0;
import defpackage.e00;
import defpackage.fb2;
import defpackage.hk3;
import defpackage.jc3;
import defpackage.ql1;
import defpackage.sn3;
import defpackage.st1;
import defpackage.te2;
import defpackage.wx;
import defpackage.xq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mark.via.settings.helper.FabPreferenceViewDelegate;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class SettingsSearchLocator {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class Pending extends RecyclerView.i implements d {
        public final Fragment c;
        public final RecyclerView e;
        public final st1 m;
        public final Bundle n;
        public ViewTreeObserver p;
        public boolean s;
        public boolean t;
        public ValueAnimator u;
        public RecyclerView.n v;
        public final List o = new ArrayList();
        public final ViewTreeObserver.OnPreDrawListener q = new ViewTreeObserver.OnPreDrawListener() { // from class: mark.via.settings.search.a
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return SettingsSearchLocator.Pending.o(this.c);
            }
        };
        public int r = -1;
        public final Runnable w = new Runnable() { // from class: mark.via.settings.search.b
            @Override // java.lang.Runnable
            public final void run() {
                this.c.v();
            }
        };

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a extends RecyclerView.n {
            public final /* synthetic */ float a;
            public final /* synthetic */ Paint b;

            public a(float f, Paint paint) {
                this.a = f;
                this.b = paint;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.n
            public void k(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
                RecyclerView.d0 d0VarC0 = recyclerView.c0(Pending.this.r);
                if (d0VarC0 == null || Pending.this.r >= Pending.this.m.H().size()) {
                    return;
                }
                Pending pending = Pending.this;
                if (pending.w(pending.m.H().get(Pending.this.r))) {
                    View view = d0VarC0.a;
                    float x = view.getX();
                    float y = view.getY();
                    float x2 = view.getX() + view.getWidth();
                    float y2 = view.getY() + view.getHeight();
                    float f = this.a;
                    canvas.drawRoundRect(x, y, x2, y2, f, f, this.b);
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Pending.this.u();
            }
        }

        public Pending(Fragment fragment, RecyclerView recyclerView, Bundle bundle) {
            this.c = fragment;
            this.e = recyclerView;
            this.n = bundle;
            this.m = (st1) recyclerView.getAdapter();
        }

        public static /* synthetic */ void n(Pending pending, Paint paint, ValueAnimator valueAnimator) {
            pending.getClass();
            paint.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            pending.e.invalidate();
        }

        public static /* synthetic */ boolean o(Pending pending) {
            pending.B();
            return true;
        }

        private void x() {
            this.e.removeCallbacks(this.w);
            this.e.post(this.w);
        }

        public final void A() {
            ViewTreeObserver viewTreeObserver = this.p;
            if (viewTreeObserver == null) {
                return;
            }
            if (viewTreeObserver.isAlive()) {
                this.p.removeOnPreDrawListener(this.q);
            } else {
                this.e.getViewTreeObserver().removeOnPreDrawListener(this.q);
            }
            this.p = null;
        }

        public final void B() {
            RecyclerView.d0 d0VarC0;
            if (this.s || this.r < 0 || this.e.getAdapter() != this.m || this.n.getBoolean("settings_search_consumed") || this.r >= this.m.H().size() || !w(this.m.H().get(this.r)) || (d0VarC0 = this.e.c0(this.r)) == null || this.e.B0() || this.e.isLayoutRequested() || !d0VarC0.a.isLaidOut() || d0VarC0.a.isLayoutRequested()) {
                return;
            }
            View view = d0VarC0.a;
            int paddingLeft = ((this.e.getPaddingLeft() + this.e.getWidth()) - this.e.getPaddingRight()) / 2;
            int paddingTop = ((this.e.getPaddingTop() + this.e.getHeight()) - this.e.getPaddingBottom()) / 2;
            int left = (view.getLeft() + (view.getWidth() / 2)) - paddingLeft;
            int top = (view.getTop() + (view.getHeight() / 2)) - paddingTop;
            if ((left != 0 && this.e.canScrollHorizontally(left)) || (top != 0 && this.e.canScrollVertically(top))) {
                this.e.scrollBy(left, top);
            }
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                if (!((Lifecycle) it.next()).b().isAtLeast(Lifecycle.State.RESUMED)) {
                    return;
                }
            }
            this.n.putBoolean("settings_search_consumed", true);
            Fragment fragmentH0 = this.c.H0();
            if (fragmentH0 != null && this.n.containsKey("settings_search_section")) {
                Bundle bundleT0 = fragmentH0.t0();
                if (SettingsSearchLocator.c(bundleT0) && bundleT0.getInt("settings_search_target") == this.n.getInt("settings_search_target")) {
                    bundleT0.putBoolean("settings_search_consumed", true);
                }
            }
            z();
            A();
            final Paint paint = new Paint(1);
            paint.setColor(e00.a(this.c.F(), fb2.h));
            paint.setAlpha(85);
            a aVar = new a(sn3.f(this.e.getContext(), 4.0f), paint);
            this.v = aVar;
            this.e.k(aVar);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(85, 25, 85, 0);
            this.u = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(1800L);
            this.u.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mark.via.settings.search.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SettingsSearchLocator.Pending.n(this.a, paint, valueAnimator);
                }
            });
            this.u.addListener(new b());
            this.u.start();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            x();
        }

        @Override // androidx.lifecycle.d
        public void b(ql1 ql1Var, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                u();
            } else if (event == Lifecycle.Event.ON_RESUME) {
                this.e.invalidate();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i, int i2) {
            x();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void h(int i, int i2) {
            x();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void l(int i, int i2, int i3) {
            x();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void m(int i, int i2) {
            x();
        }

        public final void u() {
            if (this.s) {
                return;
            }
            this.s = true;
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                ((Lifecycle) it.next()).c(this);
            }
            this.o.clear();
            this.e.removeCallbacks(this.w);
            A();
            z();
            ValueAnimator valueAnimator = this.u;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            RecyclerView.n nVar = this.v;
            if (nVar != null) {
                this.e.e1(nVar);
            }
        }

        public final void v() {
            if (this.s || this.n.getBoolean("settings_search_consumed")) {
                return;
            }
            this.r = -1;
            for (int i = 0; i < this.m.H().size(); i++) {
                if (w(this.m.H().get(i))) {
                    this.r = i;
                    break;
                }
            }
            int i2 = this.r;
            if (i2 < 0) {
                return;
            }
            this.e.q1(i2);
            this.e.invalidate();
        }

        public final boolean w(Object obj) {
            return !((this.c instanceof hk3) && (obj instanceof wx)) && SettingsSearchLocator.d(obj) == this.n.getInt("settings_search_target");
        }

        public void y() {
            this.m.E(this);
            this.t = true;
            ViewTreeObserver viewTreeObserver = this.e.getViewTreeObserver();
            this.p = viewTreeObserver;
            viewTreeObserver.addOnPreDrawListener(this.q);
            for (Fragment fragmentH0 = this.c; fragmentH0 != null; fragmentH0 = fragmentH0.H0()) {
                Lifecycle lifecycleE0 = fragmentH0.Y0().e0();
                this.o.add(lifecycleE0);
                lifecycleE0.a(this);
            }
            x();
        }

        public final void z() {
            if (this.t) {
                this.m.G(this);
                this.t = false;
            }
        }
    }

    public static void b(Fragment fragment, RecyclerView recyclerView) {
        Bundle bundleT0 = fragment.t0();
        if (c(bundleT0) && (recyclerView.getAdapter() instanceof st1)) {
            new Pending(fragment, recyclerView, bundleT0).y();
        }
    }

    public static boolean c(Bundle bundle) {
        return (bundle == null || !bundle.containsKey("settings_search_target") || bundle.getBoolean("settings_search_consumed")) ? false : true;
    }

    public static int d(Object obj) {
        if (obj instanceof jc3) {
            return ((jc3) obj).d();
        }
        if (obj instanceof xq) {
            return ((xq) obj).b();
        }
        if (obj instanceof cb0) {
            return ((cb0) obj).b();
        }
        if (obj instanceof FabPreferenceViewDelegate.Item) {
            return -10002;
        }
        if (obj instanceof te2) {
            return -10003;
        }
        return obj instanceof String ? -10001 : Integer.MIN_VALUE;
    }
}
