package com.tuyafeng.support.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.bb2;
import defpackage.f51;
import defpackage.fx1;
import defpackage.pf0;
import defpackage.pl1;
import defpackage.qf0;
import defpackage.ql1;
import defpackage.s20;
import defpackage.ub2;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentUtils {
    public static final int a = ub2.b0;
    public static final Map b = new WeakHashMap();

    public static /* synthetic */ void a(pl1 pl1Var, ql1 ql1Var) {
        if (ql1Var != null) {
            ql1Var.e0().a(pl1Var);
        }
    }

    public static FrameLayout b(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(a);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    public static Fragment c(f51 f51Var) {
        for (Fragment fragment : f51Var.K().A0()) {
            if (fragment != null && fragment.l1()) {
                return fragment;
            }
        }
        return null;
    }

    public static Fragment d(Context context) {
        Activity activityA = s20.a(context);
        if (activityA instanceof f51) {
            return c((f51) activityA);
        }
        return null;
    }

    public static boolean e(Fragment fragment) {
        return fragment == null || !fragment.l1() || fragment.k1();
    }

    public static void f(final Fragment fragment, final pl1 pl1Var) {
        if (fragment.e0().b() == Lifecycle.State.DESTROYED) {
            return;
        }
        final fx1 fx1Var = new fx1() { // from class: b61
            @Override // defpackage.fx1
            public final void a(Object obj) {
                FragmentUtils.a(pl1Var, (ql1) obj);
            }
        };
        fragment.Z0().h(fx1Var);
        fragment.e0().a(new qf0() { // from class: com.tuyafeng.support.utils.FragmentUtils.1
            @Override // defpackage.qf0
            public /* synthetic */ void c(ql1 ql1Var) {
                pf0.f(this, ql1Var);
            }

            @Override // defpackage.qf0
            public /* synthetic */ void d(ql1 ql1Var) {
                pf0.e(this, ql1Var);
            }

            @Override // defpackage.qf0
            public /* synthetic */ void f(ql1 ql1Var) {
                pf0.c(this, ql1Var);
            }

            @Override // defpackage.qf0
            public void i(ql1 ql1Var) {
                fragment.Z0().l(fx1Var);
            }

            @Override // defpackage.qf0
            public /* synthetic */ void j(ql1 ql1Var) {
                pf0.d(this, ql1Var);
            }

            @Override // defpackage.qf0
            public /* synthetic */ void k(ql1 ql1Var) {
                pf0.a(this, ql1Var);
            }
        });
    }

    public static void g(Fragment fragment, int i, Class cls, Bundle bundle, String str) {
        if (fragment == null) {
            return;
        }
        h(fragment, fragment.I0(), i, cls, bundle, str);
    }

    public static void h(Fragment fragment, FragmentManager fragmentManager, int i, Class cls, Bundle bundle, String str) {
        if (fragment == null || e(fragment)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Map map = b;
        Long l = (Long) map.get(fragment);
        if (l == null || jElapsedRealtime - l.longValue() > 300) {
            map.put(fragment, Long.valueOf(jElapsedRealtime));
            fragmentManager.q().x(true).v(bb2.c, bb2.d, bb2.e, bb2.f).c(i, cls, bundle, str).q(fragment).w(fragment, Lifecycle.State.STARTED).g(null).i();
        }
    }

    public static void i(Fragment fragment, Class cls) {
        g(fragment, a, cls, null, cls.getSimpleName());
    }

    public static void j(Fragment fragment, Class cls, Bundle bundle) {
        g(fragment, a, cls, bundle, cls.getSimpleName());
    }

    public static void k(Fragment fragment, Class cls, Bundle bundle, String str) {
        g(fragment, a, cls, bundle, str);
    }

    public static void l(f51 f51Var, Class cls, Bundle bundle, String str) {
        f51Var.K().q().x(true).u(a, cls, bundle, str).i();
    }
}
