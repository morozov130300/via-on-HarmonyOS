package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pq1 extends lb {
    public static final String u0 = "pq1";
    public a s0;
    public rq1 t0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a();

        void b();

        void c(boolean z);

        void d();

        void e();
    }

    @Override // androidx.fragment.app.Fragment
    public void A1() {
        a aVar = this.s0;
        if (aVar != null) {
            aVar.d();
            this.s0 = null;
        }
        this.t0 = null;
        super.A1();
    }

    @Override // defpackage.lb
    public CharSequence S2() {
        return U0(dc2.P7);
    }

    @Override // defpackage.lb
    public View T2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        rq1 rq1Var = new rq1(F(), new View.OnClickListener() { // from class: oq1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.Z2(view);
            }
        });
        this.t0 = rq1Var;
        rq1Var.m.setRotation((this.p0 & 80) == 80 ? 0.0f : 180.0f);
        return this.t0;
    }

    @Override // defpackage.lb
    public void U2() {
        rq1 rq1Var = this.t0;
        if (rq1Var != null) {
            sn3.G(rq1Var.m);
        }
    }

    public final void Y2() {
        int i = this.p0;
        if ((i & 48) == 48) {
            i = (i & (-49)) | 80;
        } else if ((i & 80) == 80) {
            i = (i & (-81)) | 48;
        }
        V2(i);
        nm3.c(this.t0.m).c((i & 80) == 80 ? 0.0f : 180.0f).d(240L).f();
    }

    public final void Z2(View view) {
        if (this.s0 == null) {
            return;
        }
        int id = view.getId();
        if (id == ub2.a2) {
            this.s0.e();
            return;
        }
        if (id == ub2.p2) {
            this.s0.a();
            return;
        }
        if (id == ub2.m2) {
            b3(!view.isSelected());
            return;
        }
        if (id == ub2.n2) {
            this.s0.b();
        } else if (id == ub2.T1) {
            this.s0.d();
        } else if (id == ub2.C0) {
            Y2();
        }
    }

    public void a3(a aVar) {
        this.s0 = aVar;
    }

    public final void b3(boolean z) {
        this.t0.n.setSelected(z);
        this.s0.c(z);
    }

    public void c3(String str) {
        rq1 rq1Var = this.t0;
        if (rq1Var == null) {
            return;
        }
        rq1Var.d(str);
        if (this.t0.n.isSelected()) {
            b3(false);
        }
    }
}
