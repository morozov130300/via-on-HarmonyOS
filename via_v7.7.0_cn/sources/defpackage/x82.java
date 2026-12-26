package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class x82 extends ag2 {
    public final r82 u0 = sg1.j();
    public st1 v0;
    public so3 w0;

    public static List d3(Context context) {
        ex2 ex2Var = new ex2(context, x82.class, dc2.Sc);
        ex2Var.b(1, dc2.x3, "DNT");
        ex2Var.b(6, dc2.s3, new String[0]);
        ex2Var.b(4, dc2.v3, "GPC");
        return ex2Var.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e3(View view, int i, u73 u73Var) {
        int iD = u73Var.d();
        if (iD == 1) {
            u73Var.k(!u73Var.j());
            this.w0.L(u73Var.j());
            this.u0.T1(this.w0);
            xh3.e().o(true);
        } else if (iD == 4) {
            u73Var.k(!u73Var.j());
            this.w0.Z(u73Var.j());
            this.u0.T1(this.w0);
            xh3.e().o(true);
        } else if (iD == 5) {
            u73Var.k(!u73Var.j());
            this.w0.Y(u73Var.j());
            this.u0.T1(this.w0);
            xh3.e().o(true);
        } else if (iD == 6) {
            u73Var.k(!u73Var.j());
            this.w0.c0(u73Var.j());
            this.u0.T1(this.w0);
        }
        this.v0.m(i);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.w0 = this.u0.f2();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new u73(1, U0(dc2.x3), this.w0.m()));
        arrayList.add(new u73(6, U0(dc2.s3), this.w0.B()));
        arrayList.add(new u73(4, U0(dc2.v3), U0(dc2.w3), this.w0.y()));
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(null);
        st1 st1Var = new st1(arrayList);
        this.v0 = st1Var;
        st1Var.L(u73.class, new w73(new gz1() { // from class: w82
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.e3(view2, i, (u73) obj);
            }
        }));
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.Sc);
    }
}
