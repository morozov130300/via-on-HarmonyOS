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
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xo2 extends ob {
    public bp2 E0;
    public ViewPager2 F0;
    public b G0;
    public a H0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(String str, String str2);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b extends FragmentStateAdapter {
        public b(FragmentManager fragmentManager, Lifecycle lifecycle) {
            super(fragmentManager, lifecycle);
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment J(int i) {
            if (i == 0) {
                return new so2();
            }
            return i == 1 ? new jm2() : new Fragment();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int g() {
            return 2;
        }
    }

    public static /* synthetic */ void j3(final xo2 xo2Var, jc3 jc3Var) {
        xo2Var.getClass();
        int iD = jc3Var.d();
        if (iD == -1) {
            String strS = xo2Var.E0.s();
            String strA = jc3Var.a();
            if (xo2Var.H0 == null || strS == null || strA == null) {
                return;
            }
            xo2Var.T2();
            xo2Var.H0.a(strS, strA);
            return;
        }
        if (iD == 0 || iD == 1) {
            Fragment fragmentC = FragmentUtils.c(xo2Var.f0());
            if (fragmentC != null) {
                xo2Var.T2();
                int iD2 = jc3Var.d();
                bp2 bp2Var = xo2Var.E0;
                if (iD2 == 0) {
                    FragmentUtils.j(fragmentC, ym2.class, ym2.n3(bp2Var.v()));
                    return;
                } else {
                    FragmentUtils.j(fragmentC, qn2.class, qn2.z3(bp2Var.r()));
                    return;
                }
            }
            return;
        }
        if (iD == 2) {
            xo2Var.E0.o();
            return;
        }
        if (iD != 3) {
            if (iD != 4) {
                return;
            }
            ((c03) nz2.k(new Callable() { // from class: vo2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.c.E0.p());
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(xo2Var.Y0()))).a(new l20() { // from class: wo2
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    xo2.k3(this.c, (Boolean) obj);
                }
            }, new qx2());
        } else {
            Fragment fragmentC2 = FragmentUtils.c(xo2Var.f0());
            if (fragmentC2 != null) {
                xo2Var.T2();
                FragmentUtils.j(fragmentC2, qq2.class, qq2.S3(xo2Var.E0.r()));
            }
        }
    }

    public static /* synthetic */ void k3(xo2 xo2Var, Boolean bool) {
        xo2Var.getClass();
        if (bool.booleanValue()) {
            xo2Var.T2();
            ab2.s(xo2Var.F(), xo2Var.V0(dc2.C4, xo2Var.E0.u() == null ? null : xo2Var.E0.u().g(), sj3.a.g(xo2Var.E0.v())), mb2.L1);
        }
    }

    public static xo2 l3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        xo2 xo2Var = new xo2();
        xo2Var.D2(bundle);
        return xo2Var;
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
        b bVar = new b(u0(), e0());
        this.G0 = bVar;
        this.F0.setAdapter(bVar);
        Bundle bundleT0 = t0();
        this.E0.C((bundleT0 == null || bundleT0.isEmpty()) ? null : bundleT0.getString("url"));
        this.E0.i.g(Y0(), new fx1() { // from class: to2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.F0.j(((Integer) obj).intValue(), true);
            }
        });
        this.E0.o.g(Y0(), new fx1() { // from class: uo2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                xo2.j3(this.a, (jc3) obj);
            }
        });
    }

    public void m3(a aVar) {
        this.H0 = aVar;
    }

    public void n3(String str) {
        this.E0.A(str);
    }

    @Override // defpackage.ob, defpackage.gj0, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.E0 = (bp2) new k(this).a(bp2.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewPager2 viewPager2 = new ViewPager2(F());
        this.F0 = viewPager2;
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return this.F0;
    }
}
