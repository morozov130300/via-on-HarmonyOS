package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.c;
import androidx.lifecycle.e;
import androidx.lifecycle.j;
import androidx.lifecycle.k;
import androidx.savedstate.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class d61 implements c, zj2, dn3 {
    public final Fragment c;
    public final cn3 e;
    public final Runnable m;
    public k.b n;
    public e o = null;
    public yj2 p = null;

    public d61(Fragment fragment, cn3 cn3Var, Runnable runnable) {
        this.c = fragment;
        this.e = cn3Var;
        this.m = runnable;
    }

    @Override // defpackage.dn3
    public cn3 A() {
        b();
        return this.e;
    }

    @Override // defpackage.zj2
    public a M() {
        b();
        return this.p.b();
    }

    public void a(Lifecycle.Event event) {
        this.o.h(event);
    }

    public void b() {
        if (this.o == null) {
            this.o = new e(this);
            yj2 yj2VarA = yj2.a(this);
            this.p = yj2VarA;
            yj2VarA.c();
            this.m.run();
        }
    }

    public boolean c() {
        return this.o != null;
    }

    public void d(Bundle bundle) {
        this.p.d(bundle);
    }

    public void e(Bundle bundle) {
        this.p.e(bundle);
    }

    @Override // defpackage.ql1
    public Lifecycle e0() {
        b();
        return this.o;
    }

    public void f(Lifecycle.State state) {
        this.o.n(state);
    }

    @Override // androidx.lifecycle.c
    public k.b s() {
        Application application;
        k.b bVarS = this.c.s();
        if (!bVarS.equals(this.c.h0)) {
            this.n = bVarS;
            return bVarS;
        }
        k.b bVar = this.n;
        if (bVar != null) {
            return bVar;
        }
        for (Context applicationContext = this.c.F().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                Fragment fragment = this.c;
                j jVar = new j(application, fragment, fragment.t0());
                this.n = jVar;
                return jVar;
            }
        }
        application = null;
        Fragment fragment2 = this.c;
        j jVar2 = new j(application, fragment2, fragment2.t0());
        this.n = jVar2;
        return jVar2;
    }

    @Override // androidx.lifecycle.c
    public o90 t() {
        Application application;
        Context applicationContext = this.c.F().getApplicationContext();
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
        ut1 ut1Var = new ut1();
        if (application != null) {
            ut1Var.c(k.a.g, application);
        }
        ut1Var.c(SavedStateHandleSupport.a, this.c);
        ut1Var.c(SavedStateHandleSupport.b, this);
        if (this.c.t0() != null) {
            ut1Var.c(SavedStateHandleSupport.c, this.c.t0());
        }
        return ut1Var;
    }
}
