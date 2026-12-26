package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class p23 extends ag2 {
    public r82 u0;
    public st1 v0;

    /* JADX INFO: Access modifiers changed from: private */
    public List f3() {
        String strG;
        so3 so3VarF2 = this.u0.f2();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jc3(1, U0(dc2.N)));
        arrayList.add(new l82(U0(dc2.n2)));
        arrayList.add(new jc3(14, U0(dc2.pd), String.format(Locale.ROOT, "%d%%", Integer.valueOf(this.u0.B0()))));
        List listE = tk3.e(F());
        int iH0 = this.u0.h0();
        Iterator it = listE.iterator();
        while (true) {
            if (!it.hasNext()) {
                strG = null;
                break;
            }
            rw2 rw2Var = (rw2) it.next();
            if (rw2Var.d() == iH0) {
                strG = rw2Var.g();
                break;
            }
        }
        arrayList.add(new jc3(3, U0(dc2.w), strG));
        arrayList.add(new jc3(17, U0(dc2.n3), U0(so3VarF2.l() ? dc2.V8 : dc2.S8)));
        String strH3 = h3(so3VarF2.q());
        if (so3VarF2.r()) {
            strH3 = U0(dc2.J6);
        }
        arrayList.add(new jc3(2, U0(dc2.E6), strH3));
        arrayList.add(new l82(U0(dc2.a1)));
        arrayList.add(new jc3(12, U0(dc2.y0), U0(so3VarF2.g() ? dc2.V8 : dc2.S8)));
        arrayList.add(new l82(U0(dc2.b1)));
        arrayList.add(new jc3(7, U0(dc2.c8), g3(so3VarF2.v())));
        arrayList.add(new jc3(6, U0(dc2.Q0), g3(so3VarF2.i())));
        arrayList.add(new jc3(4, U0(dc2.u1), j3(so3VarF2.e())));
        arrayList.add(new jc3(11, U0(dc2.c9), j3(so3VarF2.f())));
        arrayList.add(new jc3(13, U0(dc2.W9), so3VarF2.k() ? h3(true) : U0(dc2.ba)));
        arrayList.add(new jc3(5, U0(dc2.I7), g3(so3VarF2.u())));
        arrayList.add(new l82(U0(dc2.Oc)));
        arrayList.add(new jc3(8, U0(dc2.n7), h3(so3VarF2.t())));
        arrayList.add(new jc3(9, U0(dc2.p2), (!so3VarF2.j() || so3VarF2.z()) ? h3(so3VarF2.j()) : U0(dc2.r2)));
        arrayList.add(new jc3(10, U0(dc2.Ga), U0(so3VarF2.h() ? dc2.c0 : dc2.T)));
        arrayList.add(new jc3(16, U0(dc2.Qa), U0(so3VarF2.p() ? dc2.V8 : dc2.S8)));
        return arrayList;
    }

    public static List i3(Context context) {
        ex2 ex2Var = new ex2(context, p23.class, dc2.Qc, dc2.hd);
        ex2Var.b(1, dc2.N, new String[0]);
        ex2Var.c("mark.via.settings.site.TextSizeSettingsFragment.1", 14, dc2.pd, new String[0]);
        ex2Var.c("mark.via.settings.site.UserAgentSettingsFragment.1", 3, dc2.w, new String[0]);
        ex2Var.c("mark.via.settings.site.DesktopModeSettingsFragment.1", 17, dc2.n3, new String[0]);
        ex2Var.c("mark.via.settings.site.ImagesSettingsFragment.1", 2, dc2.E6, new String[0]);
        ex2Var.c("mark.via.blocker.AdBlockFragment.1", 12, dc2.y0, new String[0]);
        ex2Var.c("mark.via.settings.site.MicrophoneSettingsFragment.1", 7, dc2.c8, new String[0]);
        ex2Var.c("mark.via.settings.site.CameraSettingsFragment.1", 6, dc2.Q0, new String[0]);
        ex2Var.c("mark.via.settings.site.ClipboardSettingsFragment.1", 4, dc2.u1, new String[0]);
        ex2Var.c("mark.via.settings.site.OpenAppSettingsFragment.1", 11, dc2.c9, new String[0]);
        ex2Var.c("mark.via.settings.site.PageRedirectionSettingsFragment.1", 13, dc2.W9, new String[0]);
        ex2Var.c("mark.via.settings.site.LocationSettingsFragment.1", 5, dc2.I7, new String[0]);
        ex2Var.c("mark.via.settings.site.JavaScriptSettingsFragment.1", 8, dc2.n7, new String[0]);
        ex2Var.c("mark.via.settings.site.CookiesSettingsFragment.1", 9, dc2.p2, new String[0]);
        ex2Var.c("mark.via.settings.site.PopupsSettingsFragment.1", 10, dc2.Ga, new String[0]);
        ex2Var.c("mark.via.settings.site.GoBackWithoutReloadingSettingsFragment.1", 16, dc2.Qa, new String[0]);
        return ex2Var.f();
    }

    private void k3() {
        ((c03) nz2.k(new Callable() { // from class: m23
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.f3();
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: n23
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.m3((List) obj);
            }
        }, new qx2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l3(View view, int i, jc3 jc3Var) {
        switch (jc3Var.d()) {
            case 1:
                FragmentUtils.i(this, m03.class);
                break;
            case 2:
                FragmentUtils.i(this, gg1.class);
                break;
            case 3:
                FragmentUtils.i(this, qk3.class);
                break;
            case 4:
                FragmentUtils.i(this, py.class);
                break;
            case 5:
                FragmentUtils.i(this, bp1.class);
                break;
            case 6:
                FragmentUtils.i(this, ow.class);
                break;
            case 7:
                FragmentUtils.i(this, xs1.class);
                break;
            case 8:
                FragmentUtils.i(this, ti1.class);
                break;
            case 9:
                FragmentUtils.i(this, c30.class);
                break;
            case 10:
                FragmentUtils.i(this, z72.class);
                break;
            case 11:
                FragmentUtils.i(this, g02.class);
                break;
            case 12:
                FragmentUtils.i(this, s2.class);
                break;
            case 13:
                FragmentUtils.i(this, a22.class);
                break;
            case 14:
                FragmentUtils.i(this, xc3.class);
                break;
            case 16:
                FragmentUtils.i(this, ma1.class);
                break;
            case 17:
                FragmentUtils.i(this, ui0.class);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m3(List list) {
        e.C0016e c0016eB = e.b(new k82(this.v0.H(), list));
        this.v0.M(list);
        c0016eB.c(this.v0);
    }

    @Override // androidx.fragment.app.Fragment
    public void D1(boolean z) {
        super.D1(z);
        if (z) {
            return;
        }
        k3();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = sg1.j();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.v0 = new st1(Collections.EMPTY_LIST);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: o23
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.l3(view2, i, (jc3) obj);
            }
        });
        this.v0.L(jc3.class, lc3Var);
        this.v0.L(l82.class, new m82());
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        k3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.hd));
    }

    public final String g3(boolean z) {
        return U0(z ? dc2.c0 : dc2.B0);
    }

    public final String h3(boolean z) {
        return U0(z ? dc2.T : dc2.B0);
    }

    public final String j3(int i) {
        if (i == 1 || i == 2) {
            return h3(i == 1);
        }
        return i != 3 ? "" : U0(dc2.c0);
    }
}
