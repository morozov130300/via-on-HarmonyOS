package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class gn3 {
    public final WeakReference a;
    public Runnable b = null;
    public Runnable c = null;
    public int d = -1;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, Runnable runnable) {
            return viewPropertyAnimator.withEndAction(runnable);
        }

        public static ViewPropertyAnimator b(ViewPropertyAnimator viewPropertyAnimator) {
            return viewPropertyAnimator.withLayer();
        }

        public static ViewPropertyAnimator c(ViewPropertyAnimator viewPropertyAnimator, Runnable runnable) {
            return viewPropertyAnimator.withStartAction(runnable);
        }
    }

    public gn3(View view) {
        this.a = new WeakReference(view);
    }

    public gn3 a(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    public void b() {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public gn3 c(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().rotation(f);
        }
        return this;
    }

    public gn3 d(long j) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public gn3 e(Interpolator interpolator) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public void f() {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public gn3 g(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().translationX(f);
        }
        return this;
    }

    public gn3 h(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }

    public gn3 i(Runnable runnable) {
        View view = (View) this.a.get();
        if (view != null) {
            a.a(view.animate(), runnable);
        }
        return this;
    }

    public gn3 j(Runnable runnable) {
        View view = (View) this.a.get();
        if (view != null) {
            a.c(view.animate(), runnable);
        }
        return this;
    }
}
