package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import java.util.ArrayList;
import java.util.List;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class z72 extends ag2 {
    public r82 u0;
    public st1 v0;

    public static /* synthetic */ void c3(z72 z72Var, View view, int i, u73 u73Var) {
        z72Var.getClass();
        u73Var.k(!u73Var.j());
        u73Var.i(z72Var.d3(u73Var.j()));
        z72Var.v0.m(i);
        z72Var.g3(u73Var.j());
    }

    public static List e3(Context context) {
        ex2 ex2Var = new ex2(context, z72.class, dc2.Qc, dc2.hd, dc2.Ga);
        ex2Var.b(1, dc2.Ga, new String[0]);
        return ex2Var.f();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = sg1.j();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        ArrayList arrayList = new ArrayList();
        boolean zF3 = f3();
        arrayList.add(new u73(1, U0(dc2.Ga), d3(zF3), zF3));
        this.v0 = new st1(arrayList);
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: y72
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                z72.c3(this.a, view2, i, (u73) obj);
            }
        });
        this.v0.L(u73.class, w73Var);
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.Ga));
    }

    public final String d3(boolean z) {
        return U0(z ? dc2.T : dc2.Ha);
    }

    public final boolean f3() {
        return !this.u0.f2().h();
    }

    public final void g3(boolean z) {
        so3 so3VarF2 = this.u0.f2();
        so3VarF2.F(!z);
        this.u0.T1(so3VarF2);
    }
}
