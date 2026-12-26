package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.k;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class z30 extends ob {
    public x40 E0;
    public ViewPager2 F0;
    public int G0 = 80;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends uy1 {
        public a(boolean z) {
            super(z);
        }

        @Override // defpackage.uy1
        public void d() {
            z30.this.E0.J(z30.this.F0.getCurrentItem());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b extends FragmentStateAdapter {
        public final int[] l;

        public b(FragmentManager fragmentManager, Lifecycle lifecycle) {
            super(fragmentManager, lifecycle);
            this.l = new int[]{0, 1};
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment J(int i) {
            int i2 = this.l[i];
            if (i2 != 0) {
                return i2 != 1 ? new Fragment() : new i60();
            }
            return new t70();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int g() {
            return this.l.length;
        }
    }

    public static /* synthetic */ void k3(z30 z30Var, Integer num) {
        if (num == null) {
            z30Var.getClass();
        } else {
            z30Var.F0.j(num.intValue(), true);
        }
    }

    public static z30 q3(String str, int i) {
        return r3(str, null, i);
    }

    public static z30 r3(String str, d30 d30Var, int i) {
        z30 z30Var = new z30();
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("id", str);
        }
        Bundle bundleB = f30.b(d30Var);
        if (bundleB != null) {
            bundle.putBundle("attachment", bundleB);
        }
        bundle.putInt("gravity", i);
        z30Var.D2(bundle);
        return z30Var;
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        s3(F().getResources().getConfiguration().orientation);
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        d30 d30VarA;
        super.S1(view, bundle);
        ((f10) c3()).g().h(Y0(), new a(true));
        sn3.F(this.F0);
        this.F0.setAdapter(new b(u0(), e0()));
        u0().m(new FragmentManager.m() { // from class: t30
            @Override // androidx.fragment.app.FragmentManager.m
            public /* synthetic */ void a(Fragment fragment, boolean z) {
                r51.b(this, fragment, z);
            }

            @Override // androidx.fragment.app.FragmentManager.m
            public /* synthetic */ void e(Fragment fragment, boolean z) {
                r51.d(this, fragment, z);
            }

            @Override // androidx.fragment.app.FragmentManager.m
            public /* synthetic */ void g() {
                r51.a(this);
            }

            @Override // androidx.fragment.app.FragmentManager.m
            public /* synthetic */ void h(v9 v9Var) {
                r51.c(this, v9Var);
            }

            @Override // androidx.fragment.app.FragmentManager.m
            public final void onBackStackChanged() {
                z30 z30Var = this.c;
                z30Var.E0.D0(z30Var.u0().u0() == 0);
            }
        });
        this.E0.d0().g(Y0(), new fx1() { // from class: u30
            @Override // defpackage.fx1
            public final void a(Object obj) {
                z30.k3(this.a, (Integer) obj);
            }
        });
        this.E0.n0().g(Y0(), new fx1() { // from class: v30
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.F0.setUserInputEnabled(((Boolean) obj).booleanValue());
            }
        });
        this.E0.P().g(Y0(), new fx1() { // from class: w30
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.p3(((Integer) obj).intValue());
            }
        });
        this.E0.V().g(Y0(), new fx1() { // from class: x30
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.T2();
            }
        });
        this.E0.l0().g(Y0(), new fx1() { // from class: y30
            @Override // defpackage.fx1
            public final void a(Object obj) {
                z30 z30Var = this.a;
                m22 m22Var = (m22) obj;
                new q61.b(z30Var.F()).m((ViewGroup) z30Var.y2().getParent()).k((String) m22Var.a).h(((Integer) m22Var.b).intValue()).a().q();
            }
        });
        this.E0.s0();
        if (t0() != null) {
            this.G0 = t0().getInt("gravity", 80);
            Bundle bundle2 = t0().getBundle("attachment");
            if (bundle2 != null && (d30VarA = f30.a(bundle2)) != null) {
                this.F0.j(1, false);
                this.E0.A0(d30VarA);
            }
            String string = t0().getString("id");
            if (string != null) {
                this.F0.j(1, false);
                this.E0.t0(string);
            }
        }
        this.E0.v0();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        s3(configuration.orientation);
    }

    public final void p3(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("action", i);
        I0().y1("result", bundle);
        T2();
    }

    public final void s3(int i) {
        Window window;
        int iMax;
        Dialog dialogW2 = W2();
        if (dialogW2 == null || (window = dialogW2.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        int iM = sn3.m(F());
        int iO = sn3.o(F());
        int iMin = -1;
        if (i != 0 ? i != 2 : Resources.getSystem().getConfiguration().orientation != 2) {
            iMax = (Math.max(iO, iM) / 9) * 5;
        } else {
            iMin = Math.min(sn3.f(F(), 440.0f), Math.max(iO, iM) / 2);
            iMax = -1;
        }
        if (attributes.width == iMin && attributes.height == iMax) {
            return;
        }
        attributes.width = iMin;
        attributes.height = iMax;
        int i2 = this.G0;
        attributes.gravity = i2;
        attributes.windowAnimations = (i2 & 48) == 48 ? fc2.h : fc2.g;
        window.setAttributes(attributes);
    }

    @Override // defpackage.ob, defpackage.gj0, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.E0 = (x40) new k(this, sg1.n()).a(x40.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewPager2 viewPager2 = new ViewPager2(F());
        this.F0 = viewPager2;
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return this.F0;
    }
}
