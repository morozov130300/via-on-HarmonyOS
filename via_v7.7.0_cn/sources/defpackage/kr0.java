package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class kr0 extends ag2 {
    public boolean A0;
    public r82 u0;
    public Context v0;
    public st1 w0;
    public List x0;
    public final List y0 = new ArrayList();
    public final List z0 = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends GridLayoutManager.c {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i) {
            return (i < 0 || i >= kr0.this.x0.size() || !(kr0.this.x0.get(i) instanceof xq)) ? 5 : 1;
        }
    }

    public static /* synthetic */ void c3(kr0 kr0Var, View view, int i, xq xqVar) {
        int iX3;
        if (kr0Var.A0 || i < 0 || sn3.z(kr0Var.t0) || xqVar.b() == 10 || (iX3 = kr0Var.x3(xqVar)) == -1) {
            return;
        }
        kr0Var.w0.p(i, iX3);
    }

    public static /* synthetic */ void d3(final kr0 kr0Var, View view) {
        kr0Var.getClass();
        mj0.g(view.getContext(), kr0Var.U0(dc2.xb), dc2.vb, new Runnable() { // from class: jr0
            @Override // java.lang.Runnable
            public final void run() {
                kr0.e3(this.c);
            }
        }).r0(view);
    }

    public static /* synthetic */ void e3(kr0 kr0Var) {
        kr0Var.u0.G2(null);
        kr0Var.u0.A2(null);
        kr0Var.t3();
    }

    public static List o3(Context context) {
        ex2 ex2Var = new ex2(context, kr0.class, dc2.Qc, dc2.T2);
        ex2Var.b(1, dc2.B8, new String[0]);
        ex2Var.b(2, dc2.L0, new String[0]);
        ex2Var.b(3, dc2.n6, new String[0]);
        ex2Var.b(4, dc2.Z3, new String[0]);
        ex2Var.b(5, dc2.V6, new String[0]);
        ex2Var.b(6, dc2.Vc, new String[0]);
        ex2Var.b(7, dc2.g, new String[0]);
        ex2Var.b(8, dc2.n3, new String[0]);
        ex2Var.b(9, dc2.He, new String[0]);
        ex2Var.b(10, dc2.Mc, new String[0]);
        ex2Var.b(11, dc2.B5, new String[0]);
        ex2Var.b(12, dc2.Rb, new String[0]);
        ex2Var.b(13, dc2.Zb, new String[0]);
        ex2Var.b(14, dc2.Je, new String[0]);
        ex2Var.b(15, dc2.eg, new String[0]);
        ex2Var.b(16, dc2.P5, new String[0]);
        ex2Var.b(17, dc2.C6, new String[0]);
        ex2Var.b(18, dc2.Bb, new String[0]);
        ex2Var.b(19, dc2.w, new String[0]);
        ex2Var.b(20, dc2.u8, new String[0]);
        ex2Var.b(23, dc2.P7, new String[0]);
        ex2Var.b(24, dc2.K9, new String[0]);
        ex2Var.b(25, dc2.ac, new String[0]);
        ex2Var.b(26, dc2.hd, new String[0]);
        ex2Var.b(27, dc2.Tc, new String[0]);
        ex2Var.b(28, dc2.y0, new String[0]);
        ex2Var.b(31, dc2.l1, new String[0]);
        ex2Var.b(29, dc2.pd, new String[0]);
        ex2Var.b(30, dc2.N9, new String[0]);
        ex2Var.b(32, dc2.Ka, new String[0]);
        ex2Var.b(33, dc2.Va, new String[0]);
        ex2Var.b(34, dc2.q, "快捷方式", "添加到主屏幕");
        ex2Var.b(35, dc2.T2, new String[0]);
        ex2Var.b(36, dc2.ab, new String[0]);
        ex2Var.b(37, dc2.s9, new String[0]);
        ex2Var.b(38, dc2.R5, new String[0]);
        ex2Var.b(39, dc2.J, new String[0]);
        ex2Var.b(40, dc2.i, new String[0]);
        ex2Var.b(41, dc2.jb, new String[0]);
        return ex2Var.f();
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        w3();
        super.J1();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = sg1.j();
        this.v0 = new ContextThemeWrapper(F(), fc2.c);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(F(), 5);
        gridLayoutManager.f3(new a());
        this.t0.setLayoutManager(gridLayoutManager);
        this.x0 = new ArrayList();
        this.w0 = new st1(this.x0);
        yq yqVar = new yq();
        yqVar.q(new gz1() { // from class: hr0
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                kr0.c3(this.a, view2, i, (xq) obj);
            }
        });
        this.w0.L(xq.class, yqVar);
        this.w0.L(dz2.class, new ez2());
        this.t0.setAdapter(this.w0);
        SettingsSearchLocator.b(this, this.t0);
        new i(new b()).m(this.t0);
        t3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.T2));
        pe3Var.g(new ds1(sn3.j(), U0(dc2.vb), true), new View.OnClickListener() { // from class: ir0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kr0.d3(this.a, view);
            }
        });
    }

    public final int j3() {
        return 0;
    }

    public final int k3(int i) {
        return i - 1;
    }

    public final void l3() {
        for (int i = 0; i < this.z0.size(); i++) {
            xq xqVar = (xq) this.z0.get(i);
            if (xqVar.b() == 10) {
                this.z0.remove(i);
                xqVar.d(true);
                this.y0.add(xqVar);
                return;
            }
        }
        for (xq xqVar2 : this.y0) {
            if (xqVar2.b() == 10) {
                xqVar2.d(true);
                return;
            }
        }
        this.y0.add(n3(10, true));
    }

    public final int m3(xq xqVar) {
        int iIndexOf = this.y0.indexOf(xqVar);
        if (iIndexOf >= 0) {
            return iIndexOf + 1;
        }
        int iIndexOf2 = this.z0.indexOf(xqVar);
        if (iIndexOf2 >= 0) {
            return this.y0.size() + 2 + iIndexOf2;
        }
        return -1;
    }

    public final xq n3(int i, boolean z) {
        oq oqVarA = vq.a(this.v0, i);
        return new xq(i, oqVarA.b(), oqVarA.d(), z);
    }

    public final int p3() {
        return this.y0.size() + 1;
    }

    public final int q3(int i) {
        return (i - p3()) - 1;
    }

    public final boolean r3(int i) {
        return i > j3() && i < p3();
    }

    public final boolean s3(int i) {
        return i > p3() && i < this.x0.size();
    }

    public final void t3() {
        this.y0.clear();
        this.z0.clear();
        Set setC = vq.c();
        for (int i : this.u0.o0()) {
            if (setC.contains(Integer.valueOf(i))) {
                setC.remove(Integer.valueOf(i));
                this.y0.add(n3(i, true));
            }
        }
        for (int i2 : this.u0.y2()) {
            if (setC.contains(Integer.valueOf(i2))) {
                setC.remove(Integer.valueOf(i2));
                this.z0.add(n3(i2, false));
            }
        }
        if (setC.size() > 0) {
            int size = setC.size();
            int[] iArr = new int[size];
            Iterator it = setC.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                iArr[i3] = ((Integer) it.next()).intValue();
                i3++;
            }
            Arrays.sort(iArr);
            for (int i4 = 0; i4 < size; i4++) {
                this.z0.add(n3(iArr[i4], false));
            }
        }
        l3();
        v3();
        this.w0.l();
    }

    public final int u3(xq xqVar, int i) {
        if (m3(xqVar) == -1 || i < 0 || i >= this.x0.size() || i == j3()) {
            return -1;
        }
        if (xqVar.b() == 10 && i >= p3()) {
            return -1;
        }
        boolean zRemove = this.y0.remove(xqVar);
        boolean z = !zRemove && this.z0.remove(xqVar);
        if (!zRemove && !z) {
            return -1;
        }
        if (i == p3()) {
            if (zRemove) {
                xqVar.d(true);
                this.y0.add(xqVar);
            } else {
                xqVar.d(false);
                this.z0.add(0, xqVar);
            }
        } else if (r3(i)) {
            xqVar.d(true);
            int iK3 = k3(i);
            List list = this.y0;
            list.add(Math.max(0, Math.min(iK3, list.size())), xqVar);
        } else if (s3(i)) {
            xqVar.d(false);
            int iQ3 = q3(i);
            List list2 = this.z0;
            list2.add(Math.max(0, Math.min(iQ3, list2.size())), xqVar);
        } else {
            xqVar.d(true);
            this.y0.add(xqVar);
        }
        v3();
        return m3(xqVar);
    }

    public final void v3() {
        this.x0.clear();
        this.x0.add(new dz2(U0(dc2.q6)));
        this.x0.addAll(this.y0);
        this.x0.add(new dz2(U0(dc2.p6)));
        this.x0.addAll(this.z0);
    }

    public final void w3() {
        he3.a("save menus", new Object[0]);
        l3();
        ArrayList arrayList = new ArrayList(this.y0.size());
        ArrayList arrayList2 = new ArrayList(this.z0.size());
        Iterator it = this.y0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((xq) it.next()).b()));
        }
        Iterator it2 = this.z0.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((xq) it2.next()).b()));
        }
        this.u0.G2(y6.d(arrayList));
        this.u0.A2(y6.d(arrayList2));
    }

    public final int x3(xq xqVar) {
        if (this.y0.remove(xqVar)) {
            xqVar.d(false);
            this.z0.add(0, xqVar);
        } else {
            if (!this.z0.remove(xqVar)) {
                return -1;
            }
            xqVar.d(true);
            this.y0.add(xqVar);
        }
        v3();
        return m3(xqVar);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends i.e {
        public b() {
        }

        @Override // androidx.recyclerview.widget.i.e
        public void A(RecyclerView.d0 d0Var, int i) {
            super.A(d0Var, i);
            kr0.this.A0 = i != 0;
        }

        @Override // androidx.recyclerview.widget.i.e
        public int k(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            int iM = d0Var.m();
            return (iM == -1 || iM >= kr0.this.x0.size() || !(kr0.this.x0.get(iM) instanceof xq)) ? i.e.t(0, 0) : i.e.t(15, 0);
        }

        @Override // androidx.recyclerview.widget.i.e
        public boolean y(RecyclerView recyclerView, RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2) {
            int iM = d0Var.m();
            int iM2 = d0Var2.m();
            if (iM == -1 || iM2 == -1 || iM == iM2 || iM >= kr0.this.x0.size() || iM2 >= kr0.this.x0.size() || !(kr0.this.x0.get(iM) instanceof xq)) {
                return false;
            }
            int iU3 = kr0.this.u3((xq) kr0.this.x0.get(iM), iM2);
            if (iU3 == -1) {
                return false;
            }
            kr0.this.w0.p(iM, iU3);
            return true;
        }

        @Override // androidx.recyclerview.widget.i.e
        public void B(RecyclerView.d0 d0Var, int i) {
        }
    }
}
