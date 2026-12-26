package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.ActivityResultRegistry;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.k;
import defpackage.a51;
import defpackage.cn3;
import defpackage.d61;
import defpackage.dn3;
import defpackage.f51;
import defpackage.g51;
import defpackage.in3;
import defpackage.j51;
import defpackage.kn3;
import defpackage.ln3;
import defpackage.lx2;
import defpackage.n1;
import defpackage.o1;
import defpackage.o90;
import defpackage.p1;
import defpackage.ql1;
import defpackage.qm1;
import defpackage.rk1;
import defpackage.s51;
import defpackage.um1;
import defpackage.ut1;
import defpackage.w71;
import defpackage.wt1;
import defpackage.x1;
import defpackage.xu;
import defpackage.y1;
import defpackage.y41;
import defpackage.yj2;
import defpackage.zj2;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, ql1, dn3, androidx.lifecycle.c, zj2 {
    public static final Object n0 = new Object();
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public FragmentManager E;
    public j51 F;
    public Fragment H;
    public int I;
    public int J;
    public String K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean R;
    public ViewGroup S;
    public View T;
    public boolean U;
    public i W;
    public Handler X;
    public boolean Z;
    public LayoutInflater a0;
    public boolean b0;
    public String c0;
    public Bundle e;
    public androidx.lifecycle.e e0;
    public d61 f0;
    public k.b h0;
    public yj2 i0;
    public int j0;
    public SparseArray m;
    public Bundle n;
    public Boolean o;
    public Bundle q;
    public Fragment r;
    public int t;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public int c = -1;
    public String p = UUID.randomUUID().toString();
    public String s = null;
    public Boolean u = null;
    public FragmentManager G = new s51();
    public boolean Q = true;
    public boolean V = true;
    public Runnable Y = new b();
    public Lifecycle.State d0 = Lifecycle.State.RESUMED;
    public wt1 g0 = new wt1();
    public final AtomicInteger k0 = new AtomicInteger();
    public final ArrayList l0 = new ArrayList();
    public final j m0 = new c();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class InstantiationException extends RuntimeException {
        public InstantiationException(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends x1 {
        public final /* synthetic */ AtomicReference a;
        public final /* synthetic */ p1 b;

        public a(AtomicReference atomicReference, p1 p1Var) {
            this.a = atomicReference;
            this.b = p1Var;
        }

        @Override // defpackage.x1
        public void b(Object obj, n1 n1Var) {
            x1 x1Var = (x1) this.a.get();
            if (x1Var != null) {
                x1Var.b(obj, n1Var);
            } else {
                xu.a("Operation cannot be started before fragment is in created state");
            }
        }

        @Override // defpackage.x1
        public void c() {
            x1 x1Var = (x1) this.a.getAndSet(null);
            if (x1Var != null) {
                x1Var.c();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.P2();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends j {
        public c() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.j
        public void a() {
            Fragment.this.i0.c();
            SavedStateHandleSupport.c(Fragment.this);
            Bundle bundle = Fragment.this.e;
            Fragment.this.i0.d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.j0(false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements Runnable {
        public final /* synthetic */ SpecialEffectsController c;

        public e(SpecialEffectsController specialEffectsController) {
            this.c = specialEffectsController;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c.u()) {
                this.c.l();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class f extends g51 {
        public f() {
        }

        @Override // defpackage.g51
        public View i(int i) {
            View view = Fragment.this.T;
            if (view != null) {
                return view.findViewById(i);
            }
            a51.a("Fragment ", Fragment.this, " does not have a view");
            return null;
        }

        @Override // defpackage.g51
        public boolean o() {
            return Fragment.this.T != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class g implements w71 {
        public g() {
        }

        @Override // defpackage.w71
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResultRegistry apply(Void r3) {
            Fragment fragment = Fragment.this;
            Object obj = fragment.F;
            return obj instanceof y1 ? ((y1) obj).f() : fragment.f0().f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class h extends j {
        public final /* synthetic */ w71 a;
        public final /* synthetic */ AtomicReference b;
        public final /* synthetic */ p1 c;
        public final /* synthetic */ o1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(w71 w71Var, AtomicReference atomicReference, p1 p1Var, o1 o1Var) {
            super(null);
            this.a = w71Var;
            this.b = atomicReference;
            this.c = p1Var;
            this.d = o1Var;
        }

        @Override // androidx.fragment.app.Fragment.j
        public void a() {
            String strO0 = Fragment.this.o0();
            this.b.set(((ActivityResultRegistry) this.a.apply(null)).j(strO0, Fragment.this, this.c, this.d));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class i {
        public View a;
        public boolean b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public ArrayList h;
        public ArrayList i;
        public Object j = null;
        public Object k;
        public Object l;
        public Object m;
        public Object n;
        public Object o;
        public Boolean p;
        public Boolean q;
        public float r;
        public View s;
        public boolean t;

        public i() {
            Object obj = Fragment.n0;
            this.k = obj;
            this.l = null;
            this.m = obj;
            this.n = null;
            this.o = obj;
            this.r = 1.0f;
            this.s = null;
        }
    }

    public Fragment() {
        a1();
    }

    public static Fragment c1(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) androidx.fragment.app.e.d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.D2(bundle);
            return fragment;
        } catch (IllegalAccessException e2) {
            y41.a(str, ": make sure class name exists, is public, and has an empty constructor that is public", e2);
            return null;
        } catch (java.lang.InstantiationException e3) {
            y41.a(str, ": make sure class name exists, is public, and has an empty constructor that is public", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            y41.a(str, ": could not find Fragment constructor", e4);
            return null;
        } catch (InvocationTargetException e5) {
            y41.a(str, ": calling Fragment constructor caused an exception", e5);
            return null;
        }
    }

    public static /* synthetic */ void i0(Fragment fragment) {
        fragment.f0.d(fragment.n);
        fragment.n = null;
    }

    @Override // defpackage.dn3
    public cn3 A() {
        if (this.E == null) {
            xu.a("Can't access ViewModels from detached fragment");
            return null;
        }
        if (F0() != Lifecycle.State.INITIALIZED.ordinal()) {
            return this.E.J0(this);
        }
        xu.a("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        return null;
    }

    public Object A0() {
        i iVar = this.W;
        if (iVar == null) {
            return null;
        }
        return iVar.l;
    }

    public void A1() {
        this.R = true;
    }

    public final void A2() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.T != null) {
            Bundle bundle = this.e;
            B2(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.e = null;
    }

    public lx2 B0() {
        i iVar = this.W;
        if (iVar == null) {
            return null;
        }
        iVar.getClass();
        return null;
    }

    public void B1() {
        this.R = true;
    }

    public final void B2(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.m;
        if (sparseArray != null) {
            this.T.restoreHierarchyState(sparseArray);
            this.m = null;
        }
        this.R = false;
        T1(bundle);
        if (!this.R) {
            androidx.fragment.app.c.a(this, " did not call through to super.onViewStateRestored()");
        } else if (this.T != null) {
            this.f0.a(Lifecycle.Event.ON_CREATE);
        }
    }

    public View C0() {
        i iVar = this.W;
        if (iVar == null) {
            return null;
        }
        return iVar.s;
    }

    public LayoutInflater C1(Bundle bundle) {
        return E0(bundle);
    }

    public void C2(int i2, int i3, int i4, int i5) {
        if (this.W == null && i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            return;
        }
        m0().c = i2;
        m0().d = i3;
        m0().e = i4;
        m0().f = i5;
    }

    public final Object D0() {
        j51 j51Var = this.F;
        if (j51Var == null) {
            return null;
        }
        return j51Var.u();
    }

    public void D2(Bundle bundle) {
        if (this.E == null || !k1()) {
            this.q = bundle;
        } else {
            xu.a("Fragment already added and state has been saved");
        }
    }

    public LayoutInflater E0(Bundle bundle) {
        j51 j51Var = this.F;
        if (j51Var == null) {
            xu.a("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        LayoutInflater layoutInflaterV = j51Var.v();
        rk1.a(layoutInflaterV, this.G.C0());
        return layoutInflaterV;
    }

    public void E1(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.R = true;
    }

    public void E2(View view) {
        m0().s = view;
    }

    public final Context F() {
        Context contextV0 = v0();
        if (contextV0 != null) {
            return contextV0;
        }
        qm1.a("Fragment ", this, " not attached to a context.");
        return null;
    }

    public final int F0() {
        Lifecycle.State state = this.d0;
        return (state == Lifecycle.State.INITIALIZED || this.H == null) ? state.ordinal() : Math.min(state.ordinal(), this.H.F0());
    }

    public void F1(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.R = true;
        j51 j51Var = this.F;
        Activity activityP = j51Var == null ? null : j51Var.p();
        if (activityP != null) {
            this.R = false;
            E1(activityP, attributeSet, bundle);
        }
    }

    public void F2(SavedState savedState) {
        Bundle bundle;
        if (this.E != null) {
            xu.a("Fragment already added");
            return;
        }
        if (savedState == null || (bundle = savedState.c) == null) {
            bundle = null;
        }
        this.e = bundle;
    }

    public int G0() {
        i iVar = this.W;
        if (iVar == null) {
            return 0;
        }
        return iVar.g;
    }

    public void G2(boolean z) {
        if (this.Q != z) {
            this.Q = z;
            if (this.P && d1() && !f1()) {
                this.F.y();
            }
        }
    }

    public final Fragment H0() {
        return this.H;
    }

    public boolean H1(MenuItem menuItem) {
        return false;
    }

    public void H2(int i2) {
        if (this.W == null && i2 == 0) {
            return;
        }
        m0();
        this.W.g = i2;
    }

    public final FragmentManager I0() {
        FragmentManager fragmentManager = this.E;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        qm1.a("Fragment ", this, " not associated with a fragment manager.");
        return null;
    }

    public void I2(boolean z) {
        if (this.W == null) {
            return;
        }
        m0().b = z;
    }

    public boolean J0() {
        i iVar = this.W;
        if (iVar == null) {
            return false;
        }
        return iVar.b;
    }

    public void J1() {
        this.R = true;
    }

    public void J2(float f2) {
        m0().r = f2;
    }

    public int K0() {
        i iVar = this.W;
        if (iVar == null) {
            return 0;
        }
        return iVar.e;
    }

    public void K2(ArrayList arrayList, ArrayList arrayList2) {
        m0();
        i iVar = this.W;
        iVar.h = arrayList;
        iVar.i = arrayList2;
    }

    public int L0() {
        i iVar = this.W;
        if (iVar == null) {
            return 0;
        }
        return iVar.f;
    }

    public void L2(Intent intent) {
        M2(intent, null);
    }

    @Override // defpackage.zj2
    public final androidx.savedstate.a M() {
        return this.i0.b();
    }

    public float M0() {
        i iVar = this.W;
        if (iVar == null) {
            return 1.0f;
        }
        return iVar.r;
    }

    public void M2(Intent intent, Bundle bundle) {
        j51 j51Var = this.F;
        if (j51Var != null) {
            j51Var.x(this, intent, -1, bundle);
        } else {
            qm1.a("Fragment ", this, " not attached to Activity");
        }
    }

    public Object N0() {
        i iVar = this.W;
        if (iVar == null) {
            return null;
        }
        Object obj = iVar.m;
        return obj == n0 ? A0() : obj;
    }

    public void N2(Intent intent, int i2) {
        O2(intent, i2, null);
    }

    public final Resources O0() {
        return F().getResources();
    }

    public void O1() {
        this.R = true;
    }

    public void O2(Intent intent, int i2, Bundle bundle) {
        if (this.F != null) {
            I0().X0(this, intent, i2, bundle);
        } else {
            qm1.a("Fragment ", this, " not attached to Activity");
        }
    }

    public Object P0() {
        i iVar = this.W;
        if (iVar == null) {
            return null;
        }
        Object obj = iVar.k;
        return obj == n0 ? x0() : obj;
    }

    public void P2() {
        if (this.W == null || !m0().t) {
            return;
        }
        if (this.F == null) {
            m0().t = false;
        } else if (Looper.myLooper() != this.F.s().getLooper()) {
            this.F.s().postAtFrontOfQueue(new d());
        } else {
            j0(true);
        }
    }

    public Object Q0() {
        i iVar = this.W;
        if (iVar == null) {
            return null;
        }
        return iVar.n;
    }

    public void Q1() {
        this.R = true;
    }

    public Object R0() {
        i iVar = this.W;
        if (iVar == null) {
            return null;
        }
        Object obj = iVar.o;
        return obj == n0 ? Q0() : obj;
    }

    public void R1() {
        this.R = true;
    }

    public ArrayList S0() {
        ArrayList arrayList;
        i iVar = this.W;
        return (iVar == null || (arrayList = iVar.h) == null) ? new ArrayList() : arrayList;
    }

    public ArrayList T0() {
        ArrayList arrayList;
        i iVar = this.W;
        return (iVar == null || (arrayList = iVar.i) == null) ? new ArrayList() : arrayList;
    }

    public void T1(Bundle bundle) {
        this.R = true;
    }

    public final String U0(int i2) {
        return O0().getString(i2);
    }

    public void U1(Bundle bundle) {
        this.G.Z0();
        this.c = 3;
        this.R = false;
        n1(bundle);
        if (!this.R) {
            androidx.fragment.app.c.a(this, " did not call through to super.onActivityCreated()");
        } else {
            A2();
            this.G.C();
        }
    }

    public final String V0(int i2, Object... objArr) {
        return O0().getString(i2, objArr);
    }

    public void V1() {
        ArrayList arrayList = this.l0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((j) obj).a();
        }
        this.l0.clear();
        this.G.o(this.F, k0(), this);
        this.c = 0;
        this.R = false;
        q1(this.F.q());
        if (!this.R) {
            androidx.fragment.app.c.a(this, " did not call through to super.onAttach()");
        } else {
            this.E.M(this);
            this.G.D();
        }
    }

    public final Fragment W0(boolean z) {
        String str;
        if (z) {
            FragmentStrictMode.g(this);
        }
        Fragment fragment = this.r;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.E;
        if (fragmentManager == null || (str = this.s) == null) {
            return null;
        }
        return fragmentManager.k0(str);
    }

    public void W1(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public View X0() {
        return this.T;
    }

    public boolean X1(MenuItem menuItem) {
        if (this.L) {
            return false;
        }
        if (s1(menuItem)) {
            return true;
        }
        return this.G.F(menuItem);
    }

    public ql1 Y0() {
        d61 d61Var = this.f0;
        if (d61Var != null) {
            return d61Var;
        }
        qm1.a("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()");
        return null;
    }

    public void Y1(Bundle bundle) {
        this.G.Z0();
        this.c = 1;
        this.R = false;
        this.e0.a(new androidx.lifecycle.d() { // from class: androidx.fragment.app.Fragment.6
            @Override // androidx.lifecycle.d
            public void b(ql1 ql1Var, Lifecycle.Event event) {
                View view;
                if (event != Lifecycle.Event.ON_STOP || (view = Fragment.this.T) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        t1(bundle);
        this.b0 = true;
        if (this.R) {
            this.e0.h(Lifecycle.Event.ON_CREATE);
        } else {
            androidx.fragment.app.c.a(this, " did not call through to super.onCreate()");
        }
    }

    public LiveData Z0() {
        return this.g0;
    }

    public boolean Z1(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.L) {
            return false;
        }
        if (this.P && this.Q) {
            w1(menu, menuInflater);
            z = true;
        }
        return this.G.H(menu, menuInflater) | z;
    }

    public final void a1() {
        this.e0 = new androidx.lifecycle.e(this);
        this.i0 = yj2.a(this);
        this.h0 = null;
        if (this.l0.contains(this.m0)) {
            return;
        }
        u2(this.m0);
    }

    public void a2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.G.Z0();
        this.C = true;
        this.f0 = new d61(this, A(), new Runnable() { // from class: z41
            @Override // java.lang.Runnable
            public final void run() {
                Fragment.i0(this.c);
            }
        });
        View viewX1 = x1(layoutInflater, viewGroup, bundle);
        this.T = viewX1;
        d61 d61Var = this.f0;
        if (viewX1 == null) {
            if (d61Var.c()) {
                xu.a("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            } else {
                this.f0 = null;
                return;
            }
        }
        d61Var.b();
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.T + " for Fragment " + this);
        }
        in3.a(this.T, this.f0);
        ln3.a(this.T, this.f0);
        kn3.a(this.T, this.f0);
        this.g0.m(this.f0);
    }

    public void b1() {
        a1();
        this.c0 = this.p;
        this.p = UUID.randomUUID().toString();
        this.v = false;
        this.w = false;
        this.z = false;
        this.A = false;
        this.B = false;
        this.D = 0;
        this.E = null;
        this.G = new s51();
        this.F = null;
        this.I = 0;
        this.J = 0;
        this.K = null;
        this.L = false;
        this.M = false;
    }

    public void b2() {
        this.G.I();
        this.e0.h(Lifecycle.Event.ON_DESTROY);
        this.c = 0;
        this.R = false;
        this.b0 = false;
        y1();
        if (this.R) {
            return;
        }
        androidx.fragment.app.c.a(this, " did not call through to super.onDestroy()");
    }

    public void c2() {
        this.G.J();
        if (this.T != null && this.f0.e0().b().isAtLeast(Lifecycle.State.CREATED)) {
            this.f0.a(Lifecycle.Event.ON_DESTROY);
        }
        this.c = 1;
        this.R = false;
        A1();
        if (!this.R) {
            androidx.fragment.app.c.a(this, " did not call through to super.onDestroyView()");
        } else {
            um1.b(this).c();
            this.C = false;
        }
    }

    public final boolean d1() {
        return this.F != null && this.v;
    }

    public void d2() {
        this.c = -1;
        this.R = false;
        B1();
        this.a0 = null;
        if (!this.R) {
            androidx.fragment.app.c.a(this, " did not call through to super.onDetach()");
        } else {
            if (this.G.N0()) {
                return;
            }
            this.G.I();
            this.G = new s51();
        }
    }

    @Override // defpackage.ql1
    public Lifecycle e0() {
        return this.e0;
    }

    public final boolean e1() {
        return this.M;
    }

    public LayoutInflater e2(Bundle bundle) {
        LayoutInflater layoutInflaterC1 = C1(bundle);
        this.a0 = layoutInflaterC1;
        return layoutInflaterC1;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final f51 f0() {
        f51 f51VarP0 = p0();
        if (f51VarP0 != null) {
            return f51VarP0;
        }
        qm1.a("Fragment ", this, " not attached to an activity.");
        return null;
    }

    public final boolean f1() {
        if (this.L) {
            return true;
        }
        FragmentManager fragmentManager = this.E;
        return fragmentManager != null && fragmentManager.R0(this.H);
    }

    public void f2() {
        onLowMemory();
    }

    public final boolean g1() {
        return this.D > 0;
    }

    public void g2(boolean z) {
        G1(z);
    }

    public final boolean h1() {
        if (!this.Q) {
            return false;
        }
        FragmentManager fragmentManager = this.E;
        return fragmentManager == null || fragmentManager.S0(this.H);
    }

    public boolean h2(MenuItem menuItem) {
        if (this.L) {
            return false;
        }
        if (this.P && this.Q && H1(menuItem)) {
            return true;
        }
        return this.G.O(menuItem);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public boolean i1() {
        i iVar = this.W;
        if (iVar == null) {
            return false;
        }
        return iVar.t;
    }

    public void i2(Menu menu) {
        if (this.L) {
            return;
        }
        if (this.P && this.Q) {
            I1(menu);
        }
        this.G.P(menu);
    }

    public void j0(boolean z) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        i iVar = this.W;
        if (iVar != null) {
            iVar.t = false;
        }
        if (this.T == null || (viewGroup = this.S) == null || (fragmentManager = this.E) == null) {
            return;
        }
        SpecialEffectsController specialEffectsControllerT = SpecialEffectsController.t(viewGroup, fragmentManager);
        specialEffectsControllerT.v();
        if (z) {
            this.F.s().post(new e(specialEffectsControllerT));
        } else {
            specialEffectsControllerT.l();
        }
        Handler handler = this.X;
        if (handler != null) {
            handler.removeCallbacks(this.Y);
            this.X = null;
        }
    }

    public final boolean j1() {
        return this.c >= 7;
    }

    public void j2() {
        this.G.R();
        if (this.T != null) {
            this.f0.a(Lifecycle.Event.ON_PAUSE);
        }
        this.e0.h(Lifecycle.Event.ON_PAUSE);
        this.c = 6;
        this.R = false;
        J1();
        if (this.R) {
            return;
        }
        androidx.fragment.app.c.a(this, " did not call through to super.onPause()");
    }

    public g51 k0() {
        return new f();
    }

    public final boolean k1() {
        FragmentManager fragmentManager = this.E;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.V0();
    }

    public void k2(boolean z) {
        K1(z);
    }

    public void l0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.I));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.J));
        printWriter.print(" mTag=");
        printWriter.println(this.K);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.c);
        printWriter.print(" mWho=");
        printWriter.print(this.p);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.D);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.v);
        printWriter.print(" mRemoving=");
        printWriter.print(this.w);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.z);
        printWriter.print(" mInLayout=");
        printWriter.println(this.A);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.L);
        printWriter.print(" mDetached=");
        printWriter.print(this.M);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.Q);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.P);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.N);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.V);
        if (this.E != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.E);
        }
        if (this.F != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.F);
        }
        if (this.H != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.H);
        }
        if (this.q != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.q);
        }
        if (this.e != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.e);
        }
        if (this.m != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.m);
        }
        if (this.n != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.n);
        }
        Fragment fragmentW0 = W0(false);
        if (fragmentW0 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentW0);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.t);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(J0());
        if (w0() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(w0());
        }
        if (z0() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(z0());
        }
        if (K0() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(K0());
        }
        if (L0() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(L0());
        }
        if (this.S != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.S);
        }
        if (this.T != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.T);
        }
        if (s0() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(s0());
        }
        if (v0() != null) {
            um1.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.G + ":");
        this.G.b0(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean l1() {
        View view;
        return (!d1() || f1() || (view = this.T) == null || view.getWindowToken() == null || this.T.getVisibility() != 0) ? false : true;
    }

    public boolean l2(Menu menu) {
        boolean z = false;
        if (this.L) {
            return false;
        }
        if (this.P && this.Q) {
            L1(menu);
            z = true;
        }
        return this.G.T(menu) | z;
    }

    public final i m0() {
        i iVar = this.W;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i();
        this.W = iVar2;
        return iVar2;
    }

    public void m1() {
        this.G.Z0();
    }

    public void m2() {
        boolean zT0 = this.E.T0(this);
        Boolean bool = this.u;
        if (bool == null || bool.booleanValue() != zT0) {
            this.u = Boolean.valueOf(zT0);
            M1(zT0);
            this.G.U();
        }
    }

    public Fragment n0(String str) {
        return str.equals(this.p) ? this : this.G.o0(str);
    }

    public void n1(Bundle bundle) {
        this.R = true;
    }

    public void n2() {
        this.G.Z0();
        this.G.f0(true);
        this.c = 7;
        this.R = false;
        O1();
        if (!this.R) {
            androidx.fragment.app.c.a(this, " did not call through to super.onResume()");
            return;
        }
        androidx.lifecycle.e eVar = this.e0;
        Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
        eVar.h(event);
        if (this.T != null) {
            this.f0.a(event);
        }
        this.G.V();
    }

    public String o0() {
        return "fragment_" + this.p + "_rq#" + this.k0.getAndIncrement();
    }

    public void o1(int i2, int i3, Intent intent) {
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i2 + " resultCode: " + i3 + " data: " + intent);
        }
    }

    public void o2(Bundle bundle) {
        P1(bundle);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.R = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        f0().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.R = true;
    }

    public final f51 p0() {
        j51 j51Var = this.F;
        if (j51Var == null) {
            return null;
        }
        return (f51) j51Var.p();
    }

    public void p1(Activity activity) {
        this.R = true;
    }

    public void p2() {
        this.G.Z0();
        this.G.f0(true);
        this.c = 5;
        this.R = false;
        Q1();
        if (!this.R) {
            androidx.fragment.app.c.a(this, " did not call through to super.onStart()");
            return;
        }
        androidx.lifecycle.e eVar = this.e0;
        Lifecycle.Event event = Lifecycle.Event.ON_START;
        eVar.h(event);
        if (this.T != null) {
            this.f0.a(event);
        }
        this.G.W();
    }

    public boolean q0() {
        Boolean bool;
        i iVar = this.W;
        if (iVar == null || (bool = iVar.q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void q1(Context context) {
        this.R = true;
        j51 j51Var = this.F;
        Activity activityP = j51Var == null ? null : j51Var.p();
        if (activityP != null) {
            this.R = false;
            p1(activityP);
        }
    }

    public void q2() {
        this.G.Y();
        if (this.T != null) {
            this.f0.a(Lifecycle.Event.ON_STOP);
        }
        this.e0.h(Lifecycle.Event.ON_STOP);
        this.c = 4;
        this.R = false;
        R1();
        if (this.R) {
            return;
        }
        androidx.fragment.app.c.a(this, " did not call through to super.onStop()");
    }

    public boolean r0() {
        Boolean bool;
        i iVar = this.W;
        if (iVar == null || (bool = iVar.p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void r2() {
        Bundle bundle = this.e;
        S1(this.T, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.G.Z();
    }

    @Override // androidx.lifecycle.c
    public k.b s() {
        Application application = null;
        if (this.E == null) {
            xu.a("Can't access ViewModels from detached fragment");
            return null;
        }
        k.b bVar = this.h0;
        if (bVar != null) {
            return bVar;
        }
        for (Context applicationContext = F().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
        }
        if (application == null && FragmentManager.O0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + F().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        androidx.lifecycle.j jVar = new androidx.lifecycle.j(application, this, t0());
        this.h0 = jVar;
        return jVar;
    }

    public View s0() {
        i iVar = this.W;
        if (iVar == null) {
            return null;
        }
        return iVar.a;
    }

    public boolean s1(MenuItem menuItem) {
        return false;
    }

    public final x1 s2(p1 p1Var, w71 w71Var, o1 o1Var) {
        if (this.c > 1) {
            qm1.a("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
            return null;
        }
        AtomicReference atomicReference = new AtomicReference();
        u2(new h(w71Var, atomicReference, p1Var, o1Var));
        return new a(atomicReference, p1Var);
    }

    @Override // androidx.lifecycle.c
    public o90 t() {
        Application application;
        Context applicationContext = F().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.O0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + F().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        ut1 ut1Var = new ut1();
        if (application != null) {
            ut1Var.c(k.a.g, application);
        }
        ut1Var.c(SavedStateHandleSupport.a, this);
        ut1Var.c(SavedStateHandleSupport.b, this);
        if (t0() != null) {
            ut1Var.c(SavedStateHandleSupport.c, t0());
        }
        return ut1Var;
    }

    public final Bundle t0() {
        return this.q;
    }

    public void t1(Bundle bundle) {
        this.R = true;
        z2();
        if (this.G.U0(1)) {
            return;
        }
        this.G.G();
    }

    public final x1 t2(p1 p1Var, o1 o1Var) {
        return s2(p1Var, new g(), o1Var);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.p);
        if (this.I != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.I));
        }
        if (this.K != null) {
            sb.append(" tag=");
            sb.append(this.K);
        }
        sb.append(")");
        return sb.toString();
    }

    public final FragmentManager u0() {
        if (this.F != null) {
            return this.G;
        }
        qm1.a("Fragment ", this, " has not been attached yet.");
        return null;
    }

    public Animation u1(int i2, boolean z, int i3) {
        return null;
    }

    public final void u2(j jVar) {
        if (this.c >= 0) {
            jVar.a();
        } else {
            this.l0.add(jVar);
        }
    }

    public Context v0() {
        j51 j51Var = this.F;
        if (j51Var == null) {
            return null;
        }
        return j51Var.q();
    }

    public Animator v1(int i2, boolean z, int i3) {
        return null;
    }

    public final void v2(String[] strArr, int i2) {
        if (this.F != null) {
            I0().W0(this, strArr, i2);
        } else {
            qm1.a("Fragment ", this, " not attached to Activity");
        }
    }

    public int w0() {
        i iVar = this.W;
        if (iVar == null) {
            return 0;
        }
        return iVar.c;
    }

    public final Bundle w2() {
        Bundle bundleT0 = t0();
        if (bundleT0 != null) {
            return bundleT0;
        }
        qm1.a("Fragment ", this, " does not have any arguments.");
        return null;
    }

    public Object x0() {
        i iVar = this.W;
        if (iVar == null) {
            return null;
        }
        return iVar.j;
    }

    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2 = this.j0;
        if (i2 != 0) {
            return layoutInflater.inflate(i2, viewGroup, false);
        }
        return null;
    }

    public final Fragment x2() {
        Fragment fragmentH0 = H0();
        if (fragmentH0 != null) {
            return fragmentH0;
        }
        if (v0() == null) {
            qm1.a("Fragment ", this, " is not attached to any Fragment or host");
            return null;
        }
        StringBuilder sb = new StringBuilder("Fragment ");
        sb.append(this);
        Context contextV0 = v0();
        sb.append(" is not a child Fragment, it is directly attached to ");
        sb.append(contextV0);
        throw new IllegalStateException(sb.toString());
    }

    public lx2 y0() {
        i iVar = this.W;
        if (iVar == null) {
            return null;
        }
        iVar.getClass();
        return null;
    }

    public void y1() {
        this.R = true;
    }

    public final View y2() {
        View viewX0 = X0();
        if (viewX0 != null) {
            return viewX0;
        }
        qm1.a("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView().");
        return null;
    }

    public int z0() {
        i iVar = this.W;
        if (iVar == null) {
            return 0;
        }
        return iVar.d;
    }

    public void z2() {
        Bundle bundle;
        Bundle bundle2 = this.e;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.G.s1(bundle);
        this.G.G();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class j {
        public j() {
        }

        public abstract void a();

        public /* synthetic */ j(b bVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final Bundle c;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.c = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.c);
        }

        public SavedState(Bundle bundle) {
            this.c = bundle;
        }
    }

    public void D1(boolean z) {
    }

    public void G1(boolean z) {
    }

    public void I1(Menu menu) {
    }

    public void K1(boolean z) {
    }

    public void L1(Menu menu) {
    }

    public void M1(boolean z) {
    }

    public void P1(Bundle bundle) {
    }

    public void r1(Fragment fragment) {
    }

    public void z1() {
    }

    public void S1(View view, Bundle bundle) {
    }

    public void w1(Menu menu, MenuInflater menuInflater) {
    }

    public void N1(int i2, String[] strArr, int[] iArr) {
    }
}
