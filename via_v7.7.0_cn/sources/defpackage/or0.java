package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import mark.via.browser.ImageSearchEngine;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class or0 extends ag2 {
    public r82 u0;
    public st1 v0;
    public List w0;
    public List x0;

    public static /* synthetic */ void c3(final or0 or0Var, View view) {
        or0Var.getClass();
        mj0.g(view.getContext(), or0Var.U0(dc2.wb), dc2.vb, new Runnable() { // from class: nr0
            @Override // java.lang.Runnable
            public final void run() {
                or0.d3(this.c);
            }
        }).r0(view);
    }

    public static /* synthetic */ void d3(or0 or0Var) {
        or0Var.u0.M1(null);
        or0Var.g3();
    }

    public static /* synthetic */ void e3(or0 or0Var, View view, int i, u73 u73Var) {
        or0Var.getClass();
        int iD = u73Var.d();
        boolean zJ = u73Var.j();
        List list = or0Var.x0;
        if (zJ) {
            list.add(Integer.valueOf(iD));
        } else {
            list.remove(Integer.valueOf(iD));
        }
        u73Var.k(!u73Var.j());
        or0Var.v0.m(i);
        or0Var.u0.M1(y6.d(or0Var.x0));
    }

    public static List f3(Context context) {
        ex2 ex2Var = new ex2(context, or0.class, dc2.Qc, dc2.S2);
        ex2Var.b(0, dc2.k9, new String[0]);
        ex2Var.b(1, dc2.l9, new String[0]);
        ex2Var.b(2, dc2.ag, new String[0]);
        ex2Var.b(6, dc2.Ub, new String[0]);
        ex2Var.b(38, dc2.R3, new String[0]);
        ex2Var.b(39, dc2.x2, new String[0]);
        ex2Var.b(33, dc2.Wc, new String[0]);
        ex2Var.b(7, dc2.oc, new String[0]);
        ex2Var.b(8, dc2.Aa, new String[0]);
        ex2Var.b(22, dc2.S9, new String[0]);
        ex2Var.b(23, dc2.P7, new String[0]);
        ex2Var.b(29, dc2.A2, new String[0]);
        ex2Var.b(35, dc2.Ic, new String[0]);
        ex2Var.b(34, dc2.ac, "扫码");
        ex2Var.b(3, dc2.z2, new String[0]);
        ex2Var.b(31, dc2.Vc, new String[0]);
        return ex2Var.f();
    }

    private void g3() {
        this.w0.clear();
        this.w0.add(new u73(0, mb2.j1, U0(dc2.k9), true));
        this.w0.add(new u73(1, mb2.k1, U0(dc2.l9), true));
        this.w0.add(new u73(2, mb2.h0, U0(dc2.ag), true));
        this.w0.add(new u73(6, mb2.J1, U0(dc2.Ub), true));
        this.w0.add(new u73(38, mb2.R, U0(dc2.R3), true));
        this.w0.add(new u73(39, mb2.I, U0(dc2.x2), true));
        this.w0.add(new u73(33, mb2.V1, U0(dc2.Wc), true));
        this.w0.add(new u73(7, mb2.O1, U0(dc2.oc), true));
        this.w0.add(new u73(8, mb2.D0, U0(dc2.Aa), true));
        this.w0.add(new u73(22, mb2.G0, U0(dc2.S9), true));
        this.w0.add(new u73(23, mb2.k, U0(dc2.P7), true));
        this.w0.add(new u73(29, mb2.K, U0(dc2.A2), true));
        this.w0.add(new u73(35, mb2.P1, U0(dc2.Ic), true));
        this.w0.add(new u73(34, mb2.K1, U0(dc2.ac), true));
        this.w0.add(new u73(3, mb2.J, U0(dc2.z2), true));
        this.w0.add(new u73(31, mb2.U1, U0(dc2.Vc), true));
        this.w0.add(new l82(U0(dc2.oc)));
        for (ImageSearchEngine imageSearchEngine : ImageSearchEngine.available(new int[0])) {
            this.w0.add(new u73(imageSearchEngine.id, U0(imageSearchEngine.title), true));
        }
        this.x0.clear();
        for (int i : this.u0.v1()) {
            this.x0.add(Integer.valueOf(i));
        }
        for (rb rbVar : this.w0) {
            if (rbVar instanceof u73) {
                u73 u73Var = (u73) rbVar;
                u73Var.k(!this.x0.contains(Integer.valueOf(u73Var.d())));
            }
        }
        this.v0.l();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.x0 = new ArrayList();
        this.u0 = sg1.j();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.w0 = new ArrayList();
        st1 st1Var = new st1(this.w0);
        this.v0 = st1Var;
        st1Var.L(l82.class, new m82());
        this.v0.L(u73.class, new w73(new gz1() { // from class: lr0
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                or0.e3(this.a, view2, i, (u73) obj);
            }
        }));
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        g3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.S2);
        pe3Var.g(new ds1(sn3.j(), U0(dc2.vb), true), new View.OnClickListener() { // from class: mr0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                or0.c3(this.a, view);
            }
        });
    }
}
