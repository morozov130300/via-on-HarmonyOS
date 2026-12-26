package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.k;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.tuyafeng.support.widget.TabLayout;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hf2 extends zy2 {
    public static final int[] w0 = {1, 2, 3};
    public ViewPager2 r0;
    public r73 s0;
    public TabLayout t0;
    public wf2 u0;
    public int v0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends ez1 {
        public a() {
        }

        @Override // defpackage.ez1
        public void a(View view) {
            for (Fragment fragment : hf2.this.u0().A0()) {
                if (fragment != null && fragment.j1()) {
                    sn3.J(fragment.X0());
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends ViewPager2.i {
        public b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i) {
            hf2.this.s0.setGestureEnabled(i == 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        boolean N();

        boolean l();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class d extends FragmentStateAdapter {
        public final int[] l;

        public d(FragmentManager fragmentManager, Lifecycle lifecycle, int[] iArr) {
            super(fragmentManager, lifecycle);
            this.l = iArr;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment J(int i) {
            int[] iArr = this.l;
            int i2 = iArr[i % iArr.length];
            if (i2 == 1) {
                return new yg();
            }
            if (i2 == 2) {
                return new tc1();
            }
            if (i2 == 3) {
                return new zx1();
            }
            throw new NullPointerException("DataPagerAdapater can not find a fragment for " + this.l[i]);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int g() {
            return this.l.length;
        }
    }

    public static /* synthetic */ void Z2(hf2 hf2Var, Boolean bool) {
        hf2Var.r0.setUserInputEnabled(bool.booleanValue());
        if (hf2Var.S2()) {
            hf2Var.s0.setGestureEnabled(bool.booleanValue() && hf2Var.r0.getCurrentItem() == 0);
        }
    }

    public static /* synthetic */ void b3(hf2 hf2Var, Integer num) {
        hf2Var.getClass();
        int iF3 = hf2Var.f3(num.intValue());
        if (iF3 >= 0) {
            hf2Var.r0.j(iF3, true);
        }
    }

    public static Bundle h3(boolean z, int i) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("draggable", z);
        bundle.putInt("page", i);
        return bundle;
    }

    @Override // androidx.fragment.app.Fragment
    public void B1() {
        Window window = f0().getWindow();
        int i = this.v0;
        if (i != 0 && window != null) {
            window.setSoftInputMode(i);
        }
        super.B1();
    }

    @Override // defpackage.zy2
    public void R2() {
        c cVarE3 = e3();
        if (cVarE3 == null || !cVarE3.N()) {
            super.R2();
        }
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        int iF3;
        super.S1(view, bundle);
        this.s0 = (r73) view.findViewById(sn3.a);
        sn3.F(this.r0);
        this.r0.setOrientation(0);
        ViewPager2 viewPager2 = this.r0;
        FragmentManager fragmentManagerU0 = u0();
        Lifecycle lifecycleE0 = Y0().e0();
        int[] iArr = w0;
        viewPager2.setAdapter(new d(fragmentManagerU0, lifecycleE0, iArr));
        if (S2()) {
            this.r0.g(new b());
        }
        String[] strArr = new String[iArr.length];
        int i = 0;
        while (true) {
            int[] iArr2 = w0;
            if (i >= iArr2.length) {
                break;
            }
            strArr[i] = g3(iArr2[i]);
            i++;
        }
        this.t0.t(this.r0, strArr);
        if (t0() != null && (iF3 = f3(t0().getInt("page", 0))) >= 0) {
            this.r0.j(iF3, false);
        }
        this.u0.j.g(Y0(), new fx1() { // from class: cf2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                hf2.b3(this.a, (Integer) obj);
            }
        });
        this.u0.l.g(Y0(), new fx1() { // from class: df2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.f0().K().c1();
            }
        });
        this.u0.n.g(Y0(), new fx1() { // from class: ef2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                ab2.p(this.a.F(), dc2.t9, mb2.j1);
            }
        });
        this.u0.r.g(Y0(), new fx1() { // from class: ff2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                hf2.Z2(this.a, (Boolean) obj);
            }
        });
    }

    @Override // defpackage.zy2
    public boolean S2() {
        return t0() == null || t0().getBoolean("draggable", true);
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        ViewPager2 viewPager2 = new ViewPager2(F());
        this.r0 = viewPager2;
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return this.r0;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        pe3Var.r(mb2.u, dc2.W5, new View.OnClickListener() { // from class: gf2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.f0().K().c1();
            }
        });
        TabLayout tabLayout = new TabLayout(F());
        this.t0 = tabLayout;
        tabLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        this.t0.setIndicatorColor(0);
        this.t0.setTextColor(s20.c(F(), e00.b(F(), fb2.r)));
        this.t0.setTextSize(xd3.x(F()));
        this.t0.setAllCaps(false);
        this.t0.s(od3.i(), 0);
        pe3Var.setOnClickListener(new a());
        pe3Var.c(this.t0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c e3() {
        for (Fragment fragment : u0().A0()) {
            if (fragment != 0 && fragment.j1() && (fragment instanceof c)) {
                return (c) fragment;
            }
        }
        return null;
    }

    public final int f3(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = w0;
            if (i2 >= iArr.length) {
                return -1;
            }
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
    }

    public final String g3(int i) {
        if (i == 1) {
            return U0(dc2.L0);
        }
        if (i == 2) {
            return U0(dc2.n6);
        }
        if (i != 3) {
            return null;
        }
        return U0(dc2.Zb);
    }

    @Override // defpackage.zy2
    public boolean l() {
        c cVarE3 = e3();
        return cVarE3 == null || cVarE3.l();
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        Window window = f0().getWindow();
        if (window == null) {
            this.v0 = 0;
        } else {
            this.v0 = window.getAttributes().softInputMode;
            window.setSoftInputMode(48);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = (wf2) new k(this, sg1.n()).a(wf2.class);
    }

    @Override // androidx.fragment.app.Fragment
    public void y1() {
        f0().K().y1("result", oi3.b(this.u0.F()));
        super.y1();
    }
}
