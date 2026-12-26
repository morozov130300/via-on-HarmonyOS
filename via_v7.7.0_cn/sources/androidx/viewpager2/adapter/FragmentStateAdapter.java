package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.aq1;
import defpackage.c61;
import defpackage.f82;
import defpackage.gh3;
import defpackage.ig2;
import defpackage.nm3;
import defpackage.ql1;
import defpackage.u43;
import defpackage.x6;
import defpackage.xu;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentStateAdapter extends RecyclerView.Adapter implements u43 {
    public final Lifecycle d;
    public final FragmentManager e;
    public final aq1 f;
    public final aq1 g;
    public final aq1 h;
    public FragmentMaxLifecycleEnforcer i;
    public boolean j;
    public boolean k;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class FragmentMaxLifecycleEnforcer {
        public ViewPager2.i a;
        public RecyclerView.i b;
        public androidx.lifecycle.d c;
        public ViewPager2 d;
        public long e = -1;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a extends ViewPager2.i {
            public a() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void a(int i) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void c(int i) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class b extends d {
            public b() {
                super(null);
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter.d, androidx.recyclerview.widget.RecyclerView.i
            public void a() {
                FragmentMaxLifecycleEnforcer.this.d(true);
            }
        }

        public FragmentMaxLifecycleEnforcer() {
        }

        public final ViewPager2 a(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            ig2.a("Expected ViewPager2 instance. Got: ", parent);
            return null;
        }

        public void b(RecyclerView recyclerView) {
            this.d = a(recyclerView);
            a aVar = new a();
            this.a = aVar;
            this.d.g(aVar);
            b bVar = new b();
            this.b = bVar;
            FragmentStateAdapter.this.E(bVar);
            androidx.lifecycle.d dVar = new androidx.lifecycle.d() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
                @Override // androidx.lifecycle.d
                public void b(ql1 ql1Var, Lifecycle.Event event) {
                    FragmentMaxLifecycleEnforcer.this.d(false);
                }
            };
            this.c = dVar;
            FragmentStateAdapter.this.d.a(dVar);
        }

        public void c(RecyclerView recyclerView) {
            a(recyclerView).n(this.a);
            FragmentStateAdapter.this.G(this.b);
            FragmentStateAdapter.this.d.c(this.c);
            this.d = null;
        }

        public void d(boolean z) {
            int currentItem;
            Fragment fragment;
            if (FragmentStateAdapter.this.a0() || this.d.getScrollState() != 0 || FragmentStateAdapter.this.f.l() || FragmentStateAdapter.this.g() == 0 || (currentItem = this.d.getCurrentItem()) >= FragmentStateAdapter.this.g()) {
                return;
            }
            long jH = FragmentStateAdapter.this.h(currentItem);
            if ((jH != this.e || z) && (fragment = (Fragment) FragmentStateAdapter.this.f.i(jH)) != null && fragment.d1()) {
                this.e = jH;
                h hVarQ = FragmentStateAdapter.this.e.q();
                Fragment fragment2 = null;
                for (int i = 0; i < FragmentStateAdapter.this.f.q(); i++) {
                    long jM = FragmentStateAdapter.this.f.m(i);
                    Fragment fragment3 = (Fragment) FragmentStateAdapter.this.f.r(i);
                    if (fragment3.d1()) {
                        if (jM != this.e) {
                            hVarQ.w(fragment3, Lifecycle.State.STARTED);
                        } else {
                            fragment2 = fragment3;
                        }
                        fragment3.G2(jM == this.e);
                    }
                }
                if (fragment2 != null) {
                    hVarQ.w(fragment2, Lifecycle.State.RESUMED);
                }
                if (hVarQ.r()) {
                    return;
                }
                hVarQ.k();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements View.OnLayoutChangeListener {
        public final /* synthetic */ FrameLayout a;
        public final /* synthetic */ c61 b;

        public a(FrameLayout frameLayout, c61 c61Var) {
            this.a = frameLayout;
            this.b = c61Var;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (this.a.getParent() != null) {
                this.a.removeOnLayoutChangeListener(this);
                FragmentStateAdapter.this.W(this.b);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends FragmentManager.k {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ FrameLayout b;

        public b(Fragment fragment, FrameLayout frameLayout) {
            this.a = fragment;
            this.b = frameLayout;
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public void m(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
            if (fragment == this.a) {
                fragmentManager.G1(this);
                FragmentStateAdapter.this.H(view, this.b);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
            fragmentStateAdapter.j = false;
            fragmentStateAdapter.M();
        }
    }

    public FragmentStateAdapter(FragmentManager fragmentManager, Lifecycle lifecycle) {
        this.f = new aq1();
        this.g = new aq1();
        this.h = new aq1();
        this.j = false;
        this.k = false;
        this.e = fragmentManager;
        this.d = lifecycle;
        super.F(true);
    }

    public static String K(String str, long j) {
        return str + j;
    }

    public static boolean O(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    public static long V(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    public void H(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            xu.a("Design assumption violated.");
            return;
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public boolean I(long j) {
        return j >= 0 && j < ((long) g());
    }

    public abstract Fragment J(int i);

    public final void L(int i) {
        long jH = h(i);
        if (this.f.g(jH)) {
            return;
        }
        Fragment fragmentJ = J(i);
        fragmentJ.F2((Fragment.SavedState) this.g.i(jH));
        this.f.n(jH, fragmentJ);
    }

    public void M() {
        if (!this.k || a0()) {
            return;
        }
        x6 x6Var = new x6();
        for (int i = 0; i < this.f.q(); i++) {
            long jM = this.f.m(i);
            if (!I(jM)) {
                x6Var.add(Long.valueOf(jM));
                this.h.o(jM);
            }
        }
        if (!this.j) {
            this.k = false;
            for (int i2 = 0; i2 < this.f.q(); i2++) {
                long jM2 = this.f.m(i2);
                if (!N(jM2)) {
                    x6Var.add(Long.valueOf(jM2));
                }
            }
        }
        Iterator it = x6Var.iterator();
        while (it.hasNext()) {
            X(((Long) it.next()).longValue());
        }
    }

    public final boolean N(long j) {
        View viewX0;
        if (this.h.g(j)) {
            return true;
        }
        Fragment fragment = (Fragment) this.f.i(j);
        return (fragment == null || (viewX0 = fragment.X0()) == null || viewX0.getParent() == null) ? false : true;
    }

    public final Long P(int i) {
        Long lValueOf = null;
        for (int i2 = 0; i2 < this.h.q(); i2++) {
            if (((Integer) this.h.r(i2)).intValue() == i) {
                if (lValueOf != null) {
                    xu.a("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                    return null;
                }
                lValueOf = Long.valueOf(this.h.m(i2));
            }
        }
        return lValueOf;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void w(c61 c61Var, int i) {
        long jN = c61Var.n();
        int id = c61Var.Q().getId();
        Long lP = P(id);
        if (lP != null && lP.longValue() != jN) {
            X(lP.longValue());
            this.h.o(lP.longValue());
        }
        this.h.n(jN, Integer.valueOf(id));
        L(i);
        FrameLayout frameLayoutQ = c61Var.Q();
        if (nm3.F(frameLayoutQ)) {
            if (frameLayoutQ.getParent() != null) {
                xu.a("Design assumption violated.");
                return;
            }
            frameLayoutQ.addOnLayoutChangeListener(new a(frameLayoutQ, c61Var));
        }
        M();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final c61 y(ViewGroup viewGroup, int i) {
        return c61.P(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final boolean A(c61 c61Var) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final void B(c61 c61Var) {
        W(c61Var);
        M();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void D(c61 c61Var) {
        Long lP = P(c61Var.Q().getId());
        if (lP != null) {
            X(lP.longValue());
            this.h.o(lP.longValue());
        }
    }

    public void W(final c61 c61Var) {
        Fragment fragment = (Fragment) this.f.i(c61Var.n());
        if (fragment == null) {
            xu.a("Design assumption violated.");
            return;
        }
        FrameLayout frameLayoutQ = c61Var.Q();
        View viewX0 = fragment.X0();
        if (!fragment.d1() && viewX0 != null) {
            xu.a("Design assumption violated.");
            return;
        }
        if (fragment.d1() && viewX0 == null) {
            Z(fragment, frameLayoutQ);
            return;
        }
        if (fragment.d1() && viewX0.getParent() != null) {
            if (viewX0.getParent() != frameLayoutQ) {
                H(viewX0, frameLayoutQ);
            }
        } else {
            if (fragment.d1()) {
                H(viewX0, frameLayoutQ);
                return;
            }
            if (a0()) {
                if (this.e.N0()) {
                    return;
                }
                this.d.a(new androidx.lifecycle.d() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
                    @Override // androidx.lifecycle.d
                    public void b(ql1 ql1Var, Lifecycle.Event event) {
                        if (FragmentStateAdapter.this.a0()) {
                            return;
                        }
                        ql1Var.e0().c(this);
                        if (nm3.F(c61Var.Q())) {
                            FragmentStateAdapter.this.W(c61Var);
                        }
                    }
                });
            } else {
                Z(fragment, frameLayoutQ);
                this.e.q().e(fragment, "f" + c61Var.n()).w(fragment, Lifecycle.State.STARTED).k();
                this.i.d(false);
            }
        }
    }

    public final void X(long j) {
        ViewParent parent;
        Fragment fragment = (Fragment) this.f.i(j);
        if (fragment == null) {
            return;
        }
        if (fragment.X0() != null && (parent = fragment.X0().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!I(j)) {
            this.g.o(j);
        }
        if (!fragment.d1()) {
            this.f.o(j);
            return;
        }
        if (a0()) {
            this.k = true;
            return;
        }
        if (fragment.d1() && I(j)) {
            this.g.n(j, this.e.v1(fragment));
        }
        this.e.q().s(fragment).k();
        this.f.o(j);
    }

    public final void Y() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final c cVar = new c();
        this.d.a(new androidx.lifecycle.d() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.5
            @Override // androidx.lifecycle.d
            public void b(ql1 ql1Var, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    handler.removeCallbacks(cVar);
                    ql1Var.e0().c(this);
                }
            }
        });
        handler.postDelayed(cVar, 10000L);
    }

    public final void Z(Fragment fragment, FrameLayout frameLayout) {
        this.e.m1(new b(fragment, frameLayout), false);
    }

    @Override // defpackage.u43
    public final void a(Parcelable parcelable) {
        if (!this.g.l() || !this.f.l()) {
            xu.a("Expected the adapter to be 'fresh' while restoring state.");
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (O(str, "f#")) {
                this.f.n(V(str, "f#"), this.e.x0(bundle, str));
            } else {
                if (!O(str, "s#")) {
                    gh3.a("Unexpected key in savedState: ", str);
                    return;
                }
                long jV = V(str, "s#");
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (I(jV)) {
                    this.g.n(jV, savedState);
                }
            }
        }
        if (this.f.l()) {
            return;
        }
        this.k = true;
        this.j = true;
        M();
        Y();
    }

    public boolean a0() {
        return this.e.V0();
    }

    @Override // defpackage.u43
    public final Parcelable b() {
        Bundle bundle = new Bundle(this.f.q() + this.g.q());
        for (int i = 0; i < this.f.q(); i++) {
            long jM = this.f.m(i);
            Fragment fragment = (Fragment) this.f.i(jM);
            if (fragment != null && fragment.d1()) {
                this.e.l1(bundle, K("f#", jM), fragment);
            }
        }
        for (int i2 = 0; i2 < this.g.q(); i2++) {
            long jM2 = this.g.m(i2);
            if (I(jM2)) {
                bundle.putParcelable(K("s#", jM2), (Parcelable) this.g.i(jM2));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long h(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void v(RecyclerView recyclerView) {
        f82.a(this.i == null);
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.i = fragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void z(RecyclerView recyclerView) {
        this.i.c(recyclerView);
        this.i = null;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class d extends RecyclerView.i {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void e(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void g(int i, int i2, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void h(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void l(int i, int i2, int i3) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void m(int i, int i2) {
            a();
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    public FragmentStateAdapter(Fragment fragment) {
        this(fragment.u0(), fragment.e0());
    }
}
