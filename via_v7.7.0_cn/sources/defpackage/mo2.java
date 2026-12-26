package defpackage;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mo2 {
    public final Context a;
    public final ql1 b;
    public final jb3 c = kb3.c();

    public mo2(Fragment fragment) {
        this.a = fragment.v0();
        this.b = fragment.Y0();
    }

    public static /* synthetic */ void a(mo2 mo2Var, String str, String str2, Boolean bool) {
        mo2Var.getClass();
        boolean zBooleanValue = bool.booleanValue();
        Context context = mo2Var.a;
        if (!zBooleanValue) {
            ab2.s(context, context.getString(dc2.c7, str), mb2.r2);
        } else {
            ab2.s(context, context.getString(dc2.d7, str), mb2.L1);
            mo2Var.j(str2, str);
        }
    }

    public static /* synthetic */ void b(mo2 mo2Var, f12 f12Var) {
        mo2Var.getClass();
        m22 m22Var = (m22) f12Var.c();
        if (m22Var == null) {
            ab2.p(mo2Var.a, dc2.b7, mb2.r2);
        } else {
            mo2Var.m((il2) m22Var.a, (tq2) m22Var.b);
        }
    }

    public static /* synthetic */ Boolean c(mo2 mo2Var, int i, il2 il2Var) {
        boolean zK;
        tl2 tl2VarB = mo2Var.c.b();
        if (i > 0) {
            zK = tl2VarB.k(i, il2Var);
        } else {
            zK = tl2VarB.b(il2Var) > 0;
        }
        return Boolean.valueOf(zK);
    }

    public static /* synthetic */ void e(final mo2 mo2Var, String str, final String str2, Boolean bool) {
        mo2Var.getClass();
        if (bool.booleanValue()) {
            return;
        }
        Context context = mo2Var.a;
        ab2.t(context, context.getString(dc2.a7, str), mb2.r2, dc2.Xf, new View.OnClickListener() { // from class: lo2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FragmentUtils.j(FragmentUtils.d(this.a.a), qn2.class, qn2.A3(str2, true));
            }
        });
    }

    public static /* synthetic */ void g(mo2 mo2Var, il2 il2Var, boolean z, tq2 tq2Var, View view, a.d dVar) {
        int iE;
        if (z) {
            mo2Var.getClass();
            iE = tq2Var.e();
        } else {
            iE = 0;
        }
        mo2Var.i(il2Var, iE);
    }

    public static /* synthetic */ f12 h(mo2 mo2Var, String str) {
        mo2Var.getClass();
        il2 il2VarE = il2.e(on0.c(str), str);
        return il2VarE == null ? f12.f(null) : f12.e(new m22(il2VarE, mo2Var.c.b().g(il2VarE.d(), il2VarE.c().b())));
    }

    public static a k(Context context, il2 il2Var, tq2 tq2Var) {
        String string;
        if (il2Var == null) {
            ab2.p(context, dc2.fc, mb2.r2);
            return null;
        }
        String strI = tq2Var != null ? tq2Var.i() : null;
        String strI2 = il2Var.c().i();
        if (strI2 == null) {
            strI2 = strI != null ? strI : "0.1";
        }
        a aVarM = a.m(context);
        if (tq2Var == null) {
            aVarM.k0(dc2.Z6);
            aVarM.P(context.getString(dc2.Z1, il2Var.c().g(), strI2));
        } else {
            boolean zEquals = strI2.equals(strI);
            aVarM.k0(!zEquals ? dc2.wf : dc2.fb);
            if (zEquals) {
                string = context.getString(dc2.d2, il2Var.c().g(), strI2);
            } else {
                int i = dc2.k2;
                String strG = il2Var.c().g();
                if (strI == null) {
                    strI = "0.1";
                }
                string = context.getString(i, strG, strI, strI2);
            }
            aVarM.P(string);
        }
        if (tq2Var != null) {
            il2Var.f(tq2Var.j());
        }
        return aVarM;
    }

    public final void i(final il2 il2Var, final int i) {
        final String strD = il2Var.d();
        final String strG = il2Var.c().g();
        ((c03) nz2.k(new Callable() { // from class: ho2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return mo2.c(this.c, i, il2Var);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(this.b))).a(new l20() { // from class: io2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                mo2.a(this.c, strG, strD, (Boolean) obj);
            }
        }, new c73());
    }

    public final void j(final String str, final String str2) {
        if (f53.f(str)) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: jo2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.c.c.b().J(str));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(this.b))).a(new l20() { // from class: ko2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                mo2.e(this.c, str2, str, (Boolean) obj);
            }
        }, new qx2());
    }

    public void l(final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        Context context = this.a;
        ab2.s(context, context.getString(dc2.da), mb2.L1);
        ((c03) nz2.k(new Callable() { // from class: eo2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return mo2.h(this.c, str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(this.b))).a(new l20() { // from class: fo2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                mo2.b(this.c, (f12) obj);
            }
        }, new qx2());
    }

    public final void m(final il2 il2Var, final tq2 tq2Var) {
        a aVarK = k(this.a, il2Var, tq2Var);
        if (aVarK == null) {
            return;
        }
        final boolean z = tq2Var != null;
        aVarK.d0(dc2.U8, new a.c() { // from class: go2
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                mo2.g(this.a, il2Var, z, tq2Var, view, dVar);
            }
        });
        aVarK.V(dc2.U0, null);
        aVarK.m0();
    }
}
