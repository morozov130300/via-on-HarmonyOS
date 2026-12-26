package mark.via;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.c03;
import defpackage.c80;
import defpackage.cz1;
import defpackage.e3;
import defpackage.ea2;
import defpackage.ed1;
import defpackage.ej0;
import defpackage.eq3;
import defpackage.f51;
import defpackage.fc2;
import defpackage.he3;
import defpackage.j4;
import defpackage.ji2;
import defpackage.jz1;
import defpackage.l20;
import defpackage.l7;
import defpackage.m6;
import defpackage.nm3;
import defpackage.nz2;
import defpackage.q73;
import defpackage.qx2;
import defpackage.r82;
import defpackage.ro1;
import defpackage.sg1;
import defpackage.t93;
import defpackage.tk2;
import defpackage.u51;
import defpackage.xh3;
import defpackage.yc0;
import defpackage.zj2;
import java.util.concurrent.Callable;
import mark.via.Shell;
import mark.via.browser.d;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class Shell extends f51 implements u51 {
    public r82 K;
    public ea2 L;
    public Context M = null;
    public boolean N;

    public static /* synthetic */ void S(Shell shell) {
        shell.getClass();
        ed1.f(shell);
    }

    public static /* synthetic */ void T(View view) {
        eq3 eq3VarY = nm3.y(view);
        ej0.m((eq3VarY == null || eq3VarY.e() == null) ? false : true);
    }

    public static /* synthetic */ void U(Shell shell, View view) {
        shell.getClass();
        if (!view.isAttachedToWindow() || shell.isFinishing()) {
            return;
        }
        shell.getWindowManager().updateViewLayout(view, shell.getWindow().getAttributes());
    }

    public static /* synthetic */ Boolean V(Shell shell) {
        shell.L.b().i();
        return Boolean.valueOf(shell.L.b().f());
    }

    public static /* synthetic */ void W(Shell shell, Boolean bool) {
        shell.getClass();
        if (bool.booleanValue()) {
            shell.L.e();
        }
    }

    @Override // defpackage.u51
    public void Q(FragmentManager fragmentManager, Fragment fragment) {
        for (Fragment fragment2 : K().A0()) {
        }
    }

    public d X() {
        Fragment fragmentN0 = K().n0(d.class.getName());
        if (fragmentN0 instanceof d) {
            return (d) fragmentN0;
        }
        return null;
    }

    public Context Y() {
        Context context = this.M;
        return context == null ? this : context;
    }

    public void Z() {
        m6.d(this);
        if (sg1.o().f()) {
            FragmentUtils.l(this, c80.class, c80.U2(1), null);
        } else {
            FragmentUtils.l(this, d.class, null, d.class.getName());
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        this.M = context;
        String strG0 = sg1.j().G0();
        if (TextUtils.isEmpty(strG0)) {
            super.attachBaseContext(context);
            return;
        }
        Configuration configuration = new Configuration();
        ro1.p(context, configuration, strG0);
        ro1.l(configuration);
        super.attachBaseContext(context.createConfigurationContext(configuration));
    }

    @Override // defpackage.a10, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        d dVarX = X();
        if (dVarX == null || !dVarX.l1()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return dVarX.O6(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        he3.a("BrowserApp::onConfigurationChanged, check shouldNightMode2Change", new Object[0]);
        super.onConfigurationChanged(configuration);
        if (this.K.i0(q73.a(this))) {
            boolean zE = this.K.e();
            setTheme(zE ? fc2.a : fc2.b);
            for (Fragment fragment : K().A0()) {
                if (fragment != 0 && !fragment.e1() && (fragment instanceof cz1)) {
                    ((cz1) fragment).V(zE);
                }
            }
            he3.a("BrowserApp::shouldNightModeChange, setTheme. night: %s", Boolean.valueOf(zE));
        }
    }

    @Override // defpackage.f51, androidx.activity.ComponentActivity, defpackage.a10, android.app.Activity
    public void onCreate(Bundle bundle) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        he3.a("Shell::onCreate", new Object[0]);
        sg1.a(this).s(this);
        this.K.i0(q73.a(this));
        setTheme(this.K.e() ? fc2.a : fc2.b);
        t93.p(this);
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
        final FrameLayout frameLayoutB = FragmentUtils.b(this);
        setContentView(frameLayoutB);
        K().l(this);
        ((c03) nz2.k(new Callable() { // from class: ox2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Shell.V(this.c);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(this))).a(new l20() { // from class: px2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                Shell.W(this.c, (Boolean) obj);
            }
        }, new qx2());
        if (bundle == null) {
            if (xh3.e().g() || xh3.e().f()) {
                l7.b(new Runnable() { // from class: rx2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Shell.S(this.c);
                    }
                });
            }
            if (this.K.B2() >= 1) {
                Z();
            } else {
                FragmentUtils.l(this, e3.class, null, null);
            }
        } else {
            m6.d(this);
        }
        yc0.a(this);
        frameLayoutB.post(new Runnable() { // from class: sx2
            @Override // java.lang.Runnable
            public final void run() {
                Shell.T(frameLayoutB);
            }
        });
        he3.a("Shell::onCreate, cost time: %d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    @Override // defpackage.f51, android.app.Activity
    public void onDestroy() {
        K().o1(this);
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null) {
            return;
        }
        for (zj2 zj2Var : K().A0()) {
            if ((zj2Var instanceof jz1) && ((jz1) zj2Var).T(intent)) {
                return;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && !this.N) {
            this.N = true;
            final View decorView = getWindow().getDecorView();
            decorView.post(new Runnable() { // from class: nx2
                @Override // java.lang.Runnable
                public final void run() {
                    Shell.U(this.c, decorView);
                }
            });
        }
        d dVarX = X();
        if (dVarX != null) {
            dVarX.e8(z);
        }
    }
}
