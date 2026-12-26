package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.d1;
import defpackage.e1;
import defpackage.g0;
import defpackage.nm3;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class o extends g0 {
    public final RecyclerView d;
    public final a e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends g0 {
        public final o d;
        public Map e = new WeakHashMap();

        public a(o oVar) {
            this.d = oVar;
        }

        @Override // defpackage.g0
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            g0 g0Var = (g0) this.e.get(view);
            return g0Var != null ? g0Var.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // defpackage.g0
        public e1 b(View view) {
            g0 g0Var = (g0) this.e.get(view);
            return g0Var != null ? g0Var.b(view) : super.b(view);
        }

        @Override // defpackage.g0
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            g0 g0Var = (g0) this.e.get(view);
            if (g0Var != null) {
                g0Var.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // defpackage.g0
        public void g(View view, d1 d1Var) {
            if (this.d.o() || this.d.d.getLayoutManager() == null) {
                super.g(view, d1Var);
                return;
            }
            this.d.d.getLayoutManager().P0(view, d1Var);
            g0 g0Var = (g0) this.e.get(view);
            if (g0Var != null) {
                g0Var.g(view, d1Var);
            } else {
                super.g(view, d1Var);
            }
        }

        @Override // defpackage.g0
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            g0 g0Var = (g0) this.e.get(view);
            if (g0Var != null) {
                g0Var.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // defpackage.g0
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            g0 g0Var = (g0) this.e.get(viewGroup);
            return g0Var != null ? g0Var.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // defpackage.g0
        public boolean j(View view, int i, Bundle bundle) {
            if (this.d.o() || this.d.d.getLayoutManager() == null) {
                return super.j(view, i, bundle);
            }
            g0 g0Var = (g0) this.e.get(view);
            if (g0Var != null) {
                if (g0Var.j(view, i, bundle)) {
                    return true;
                }
            } else if (super.j(view, i, bundle)) {
                return true;
            }
            return this.d.d.getLayoutManager().j1(view, i, bundle);
        }

        @Override // defpackage.g0
        public void l(View view, int i) {
            g0 g0Var = (g0) this.e.get(view);
            if (g0Var != null) {
                g0Var.l(view, i);
            } else {
                super.l(view, i);
            }
        }

        @Override // defpackage.g0
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            g0 g0Var = (g0) this.e.get(view);
            if (g0Var != null) {
                g0Var.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        public g0 n(View view) {
            return (g0) this.e.remove(view);
        }

        public void o(View view) {
            g0 g0VarK = nm3.k(view);
            if (g0VarK == null || g0VarK == this) {
                return;
            }
            this.e.put(view, g0VarK);
        }
    }

    public o(RecyclerView recyclerView) {
        this.d = recyclerView;
        g0 g0VarN = n();
        if (g0VarN == null || !(g0VarN instanceof a)) {
            this.e = new a(this);
        } else {
            this.e = (a) g0VarN;
        }
    }

    @Override // defpackage.g0
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().L0(accessibilityEvent);
        }
    }

    @Override // defpackage.g0
    public void g(View view, d1 d1Var) {
        super.g(view, d1Var);
        if (o() || this.d.getLayoutManager() == null) {
            return;
        }
        this.d.getLayoutManager().N0(d1Var);
    }

    @Override // defpackage.g0
    public boolean j(View view, int i, Bundle bundle) {
        if (super.j(view, i, bundle)) {
            return true;
        }
        if (o() || this.d.getLayoutManager() == null) {
            return false;
        }
        return this.d.getLayoutManager().h1(i, bundle);
    }

    public g0 n() {
        return this.e;
    }

    public boolean o() {
        return this.d.s0();
    }
}
