package defpackage;

import android.app.Application;
import android.content.Context;
import android.view.View;
import java.util.Objects;
import mark.via.syncing.manager.SyncingManager;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class y5 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends w {
        public final /* synthetic */ Context a;

        /* JADX INFO: renamed from: y5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class C0069a implements cm1 {
            public C0069a() {
            }

            @Override // defpackage.cm1
            public void a(View view, String str) {
                uu.S(view.getContext(), str);
            }
        }

        public a(Context context) {
            this.a = context;
        }

        @Override // defpackage.w, defpackage.wq1
        public void a(zq1.a aVar) {
            int iF = sn3.f(this.a, 1.0f);
            aVar.F(iF).E(iF).B(545292416).C(545292416);
        }

        @Override // defpackage.w, defpackage.wq1
        public void b(uq1.b bVar) {
            bVar.i(new C0069a());
        }
    }

    public static /* synthetic */ void a(r82 r82Var, on1 on1Var, jg0 jg0Var, Context context) {
        int iG1 = r82Var.G1();
        int iP0 = on1Var.p0(iG1);
        if (iP0 != iG1) {
            r82Var.P1(iP0);
        }
        jg0Var.P();
        ng0.d(r82Var.u().e(), true);
        ng0.e(false);
        ng0.f(context, true);
    }

    public Context b(Application application) {
        return application.getApplicationContext();
    }

    public ae c(Context context, r82 r82Var, rp3 rp3Var) {
        final ae aeVarM = ae.m(context, t11.o(context), t11.G(context), r82Var.z0(), rp3Var.b());
        Objects.requireNonNull(aeVarM);
        l7.b(new Runnable() { // from class: w5
            @Override // java.lang.Runnable
            public final void run() {
                aeVarM.i();
            }
        });
        return aeVarM;
    }

    public k60 d(Context context) {
        return new af0(new cn1(context));
    }

    public f41 e(Context context) {
        return new f41(t11.w(context, "font"));
    }

    public sq1 f(Context context) {
        return sq1.a(context).a(qa3.j(ua3.e(context).n(Math.max(0, sn3.l(context) - sn3.f(context, 64.0f))).m(0).l(0).o(1).i(1082163328).j(sn3.f(context, 1.0f)).k(sn3.f(context, 4.0f)).h())).a(mt1.j(la3.a())).a(new a(context)).build();
    }

    public l42 g(Context context, r82 r82Var) {
        return new ag0(new d4(context), r82Var, new mn1(context), new uj2(t11.x(context, "pass", "ignored_sites.txt")));
    }

    public r82 h(Context context) {
        return new o82(new nn1(context, "settings"), new cq1());
    }

    public ea2 i(Context context) {
        return new ea2(new fa2(t11.x(context, "proxy", "config.txt")));
    }

    public us2 j() {
        return new us2(new xn1(sg1.f(), sg1.d()), new lg2(), new cs1());
    }

    public SyncingManager k(Context context, r82 r82Var, en1 en1Var) {
        return new mark.via.syncing.manager.a(context, r82Var.s1(), r82Var.a0(), t11.x(context, "syncing", "storages.txt"), t11.x(context, "syncing", "temp"), en1Var);
    }

    public jb3 l(final Context context, final r82 r82Var) {
        final on1 on1Var = new on1(context.getApplicationContext());
        final jg0 jg0Var = new jg0(on1Var);
        l7.b(new Runnable() { // from class: x5
            @Override // java.lang.Runnable
            public final void run() {
                y5.a(r82Var, on1Var, jg0Var, context);
            }
        });
        return new jh0(jg0Var);
    }

    public rp3 m(Context context) {
        return rp3.a(vp3.b(context));
    }
}
