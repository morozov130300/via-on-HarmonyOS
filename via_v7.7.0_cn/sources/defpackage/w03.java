package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class w03 extends lb {
    public b s0;
    public RecyclerView t0;
    public st1 u0;
    public int v0;
    public boolean w0;
    public r82 x0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements a13.b {
        public a() {
        }

        @Override // a13.b
        public void a() {
            w03.this.e3(5);
        }

        @Override // a13.b
        public void b() {
            w03.this.e3(6);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a();

        void b();

        void c();

        void d();

        void e();

        void f();

        void g();

        void h();

        void i(boolean z);
    }

    public static /* synthetic */ void X2(w03 w03Var, int i) {
        w03Var.x0.P2(i);
        w03Var.f3();
    }

    public static /* synthetic */ void Y2(w03 w03Var, int i) {
        w03Var.x0.h1(i);
        w03Var.f3();
    }

    public static /* synthetic */ boolean Z2(w03 w03Var, View view, int i, jc3 jc3Var) {
        w03Var.getClass();
        if (8 != jc3Var.d()) {
            return false;
        }
        b bVar = w03Var.s0;
        if (bVar == null) {
            return true;
        }
        bVar.f();
        return true;
    }

    public static /* synthetic */ void a3(w03 w03Var, View view, int i, jc3 jc3Var) {
        w03Var.getClass();
        w03Var.e3(jc3Var.d());
    }

    private void d3() {
        if (d1()) {
            i3(c3());
        }
    }

    private void i3(List list) {
        e.C0016e c0016eB = e.b(new x03(this.u0.H(), list));
        this.u0.M(list);
        c0016eB.c(this.u0);
    }

    @Override // defpackage.lb, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.x0 = sg1.j();
        this.u0 = new st1(Collections.EMPTY_LIST);
        a13 a13Var = new a13();
        a13Var.z(new a());
        this.u0.L(r03.class, a13Var);
        e03 e03Var = new e03();
        e03Var.q(new gz1() { // from class: s03
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                w03.a3(this.a, view2, i, (jc3) obj);
            }
        });
        e03Var.r(new hz1() { // from class: t03
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return w03.Z2(this.a, view2, i, (jc3) obj);
            }
        });
        this.u0.L(jc3.class, e03Var);
        se2 se2Var = new se2();
        se2Var.u(new se2.b() { // from class: u03
            @Override // se2.b
            public final void a(int i) {
                w03.X2(this.a, i);
            }
        });
        this.u0.L(qe2.class, se2Var);
        ve2 ve2Var = new ve2();
        ve2Var.t(this.x0.e());
        ve2Var.u(new ve2.a() { // from class: v03
            @Override // ve2.a
            public final void a(int i) {
                w03.Y2(this.a, i);
            }
        });
        this.u0.L(te2.class, ve2Var);
        this.t0.setAdapter(this.u0);
        d3();
    }

    @Override // defpackage.lb
    public CharSequence S2() {
        return U0(dc2.ld);
    }

    @Override // defpackage.lb
    public View T2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView = new RecyclerView(F());
        this.t0 = recyclerView;
        recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        ce3.e(this.t0);
        xe xeVar = new xe(F());
        xeVar.addView(this.t0);
        return xeVar;
    }

    @Override // defpackage.lb
    public void U2() {
        sn3.H(this.t0);
    }

    public final List c3() {
        Bundle bundle = t0() == null ? new Bundle() : t0();
        String string = bundle.getString("url");
        String string2 = bundle.getString("title");
        int i = bundle.getInt("flag");
        boolean z = false;
        boolean z2 = (i & 1) != 0;
        boolean z3 = (i & 2) != 0;
        boolean zU = sj3.a.u(string);
        boolean z4 = !zU && to3.k(F(), string);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new r03(string, string2, z2));
        if (!this.w0 && this.v0 == 3) {
            z = true;
        }
        if (z) {
            arrayList.add(new te2(this.x0.U1()));
            arrayList.add(new qe2(this.x0.R1()));
        } else {
            if (z2) {
                arrayList.add(new jc3(1, U0(dc2.Yf)));
            }
            if (zU) {
                arrayList.add(new jc3(2, U0(dc2.Zf)));
            }
            arrayList.add(new jc3(3, U0(z3 ? dc2.id : dc2.hd)));
            if (sg1.j().f2().A() && !z4 && string != null && !string.isEmpty() && zU && !p13.a.b(string) && kb3.c().b().B(string)) {
                arrayList.add(new jc3(4, U0(dc2.dg)));
            }
        }
        int i2 = this.v0;
        if (i2 != 0) {
            arrayList.add(new jc3(7, U0(i2 == 3 ? dc2.m6 : dc2.bd)));
        }
        if (z) {
            arrayList.add(new jc3(8, U0(dc2.n8)));
        }
        return arrayList;
    }

    public final void e3(int i) {
        b bVar = this.s0;
        if (bVar == null) {
            return;
        }
        switch (i) {
            case 1:
                bVar.b();
                break;
            case 2:
                bVar.d();
                break;
            case 3:
                bVar.h();
                break;
            case 4:
                bVar.c();
                break;
            case 5:
                bVar.a();
                break;
            case 6:
                bVar.e();
                break;
            case 7:
                bVar.i(this.v0 != 3);
                break;
            case 8:
                this.w0 = true;
                d3();
                break;
        }
    }

    public final void f3() {
        b bVar = this.s0;
        if (bVar != null) {
            bVar.g();
        }
    }

    public void g3(b bVar) {
        this.s0 = bVar;
    }

    public void h3(int i) {
        if (this.v0 == i) {
            return;
        }
        this.v0 = i;
        d3();
    }
}
