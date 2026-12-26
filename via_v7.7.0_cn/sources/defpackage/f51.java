package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class f51 extends ComponentActivity implements m1.d, m1.e {
    public boolean H;
    public boolean I;
    public final i51 F = i51.b(new a());
    public final e G = new e(this);
    public boolean J = true;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends j51 implements zy1, uz1, iz1, kz1, dn3, xy1, y1, zj2, u51, es1 {
        public a() {
            super(f51.this);
        }

        @Override // defpackage.dn3
        public cn3 A() {
            return f51.this.A();
        }

        @Override // defpackage.j51
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public f51 u() {
            return f51.this;
        }

        @Override // defpackage.zj2
        public androidx.savedstate.a M() {
            return f51.this.M();
        }

        @Override // defpackage.u51
        public void Q(FragmentManager fragmentManager, Fragment fragment) {
            f51.this.P(fragment);
        }

        @Override // defpackage.es1
        public void b(hs1 hs1Var) {
            f51.this.b(hs1Var);
        }

        @Override // defpackage.kz1
        public void c(m20 m20Var) {
            f51.this.c(m20Var);
        }

        @Override // defpackage.iz1
        public void d(m20 m20Var) {
            f51.this.d(m20Var);
        }

        @Override // defpackage.uz1
        public void e(m20 m20Var) {
            f51.this.e(m20Var);
        }

        @Override // defpackage.ql1
        public Lifecycle e0() {
            return f51.this.G;
        }

        @Override // defpackage.y1
        public ActivityResultRegistry f() {
            return f51.this.f();
        }

        @Override // defpackage.xy1
        public OnBackPressedDispatcher g() {
            return f51.this.g();
        }

        @Override // defpackage.uz1
        public void h(m20 m20Var) {
            f51.this.h(m20Var);
        }

        @Override // defpackage.g51
        public View i(int i) {
            return f51.this.findViewById(i);
        }

        @Override // defpackage.es1
        public void j(hs1 hs1Var) {
            f51.this.j(hs1Var);
        }

        @Override // defpackage.zy1
        public void k(m20 m20Var) {
            f51.this.k(m20Var);
        }

        @Override // defpackage.zy1
        public void l(m20 m20Var) {
            f51.this.l(m20Var);
        }

        @Override // defpackage.kz1
        public void m(m20 m20Var) {
            f51.this.m(m20Var);
        }

        @Override // defpackage.iz1
        public void n(m20 m20Var) {
            f51.this.n(m20Var);
        }

        @Override // defpackage.g51
        public boolean o() {
            Window window = f51.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // defpackage.j51
        public void t(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            f51.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // defpackage.j51
        public LayoutInflater v() {
            return f51.this.getLayoutInflater().cloneInContext(f51.this);
        }

        @Override // defpackage.j51
        public void y() {
            z();
        }

        public void z() {
            f51.this.D();
        }
    }

    public f51() {
        L();
    }

    public static /* synthetic */ Bundle H(f51 f51Var) {
        f51Var.N();
        f51Var.G.h(Lifecycle.Event.ON_STOP);
        return new Bundle();
    }

    public static boolean O(FragmentManager fragmentManager, Lifecycle.State state) {
        boolean zO = false;
        for (Fragment fragment : fragmentManager.A0()) {
            if (fragment != null) {
                if (fragment.D0() != null) {
                    zO |= O(fragment.u0(), state);
                }
                d61 d61Var = fragment.f0;
                if (d61Var != null && d61Var.e0().b().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.f0.f(state);
                    zO = true;
                }
                if (fragment.e0.b().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.e0.n(state);
                    zO = true;
                }
            }
        }
        return zO;
    }

    public final View J(View view, String str, Context context, AttributeSet attributeSet) {
        return this.F.n(view, str, context, attributeSet);
    }

    public FragmentManager K() {
        return this.F.l();
    }

    public final void L() {
        M().g("android:support:lifecycle", new androidx.savedstate.a.c() { // from class: b51
            @Override // androidx.savedstate.a.c
            public final Bundle b() {
                return f51.H(this.a);
            }
        });
        k(new m20() { // from class: c51
            @Override // defpackage.m20
            public final void accept(Object obj) {
                this.a.F.m();
            }
        });
        y(new m20() { // from class: d51
            @Override // defpackage.m20
            public final void accept(Object obj) {
                this.a.F.m();
            }
        });
        x(new az1() { // from class: e51
            @Override // defpackage.az1
            public final void a(Context context) {
                this.a.F.a(null);
            }
        });
    }

    public void N() {
        while (O(K(), Lifecycle.State.CREATED)) {
        }
    }

    public void R() {
        this.G.h(Lifecycle.Event.ON_RESUME);
        this.F.h();
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (o(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.H);
            printWriter.print(" mResumed=");
            printWriter.print(this.I);
            printWriter.print(" mStopped=");
            printWriter.print(this.J);
            if (getApplication() != null) {
                um1.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.F.l().b0(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.F.m();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, defpackage.a10, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.G.h(Lifecycle.Event.ON_CREATE);
        this.F.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewJ = J(null, str, context, attributeSet);
        return viewJ == null ? super.onCreateView(str, context, attributeSet) : viewJ;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.F.f();
        this.G.h(Lifecycle.Event.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.F.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.I = false;
        this.F.g();
        this.G.h(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        R();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.F.m();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.F.m();
        super.onResume();
        this.I = true;
        this.F.k();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.F.m();
        super.onStart();
        this.J = false;
        if (!this.H) {
            this.H = true;
            this.F.c();
        }
        this.F.k();
        this.G.h(Lifecycle.Event.ON_START);
        this.F.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.F.m();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.J = true;
        N();
        this.F.j();
        this.G.h(Lifecycle.Event.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewJ = J(view, str, context, attributeSet);
        return viewJ == null ? super.onCreateView(view, str, context, attributeSet) : viewJ;
    }

    public void P(Fragment fragment) {
    }

    @Override // m1.e
    public final void a(int i) {
    }
}
