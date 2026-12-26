package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class cy0 extends g0 {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final z31 o = new a();
    public static final a41 p = new b();
    public final AccessibilityManager h;
    public final View i;
    public c j;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements z31 {
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements a41 {
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends e1 {
        public c() {
        }

        @Override // defpackage.e1
        public d1 b(int i) {
            return d1.J(cy0.this.w(i));
        }

        @Override // defpackage.e1
        public d1 d(int i) {
            cy0 cy0Var = cy0.this;
            int i2 = i == 2 ? cy0Var.k : cy0Var.l;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i2);
        }

        @Override // defpackage.e1
        public boolean f(int i, int i2, Bundle bundle) {
            return cy0.this.D(i, i2, bundle);
        }
    }

    public cy0(View view) {
        if (view == null) {
            py1.a("View may not be null");
            throw null;
        }
        this.i = view;
        this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (nm3.t(view) == 0) {
            nm3.c0(view, 1);
        }
    }

    public abstract void B(int i, d1 d1Var);

    public boolean D(int i, int i2, Bundle bundle) {
        return i != -1 ? E(i, i2, bundle) : F(i2, bundle);
    }

    public final boolean E(int i, int i2, Bundle bundle) {
        if (i2 == 1) {
            return H(i);
        }
        if (i2 == 2) {
            return o(i);
        }
        if (i2 != 64) {
            return i2 != 128 ? x(i, i2, bundle) : n(i);
        }
        return G(i);
    }

    public final boolean F(int i, Bundle bundle) {
        return nm3.O(this.i, i, bundle);
    }

    public final boolean G(int i) {
        int i2;
        if (!this.h.isEnabled() || !this.h.isTouchExplorationEnabled() || (i2 = this.k) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            n(i2);
        }
        this.k = i;
        this.i.invalidate();
        I(i, 32768);
        return true;
    }

    public final boolean H(int i) {
        int i2;
        if ((!this.i.isFocused() && !this.i.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            o(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i;
        C(i, true);
        I(i, 8);
        return true;
    }

    public final boolean I(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = this.i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.i, p(i, i2));
    }

    @Override // defpackage.g0
    public e1 b(View view) {
        c cVar = this.j;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.j = cVar2;
        return cVar2;
    }

    @Override // defpackage.g0
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        y(accessibilityEvent);
    }

    @Override // defpackage.g0
    public void g(View view, d1 d1Var) {
        super.g(view, d1Var);
        A(d1Var);
    }

    public final boolean n(int i) {
        if (this.k != i) {
            return false;
        }
        this.k = Integer.MIN_VALUE;
        this.i.invalidate();
        I(i, 65536);
        return true;
    }

    public final boolean o(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        C(i, false);
        I(i, 8);
        return true;
    }

    public final AccessibilityEvent p(int i, int i2) {
        return i != -1 ? q(i, i2) : r(i2);
    }

    public final AccessibilityEvent q(int i, int i2) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        d1 d1VarW = w(i);
        accessibilityEventObtain.getText().add(d1VarW.u());
        accessibilityEventObtain.setContentDescription(d1VarW.p());
        accessibilityEventObtain.setScrollable(d1VarW.G());
        accessibilityEventObtain.setPassword(d1VarW.F());
        accessibilityEventObtain.setEnabled(d1VarW.B());
        accessibilityEventObtain.setChecked(d1VarW.z());
        z(i, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(d1VarW.n());
        f1.a(accessibilityEventObtain, this.i, i);
        accessibilityEventObtain.setPackageName(this.i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent r(int i) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        this.i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    public final d1 s(int i) {
        d1 d1VarI = d1.I();
        d1VarI.Y(true);
        d1VarI.Z(true);
        d1VarI.T("android.view.View");
        Rect rect = n;
        d1VarI.R(rect);
        d1VarI.S(rect);
        d1VarI.e0(this.i);
        B(i, d1VarI);
        if (d1VarI.u() == null && d1VarI.p() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        d1VarI.k(this.e);
        if (this.e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iJ = d1VarI.j();
        if ((iJ & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iJ & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        d1VarI.c0(this.i.getContext().getPackageName());
        d1VarI.i0(this.i, i);
        if (this.k == i) {
            d1VarI.P(true);
            d1VarI.a(128);
        } else {
            d1VarI.P(false);
            d1VarI.a(64);
        }
        boolean z = this.l == i;
        if (z) {
            d1VarI.a(2);
        } else if (d1VarI.C()) {
            d1VarI.a(1);
        }
        d1VarI.a0(z);
        this.i.getLocationOnScreen(this.g);
        d1VarI.l(this.d);
        if (this.d.equals(rect)) {
            d1VarI.k(this.d);
            if (d1VarI.b != -1) {
                d1 d1VarI2 = d1.I();
                for (int i2 = d1VarI.b; i2 != -1; i2 = d1VarI2.b) {
                    d1VarI2.f0(this.i, -1);
                    d1VarI2.R(n);
                    B(i2, d1VarI2);
                    d1VarI2.k(this.e);
                    Rect rect2 = this.d;
                    Rect rect3 = this.e;
                    rect2.offset(rect3.left, rect3.top);
                }
                d1VarI2.M();
            }
            this.d.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
        }
        if (this.i.getLocalVisibleRect(this.f)) {
            this.f.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
            if (this.d.intersect(this.f)) {
                d1VarI.S(this.d);
                if (v(this.d)) {
                    d1VarI.l0(true);
                }
            }
        }
        return d1VarI;
    }

    public final d1 t() {
        d1 d1VarK = d1.K(this.i);
        nm3.M(this.i, d1VarK);
        ArrayList arrayList = new ArrayList();
        u(arrayList);
        if (d1VarK.m() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            d1VarK.c(this.i, ((Integer) arrayList.get(i)).intValue());
        }
        return d1VarK;
    }

    public abstract void u(List list);

    public final boolean v(Rect rect) {
        if (rect == null || rect.isEmpty() || this.i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    public d1 w(int i) {
        return i == -1 ? t() : s(i);
    }

    public abstract boolean x(int i, int i2, Bundle bundle);

    public abstract void z(int i, AccessibilityEvent accessibilityEvent);

    public void A(d1 d1Var) {
    }

    public void y(AccessibilityEvent accessibilityEvent) {
    }

    public void C(int i, boolean z) {
    }
}
