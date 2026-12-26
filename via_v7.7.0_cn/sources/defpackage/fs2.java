package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class fs2 extends ag2 {
    public st1 u0;
    public final List v0 = new ArrayList();
    public int w0 = -999;
    public r82 x0;
    public lk y0;
    public Map z0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends fz2 {
        public a() {
        }

        @Override // defpackage.fz2
        public View v(ViewGroup viewGroup) {
            xx xxVar = new xx(viewGroup.getContext());
            xxVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            return xxVar;
        }

        @Override // defpackage.fz2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public void s(mz2 mz2Var, rw2 rw2Var, int i) {
            boolean z = false;
            mz2Var.U(xx.m, rw2Var.d() == fs2.this.w0);
            mz2Var.Y(xx.c, rw2Var.g());
            String str = fs2.this.z0 == null ? "" : (String) fs2.this.z0.get(Integer.valueOf(rw2Var.d()));
            int i2 = xx.e;
            mz2Var.Y(i2, str);
            if (str != null && !str.isEmpty()) {
                z = true;
            }
            mz2Var.Z(i2, z);
        }
    }

    public static /* synthetic */ void c3(fs2 fs2Var, int i, int i2, View view, int i3, long j) {
        if (i3 == 0) {
            fs2Var.l3(i);
            return;
        }
        if (i == fs2Var.w0) {
            int iA = hs2.a();
            int size = fs2Var.v0.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                if (i5 != i2 && ((rw2) fs2Var.v0.get(i5)).d() == iA) {
                    i4 = i5;
                    break;
                }
            }
            fs2Var.o3((rw2) fs2Var.v0.get(i4));
        }
        fs2Var.y0.v().a(i);
        ns2.g(fs2Var.x0, i, "");
        fs2Var.v0.remove(i2);
        fs2Var.n3();
    }

    public static /* synthetic */ boolean d3(final fs2 fs2Var, View view, final int i, rw2 rw2Var) {
        fs2Var.getClass();
        final int iD = rw2Var.d();
        if (iD <= 0) {
            fs2Var.l3(iD);
            return true;
        }
        com.tuyafeng.support.dialog.a.m(fs2Var.F()).I(Arrays.asList(new ds1(0, fs2Var.U0(dc2.c4), mb2.W), new ds1(1, fs2Var.U0(dc2.d3), mb2.N, true)), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: cs2
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                fs2.c3(this.a, iD, i, view2, i2, j);
            }
        }).p0(view);
        return true;
    }

    public static /* synthetic */ void e3(fs2 fs2Var, View view, int i, rw2 rw2Var) {
        int iM3 = fs2Var.m3(fs2Var.w0);
        if (iM3 == i) {
            return;
        }
        fs2Var.o3(rw2Var);
        if (iM3 >= 0) {
            fs2Var.u0.m(iM3);
        }
        fs2Var.u0.m(i);
    }

    public static /* synthetic */ void f3(fs2 fs2Var, String str, Bundle bundle) {
        fs2Var.getClass();
        int i = bundle.getInt("engine_result");
        if (i > 0) {
            fs2Var.p3(i);
        } else {
            fs2Var.n3();
        }
    }

    public static /* synthetic */ void i3(fs2 fs2Var, int i, int i2, rw2 rw2Var) {
        List list = fs2Var.v0;
        if (i < 0) {
            int size = list.size();
            fs2Var.v0.add(rw2Var);
            fs2Var.n3();
            fs2Var.t0.y1(size);
            return;
        }
        list.set(i, rw2Var);
        fs2Var.n3();
        if (fs2Var.w0 == i2) {
            fs2Var.o3(rw2Var);
        }
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = new st1(this.v0);
        a aVar = new a();
        aVar.q(new gz1() { // from class: zr2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                fs2.e3(this.a, view2, i, (rw2) obj);
            }
        });
        aVar.r(new hz1() { // from class: as2
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return fs2.d3(this.a, view2, i, (rw2) obj);
            }
        });
        this.u0.L(rw2.class, aVar);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.t0.setAdapter(this.u0);
        this.x0 = sg1.j();
        this.y0 = sg1.f();
        this.w0 = this.x0.C1();
        this.v0.clear();
        this.v0.addAll(hs2.e(F()));
        n3();
        I0().z1("engine_result", Y0(), new v51() { // from class: bs2
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle2) {
                fs2.f3(this.a, str, bundle2);
            }
        });
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.pc);
        pe3Var.d(dc2.x8, mb2.l, new View.OnClickListener() { // from class: yr2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.l3(0);
            }
        });
    }

    public final void l3(int i) {
        FragmentUtils.k(this, ju0.class, ju0.l3(i, this.v0), null);
    }

    public final int m3(int i) {
        int size = this.v0.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((rw2) this.v0.get(i2)).d() == i) {
                return i2;
            }
        }
        return -1;
    }

    public final void n3() {
        ArrayList arrayList = new ArrayList(this.v0.size());
        Iterator it = this.v0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((rw2) it.next()).d()));
        }
        this.z0 = ns2.f(this.x0, arrayList);
        this.u0.l();
    }

    public final void o3(rw2 rw2Var) {
        int iD = rw2Var.d();
        this.w0 = iD;
        if (hs2.g(iD)) {
            this.x0.g1(rw2Var.a());
        }
        this.x0.r(this.w0);
    }

    public final void p3(final int i) {
        if (this.u0 == null) {
            return;
        }
        final int iM3 = m3(i);
        ((as1) pr1.i(new Callable() { // from class: ds2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.y0.v().d(i);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: es2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                fs2.i3(this.c, iM3, i, (rw2) obj);
            }
        }, new qx2());
    }
}
