package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xc3 extends ag2 {
    public yc3 u0;
    public st1 v0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a extends k82 {
        public a(List list, List list2) {
            super(list, list2);
        }

        @Override // defpackage.k82, androidx.recyclerview.widget.e.b
        public boolean a(int i, int i2) {
            Object obj = this.a.get(i);
            if (obj.getClass() != this.b.get(i2).getClass()) {
                return false;
            }
            if (obj instanceof mc3) {
                return true;
            }
            return super.a(i, i2);
        }

        @Override // defpackage.k82, androidx.recyclerview.widget.e.b
        public boolean b(int i, int i2) {
            Object obj = this.a.get(i);
            if (obj.getClass() != this.b.get(i2).getClass()) {
                return false;
            }
            if (obj instanceof mc3) {
                return true;
            }
            return super.b(i, i2);
        }
    }

    public static /* synthetic */ void f3(xc3 xc3Var, View view, com.tuyafeng.support.dialog.a.d dVar) {
        xc3Var.getClass();
        if (e00.e(dVar.c, 1)) {
            return;
        }
        xc3Var.o3(q03.f(dVar.c[0]), xc3Var.u0.m(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j3() {
        com.tuyafeng.support.dialog.a.m(F()).l0(U0(dc2.p)).O(dc2.te).j("", "www.example.com", 1).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: wc3
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                xc3.f3(this.a, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l3(String str) {
        Integer num = (Integer) this.u0.n().get(str);
        if (num == null) {
            return;
        }
        o3(str, num.intValue(), true);
    }

    public static List m3(Context context) {
        ex2 ex2Var = new ex2(context, xc3.class, dc2.Qc, dc2.hd, dc2.pd);
        ex2Var.b(1, dc2.pd, "字体大小", "字号", "font size");
        ex2Var.b(2, dc2.p, new String[0]);
        return ex2Var.f();
    }

    private void n3() {
        this.u0.o().g(Y0(), new fx1() { // from class: tc3
            @Override // defpackage.fx1
            public final void a(Object obj) {
                xc3 xc3Var = this.a;
                xc3Var.p3(xc3Var.k3(xc3Var.u0.m(), (Map) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p3(List list) {
        e.C0016e c0016eB = e.b(new a(this.v0.H(), list));
        this.v0.M(list);
        c0016eB.c(this.v0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.v0 = new st1(Collections.EMPTY_LIST);
        oc3 oc3Var = new oc3();
        oc3Var.x(new oc3.b() { // from class: qc3
            @Override // oc3.b
            public final void a(int i) {
                this.a.u0.r(i);
            }
        });
        this.v0.L(mc3.class, oc3Var);
        this.v0.L(jc3.class, new lc3(new gz1() { // from class: rc3
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.j3();
            }
        }));
        this.v0.L(l82.class, new m82());
        this.v0.L(m13.class, new o13(new a03() { // from class: sc3
            @Override // defpackage.a03
            public final void a(Object obj) {
                this.a.l3((String) obj);
            }
        }));
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        n3();
        this.u0.p();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.pd);
    }

    public final List k3(int i, Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new mc3(1, U0(dc2.pd), "%d%%", m6.a(), i, 50, 200, 5, 100));
        arrayList.add(new jc3(2, mb2.l, U0(dc2.p)));
        if (!map.isEmpty()) {
            arrayList.add(new l82(U0(dc2.z4)));
            ArrayList arrayList2 = new ArrayList(map.keySet());
            Collections.sort(arrayList2, new f03());
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                String str = (String) obj;
                arrayList.add(new m13(str, String.format(Locale.ROOT, "%d%%", map.get(str))));
            }
        }
        return arrayList;
    }

    public final void o3(final String str, int i, boolean z) {
        com.tuyafeng.support.dialog.a aVarB = r23.b(F(), this.u0.m(), i, new m20() { // from class: uc3
            @Override // defpackage.m20
            public final void accept(Object obj) {
                this.a.u0.l(str, ((Integer) obj).intValue());
            }
        });
        if (z) {
            aVarB.Z(dc2.d3, new View.OnClickListener() { // from class: vc3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.u0.q(str);
                }
            });
        }
        aVarB.m0();
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = (yc3) new k(this, sg1.n()).a(yc3.class);
    }
}
