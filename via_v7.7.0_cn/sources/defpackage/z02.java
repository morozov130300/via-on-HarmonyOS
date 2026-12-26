package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mark.via.settings.helper.FabPreferenceViewDelegate;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class z02 extends ag2 {
    public static final int[] x0 = {7, 9, 11, 10, 8};
    public final r82 u0 = sg1.j();
    public int v0 = -1;
    public boolean w0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements e12.a {
        public a() {
        }

        @Override // e12.a
        public void a(int i) {
            z02.this.n3(i);
        }

        @Override // e12.a
        public void b(int i) {
            z02.this.o3(i);
        }
    }

    public static /* synthetic */ void c3(z02 z02Var, int i, int i2) {
        z02Var.getClass();
        z02Var.o3(x0[i]);
    }

    public static /* synthetic */ void f3(z02 z02Var, st1 st1Var, View view, int i, u73 u73Var) {
        z02Var.getClass();
        int iD = u73Var.d();
        if (iD == 1) {
            u73Var.k(!u73Var.j());
            z02Var.u0.K1(u73Var.j());
            st1Var.m(i);
        } else if (iD == 2) {
            u73Var.k(!u73Var.j());
            z02Var.u0.H0(u73Var.j());
            st1Var.m(i);
        }
    }

    public static /* synthetic */ void g3(z02 z02Var, View view, int i, jc3 jc3Var) {
        z02Var.getClass();
        if (jc3Var.d() == 3) {
            FragmentUtils.i(z02Var, xy2.class);
        } else if (jc3Var.d() == 4) {
            FragmentUtils.i(z02Var, km3.class);
        }
    }

    public static /* synthetic */ void h3(z02 z02Var, st1 st1Var, String str, Bundle bundle) {
        if (z02Var.v0 != -1 && bundle.containsKey("id")) {
            z02Var.m3(z02Var.v0, bundle.getInt("id"));
            if (z02Var.v0 >= 7) {
                st1Var.m(st1Var.H().indexOf(FabPreferenceViewDelegate.Item.INSTANCE));
            }
        }
        z02Var.v0 = -1;
    }

    public static List l3(Context context) {
        ex2 ex2Var = new ex2(context, z02.class, dc2.Qc, dc2.Rc);
        ex2Var.b(1, dc2.j0, new String[0]);
        ex2Var.b(2, dc2.fg, "音量键", "翻页", "滚动", "volume keys");
        ex2Var.b(4, dc2.Uf, new String[0]);
        ex2Var.b(3, dc2.w7, new String[0]);
        ex2Var.b(-10001, dc2.Ee, new String[0]);
        ex2Var.b(-10002, dc2.a5, "悬浮球", "悬浮按钮", "floating button");
        return ex2Var.f();
    }

    @Override // androidx.fragment.app.Fragment
    public void P1(Bundle bundle) {
        super.P1(bundle);
        bundle.putInt("pending_operation", this.v0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        final st1 st1Var = new st1(Collections.EMPTY_LIST);
        I0().z1(wu2.y0, Y0(), new v51() { // from class: t02
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle2) {
                z02.h3(this.a, st1Var, str, bundle2);
            }
        });
        st1Var.L(u73.class, new w73(new gz1() { // from class: u02
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                z02.f3(this.a, st1Var, view2, i, (u73) obj);
            }
        }));
        st1Var.L(jc3.class, new lc3(new gz1() { // from class: v02
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                z02.g3(this.a, view2, i, (jc3) obj);
            }
        }));
        st1Var.L(String.class, new e12(new a()));
        st1Var.L(FabPreferenceViewDelegate.Item.class, new FabPreferenceViewDelegate(new ny0.a() { // from class: w02
            @Override // ny0.a
            public final void a(int i, int i2) {
                z02.c3(this.a, i, i2);
            }
        }));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new u73(1, U0(dc2.j0), this.u0.o2()));
        arrayList.add(new u73(2, U0(dc2.fg), this.u0.q2()));
        arrayList.add(new jc3(4, U0(dc2.Uf)));
        arrayList.add(new jc3(3, U0(dc2.w7)));
        arrayList.add("");
        arrayList.add(FabPreferenceViewDelegate.Item.INSTANCE);
        st1Var.M(arrayList);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(null);
        y33 y33Var = new y33(0);
        y33Var.l(sn3.f(F(), 48.0f));
        this.t0.k(y33Var);
        this.t0.setAdapter(st1Var);
        SettingsSearchLocator.b(this, this.t0);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.Rc);
    }

    public final int k3(int i) {
        switch (i) {
            case 0:
                return this.u0.g0();
            case 1:
                return this.u0.V1();
            case 2:
                return this.u0.z();
            case 3:
                return this.u0.d0();
            case 4:
                return this.u0.o1();
            case 5:
                return this.u0.Z1();
            case 6:
                return this.u0.e1();
            case 7:
                return this.u0.q0();
            case 8:
                return this.u0.Y0();
            case 9:
                return this.u0.b2();
            case 10:
                return this.u0.r2();
            case 11:
                return this.u0.n1();
            default:
                wu.a("Unknown operation target: ", i);
                return 0;
        }
    }

    public final void m3(int i, int i2) {
        switch (i) {
            case 0:
                this.u0.H1(i2);
                break;
            case 1:
                this.u0.t(i2);
                break;
            case 2:
                this.u0.e2(i2);
                break;
            case 3:
                this.u0.C0(i2);
                break;
            case 4:
                this.u0.x0(i2);
                break;
            case 5:
                this.u0.b0(i2);
                break;
            case 6:
                this.u0.F0(i2);
                break;
            case 7:
                this.u0.n0(i2);
                break;
            case 8:
                this.u0.m1(i2);
                break;
            case 9:
                this.u0.W1(i2);
                break;
            case 10:
                this.u0.m2(i2);
                break;
            case 11:
                this.u0.I2(i2);
                break;
            default:
                wu.a("Unknown operation target: ", i);
                break;
        }
    }

    public final void n3(final int i) {
        int iK3 = k3(i);
        new q61.b(f0()).k(a12.b(F(), iK3)).i(a12.a(F(), iK3)).c(dc2.l8, new View.OnClickListener() { // from class: x02
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.o3(i);
            }
        }).a().q();
    }

    public final void o3(int i) {
        if (this.w0 || FragmentUtils.e(this)) {
            return;
        }
        this.w0 = true;
        this.v0 = i;
        FragmentUtils.j(this, wu2.class, wu2.f3(k3(i), true));
        this.t0.post(new Runnable() { // from class: y02
            @Override // java.lang.Runnable
            public final void run() {
                this.c.w0 = false;
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        if (bundle != null) {
            this.v0 = bundle.getInt("pending_operation", -1);
        }
    }
}
