package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class c30 extends ag2 {
    public r82 u0;
    public st1 v0;

    public static /* synthetic */ void c3(c30 c30Var, View view, int i, u73 u73Var) {
        c30Var.getClass();
        int iD = u73Var.d();
        if (iD == 1) {
            c30Var.i3(!u73Var.j());
            c30Var.h3();
        } else {
            if (iD != 2) {
                return;
            }
            u73Var.k(!u73Var.j());
            c30Var.v0.m(i);
            c30Var.j3(u73Var.j());
        }
    }

    public static List e3(Context context) {
        ex2 ex2Var = new ex2(context, c30.class, dc2.Qc, dc2.hd, dc2.p2);
        ex2Var.b(1, dc2.p2, new String[0]);
        ex2Var.b(2, dc2.x0, new String[0]);
        return ex2Var.f();
    }

    private void h3() {
        ArrayList arrayList = new ArrayList();
        boolean zF3 = f3();
        arrayList.add(new u73(1, U0(dc2.p2), d3(zF3), zF3));
        arrayList.add(new u73(2, U0(dc2.x0), (String) null, g3(), !zF3));
        e.C0016e c0016eB = e.b(new k82(this.v0.H(), arrayList));
        this.v0.M(arrayList);
        c0016eB.c(this.v0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = sg1.j();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.v0 = new st1(Collections.EMPTY_LIST);
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: b30
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                c30.c3(this.a, view2, i, (u73) obj);
            }
        });
        this.v0.L(u73.class, w73Var);
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        h3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.p2));
    }

    public final String d3(boolean z) {
        return U0(z ? dc2.q2 : dc2.B0);
    }

    public final boolean f3() {
        return this.u0.f2().j();
    }

    public final boolean g3() {
        return !this.u0.f2().z();
    }

    public final void i3(boolean z) {
        so3 so3VarF2 = this.u0.f2();
        so3VarF2.I(z);
        this.u0.T1(so3VarF2);
        xh3.e().o(true);
    }

    public final void j3(boolean z) {
        so3 so3VarF2 = this.u0.f2();
        so3VarF2.a0(!z);
        this.u0.T1(so3VarF2);
        xh3.e().o(true);
    }
}
