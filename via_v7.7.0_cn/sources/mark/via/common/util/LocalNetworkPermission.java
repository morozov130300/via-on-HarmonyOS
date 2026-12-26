package mark.via.common.util;

import android.os.Build;
import androidx.fragment.app.Fragment;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.dc2;
import defpackage.o1;
import defpackage.pf0;
import defpackage.q52;
import defpackage.qf0;
import defpackage.ql1;
import defpackage.s20;
import defpackage.sj3;
import defpackage.v1;
import defpackage.x1;
import mark.via.common.util.LocalNetworkPermission;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class LocalNetworkPermission implements qf0 {
    public final Fragment c;
    public final x1 e;
    public Runnable m;

    public LocalNetworkPermission(final Fragment fragment) {
        this.c = fragment;
        this.e = fragment.t2(new v1(), new o1() { // from class: in1
            @Override // defpackage.o1
            public final void a(Object obj) {
                LocalNetworkPermission.a(this.a, fragment, (Boolean) obj);
            }
        });
        FragmentUtils.f(fragment, this);
    }

    public static /* synthetic */ void a(LocalNetworkPermission localNetworkPermission, Fragment fragment, Boolean bool) {
        Runnable runnable = localNetworkPermission.m;
        localNetworkPermission.m = null;
        if (runnable == null) {
            return;
        }
        if (bool.booleanValue()) {
            runnable.run();
        } else {
            q52.f(fragment.F(), dc2.ua);
        }
    }

    @Override // defpackage.qf0
    public /* synthetic */ void c(ql1 ql1Var) {
        pf0.f(this, ql1Var);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void d(ql1 ql1Var) {
        pf0.e(this, ql1Var);
    }

    public boolean e(Runnable runnable) {
        if (Build.VERSION.SDK_INT < 37 || s20.g(this.c.F(), "android.permission.ACCESS_LOCAL_NETWORK")) {
            return false;
        }
        if (this.m != null) {
            return true;
        }
        this.m = runnable;
        this.e.a("android.permission.ACCESS_LOCAL_NETWORK");
        return true;
    }

    @Override // defpackage.qf0
    public /* synthetic */ void f(ql1 ql1Var) {
        pf0.c(this, ql1Var);
    }

    public void g(String str, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 37 && sj3.a.s(str) && e(runnable)) {
            return;
        }
        runnable.run();
    }

    @Override // defpackage.qf0
    public void i(ql1 ql1Var) {
        this.m = null;
    }

    @Override // defpackage.qf0
    public /* synthetic */ void j(ql1 ql1Var) {
        pf0.d(this, ql1Var);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void k(ql1 ql1Var) {
        pf0.a(this, ql1Var);
    }
}
