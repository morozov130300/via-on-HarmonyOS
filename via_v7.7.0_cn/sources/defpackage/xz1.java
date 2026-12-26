package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xz1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final View c;
    public ViewTreeObserver e;
    public final Runnable m;

    public xz1(View view, Runnable runnable) {
        this.c = view;
        this.e = view.getViewTreeObserver();
        this.m = runnable;
    }

    public static xz1 a(View view, Runnable runnable) {
        if (view == null) {
            di2.a("view == null");
            return null;
        }
        if (runnable == null) {
            di2.a("runnable == null");
            return null;
        }
        xz1 xz1Var = new xz1(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(xz1Var);
        view.addOnAttachStateChangeListener(xz1Var);
        return xz1Var;
    }

    public void b() {
        if (this.e.isAlive()) {
            this.e.removeOnPreDrawListener(this);
        } else {
            this.c.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.c.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.m.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.e = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
