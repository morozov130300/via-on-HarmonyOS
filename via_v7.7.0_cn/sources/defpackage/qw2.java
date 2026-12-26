package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qw2 extends nb {
    public u90 u0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements com.tuyafeng.support.dialog.a.c {
        public a() {
        }

        @Override // com.tuyafeng.support.dialog.a.c
        public void a(View view, com.tuyafeng.support.dialog.a.d dVar) {
            qw2.this.o0.q();
        }
    }

    public static /* synthetic */ void X2(qw2 qw2Var, View view, com.tuyafeng.support.dialog.a.d dVar) {
        if (if3.d(if3.m(qw2Var.F()))) {
            ab2.p(qw2Var.F(), dc2.U2, mb2.N);
            qw2Var.o0.j();
            qw2Var.o0.p();
        }
    }

    public static /* synthetic */ void Y2(qw2 qw2Var, FragmentManager fragmentManager, String str, Bundle bundle) {
        qw2Var.getClass();
        String string = bundle.getString("text", null);
        if (string != null) {
            qw2Var.p0.S1(string);
            xh3.e().l(true);
            qw2Var.o0.p();
        }
        fragmentManager.x("edit_text_result");
    }

    public static List Z2(Context context) {
        Bundle bundle = new Bundle();
        bundle.putInt("settings_search_section", ub2.P0);
        ex2 ex2Var = new ex2(context, za0.class, bundle, dc2.Uc, dc2.Oc);
        ex2Var.c("custom.settings.5", 5, dc2.uc, new String[0]);
        ex2Var.c("custom.settings.3", 3, dc2.jc, new String[0]);
        ex2Var.c("custom.settings.1", 1, dc2.vc, new String[0]);
        ex2Var.c("custom.settings.0", 0, dc2.M2, new String[0]);
        ex2Var.c("custom.settings.2", 2, dc2.g5, new String[0]);
        ex2Var.c("custom.settings.4", 4, dc2.vb, new String[0]);
        return ex2Var.f();
    }

    @Override // defpackage.nb
    public List R2() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cb0.g(5).e(U0(dc2.uc), U0(dc2.r6)).c(U0(dc2.uc), U0(dc2.u)).b(s20.e(F(), mb2.b2)).d(this.u0.d()).a());
        arrayList.add(cb0.g(3).e(U0(dc2.jc), U0(dc2.kc)).c(U0(dc2.jc), U0(dc2.af)).b(s20.e(F(), mb2.y)).d(this.u0.c()).a());
        arrayList.add(cb0.g(1).e(U0(dc2.vc), U0(dc2.i6)).c(U0(dc2.vc), U0(dc2.Yc)).b(s20.e(F(), mb2.k0)).d(this.u0.e()).a());
        arrayList.add(cb0.f(0).d(U0(dc2.M2)).c("").b(s20.e(F(), mb2.l)).a());
        arrayList.add(cb0.f(2).d(U0(dc2.g5)).c("").b(s20.e(F(), mb2.N)).a());
        arrayList.add(cb0.f(4).d(U0(dc2.vb)).c("").b(s20.e(F(), mb2.C1)).a());
        return arrayList;
    }

    @Override // defpackage.nb
    public void S2(cb0 cb0Var, int i) {
        super.S2(cb0Var, i);
        int iB = cb0Var.b();
        if (iB == 0) {
            a3();
            return;
        }
        if (iB == 1) {
            this.u0.i(((t73) cb0Var).h());
            this.o0.s(this.u0);
            return;
        }
        if (iB == 2) {
            ab2.g(F(), dc2.s1, dc2.t1, new com.tuyafeng.support.dialog.a.c() { // from class: ow2
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    qw2.X2(this.a, view, dVar);
                }
            });
            return;
        }
        if (iB == 3) {
            this.u0.f(((t73) cb0Var).h());
            this.o0.s(this.u0);
        } else if (iB == 4) {
            ab2.g(F(), dc2.zb, dc2.b2, new a());
        } else {
            if (iB != 5) {
                return;
            }
            this.u0.h(((t73) cb0Var).h());
            xh3.e().m(true);
            this.o0.s(this.u0);
        }
    }

    public final void a3() {
        final FragmentManager fragmentManagerI0 = H0() == null ? I0() : H0().I0();
        fragmentManagerI0.z1("edit_text_result", this, new v51() { // from class: pw2
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                qw2.Y2(this.a, fragmentManagerI0, str, bundle);
            }
        });
        FragmentUtils.j(H0(), vu0.class, vu0.c3(U0(dc2.M2), this.p0.Z(), U0(dc2.M2), true));
    }

    @Override // defpackage.nb, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = this.o0.l();
    }
}
