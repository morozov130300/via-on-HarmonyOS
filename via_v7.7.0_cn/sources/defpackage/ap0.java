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
public class ap0 extends ob {
    public np0 E0;
    public ViewPager2 F0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends FragmentStateAdapter {
        public final int[] l;

        public a(FragmentManager fragmentManager, Lifecycle lifecycle) {
            super(fragmentManager, lifecycle);
            this.l = new int[]{0, 1};
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment J(int i) {
            return this.l[i] != 0 ? new tu2() : new uo0();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int g() {
            return this.l.length;
        }
    }

    public static /* synthetic */ void h3(ap0 ap0Var, Void r6) {
        wi wiVarR = ap0Var.E0.R();
        ab2.s(ap0Var.F(), ap0Var.V0(dc2.l7, wiVarR.e()), mb2.N);
        Bundle bundle = new Bundle();
        bundle.putString("id", wiVarR.c());
        bundle.putInt("position", ap0Var.E0.J());
        ap0Var.f0().K().y1("bookmarkDialogResult2", bundle);
    }

    public static /* synthetic */ void i3(ap0 ap0Var, Void r3) {
        ab2.p(ap0Var.F(), dc2.E0, mb2.B);
        wi wiVarR = ap0Var.E0.R();
        Bundle bundle = new Bundle();
        bundle.putString("id", wiVarR.c());
        bundle.putInt("position", ap0Var.E0.J());
        ap0Var.f0().K().y1("bookmarkDialogResult2", bundle);
    }

    public static ap0 m3(String str) {
        return n3(str, -1);
    }

    public static ap0 n3(String str, int i) {
        return p3(str, null, null, i);
    }

    public static ap0 o3(String str, String str2) {
        return p3(null, str, str2, -1);
    }

    public static ap0 p3(String str, String str2, String str3, int i) {
        Bundle bundle = new Bundle();
        ap0 ap0Var = new ap0();
        if (str != null) {
            bundle.putString("id", str);
        }
        if (str3 != null) {
            bundle.putString("title", str3);
        }
        if (str2 != null) {
            bundle.putString("url", str2);
        }
        bundle.putInt("position", i);
        ap0Var.D2(bundle);
        return ap0Var;
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        mj0.h(this);
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.F0.setUserInputEnabled(false);
        this.F0.setAdapter(new a(u0(), e0()));
        this.E0.I().g(Y0(), new fx1() { // from class: vo0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.F0.j(((Integer) obj).intValue(), true);
            }
        });
        this.E0.G().g(Y0(), new fx1() { // from class: wo0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.T2();
            }
        });
        this.E0.K().g(Y0(), new fx1() { // from class: xo0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                ap0.i3(this.a, (Void) obj);
            }
        });
        this.E0.F().g(Y0(), new fx1() { // from class: yo0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                ap0.h3(this.a, (Void) obj);
            }
        });
        this.E0.H().g(Y0(), new fx1() { // from class: zo0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.q3(((Integer) obj).intValue());
            }
        });
    }

    public final void q3(int i) {
        ViewPager2 viewPager2 = this.F0;
        if (viewPager2 == null || i <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
        if (layoutParams.height == i) {
            return;
        }
        layoutParams.height = i;
        this.F0.setLayoutParams(layoutParams);
    }

    @Override // defpackage.ob, defpackage.gj0, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.E0 = (np0) new k(this, sg1.n()).a(np0.class);
        this.E0.X(t0() != null ? t0().getInt("position", 0) : 0);
        this.E0.O(t0() == null ? null : t0().getString("id"), t0() == null ? null : t0().getString("url"), t0() != null ? t0().getString("title") : null);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewPager2 viewPager2 = new ViewPager2(F());
        this.F0 = viewPager2;
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return this.F0;
    }
}
