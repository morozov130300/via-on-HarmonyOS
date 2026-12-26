package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import defpackage.cn3;
import defpackage.dn3;
import defpackage.es1;
import defpackage.f43;
import defpackage.f51;
import defpackage.g51;
import defpackage.h51;
import defpackage.hs1;
import defpackage.iz1;
import defpackage.j51;
import defpackage.k51;
import defpackage.kz1;
import defpackage.l51;
import defpackage.lp1;
import defpackage.m20;
import defpackage.o1;
import defpackage.ob2;
import defpackage.p1;
import defpackage.qk0;
import defpackage.ql1;
import defpackage.qm1;
import defpackage.t51;
import defpackage.tt1;
import defpackage.u1;
import defpackage.u51;
import defpackage.uy1;
import defpackage.uz1;
import defpackage.v51;
import defpackage.v9;
import defpackage.w1;
import defpackage.w51;
import defpackage.w52;
import defpackage.wu;
import defpackage.x1;
import defpackage.xu;
import defpackage.xy1;
import defpackage.y1;
import defpackage.zj2;
import defpackage.zy1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentManager {
    public static boolean U = false;
    public static boolean V = true;
    public Fragment A;
    public x1 F;
    public x1 G;
    public x1 H;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public ArrayList O;
    public ArrayList P;
    public ArrayList Q;
    public t51 R;
    public FragmentStrictMode.b S;
    public boolean b;
    public ArrayList e;
    public OnBackPressedDispatcher g;
    public j51 x;
    public g51 y;
    public Fragment z;
    public final ArrayList a = new ArrayList();
    public final w51 c = new w51();
    public ArrayList d = new ArrayList();
    public final k51 f = new k51(this);
    public androidx.fragment.app.a h = null;
    public boolean i = false;
    public final uy1 j = new b(false);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final Map m = Collections.synchronizedMap(new HashMap());
    public final Map n = Collections.synchronizedMap(new HashMap());
    public ArrayList o = new ArrayList();
    public final androidx.fragment.app.f p = new androidx.fragment.app.f(this);
    public final CopyOnWriteArrayList q = new CopyOnWriteArrayList();
    public final m20 r = new m20() { // from class: m51
        @Override // defpackage.m20
        public final void accept(Object obj) {
            FragmentManager.e(this.a, (Configuration) obj);
        }
    };
    public final m20 s = new m20() { // from class: n51
        @Override // defpackage.m20
        public final void accept(Object obj) {
            FragmentManager.a(this.a, (Integer) obj);
        }
    };
    public final m20 t = new m20() { // from class: o51
        @Override // defpackage.m20
        public final void accept(Object obj) {
            FragmentManager.d(this.a, (tt1) obj);
        }
    };
    public final m20 u = new m20() { // from class: p51
        @Override // defpackage.m20
        public final void accept(Object obj) {
            FragmentManager.c(this.a, (w52) obj);
        }
    };
    public final hs1 v = new c();
    public int w = -1;
    public androidx.fragment.app.e B = null;
    public androidx.fragment.app.e C = new d();
    public f43 D = null;
    public f43 E = new e();
    public ArrayDeque I = new ArrayDeque();
    public Runnable T = new f();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements o1 {
        public a() {
        }

        @Override // defpackage.o1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.I.pollFirst();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = launchedFragmentInfo.c;
            int i2 = launchedFragmentInfo.e;
            Fragment fragmentI = FragmentManager.this.c.i(str);
            if (fragmentI != null) {
                fragmentI.N1(i2, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends uy1 {
        public b(boolean z) {
            super(z);
        }

        @Override // defpackage.uy1
        public void c() {
            if (FragmentManager.O0(3)) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = " + FragmentManager.V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.V) {
                FragmentManager.this.r();
                FragmentManager.this.h = null;
            }
        }

        @Override // defpackage.uy1
        public void d() {
            if (FragmentManager.O0(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = " + FragmentManager.V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager.this.K0();
        }

        @Override // defpackage.uy1
        public void e(v9 v9Var) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = " + FragmentManager.V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager fragmentManager = FragmentManager.this;
            if (fragmentManager.h != null) {
                int i = 0;
                Iterator it = fragmentManager.z(new ArrayList(Collections.singletonList(FragmentManager.this.h)), 0, 1).iterator();
                while (it.hasNext()) {
                    ((SpecialEffectsController) it.next()).w(v9Var);
                }
                ArrayList arrayList = FragmentManager.this.o;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((m) obj).h(v9Var);
                }
            }
        }

        @Override // defpackage.uy1
        public void f(v9 v9Var) {
            if (FragmentManager.O0(3)) {
                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = " + FragmentManager.V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.V) {
                FragmentManager.this.c0();
                FragmentManager.this.k1();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements hs1 {
        public c() {
        }

        @Override // defpackage.hs1
        public boolean a(MenuItem menuItem) {
            return FragmentManager.this.O(menuItem);
        }

        @Override // defpackage.hs1
        public void b(Menu menu) {
            FragmentManager.this.P(menu);
        }

        @Override // defpackage.hs1
        public void c(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.H(menu, menuInflater);
        }

        @Override // defpackage.hs1
        public void d(Menu menu) {
            FragmentManager.this.T(menu);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends androidx.fragment.app.e {
        public d() {
        }

        @Override // androidx.fragment.app.e
        public Fragment a(ClassLoader classLoader, String str) {
            return FragmentManager.this.B0().a(FragmentManager.this.B0().q(), str, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e implements f43 {
        public e() {
        }

        @Override // defpackage.f43
        public SpecialEffectsController a(ViewGroup viewGroup) {
            return new DefaultSpecialEffectsController(viewGroup);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.f0(true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class g implements u51 {
        public final /* synthetic */ Fragment c;

        public g(Fragment fragment) {
            this.c = fragment;
        }

        @Override // defpackage.u51
        public void Q(FragmentManager fragmentManager, Fragment fragment) {
            this.c.r1(fragment);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class h implements o1 {
        public h() {
        }

        @Override // defpackage.o1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.I.pollLast();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = launchedFragmentInfo.c;
            int i = launchedFragmentInfo.e;
            Fragment fragmentI = FragmentManager.this.c.i(str);
            if (fragmentI != null) {
                fragmentI.o1(i, activityResult.b(), activityResult.a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class i implements o1 {
        public i() {
        }

        @Override // defpackage.o1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.I.pollFirst();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = launchedFragmentInfo.c;
            int i = launchedFragmentInfo.e;
            Fragment fragmentI = FragmentManager.this.c.i(str);
            if (fragmentI != null) {
                fragmentI.o1(i, activityResult.b(), activityResult.a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class j extends p1 {
        @Override // defpackage.p1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentA = intentSenderRequest.a();
            if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.a(intentSenderRequest.d()).b(null).c(intentSenderRequest.c(), intentSenderRequest.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // defpackage.p1
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult c(int i, Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class l implements v51 {
        public final Lifecycle a;
        public final v51 b;
        public final androidx.lifecycle.d c;

        public l(Lifecycle lifecycle, v51 v51Var, androidx.lifecycle.d dVar) {
            this.a = lifecycle;
            this.b = v51Var;
            this.c = dVar;
        }

        @Override // defpackage.v51
        public void a(String str, Bundle bundle) {
            this.b.a(str, bundle);
        }

        public boolean b(Lifecycle.State state) {
            return this.a.b().isAtLeast(state);
        }

        public void c() {
            this.a.c(this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface m {
        void a(Fragment fragment, boolean z);

        void e(Fragment fragment, boolean z);

        void g();

        void h(v9 v9Var);

        void onBackStackChanged();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface n {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class o implements n {
        public final String a;
        public final int b;
        public final int c;

        public o(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.c = i2;
        }

        @Override // androidx.fragment.app.FragmentManager.n
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = FragmentManager.this.A;
            if (fragment == null || this.b >= 0 || this.a != null || !fragment.u0().e1()) {
                return FragmentManager.this.i1(arrayList, arrayList2, this.a, this.b, this.c);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class p implements n {
        public p() {
        }

        @Override // androidx.fragment.app.FragmentManager.n
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            boolean zJ1 = FragmentManager.this.j1(arrayList, arrayList2);
            FragmentManager fragmentManager = FragmentManager.this;
            fragmentManager.i = true;
            if (!fragmentManager.o.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = ((Boolean) arrayList2.get(arrayList.size() - 1)).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    linkedHashSet.addAll(FragmentManager.this.s0((androidx.fragment.app.a) obj));
                }
                ArrayList arrayList3 = FragmentManager.this.o;
                int size2 = arrayList3.size();
                while (i < size2) {
                    Object obj2 = arrayList3.get(i);
                    i++;
                    m mVar = (m) obj2;
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        mVar.e((Fragment) it.next(), zBooleanValue);
                    }
                }
            }
            return zJ1;
        }
    }

    public static Fragment I0(View view) {
        Object tag = view.getTag(ob2.a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean O0(int i2) {
        return U || Log.isLoggable("FragmentManager", i2);
    }

    public static /* synthetic */ void a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.Q0() && num.intValue() == 80) {
            fragmentManager.K(false);
        }
    }

    public static /* synthetic */ void c(FragmentManager fragmentManager, w52 w52Var) {
        if (fragmentManager.Q0()) {
            fragmentManager.S(w52Var.a(), false);
        }
    }

    public static /* synthetic */ void d(FragmentManager fragmentManager, tt1 tt1Var) {
        if (fragmentManager.Q0()) {
            fragmentManager.L(tt1Var.a(), false);
        }
    }

    public static /* synthetic */ void e(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.Q0()) {
            fragmentManager.E(configuration, false);
        }
    }

    public static void h0(ArrayList arrayList, ArrayList arrayList2, int i2, int i3) {
        while (i2 < i3) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i2);
            if (((Boolean) arrayList2.get(i2)).booleanValue()) {
                aVar.y(-1);
                aVar.D();
            } else {
                aVar.y(1);
                aVar.C();
            }
            i2++;
        }
    }

    public static FragmentManager p0(View view) {
        f51 f51Var;
        Fragment fragmentQ0 = q0(view);
        if (fragmentQ0 != null) {
            if (fragmentQ0.d1()) {
                return fragmentQ0.u0();
            }
            qk0.a("The Fragment ", fragmentQ0, " that owns View ", view, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            return null;
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                f51Var = null;
                break;
            }
            if (context instanceof f51) {
                f51Var = (f51) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (f51Var != null) {
            return f51Var.K();
        }
        qm1.a("View ", view, " is not within a subclass of FragmentActivity.");
        return null;
    }

    public static Fragment q0(View view) {
        while (view != null) {
            Fragment fragmentI0 = I0(view);
            if (fragmentI0 != null) {
                return fragmentI0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public static int t1(int i2) {
        if (i2 == 4097) {
            return 8194;
        }
        if (i2 == 8194) {
            return 4097;
        }
        if (i2 == 8197) {
            return 4100;
        }
        if (i2 != 4099) {
            return i2 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    public androidx.fragment.app.g A(Fragment fragment) {
        androidx.fragment.app.g gVarN = this.c.n(fragment.p);
        if (gVarN != null) {
            return gVarN;
        }
        androidx.fragment.app.g gVar = new androidx.fragment.app.g(this.p, this.c, fragment);
        gVar.o(this.x.q().getClassLoader());
        gVar.t(this.w);
        return gVar;
    }

    public List A0() {
        return this.c.o();
    }

    public void A1(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(k0(fragment.p)) && (fragment.F == null || fragment.E == this)) {
            fragment.d0 = state;
        } else {
            l51.a("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
        }
    }

    public void B(Fragment fragment) {
        if (O0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.M) {
            return;
        }
        fragment.M = true;
        if (fragment.v) {
            if (O0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.c.u(fragment);
            if (P0(fragment)) {
                this.J = true;
            }
            C1(fragment);
        }
    }

    public j51 B0() {
        return this.x;
    }

    public void B1(Fragment fragment) {
        if (fragment != null && (!fragment.equals(k0(fragment.p)) || (fragment.F != null && fragment.E != this))) {
            l51.a("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
            return;
        }
        Fragment fragment2 = this.A;
        this.A = fragment;
        Q(fragment2);
        Q(this.A);
    }

    public void C() {
        this.K = false;
        this.L = false;
        this.R.u(false);
        X(4);
    }

    public LayoutInflater.Factory2 C0() {
        return this.f;
    }

    public final void C1(Fragment fragment) {
        ViewGroup viewGroupY0 = y0(fragment);
        if (viewGroupY0 == null || fragment.w0() + fragment.z0() + fragment.K0() + fragment.L0() <= 0) {
            return;
        }
        if (viewGroupY0.getTag(ob2.c) == null) {
            viewGroupY0.setTag(ob2.c, fragment);
        }
        ((Fragment) viewGroupY0.getTag(ob2.c)).I2(fragment.J0());
    }

    public void D() {
        this.K = false;
        this.L = false;
        this.R.u(false);
        X(0);
    }

    public androidx.fragment.app.f D0() {
        return this.p;
    }

    public void D1(Fragment fragment) {
        if (O0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.L) {
            fragment.L = false;
            fragment.Z = !fragment.Z;
        }
    }

    public void E(Configuration configuration, boolean z) {
        if (z && (this.x instanceof zy1)) {
            F1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.W1(configuration);
                if (z) {
                    fragment.G.E(configuration, true);
                }
            }
        }
    }

    public Fragment E0() {
        return this.z;
    }

    public final void E1() {
        Iterator it = this.c.k().iterator();
        while (it.hasNext()) {
            b1((androidx.fragment.app.g) it.next());
        }
    }

    public boolean F(MenuItem menuItem) {
        if (this.w < 1) {
            return false;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && fragment.X1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public Fragment F0() {
        return this.A;
    }

    public final void F1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new lp1("FragmentManager"));
        j51 j51Var = this.x;
        if (j51Var != null) {
            try {
                j51Var.t("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
                throw runtimeException;
            }
        }
        try {
            b0("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e3) {
            Log.e("FragmentManager", "Failed dumping state", e3);
            throw runtimeException;
        }
    }

    public void G() {
        this.K = false;
        this.L = false;
        this.R.u(false);
        X(1);
    }

    public f43 G0() {
        f43 f43Var = this.D;
        if (f43Var != null) {
            return f43Var;
        }
        Fragment fragment = this.z;
        return fragment != null ? fragment.E.G0() : this.E;
    }

    public void G1(k kVar) {
        this.p.p(kVar);
    }

    public boolean H(Menu menu, MenuInflater menuInflater) {
        if (this.w < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && S0(fragment) && fragment.Z1(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.e != null) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                Fragment fragment2 = (Fragment) this.e.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.z1();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public FragmentStrictMode.b H0() {
        return this.S;
    }

    public final void H1() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.j.j(true);
                    if (O0(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z = u0() > 0 && T0(this.z);
                if (O0(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
                }
                this.j.j(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void I() {
        this.M = true;
        f0(true);
        c0();
        v();
        X(-1);
        Object obj = this.x;
        if (obj instanceof uz1) {
            ((uz1) obj).h(this.s);
        }
        Object obj2 = this.x;
        if (obj2 instanceof zy1) {
            ((zy1) obj2).l(this.r);
        }
        Object obj3 = this.x;
        if (obj3 instanceof iz1) {
            ((iz1) obj3).n(this.t);
        }
        Object obj4 = this.x;
        if (obj4 instanceof kz1) {
            ((kz1) obj4).m(this.u);
        }
        Object obj5 = this.x;
        if ((obj5 instanceof es1) && this.z == null) {
            ((es1) obj5).j(this.v);
        }
        this.x = null;
        this.y = null;
        this.z = null;
        if (this.g != null) {
            this.j.h();
            this.g = null;
        }
        x1 x1Var = this.F;
        if (x1Var != null) {
            x1Var.c();
            this.G.c();
            this.H.c();
        }
    }

    public void J() {
        X(1);
    }

    public cn3 J0(Fragment fragment) {
        return this.R.r(fragment);
    }

    public void K(boolean z) {
        if (z && (this.x instanceof uz1)) {
            F1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.f2();
                if (z) {
                    fragment.G.K(true);
                }
            }
        }
    }

    public void K0() {
        f0(true);
        if (!V || this.h == null) {
            if (this.j.g()) {
                if (O0(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                e1();
                return;
            } else {
                if (O0(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                this.g.k();
                return;
            }
        }
        if (!this.o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(s0(this.h));
            ArrayList arrayList = this.o;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                m mVar = (m) obj;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    mVar.a((Fragment) it.next(), true);
                }
            }
        }
        ArrayList arrayList2 = this.h.c;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            Fragment fragment = ((androidx.fragment.app.h.a) obj2).b;
            if (fragment != null) {
                fragment.x = false;
            }
        }
        Iterator it2 = z(new ArrayList(Collections.singletonList(this.h)), 0, 1).iterator();
        while (it2.hasNext()) {
            ((SpecialEffectsController) it2.next()).f();
        }
        this.h = null;
        H1();
        if (O0(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + this.j.g() + " for  FragmentManager " + this);
        }
    }

    public void L(boolean z, boolean z2) {
        if (z2 && (this.x instanceof iz1)) {
            F1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.g2(z);
                if (z2) {
                    fragment.G.L(z, true);
                }
            }
        }
    }

    public void L0(Fragment fragment) {
        if (O0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.L) {
            return;
        }
        fragment.L = true;
        fragment.Z = true ^ fragment.Z;
        C1(fragment);
    }

    public void M(Fragment fragment) {
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            ((u51) it.next()).Q(this, fragment);
        }
    }

    public void M0(Fragment fragment) {
        if (fragment.v && P0(fragment)) {
            this.J = true;
        }
    }

    public void N() {
        for (Fragment fragment : this.c.l()) {
            if (fragment != null) {
                fragment.D1(fragment.f1());
                fragment.G.N();
            }
        }
    }

    public boolean N0() {
        return this.M;
    }

    public boolean O(MenuItem menuItem) {
        if (this.w < 1) {
            return false;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && fragment.h2(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void P(Menu menu) {
        if (this.w < 1) {
            return;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.i2(menu);
            }
        }
    }

    public final boolean P0(Fragment fragment) {
        return (fragment.P && fragment.Q) || fragment.G.s();
    }

    public final void Q(Fragment fragment) {
        if (fragment == null || !fragment.equals(k0(fragment.p))) {
            return;
        }
        fragment.m2();
    }

    public final boolean Q0() {
        Fragment fragment = this.z;
        if (fragment == null) {
            return true;
        }
        return fragment.d1() && this.z.I0().Q0();
    }

    public void R() {
        X(5);
    }

    public boolean R0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.f1();
    }

    public void S(boolean z, boolean z2) {
        if (z2 && (this.x instanceof kz1)) {
            F1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.k2(z);
                if (z2) {
                    fragment.G.S(z, true);
                }
            }
        }
    }

    public boolean S0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.h1();
    }

    public boolean T(Menu menu) {
        boolean z = false;
        if (this.w < 1) {
            return false;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && S0(fragment) && fragment.l2(menu)) {
                z = true;
            }
        }
        return z;
    }

    public boolean T0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.E;
        return fragment.equals(fragmentManager.F0()) && T0(fragmentManager.z);
    }

    public void U() {
        H1();
        Q(this.A);
    }

    public boolean U0(int i2) {
        return this.w >= i2;
    }

    public void V() {
        this.K = false;
        this.L = false;
        this.R.u(false);
        X(7);
    }

    public boolean V0() {
        return this.K || this.L;
    }

    public void W() {
        this.K = false;
        this.L = false;
        this.R.u(false);
        X(5);
    }

    public void W0(Fragment fragment, String[] strArr, int i2) {
        if (this.H == null) {
            this.x.w(fragment, strArr, i2);
            return;
        }
        this.I.addLast(new LaunchedFragmentInfo(fragment.p, i2));
        this.H.a(strArr);
    }

    public final void X(int i2) {
        try {
            this.b = true;
            this.c.d(i2);
            Y0(i2, false);
            Iterator it = y().iterator();
            while (it.hasNext()) {
                ((SpecialEffectsController) it.next()).o();
            }
            this.b = false;
            f0(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public void X0(Fragment fragment, Intent intent, int i2, Bundle bundle) {
        if (this.F == null) {
            this.x.x(fragment, intent, i2, bundle);
            return;
        }
        this.I.addLast(new LaunchedFragmentInfo(fragment.p, i2));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.F.a(intent);
    }

    public void Y() {
        this.L = true;
        this.R.u(true);
        X(4);
    }

    public void Y0(int i2, boolean z) {
        j51 j51Var;
        if (this.x == null && i2 != -1) {
            xu.a("No activity");
            return;
        }
        if (z || i2 != this.w) {
            this.w = i2;
            this.c.t();
            E1();
            if (this.J && (j51Var = this.x) != null && this.w == 7) {
                j51Var.y();
                this.J = false;
            }
        }
    }

    public void Z() {
        X(2);
    }

    public void Z0() {
        if (this.x == null) {
            return;
        }
        this.K = false;
        this.L = false;
        this.R.u(false);
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.m1();
            }
        }
    }

    public final void a0() {
        if (this.N) {
            this.N = false;
            E1();
        }
    }

    public void a1(h51 h51Var) {
        View view;
        for (androidx.fragment.app.g gVar : this.c.k()) {
            Fragment fragmentK = gVar.k();
            if (fragmentK.J == h51Var.getId() && (view = fragmentK.T) != null && view.getParent() == null) {
                fragmentK.S = h51Var;
                gVar.b();
            }
        }
    }

    public void b0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = (Fragment) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size2; i3++) {
                androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.A(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.a) {
            try {
                int size3 = this.a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size3; i4++) {
                        n nVar = (n) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(nVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.y);
        if (this.z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.K);
        printWriter.print(" mStopped=");
        printWriter.print(this.L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.M);
        if (this.J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.J);
        }
    }

    public void b1(androidx.fragment.app.g gVar) {
        Fragment fragmentK = gVar.k();
        if (fragmentK.U) {
            if (this.b) {
                this.N = true;
            } else {
                fragmentK.U = false;
                gVar.m();
            }
        }
    }

    public final void c0() {
        Iterator it = y().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).o();
        }
    }

    public void c1() {
        d0(new o(null, -1, 0), false);
    }

    public void d0(n nVar, boolean z) {
        if (!z) {
            if (this.x == null) {
                if (this.M) {
                    xu.a("FragmentManager has been destroyed");
                    return;
                } else {
                    xu.a("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            t();
        }
        synchronized (this.a) {
            try {
                if (this.x == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(nVar);
                    w1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d1(int i2, int i3, boolean z) {
        if (i2 >= 0) {
            d0(new o(null, i2, i3), z);
        } else {
            wu.a("Bad id: ", i2);
        }
    }

    public final void e0(boolean z) {
        if (this.b) {
            xu.a("FragmentManager is already executing transactions");
            return;
        }
        if (this.x == null) {
            if (this.M) {
                xu.a("FragmentManager has been destroyed");
                return;
            } else {
                xu.a("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.x.s().getLooper()) {
            xu.a("Must be called from main thread of fragment host");
            return;
        }
        if (!z) {
            t();
        }
        if (this.O == null) {
            this.O = new ArrayList();
            this.P = new ArrayList();
        }
    }

    public boolean e1() {
        return h1(null, -1, 0);
    }

    public boolean f0(boolean z) {
        e0(z);
        boolean z2 = false;
        while (t0(this.O, this.P)) {
            z2 = true;
            this.b = true;
            try {
                q1(this.O, this.P);
                u();
            } catch (Throwable th) {
                u();
                throw th;
            }
        }
        H1();
        a0();
        this.c.b();
        return z2;
    }

    public boolean f1(int i2, int i3) {
        if (i2 >= 0) {
            return h1(null, i2, i3);
        }
        wu.a("Bad id: ", i2);
        return false;
    }

    public void g0(n nVar, boolean z) {
        if (z && (this.x == null || this.M)) {
            return;
        }
        e0(z);
        if (nVar.a(this.O, this.P)) {
            this.b = true;
            try {
                q1(this.O, this.P);
                u();
            } catch (Throwable th) {
                u();
                throw th;
            }
        }
        H1();
        a0();
        this.c.b();
    }

    public boolean g1(String str, int i2) {
        return h1(str, -1, i2);
    }

    public final boolean h1(String str, int i2, int i3) {
        f0(false);
        e0(true);
        Fragment fragment = this.A;
        if (fragment != null && i2 < 0 && str == null && fragment.u0().e1()) {
            return true;
        }
        boolean zI1 = i1(this.O, this.P, str, i2, i3);
        if (zI1) {
            this.b = true;
            try {
                q1(this.O, this.P);
                u();
            } catch (Throwable th) {
                u();
                throw th;
            }
        }
        H1();
        a0();
        this.c.b();
        return zI1;
    }

    public final void i0(ArrayList arrayList, ArrayList arrayList2, int i2, int i3) {
        boolean z = ((androidx.fragment.app.a) arrayList.get(i2)).r;
        ArrayList arrayList3 = this.Q;
        if (arrayList3 == null) {
            this.Q = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.Q.addAll(this.c.o());
        Fragment fragmentF0 = F0();
        boolean z2 = false;
        for (int i4 = i2; i4 < i3; i4++) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i4);
            boolean zBooleanValue = ((Boolean) arrayList2.get(i4)).booleanValue();
            ArrayList arrayList4 = this.Q;
            fragmentF0 = !zBooleanValue ? aVar.E(arrayList4, fragmentF0) : aVar.H(arrayList4, fragmentF0);
            z2 = z2 || aVar.i;
        }
        this.Q.clear();
        if (!z && this.w >= 1) {
            for (int i5 = i2; i5 < i3; i5++) {
                ArrayList arrayList5 = ((androidx.fragment.app.a) arrayList.get(i5)).c;
                int size = arrayList5.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList5.get(i6);
                    i6++;
                    Fragment fragment = ((androidx.fragment.app.h.a) obj).b;
                    if (fragment != null && fragment.E != null) {
                        this.c.r(A(fragment));
                    }
                }
            }
        }
        h0(arrayList, arrayList2, i2, i3);
        boolean zBooleanValue2 = ((Boolean) arrayList2.get(i3 - 1)).booleanValue();
        if (z2 && !this.o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayList.get(i7);
                i7++;
                linkedHashSet.addAll(s0((androidx.fragment.app.a) obj2));
            }
            if (this.h == null) {
                ArrayList arrayList6 = this.o;
                int size3 = arrayList6.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList6.get(i8);
                    i8++;
                    m mVar = (m) obj3;
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        mVar.e((Fragment) it.next(), zBooleanValue2);
                    }
                }
                ArrayList arrayList7 = this.o;
                int size4 = arrayList7.size();
                int i9 = 0;
                while (i9 < size4) {
                    Object obj4 = arrayList7.get(i9);
                    i9++;
                    m mVar2 = (m) obj4;
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        mVar2.a((Fragment) it2.next(), zBooleanValue2);
                    }
                }
            }
        }
        for (int i10 = i2; i10 < i3; i10++) {
            androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) arrayList.get(i10);
            if (zBooleanValue2) {
                for (int size5 = aVar2.c.size() - 1; size5 >= 0; size5--) {
                    Fragment fragment2 = ((androidx.fragment.app.h.a) aVar2.c.get(size5)).b;
                    if (fragment2 != null) {
                        A(fragment2).m();
                    }
                }
            } else {
                ArrayList arrayList8 = aVar2.c;
                int size6 = arrayList8.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj5 = arrayList8.get(i11);
                    i11++;
                    Fragment fragment3 = ((androidx.fragment.app.h.a) obj5).b;
                    if (fragment3 != null) {
                        A(fragment3).m();
                    }
                }
            }
        }
        Y0(this.w, true);
        for (SpecialEffectsController specialEffectsController : z(arrayList, i2, i3)) {
            specialEffectsController.z(zBooleanValue2);
            specialEffectsController.v();
            specialEffectsController.l();
        }
        while (i2 < i3) {
            androidx.fragment.app.a aVar3 = (androidx.fragment.app.a) arrayList.get(i2);
            if (((Boolean) arrayList2.get(i2)).booleanValue() && aVar3.v >= 0) {
                aVar3.v = -1;
            }
            aVar3.G();
            i2++;
        }
        if (z2) {
            r1();
        }
    }

    public boolean i1(ArrayList arrayList, ArrayList arrayList2, String str, int i2, int i3) {
        int iL0 = l0(str, i2, (i3 & 1) != 0);
        if (iL0 < 0) {
            return false;
        }
        for (int size = this.d.size() - 1; size >= iL0; size--) {
            arrayList.add((androidx.fragment.app.a) this.d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public void j(androidx.fragment.app.a aVar) {
        this.d.add(aVar);
    }

    public boolean j0() {
        boolean zF0 = f0(true);
        r0();
        return zF0;
    }

    public boolean j1(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = this.d;
        androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList3.get(arrayList3.size() - 1);
        this.h = aVar;
        ArrayList arrayList4 = aVar.c;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList4.get(i2);
            i2++;
            Fragment fragment = ((androidx.fragment.app.h.a) obj).b;
            if (fragment != null) {
                fragment.x = true;
            }
        }
        return i1(arrayList, arrayList2, null, -1, 0);
    }

    public androidx.fragment.app.g k(Fragment fragment) {
        String str = fragment.c0;
        if (str != null) {
            FragmentStrictMode.e(fragment, str);
        }
        if (O0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        androidx.fragment.app.g gVarA = A(fragment);
        fragment.E = this;
        this.c.r(gVarA);
        if (!fragment.M) {
            this.c.a(fragment);
            fragment.w = false;
            if (fragment.T == null) {
                fragment.Z = false;
            }
            if (P0(fragment)) {
                this.J = true;
            }
        }
        return gVarA;
    }

    public Fragment k0(String str) {
        return this.c.f(str);
    }

    public void k1() {
        d0(new p(), false);
    }

    public void l(u51 u51Var) {
        this.q.add(u51Var);
    }

    public final int l0(String str, int i2, boolean z) {
        if (this.d.isEmpty()) {
            return -1;
        }
        if (str == null && i2 < 0) {
            if (z) {
                return 0;
            }
            return this.d.size() - 1;
        }
        int size = this.d.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.d.get(size);
            if ((str != null && str.equals(aVar.F())) || (i2 >= 0 && i2 == aVar.v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size == this.d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) this.d.get(size - 1);
            if ((str == null || !str.equals(aVar2.F())) && (i2 < 0 || i2 != aVar2.v)) {
                break;
            }
            size--;
        }
        return size;
    }

    public void l1(Bundle bundle, String str, Fragment fragment) {
        if (fragment.E != this) {
            F1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.p);
    }

    public void m(m mVar) {
        this.o.add(mVar);
    }

    public Fragment m0(int i2) {
        return this.c.g(i2);
    }

    public void m1(k kVar, boolean z) {
        this.p.o(kVar, z);
    }

    public int n() {
        return this.k.getAndIncrement();
    }

    public Fragment n0(String str) {
        return this.c.h(str);
    }

    public void n1(Fragment fragment) {
        if (O0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.D);
        }
        boolean zG1 = fragment.g1();
        if (fragment.M && zG1) {
            return;
        }
        this.c.u(fragment);
        if (P0(fragment)) {
            this.J = true;
        }
        fragment.w = true;
        C1(fragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o(j51 j51Var, g51 g51Var, Fragment fragment) {
        t51 t51Var;
        String str;
        if (this.x != null) {
            xu.a("Already attached");
            return;
        }
        this.x = j51Var;
        this.y = g51Var;
        this.z = fragment;
        if (fragment != null) {
            l(new g(fragment));
        } else if (j51Var instanceof u51) {
            l((u51) j51Var);
        }
        if (this.z != null) {
            H1();
        }
        if (j51Var instanceof xy1) {
            xy1 xy1Var = (xy1) j51Var;
            OnBackPressedDispatcher onBackPressedDispatcherG = xy1Var.g();
            this.g = onBackPressedDispatcherG;
            ql1 ql1Var = xy1Var;
            if (fragment != null) {
                ql1Var = fragment;
            }
            onBackPressedDispatcherG.h(ql1Var, this.j);
        }
        if (fragment != null) {
            t51Var = fragment.E.v0(fragment);
            this.R = t51Var;
        } else if (j51Var instanceof dn3) {
            t51Var = t51.p(((dn3) j51Var).A());
            this.R = t51Var;
        } else {
            t51Var = new t51(false);
            this.R = t51Var;
        }
        t51Var.u(V0());
        this.c.A(this.R);
        Object obj = this.x;
        if ((obj instanceof zj2) && fragment == null) {
            androidx.savedstate.a aVarM = ((zj2) obj).M();
            aVarM.g("android:support:fragments", new androidx.savedstate.a.c() { // from class: q51
                @Override // androidx.savedstate.a.c
                public final Bundle b() {
                    return this.a.u1();
                }
            });
            Bundle bundleB = aVarM.b("android:support:fragments");
            if (bundleB != null) {
                s1(bundleB);
            }
        }
        Object obj2 = this.x;
        if (obj2 instanceof y1) {
            ActivityResultRegistry activityResultRegistryF = ((y1) obj2).f();
            if (fragment != null) {
                str = fragment.p + ":";
            } else {
                str = "";
            }
            String strConcat = "FragmentManager:".concat(str);
            this.F = activityResultRegistryF.i(strConcat.concat("StartActivityForResult"), new w1(), new h());
            this.G = activityResultRegistryF.i(strConcat.concat("StartIntentSenderForResult"), new j(), new i());
            this.H = activityResultRegistryF.i(strConcat.concat("RequestPermissions"), new u1(), new a());
        }
        Object obj3 = this.x;
        if (obj3 instanceof zy1) {
            ((zy1) obj3).k(this.r);
        }
        Object obj4 = this.x;
        if (obj4 instanceof uz1) {
            ((uz1) obj4).e(this.s);
        }
        Object obj5 = this.x;
        if (obj5 instanceof iz1) {
            ((iz1) obj5).d(this.t);
        }
        Object obj6 = this.x;
        if (obj6 instanceof kz1) {
            ((kz1) obj6).c(this.u);
        }
        Object obj7 = this.x;
        if ((obj7 instanceof es1) && fragment == null) {
            ((es1) obj7).b(this.v);
        }
    }

    public Fragment o0(String str) {
        return this.c.i(str);
    }

    public void o1(u51 u51Var) {
        this.q.remove(u51Var);
    }

    public void p(Fragment fragment) {
        if (O0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.M) {
            fragment.M = false;
            if (fragment.v) {
                return;
            }
            this.c.a(fragment);
            if (O0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (P0(fragment)) {
                this.J = true;
            }
        }
    }

    public void p1(m mVar) {
        this.o.remove(mVar);
    }

    public androidx.fragment.app.h q() {
        return new androidx.fragment.app.a(this);
    }

    public final void q1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            xu.a("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            if (!((androidx.fragment.app.a) arrayList.get(i2)).r) {
                if (i3 != i2) {
                    i0(arrayList, arrayList2, i3, i2);
                }
                i3 = i2 + 1;
                if (((Boolean) arrayList2.get(i2)).booleanValue()) {
                    while (i3 < size && ((Boolean) arrayList2.get(i3)).booleanValue() && !((androidx.fragment.app.a) arrayList.get(i3)).r) {
                        i3++;
                    }
                }
                i0(arrayList, arrayList2, i2, i3);
                i2 = i3 - 1;
            }
            i2++;
        }
        if (i3 != size) {
            i0(arrayList, arrayList2, i3, size);
        }
    }

    public void r() {
        androidx.fragment.app.a aVar = this.h;
        if (aVar != null) {
            int i2 = 0;
            aVar.u = false;
            aVar.i();
            j0();
            ArrayList arrayList = this.o;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((m) obj).g();
            }
        }
    }

    public final void r0() {
        Iterator it = y().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).p();
        }
    }

    public final void r1() {
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            ((m) this.o.get(i2)).onBackStackChanged();
        }
    }

    public boolean s() {
        boolean zP0 = false;
        for (Fragment fragment : this.c.l()) {
            if (fragment != null) {
                zP0 = P0(fragment);
            }
            if (zP0) {
                return true;
            }
        }
        return false;
    }

    public Set s0(androidx.fragment.app.a aVar) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < aVar.c.size(); i2++) {
            Fragment fragment = ((androidx.fragment.app.h.a) aVar.c.get(i2)).b;
            if (fragment != null && aVar.i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    public void s1(Parcelable parcelable) {
        androidx.fragment.app.g gVar;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.x.q().getClassLoader());
                this.m.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.x.q().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.c.x(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.c.v();
        ArrayList arrayList = fragmentManagerState.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Bundle bundleB = this.c.B((String) obj, null);
            if (bundleB != null) {
                Fragment fragmentN = this.R.n(((FragmentState) bundleB.getParcelable("state")).e);
                if (fragmentN != null) {
                    if (O0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentN);
                    }
                    gVar = new androidx.fragment.app.g(this.p, this.c, fragmentN, bundleB);
                } else {
                    gVar = new androidx.fragment.app.g(this.p, this.c, this.x.q().getClassLoader(), z0(), bundleB);
                }
                Fragment fragmentK = gVar.k();
                fragmentK.e = bundleB;
                fragmentK.E = this;
                if (O0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentK.p + "): " + fragmentK);
                }
                gVar.o(this.x.q().getClassLoader());
                this.c.r(gVar);
                gVar.t(this.w);
            }
        }
        for (Fragment fragment : this.R.q()) {
            if (!this.c.c(fragment.p)) {
                if (O0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.c);
                }
                this.R.t(fragment);
                fragment.E = this;
                androidx.fragment.app.g gVar2 = new androidx.fragment.app.g(this.p, this.c, fragment);
                gVar2.t(1);
                gVar2.m();
                fragment.w = true;
                gVar2.m();
            }
        }
        this.c.w(fragmentManagerState.e);
        if (fragmentManagerState.m != null) {
            this.d = new ArrayList(fragmentManagerState.m.length);
            int i3 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.m;
                if (i3 >= backStackRecordStateArr.length) {
                    break;
                }
                androidx.fragment.app.a aVarB = backStackRecordStateArr[i3].b(this);
                if (O0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i3 + " (index " + aVarB.v + "): " + aVarB);
                    PrintWriter printWriter = new PrintWriter(new lp1("FragmentManager"));
                    aVarB.B("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(aVarB);
                i3++;
            }
        } else {
            this.d = new ArrayList();
        }
        this.k.set(fragmentManagerState.n);
        String str3 = fragmentManagerState.o;
        if (str3 != null) {
            Fragment fragmentK0 = k0(str3);
            this.A = fragmentK0;
            Q(fragmentK0);
        }
        ArrayList arrayList2 = fragmentManagerState.p;
        if (arrayList2 != null) {
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                this.l.put((String) arrayList2.get(i4), (BackStackState) fragmentManagerState.q.get(i4));
            }
        }
        this.I = new ArrayDeque(fragmentManagerState.r);
    }

    public final void t() {
        if (V0()) {
            xu.a("Can not perform this action after onSaveInstanceState");
        }
    }

    public final boolean t0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.a) {
            int i2 = 0;
            if (this.a.isEmpty()) {
                return false;
            }
            try {
                int size = this.a.size();
                boolean zA = false;
                while (true) {
                    ArrayList arrayList3 = this.a;
                    if (i2 >= size) {
                        arrayList3.clear();
                        this.x.s().removeCallbacks(this.T);
                        return zA;
                    }
                    zA |= ((n) arrayList3.get(i2)).a(arrayList, arrayList2);
                    i2++;
                }
            } catch (Throwable th) {
                this.a.clear();
                this.x.s().removeCallbacks(this.T);
                throw th;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.z;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.z)));
            sb.append("}");
        } else {
            j51 j51Var = this.x;
            if (j51Var != null) {
                sb.append(j51Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.x)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u() {
        this.b = false;
        this.P.clear();
        this.O.clear();
    }

    public int u0() {
        return this.d.size() + (this.h != null ? 1 : 0);
    }

    public Bundle u1() {
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        r0();
        c0();
        f0(true);
        this.K = true;
        this.R.u(true);
        ArrayList arrayListY = this.c.y();
        HashMap mapM = this.c.m();
        if (!mapM.isEmpty()) {
            ArrayList arrayListZ = this.c.z();
            int size = this.d.size();
            if (size > 0) {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i2 = 0; i2 < size; i2++) {
                    backStackRecordStateArr[i2] = new BackStackRecordState((androidx.fragment.app.a) this.d.get(i2));
                    if (O0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.d.get(i2));
                    }
                }
            } else {
                backStackRecordStateArr = null;
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.c = arrayListY;
            fragmentManagerState.e = arrayListZ;
            fragmentManagerState.m = backStackRecordStateArr;
            fragmentManagerState.n = this.k.get();
            Fragment fragment = this.A;
            if (fragment != null) {
                fragmentManagerState.o = fragment.p;
            }
            fragmentManagerState.p.addAll(this.l.keySet());
            fragmentManagerState.q.addAll(this.l.values());
            fragmentManagerState.r = new ArrayList(this.I);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.m.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.m.get(str));
            }
            for (String str2 : mapM.keySet()) {
                bundle.putBundle("fragment_" + str2, (Bundle) mapM.get(str2));
            }
        } else if (O0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void v() {
        boolean zS;
        j51 j51Var = this.x;
        if (j51Var instanceof dn3) {
            zS = this.c.p().s();
        } else {
            zS = j51Var.q() instanceof Activity ? !((Activity) this.x.q()).isChangingConfigurations() : true;
        }
        if (zS) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).c.iterator();
                while (it2.hasNext()) {
                    this.c.p().l((String) it2.next(), false);
                }
            }
        }
    }

    public final t51 v0(Fragment fragment) {
        return this.R.o(fragment);
    }

    public Fragment.SavedState v1(Fragment fragment) {
        androidx.fragment.app.g gVarN = this.c.n(fragment.p);
        if (gVarN == null || !gVarN.k().equals(fragment)) {
            F1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return gVarN.q();
    }

    public final void w(String str) {
        this.m.remove(str);
        if (O0(2)) {
            Log.v("FragmentManager", "Clearing fragment result with key " + str);
        }
    }

    public g51 w0() {
        return this.y;
    }

    public void w1() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.x.s().removeCallbacks(this.T);
                    this.x.s().post(this.T);
                    H1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(String str) {
        l lVar = (l) this.n.remove(str);
        if (lVar != null) {
            lVar.c();
        }
        if (O0(2)) {
            Log.v("FragmentManager", "Clearing FragmentResultListener for key " + str);
        }
    }

    public Fragment x0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentK0 = k0(string);
        if (fragmentK0 == null) {
            F1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragmentK0;
    }

    public void x1(Fragment fragment, boolean z) {
        ViewGroup viewGroupY0 = y0(fragment);
        if (viewGroupY0 == null || !(viewGroupY0 instanceof h51)) {
            return;
        }
        ((h51) viewGroupY0).setDrawDisappearingViewsLast(!z);
    }

    public final Set y() {
        HashSet hashSet = new HashSet();
        Iterator it = this.c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((androidx.fragment.app.g) it.next()).k().S;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.s(viewGroup, G0()));
            }
        }
        return hashSet;
    }

    public final ViewGroup y0(Fragment fragment) {
        ViewGroup viewGroup = fragment.S;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.J > 0 && this.y.o()) {
            View viewI = this.y.i(fragment.J);
            if (viewI instanceof ViewGroup) {
                return (ViewGroup) viewI;
            }
        }
        return null;
    }

    public final void y1(String str, Bundle bundle) {
        l lVar = (l) this.n.get(str);
        if (lVar == null || !lVar.b(Lifecycle.State.STARTED)) {
            this.m.put(str, bundle);
        } else {
            lVar.a(str, bundle);
        }
        if (O0(2)) {
            Log.v("FragmentManager", "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    public Set z(ArrayList arrayList, int i2, int i3) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i2 < i3) {
            ArrayList arrayList2 = ((androidx.fragment.app.a) arrayList.get(i2)).c;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                Fragment fragment = ((androidx.fragment.app.h.a) obj).b;
                if (fragment != null && (viewGroup = fragment.S) != null) {
                    hashSet.add(SpecialEffectsController.t(viewGroup, this));
                }
            }
            i2++;
        }
        return hashSet;
    }

    public androidx.fragment.app.e z0() {
        androidx.fragment.app.e eVar = this.B;
        if (eVar != null) {
            return eVar;
        }
        Fragment fragment = this.z;
        return fragment != null ? fragment.E.z0() : this.C;
    }

    public final void z1(final String str, ql1 ql1Var, final v51 v51Var) {
        final Lifecycle lifecycleE0 = ql1Var.e0();
        if (lifecycleE0.b() == Lifecycle.State.DESTROYED) {
            return;
        }
        androidx.lifecycle.d dVar = new androidx.lifecycle.d() { // from class: androidx.fragment.app.FragmentManager.6
            @Override // androidx.lifecycle.d
            public void b(ql1 ql1Var2, Lifecycle.Event event) {
                Bundle bundle;
                if (event == Lifecycle.Event.ON_START && (bundle = (Bundle) FragmentManager.this.m.get(str)) != null) {
                    v51Var.a(str, bundle);
                    FragmentManager.this.w(str);
                }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleE0.c(this);
                    FragmentManager.this.n.remove(str);
                }
            }
        };
        l lVar = (l) this.n.put(str, new l(lifecycleE0, v51Var, dVar));
        if (lVar != null) {
            lVar.c();
        }
        if (O0(2)) {
            Log.v("FragmentManager", "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycleE0 + " and listener " + v51Var);
        }
        lifecycleE0.a(dVar);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new a();
        public String c;
        public int e;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i) {
                return new LaunchedFragmentInfo[i];
            }
        }

        public LaunchedFragmentInfo(Parcel parcel) {
            this.c = parcel.readString();
            this.e = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.c);
            parcel.writeInt(this.e);
        }

        public LaunchedFragmentInfo(String str, int i) {
            this.c = str;
            this.e = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class k {
        public abstract void m(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle);

        public void d(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void e(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void f(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void i(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void k(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void l(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void n(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void a(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void b(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void c(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void g(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void h(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void j(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }
    }
}
