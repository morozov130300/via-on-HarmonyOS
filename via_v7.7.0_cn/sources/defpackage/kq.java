package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class kq {
    public static final boolean h;
    public final nq a;
    public final m20 b;
    public final boolean c;
    public final Rect d = new Rect();
    public final int[] e = new int[2];
    public final ViewTreeObserver.OnGlobalLayoutListener f = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: jq
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            this.c.g();
        }
    };
    public boolean g;

    static {
        h = Build.VERSION.SDK_INT <= 30;
    }

    public kq(nq nqVar, int i, m20 m20Var) {
        this.a = nqVar;
        this.b = m20Var;
        this.c = Build.VERSION.SDK_INT >= 30 && i >= 139;
    }

    public static void c(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.bottomMargin == i) {
            return;
        }
        marginLayoutParams.bottomMargin = i;
        view.requestLayout();
    }

    public void b(eq3 eq3Var) {
        if (this.g) {
            if (h) {
                g();
                return;
            }
            boolean zJ = eq3Var.j(eq3.m.c());
            int i = eq3Var.f(eq3.m.c()).d;
            this.a.getLocationInWindow(this.e);
            f(zJ, zJ ? Math.max(0, (this.e[1] + this.a.getHeight()) - (this.a.getRootView().getHeight() - i)) : 0);
        }
    }

    public void d() {
        if (this.g) {
            return;
        }
        this.g = true;
        if (h) {
            this.a.getViewTreeObserver().addOnGlobalLayoutListener(this.f);
        }
        nm3.V(this.a.c);
    }

    public void e() {
        if (this.g) {
            this.g = false;
            if (h) {
                this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this.f);
            }
            c(this.a.c, 0);
            c(this.a.o, 0);
            this.b.accept(Boolean.FALSE);
        }
    }

    public final void f(boolean z, int i) {
        c(this.a.c, this.c ? 0 : i);
        if (this.c) {
            this.a.getLocationInWindow(this.e);
            int height = (this.e[1] + this.a.getHeight()) - i;
            this.a.o.getLocationInWindow(this.e);
            c(this.a.o, z ? Math.max(0, ((this.e[1] + this.a.o.getHeight()) + ((ViewGroup.MarginLayoutParams) this.a.o.getLayoutParams()).bottomMargin) - height) : 0);
        }
        this.b.accept(Boolean.valueOf(z));
    }

    public final void g() {
        if (!this.g || this.a.getHeight() == 0) {
            return;
        }
        this.a.getWindowVisibleDisplayFrame(this.d);
        View rootView = this.a.getRootView();
        rootView.getLocationOnScreen(this.e);
        boolean z = (this.e[1] + rootView.getHeight()) - this.d.bottom >= sn3.f(this.a.getContext(), 120.0f);
        this.a.getLocationOnScreen(this.e);
        f(z, z ? Math.max(0, (this.e[1] + this.a.getHeight()) - this.d.bottom) : 0);
    }

    public boolean h() {
        return this.c;
    }
}
