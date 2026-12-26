package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.k;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class d93 extends ob {
    public ViewPager2 E0;
    public e93 F0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends FragmentStateAdapter {
        public a(FragmentManager fragmentManager, Lifecycle lifecycle) {
            super(fragmentManager, lifecycle);
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment J(int i) {
            if (i != 0) {
                return i != 1 ? new Fragment() : new v83();
            }
            return new a93();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int g() {
            return 2;
        }
    }

    public static /* synthetic */ void i3(d93 d93Var, ao3 ao3Var) {
        if (ao3Var != null) {
            d93Var.getClass();
            Bundle bundleB = bo3.b(ao3Var);
            if (bundleB != null) {
                d93Var.f0().K().y1("syncingDialogResult", bundleB);
            }
        }
        d93Var.T2();
    }

    public static d93 j3(ao3 ao3Var) {
        d93 d93Var = new d93();
        d93Var.D2(bo3.b(ao3Var));
        return d93Var;
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        mj0.h(this);
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.F0.v(bo3.a(t0()));
        this.E0.setUserInputEnabled(false);
        this.E0.setAdapter(new a(u0(), e0()));
        this.F0.o().g(this, new fx1() { // from class: b93
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.E0.j(((Integer) obj).intValue(), true);
            }
        });
        this.F0.q().g(this, new fx1() { // from class: c93
            @Override // defpackage.fx1
            public final void a(Object obj) {
                d93.i3(this.a, (ao3) obj);
            }
        });
    }

    @Override // defpackage.ob, defpackage.gj0, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.F0 = (e93) new k(this).a(e93.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewPager2 viewPager2 = new ViewPager2(F());
        this.E0 = viewPager2;
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return this.E0;
    }
}
