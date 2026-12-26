package androidx.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.h;
import androidx.lifecycle.j;
import androidx.lifecycle.k;
import defpackage.a10;
import defpackage.az1;
import defpackage.cn3;
import defpackage.dn3;
import defpackage.es1;
import defpackage.fs1;
import defpackage.hn3;
import defpackage.hs1;
import defpackage.in3;
import defpackage.iz1;
import defpackage.jn3;
import defpackage.kf3;
import defpackage.kn3;
import defpackage.kz1;
import defpackage.ln3;
import defpackage.m1;
import defpackage.m20;
import defpackage.n1;
import defpackage.o90;
import defpackage.p1;
import defpackage.p20;
import defpackage.ql1;
import defpackage.tt1;
import defpackage.u61;
import defpackage.uh3;
import defpackage.ut1;
import defpackage.uz1;
import defpackage.v61;
import defpackage.w52;
import defpackage.w61;
import defpackage.xu;
import defpackage.xy1;
import defpackage.y1;
import defpackage.yj2;
import defpackage.zj2;
import defpackage.zy1;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ComponentActivity extends a10 implements ql1, dn3, androidx.lifecycle.c, zj2, xy1, y1, zy1, uz1, iz1, kz1, es1, v61 {
    public final CopyOnWriteArrayList A;
    public final CopyOnWriteArrayList B;
    public final CopyOnWriteArrayList C;
    public boolean D;
    public boolean E;
    public final p20 m = new p20();
    public final fs1 n = new fs1(new Runnable() { // from class: v00
        @Override // java.lang.Runnable
        public final void run() {
            this.c.D();
        }
    });
    public final androidx.lifecycle.e o = new androidx.lifecycle.e(this);
    public final yj2 p;
    public cn3 q;
    public k.b r;
    public OnBackPressedDispatcher s;
    public final f t;
    public final u61 u;
    public int v;
    public final AtomicInteger w;
    public final ActivityResultRegistry x;
    public final CopyOnWriteArrayList y;
    public final CopyOnWriteArrayList z;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends ActivityResultRegistry {

        /* JADX INFO: renamed from: androidx.activity.ComponentActivity$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class RunnableC0005a implements Runnable {
            public final /* synthetic */ int c;
            public final /* synthetic */ p1.a e;

            public RunnableC0005a(int i, p1.a aVar) {
                this.c = i;
                this.e = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c(this.c, this.e.a());
            }
        }

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class b implements Runnable {
            public final /* synthetic */ int c;
            public final /* synthetic */ IntentSender.SendIntentException e;

            public b(int i, IntentSender.SendIntentException sendIntentException) {
                this.c = i;
                this.e = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b(this.c, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.e));
            }
        }

        public a() {
        }

        @Override // androidx.activity.result.ActivityResultRegistry
        public void f(int i, p1 p1Var, Object obj, n1 n1Var) {
            Bundle bundleExtra;
            int i2;
            ComponentActivity componentActivity = ComponentActivity.this;
            p1.a aVarB = p1Var.b(componentActivity, obj);
            if (aVarB != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0005a(i, aVarB));
                return;
            }
            Intent intentA = p1Var.a(componentActivity, obj);
            if (intentA.getExtras() != null && intentA.getExtras().getClassLoader() == null) {
                intentA.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleExtra = null;
            }
            Bundle bundle = bundleExtra;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
                String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                m1.m(componentActivity, stringArrayExtra, i);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
                m1.n(componentActivity, intentA, i, bundle);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i2 = i;
                try {
                    m1.o(componentActivity, intentSenderRequest.d(), i2, intentSenderRequest.a(), intentSenderRequest.b(), intentSenderRequest.c(), 0, bundle);
                } catch (IntentSender.SendIntentException e) {
                    e = e;
                    new Handler(Looper.getMainLooper()).post(new b(i2, e));
                }
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                i2 = i;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e) {
                if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e;
                }
            } catch (NullPointerException e2) {
                if (!TextUtils.equals(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c {
        public static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class d {
        public static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class e {
        public Object a;
        public cn3 b;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface f extends Executor {
        void a();

        void d(View view);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class g implements f, ViewTreeObserver.OnDrawListener, Runnable {
        public Runnable e;
        public final long c = SystemClock.uptimeMillis() + 10000;
        public boolean m = false;

        public g() {
        }

        public static /* synthetic */ void b(g gVar) {
            Runnable runnable = gVar.e;
            if (runnable != null) {
                runnable.run();
                gVar.e = null;
            }
        }

        @Override // androidx.activity.ComponentActivity.f
        public void a() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // androidx.activity.ComponentActivity.f
        public void d(View view) {
            if (this.m) {
                return;
            }
            this.m = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.e = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            if (!this.m) {
                decorView.postOnAnimation(new Runnable() { // from class: z00
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.g.b(this.c);
                    }
                });
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.e;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.c) {
                    this.m = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.e = null;
            if (ComponentActivity.this.u.c()) {
                this.m = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    public ComponentActivity() {
        yj2 yj2VarA = yj2.a(this);
        this.p = yj2VarA;
        this.s = null;
        f fVarZ = z();
        this.t = fVarZ;
        this.u = new u61(fVarZ, new w61() { // from class: w00
            @Override // defpackage.w61
            public final Object invoke() {
                return ComponentActivity.u(this.c);
            }
        });
        this.w = new AtomicInteger();
        this.x = new a();
        this.y = new CopyOnWriteArrayList();
        this.z = new CopyOnWriteArrayList();
        this.A = new CopyOnWriteArrayList();
        this.B = new CopyOnWriteArrayList();
        this.C = new CopyOnWriteArrayList();
        this.D = false;
        this.E = false;
        if (e0() == null) {
            xu.a("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        e0().a(new androidx.lifecycle.d() { // from class: androidx.activity.ComponentActivity.2
            @Override // androidx.lifecycle.d
            public void b(ql1 ql1Var, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        c.a(viewPeekDecorView);
                    }
                }
            }
        });
        e0().a(new androidx.lifecycle.d() { // from class: androidx.activity.ComponentActivity.3
            @Override // androidx.lifecycle.d
            public void b(ql1 ql1Var, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    ComponentActivity.this.m.b();
                    if (!ComponentActivity.this.isChangingConfigurations()) {
                        ComponentActivity.this.A().a();
                    }
                    ComponentActivity.this.t.a();
                }
            }
        });
        e0().a(new androidx.lifecycle.d() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.lifecycle.d
            public void b(ql1 ql1Var, Lifecycle.Event event) {
                ComponentActivity.this.B();
                ComponentActivity.this.e0().c(this);
            }
        });
        yj2VarA.c();
        SavedStateHandleSupport.c(this);
        if (Build.VERSION.SDK_INT <= 23) {
            e0().a(new ImmLeaksCleaner(this));
        }
        M().g("android:support:activity-result", new androidx.savedstate.a.c() { // from class: x00
            @Override // androidx.savedstate.a.c
            public final Bundle b() {
                return ComponentActivity.r(this.a);
            }
        });
        x(new az1() { // from class: y00
            @Override // defpackage.az1
            public final void a(Context context) {
                ComponentActivity.q(this.a, context);
            }
        });
    }

    public static /* synthetic */ void q(ComponentActivity componentActivity, Context context) {
        Bundle bundleB = componentActivity.M().b("android:support:activity-result");
        if (bundleB != null) {
            componentActivity.x.g(bundleB);
        }
    }

    public static /* synthetic */ Bundle r(ComponentActivity componentActivity) {
        componentActivity.getClass();
        Bundle bundle = new Bundle();
        componentActivity.x.h(bundle);
        return bundle;
    }

    public static /* synthetic */ uh3 u(ComponentActivity componentActivity) {
        componentActivity.reportFullyDrawn();
        return null;
    }

    @Override // defpackage.dn3
    public cn3 A() {
        if (getApplication() != null) {
            B();
            return this.q;
        }
        xu.a("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    public void B() {
        if (this.q == null) {
            e eVar = (e) getLastNonConfigurationInstance();
            if (eVar != null) {
                this.q = eVar.b;
            }
            if (this.q == null) {
                this.q = new cn3();
            }
        }
    }

    public void C() {
        in3.a(getWindow().getDecorView(), this);
        ln3.a(getWindow().getDecorView(), this);
        kn3.a(getWindow().getDecorView(), this);
        jn3.a(getWindow().getDecorView(), this);
        hn3.a(getWindow().getDecorView(), this);
    }

    public void D() {
        invalidateOptionsMenu();
    }

    public Object E() {
        return null;
    }

    @Override // defpackage.zj2
    public final androidx.savedstate.a M() {
        return this.p.b();
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C();
        this.t.d(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.es1
    public void b(hs1 hs1Var) {
        this.n.a(hs1Var);
    }

    @Override // defpackage.kz1
    public final void c(m20 m20Var) {
        this.C.add(m20Var);
    }

    @Override // defpackage.iz1
    public final void d(m20 m20Var) {
        this.B.add(m20Var);
    }

    @Override // defpackage.uz1
    public final void e(m20 m20Var) {
        this.z.add(m20Var);
    }

    @Override // defpackage.ql1
    public Lifecycle e0() {
        return this.o;
    }

    @Override // defpackage.y1
    public final ActivityResultRegistry f() {
        return this.x;
    }

    @Override // defpackage.xy1
    public final OnBackPressedDispatcher g() {
        if (this.s == null) {
            this.s = new OnBackPressedDispatcher(new b());
            e0().a(new androidx.lifecycle.d() { // from class: androidx.activity.ComponentActivity.6
                @Override // androidx.lifecycle.d
                public void b(ql1 ql1Var, Lifecycle.Event event) {
                    if (event != Lifecycle.Event.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                        return;
                    }
                    ComponentActivity.this.s.n(d.a((ComponentActivity) ql1Var));
                }
            });
        }
        return this.s;
    }

    @Override // defpackage.uz1
    public final void h(m20 m20Var) {
        this.z.remove(m20Var);
    }

    @Override // defpackage.es1
    public void j(hs1 hs1Var) {
        this.n.f(hs1Var);
    }

    @Override // defpackage.zy1
    public final void k(m20 m20Var) {
        this.y.add(m20Var);
    }

    @Override // defpackage.zy1
    public final void l(m20 m20Var) {
        this.y.remove(m20Var);
    }

    @Override // defpackage.kz1
    public final void m(m20 m20Var) {
        this.C.remove(m20Var);
    }

    @Override // defpackage.iz1
    public final void n(m20 m20Var) {
        this.B.remove(m20Var);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.x.b(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        g().k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ((m20) it.next()).accept(configuration);
        }
    }

    @Override // defpackage.a10, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.p.d(bundle);
        this.m.c(this);
        super.onCreate(bundle);
        h.e(this);
        int i = this.v;
        if (i != 0) {
            setContentView(i);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        this.n.b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.n.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.D = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.D = false;
            Iterator it = this.B.iterator();
            while (it.hasNext()) {
                ((m20) it.next()).accept(new tt1(z, configuration));
            }
        } catch (Throwable th) {
            this.D = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            ((m20) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        this.n.c(menu);
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.E = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.E = false;
            Iterator it = this.C.iterator();
            while (it.hasNext()) {
                ((m20) it.next()).accept(new w52(z, configuration));
            }
        } catch (Throwable th) {
            this.E = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        this.n.e(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.x.b(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        e eVar;
        Object objE = E();
        cn3 cn3Var = this.q;
        if (cn3Var == null && (eVar = (e) getLastNonConfigurationInstance()) != null) {
            cn3Var = eVar.b;
        }
        if (cn3Var == null && objE == null) {
            return null;
        }
        e eVar2 = new e();
        eVar2.a = objE;
        eVar2.b = cn3Var;
        return eVar2;
    }

    @Override // defpackage.a10, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        Lifecycle lifecycleE0 = e0();
        if (lifecycleE0 instanceof androidx.lifecycle.e) {
            ((androidx.lifecycle.e) lifecycleE0).n(Lifecycle.State.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.p.e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.z.iterator();
        while (it.hasNext()) {
            ((m20) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (kf3.d()) {
                kf3.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.u.b();
        } finally {
            kf3.b();
        }
    }

    @Override // androidx.lifecycle.c
    public k.b s() {
        k.b jVar = this.r;
        if (jVar == null) {
            jVar = new j(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.r = jVar;
        }
        return jVar;
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        C();
        this.t.d(getWindow().getDecorView());
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // androidx.lifecycle.c
    public o90 t() {
        ut1 ut1Var = new ut1();
        if (getApplication() != null) {
            ut1Var.c(k.a.g, getApplication());
        }
        ut1Var.c(SavedStateHandleSupport.a, this);
        ut1Var.c(SavedStateHandleSupport.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            ut1Var.c(SavedStateHandleSupport.c, getIntent().getExtras());
        }
        return ut1Var;
    }

    public final void x(az1 az1Var) {
        this.m.a(az1Var);
    }

    public final void y(m20 m20Var) {
        this.A.add(m20Var);
    }

    public final f z() {
        return new g();
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        C();
        this.t.d(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C();
        this.t.d(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.D) {
            return;
        }
        Iterator it = this.B.iterator();
        while (it.hasNext()) {
            ((m20) it.next()).accept(new tt1(z));
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.E) {
            return;
        }
        Iterator it = this.C.iterator();
        while (it.hasNext()) {
            ((m20) it.next()).accept(new w52(z));
        }
    }
}
