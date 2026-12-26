package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import com.tuyafeng.support.dialog.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mf1 extends ag2 {
    public r82 u0;
    public st1 v0;
    public int w0 = 0;

    public static /* synthetic */ void c3(mf1 mf1Var, View view, int i, wx wxVar) {
        mf1Var.getClass();
        mf1Var.f3(wxVar.d());
        wxVar.k(!wxVar.j());
        mf1Var.v0.m(i);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.w0 = this.u0.z2();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        ArrayList arrayList = new ArrayList();
        arrayList.add(e3(0, dc2.Kd));
        arrayList.add(e3(1, dc2.Fd));
        arrayList.add(e3(2, dc2.Hd));
        arrayList.add(e3(3, dc2.Gd));
        arrayList.add(e3(4, dc2.Jd));
        arrayList.add(e3(5, dc2.Id));
        this.v0 = new st1(arrayList);
        yx yxVar = new yx();
        yxVar.q(new gz1() { // from class: lf1
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                mf1.c3(this.a, view2, i, (wx) obj);
            }
        });
        this.v0.L(wx.class, yxVar);
        this.t0.setAdapter(this.v0);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.w6));
        pe3Var.d(dc2.g6, mb2.A0, new View.OnClickListener() { // from class: kf1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.m(this.a.F()).k0(dc2.w6).O(dc2.Kb).d0(dc2.U8, null).m0();
            }
        });
    }

    public final wx e3(int i, int i2) {
        int i3 = 1 << i;
        return new wx(i3, U0(i2), (this.w0 & i3) != 0);
    }

    public final void f3(int i) {
        int i2;
        int i3 = this.w0;
        if ((i3 & i) == i) {
            i2 = (~i) & i3;
            this.w0 = i2;
        } else {
            i2 = i | i3;
            this.w0 = i2;
        }
        this.u0.b(i2);
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        sg1.b(context).p(this);
    }
}
