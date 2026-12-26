package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import defpackage.dn3;
import defpackage.h51;
import defpackage.j51;
import defpackage.nm3;
import defpackage.ob2;
import defpackage.se1;
import defpackage.w51;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class g {
    public final f a;
    public final w51 b;
    public final Fragment c;
    public boolean d = false;
    public int e = -1;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public g(f fVar, w51 w51Var, ClassLoader classLoader, e eVar, Bundle bundle) {
        this.a = fVar;
        this.b = w51Var;
        Fragment fragmentA = ((FragmentState) bundle.getParcelable("state")).a(eVar, classLoader);
        this.c = fragmentA;
        fragmentA.e = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentA.D2(bundle2);
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentA);
        }
    }

    public void a() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.c);
        }
        Bundle bundle = this.c.e;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.c.U1(bundle2);
        this.a.a(this.c, bundle2, false);
    }

    public void b() {
        Fragment fragmentQ0 = FragmentManager.q0(this.c.S);
        Fragment fragmentH0 = this.c.H0();
        if (fragmentQ0 != null && !fragmentQ0.equals(fragmentH0)) {
            Fragment fragment = this.c;
            FragmentStrictMode.i(fragment, fragmentQ0, fragment.J);
        }
        int iJ = this.b.j(this.c);
        Fragment fragment2 = this.c;
        fragment2.S.addView(fragment2.T, iJ);
    }

    public void c() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.c);
        }
        Fragment fragment = this.c;
        Fragment fragment2 = fragment.r;
        g gVarN = null;
        if (fragment2 != null) {
            g gVarN2 = this.b.n(fragment2.p);
            Fragment fragment3 = this.c;
            if (gVarN2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(fragment3);
                Fragment fragment4 = this.c.r;
                sb.append(" declared target fragment ");
                sb.append(fragment4);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            fragment3.s = fragment3.r.p;
            fragment3.r = null;
            gVarN = gVarN2;
        } else {
            String str = fragment.s;
            if (str != null && (gVarN = this.b.n(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(this.c);
                String str2 = this.c.s;
                sb2.append(" declared target fragment ");
                sb2.append(str2);
                sb2.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb2.toString());
            }
        }
        if (gVarN != null) {
            gVarN.m();
        }
        Fragment fragment5 = this.c;
        fragment5.F = fragment5.E.B0();
        Fragment fragment6 = this.c;
        fragment6.H = fragment6.E.E0();
        this.a.g(this.c, false);
        this.c.V1();
        this.a.b(this.c, false);
    }

    public int d() {
        Fragment fragment = this.c;
        if (fragment.E == null) {
            return fragment.c;
        }
        int iMin = this.e;
        int i = b.a[fragment.d0.ordinal()];
        if (i != 1) {
            if (i == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i != 3) {
                iMin = i != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.c;
        if (fragment2.z) {
            boolean z = fragment2.A;
            int i2 = this.e;
            if (z) {
                iMin = Math.max(i2, 2);
                View view = this.c.T;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = i2 < 4 ? Math.min(iMin, fragment2.c) : Math.min(iMin, 1);
            }
        }
        if (!this.c.v) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment3 = this.c;
        ViewGroup viewGroup = fragment3.S;
        SpecialEffectsController.Operation.LifecycleImpact lifecycleImpactQ = viewGroup != null ? SpecialEffectsController.t(viewGroup, fragment3.I0()).q(this) : null;
        if (lifecycleImpactQ == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (lifecycleImpactQ == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.c;
            if (fragment4.w) {
                iMin = fragment4.g1() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.c;
        if (fragment5.U && fragment5.c < 5) {
            iMin = Math.min(iMin, 4);
        }
        Fragment fragment6 = this.c;
        if (fragment6.x && fragment6.S != null) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.c);
        }
        return iMin;
    }

    public void e() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.c);
        }
        Bundle bundle = this.c.e;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.c;
        if (fragment.b0) {
            fragment.c = 1;
            fragment.z2();
        } else {
            this.a.h(fragment, bundle2, false);
            this.c.Y1(bundle2);
            this.a.c(this.c, bundle2, false);
        }
    }

    public void f() {
        String resourceName;
        if (this.c.z) {
            return;
        }
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.c);
        }
        Bundle bundle = this.c.e;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterE2 = this.c.e2(bundle2);
        Fragment fragment = this.c;
        ViewGroup viewGroup2 = fragment.S;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = fragment.J;
            if (i != 0) {
                if (i == -1) {
                    se1.a("Cannot create fragment ", this.c, " for a container view with no id");
                    return;
                }
                viewGroup = (ViewGroup) fragment.E.w0().i(this.c.J);
                if (viewGroup == null) {
                    Fragment fragment2 = this.c;
                    if (!fragment2.B) {
                        try {
                            resourceName = fragment2.O0().getResourceName(this.c.J);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.c.J) + " (" + resourceName + ") for fragment " + this.c);
                    }
                } else if (!(viewGroup instanceof h51)) {
                    FragmentStrictMode.h(this.c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.c;
        fragment3.S = viewGroup;
        fragment3.a2(layoutInflaterE2, viewGroup, bundle2);
        if (this.c.T != null) {
            if (FragmentManager.O0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.c);
            }
            this.c.T.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.c;
            fragment4.T.setTag(ob2.a, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.c;
            if (fragment5.L) {
                fragment5.T.setVisibility(8);
            }
            boolean zIsAttachedToWindow = this.c.T.isAttachedToWindow();
            Fragment fragment6 = this.c;
            if (zIsAttachedToWindow) {
                nm3.V(fragment6.T);
            } else {
                View view = fragment6.T;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.c.r2();
            f fVar = this.a;
            Fragment fragment7 = this.c;
            fVar.m(fragment7, fragment7.T, bundle2, false);
            int visibility = this.c.T.getVisibility();
            this.c.J2(this.c.T.getAlpha());
            Fragment fragment8 = this.c;
            if (fragment8.S != null && visibility == 0) {
                View viewFindFocus = fragment8.T.findFocus();
                if (viewFindFocus != null) {
                    this.c.E2(viewFindFocus);
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.c);
                    }
                }
                this.c.T.setAlpha(0.0f);
            }
        }
        this.c.c = 2;
    }

    public void g() {
        Fragment fragmentF;
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.c);
        }
        Fragment fragment = this.c;
        boolean zIsChangingConfigurations = true;
        boolean z = fragment.w && !fragment.g1();
        if (z) {
            Fragment fragment2 = this.c;
            if (!fragment2.y) {
                this.b.B(fragment2.p, null);
            }
        }
        if (!z && !this.b.p().v(this.c)) {
            String str = this.c.s;
            if (str != null && (fragmentF = this.b.f(str)) != null && fragmentF.N) {
                this.c.r = fragmentF;
            }
            this.c.c = 0;
            return;
        }
        j51 j51Var = this.c.F;
        if (j51Var instanceof dn3) {
            zIsChangingConfigurations = this.b.p().s();
        } else if (j51Var.q() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) j51Var.q()).isChangingConfigurations();
        }
        if ((z && !this.c.y) || zIsChangingConfigurations) {
            this.b.p().k(this.c, false);
        }
        this.c.b2();
        this.a.d(this.c, false);
        for (g gVar : this.b.k()) {
            if (gVar != null) {
                Fragment fragmentK = gVar.k();
                if (this.c.p.equals(fragmentK.s)) {
                    fragmentK.r = this.c;
                    fragmentK.s = null;
                }
            }
        }
        Fragment fragment3 = this.c;
        String str2 = fragment3.s;
        if (str2 != null) {
            fragment3.r = this.b.f(str2);
        }
        this.b.s(this);
    }

    public void h() {
        View view;
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.c);
        }
        Fragment fragment = this.c;
        ViewGroup viewGroup = fragment.S;
        if (viewGroup != null && (view = fragment.T) != null) {
            viewGroup.removeView(view);
        }
        this.c.c2();
        this.a.n(this.c, false);
        Fragment fragment2 = this.c;
        fragment2.S = null;
        fragment2.T = null;
        fragment2.f0 = null;
        fragment2.g0.m(null);
        this.c.A = false;
    }

    public void i() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.c);
        }
        this.c.d2();
        this.a.e(this.c, false);
        Fragment fragment = this.c;
        fragment.c = -1;
        fragment.F = null;
        fragment.H = null;
        fragment.E = null;
        if ((!fragment.w || fragment.g1()) && !this.b.p().v(this.c)) {
            return;
        }
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.c);
        }
        this.c.b1();
    }

    public void j() {
        Fragment fragment = this.c;
        if (fragment.z && fragment.A && !fragment.C) {
            if (FragmentManager.O0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.c);
            }
            Bundle bundle = this.c.e;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.c;
            fragment2.a2(fragment2.e2(bundle2), null, bundle2);
            View view = this.c.T;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.c;
                fragment3.T.setTag(ob2.a, fragment3);
                Fragment fragment4 = this.c;
                if (fragment4.L) {
                    fragment4.T.setVisibility(8);
                }
                this.c.r2();
                f fVar = this.a;
                Fragment fragment5 = this.c;
                fVar.m(fragment5, fragment5.T, bundle2, false);
                this.c.c = 2;
            }
        }
    }

    public Fragment k() {
        return this.c;
    }

    public final boolean l(View view) {
        if (view == this.c.T) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.c.T) {
                return true;
            }
        }
        return false;
    }

    public void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.d) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z = false;
            while (true) {
                int iD = d();
                Fragment fragment = this.c;
                int i = fragment.c;
                if (iD == i) {
                    if (!z && i == -1 && fragment.w && !fragment.g1() && !this.c.y) {
                        if (FragmentManager.O0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.c);
                        }
                        this.b.p().k(this.c, true);
                        this.b.s(this);
                        if (FragmentManager.O0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.c);
                        }
                        this.c.b1();
                    }
                    Fragment fragment2 = this.c;
                    if (fragment2.Z) {
                        if (fragment2.T != null && (viewGroup = fragment2.S) != null) {
                            SpecialEffectsController specialEffectsControllerT = SpecialEffectsController.t(viewGroup, fragment2.I0());
                            if (this.c.L) {
                                specialEffectsControllerT.i(this);
                            } else {
                                specialEffectsControllerT.k(this);
                            }
                        }
                        Fragment fragment3 = this.c;
                        FragmentManager fragmentManager = fragment3.E;
                        if (fragmentManager != null) {
                            fragmentManager.M0(fragment3);
                        }
                        Fragment fragment4 = this.c;
                        fragment4.Z = false;
                        fragment4.D1(fragment4.L);
                        this.c.G.N();
                    }
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                            i();
                            break;
                        case 0:
                            if (fragment.y && this.b.q(fragment.p) == null) {
                                this.b.B(this.c.p, r());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.c.c = 1;
                            break;
                        case 2:
                            fragment.A = false;
                            fragment.c = 2;
                            break;
                        case 3:
                            if (FragmentManager.O0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.c);
                            }
                            Fragment fragment5 = this.c;
                            if (fragment5.y) {
                                this.b.B(fragment5.p, r());
                            } else if (fragment5.T != null && fragment5.m == null) {
                                s();
                            }
                            Fragment fragment6 = this.c;
                            if (fragment6.T != null && (viewGroup2 = fragment6.S) != null) {
                                SpecialEffectsController.t(viewGroup2, fragment6.I0()).j(this);
                            }
                            this.c.c = 3;
                            break;
                        case 4:
                            v();
                            break;
                        case 5:
                            fragment.c = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.T != null && (viewGroup3 = fragment.S) != null) {
                                SpecialEffectsController.t(viewGroup3, fragment.I0()).h(SpecialEffectsController.Operation.State.from(this.c.T.getVisibility()), this);
                            }
                            this.c.c = 4;
                            break;
                        case 5:
                            u();
                            break;
                        case 6:
                            fragment.c = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z = true;
            }
        } finally {
            this.d = false;
        }
    }

    public void n() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.c);
        }
        this.c.j2();
        this.a.f(this.c, false);
    }

    public void o(ClassLoader classLoader) {
        Bundle bundle = this.c.e;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.c.e.getBundle("savedInstanceState") == null) {
            this.c.e.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.c;
            fragment.m = fragment.e.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.c;
            fragment2.n = fragment2.e.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) this.c.e.getParcelable("state");
            if (fragmentState != null) {
                Fragment fragment3 = this.c;
                fragment3.s = fragmentState.v;
                fragment3.t = fragmentState.w;
                Boolean bool = fragment3.o;
                if (bool != null) {
                    fragment3.V = bool.booleanValue();
                    this.c.o = null;
                } else {
                    fragment3.V = fragmentState.x;
                }
            }
            Fragment fragment4 = this.c;
            if (fragment4.V) {
                return;
            }
            fragment4.U = true;
        } catch (BadParcelableException e) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + k(), e);
        }
    }

    public void p() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.c);
        }
        View viewC0 = this.c.C0();
        if (viewC0 != null && l(viewC0)) {
            boolean zRequestFocus = viewC0.requestFocus();
            if (FragmentManager.O0(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(viewC0);
                sb.append(" ");
                sb.append(zRequestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.c);
                sb.append(" resulting in focused view ");
                sb.append(this.c.T.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.c.E2(null);
        this.c.n2();
        this.a.i(this.c, false);
        this.b.B(this.c.p, null);
        Fragment fragment = this.c;
        fragment.e = null;
        fragment.m = null;
        fragment.n = null;
    }

    public Fragment.SavedState q() {
        if (this.c.c > -1) {
            return new Fragment.SavedState(r());
        }
        return null;
    }

    public Bundle r() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.c;
        if (fragment.c == -1 && (bundle = fragment.e) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(this.c));
        if (this.c.c > -1) {
            Bundle bundle3 = new Bundle();
            this.c.o2(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.a.j(this.c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.c.i0.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleU1 = this.c.G.u1();
            if (!bundleU1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleU1);
            }
            if (this.c.T != null) {
                s();
            }
            SparseArray<? extends Parcelable> sparseArray = this.c.m;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.c.n;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.c.q;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public void s() {
        if (this.c.T == null) {
            return;
        }
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.c + " with view " + this.c.T);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.c.T.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.c.m = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.c.f0.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.c.n = bundle;
    }

    public void t(int i) {
        this.e = i;
    }

    public void u() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.c);
        }
        this.c.p2();
        this.a.k(this.c, false);
    }

    public void v() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.c);
        }
        this.c.q2();
        this.a.l(this.c, false);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View c;

        public a(View view) {
            this.c = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.c.removeOnAttachStateChangeListener(this);
            nm3.V(this.c);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public g(f fVar, w51 w51Var, Fragment fragment) {
        this.a = fVar;
        this.b = w51Var;
        this.c = fragment;
    }

    public g(f fVar, w51 w51Var, Fragment fragment, Bundle bundle) {
        this.a = fVar;
        this.b = w51Var;
        this.c = fragment;
        fragment.m = null;
        fragment.n = null;
        fragment.D = 0;
        fragment.A = false;
        fragment.v = false;
        Fragment fragment2 = fragment.r;
        fragment.s = fragment2 != null ? fragment2.p : null;
        fragment.r = null;
        fragment.e = bundle;
        fragment.q = bundle.getBundle("arguments");
    }
}
