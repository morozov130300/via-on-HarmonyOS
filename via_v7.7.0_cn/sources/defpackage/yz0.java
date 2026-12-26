package defpackage;

import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.ScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.k;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yz0 extends ob {
    public final ViewTreeObserver.OnGlobalLayoutListener E0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: xz0
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            this.c.n3();
        }
    };
    public final ViewTreeObserver.OnPreDrawListener F0 = new a();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!yz0.this.n3()) {
                return false;
            }
            ViewTreeObserver viewTreeObserver = yz0.this.y2().getViewTreeObserver();
            viewTreeObserver.removeOnPreDrawListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(yz0.this.E0);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends FragmentStateAdapter {
        public b(Fragment fragment) {
            super(fragment);
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment J(int i) {
            return i == 0 ? new sz0() : new at0();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int g() {
            return 2;
        }
    }

    public static /* synthetic */ void h3(ViewPager2 viewPager2, Integer num) {
        if (num.intValue() == 0) {
            m6.c(viewPager2);
        }
        viewPager2.j(num.intValue(), true);
    }

    public static /* synthetic */ eq3 j3(View view, eq3 eq3Var) {
        view.setPadding(0, 0, 0, eq3Var.f(eq3.m.c()).d);
        return eq3Var;
    }

    @Override // defpackage.gj0, androidx.fragment.app.Fragment
    public void A1() {
        ViewTreeObserver viewTreeObserver = y2().getViewTreeObserver();
        viewTreeObserver.removeOnPreDrawListener(this.F0);
        viewTreeObserver.removeOnGlobalLayoutListener(this.E0);
        super.A1();
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        n3();
        mj0.h(this);
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        final ViewPager2 viewPager2 = (ViewPager2) view;
        Window window = c3().getWindow();
        window.setSoftInputMode(48);
        if (Build.VERSION.SDK_INT >= 30) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.setFitInsetsTypes(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            window.setAttributes(attributes);
        } else {
            window.addFlags(256);
        }
        nm3.e0(viewPager2, new ty1() { // from class: uz0
            @Override // defpackage.ty1
            public final eq3 a(View view2, eq3 eq3Var) {
                return yz0.j3(view2, eq3Var);
            }
        });
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.setUserInputEnabled(false);
        viewPager2.getViewTreeObserver().addOnPreDrawListener(this.F0);
        viewPager2.setAdapter(new b(this));
        zz0 zz0Var = (zz0) new k(this).a(zz0.class);
        zz0Var.e.g(Y0(), new fx1() { // from class: vz0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                yz0.h3(viewPager2, (Integer) obj);
            }
        });
        zz0Var.k.g(Y0(), new fx1() { // from class: wz0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.T2();
            }
        });
    }

    public final boolean n3() {
        Window window = W2() == null ? null : W2().getWindow();
        if (window == null) {
            return false;
        }
        int iV = sn3.v(F());
        int iU = sn3.u(F());
        int iMin = Math.min(Math.round(iV * 0.95f), sn3.f(F(), 600.0f));
        int iMin2 = Math.min(Math.round(iU * 0.6f), sn3.f(F(), 640.0f));
        int iMin3 = Math.min(sn3.f(F(), 360.0f), iMin2);
        int iD3 = 0;
        int measuredHeight = 0;
        for (Fragment fragment : u0().A0()) {
            if (fragment.X0() != null) {
                if (fragment instanceof sz0) {
                    iD3 = ((sz0) fragment).d3();
                } else if (fragment instanceof at0) {
                    measuredHeight = ((ScrollView) fragment.X0()).getChildAt(0).getMeasuredHeight();
                }
            }
        }
        boolean z = iD3 > 0 && measuredHeight > 0;
        int iMin4 = z ? Math.min(Math.max(Math.max(iD3, measuredHeight), iMin3), iMin2) : window.getAttributes().height;
        if (iMin4 > 0) {
            iMin2 = iMin4;
        }
        if (window.getAttributes().width == iMin && window.getAttributes().height == iMin2) {
            return z && !window.getDecorView().isLayoutRequested();
        }
        window.setLayout(iMin, iMin2);
        return false;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        n3();
    }

    @Override // defpackage.gj0, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        I0().y1("favoriteChanged", new Bundle());
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return new ViewPager2(F());
    }
}
