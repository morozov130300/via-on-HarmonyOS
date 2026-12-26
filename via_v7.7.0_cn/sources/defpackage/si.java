package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class si extends sb {
    public boolean m;

    public static wf1 s(Context context, int i) {
        wf1 wf1Var = new wf1(context);
        wf1Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        int iF = sn3.f(context, 16.0f);
        int iF2 = sn3.f(context, 14.0f);
        wf1Var.setPaddingRelative(iF, iF2, iF, iF2);
        float fD = s20.d(context, kb2.f);
        wf1Var.d(fD, fD);
        wf1Var.setCompoundDrawablePadding(sn3.f(context, i));
        int iU = xd3.u(context);
        wf1Var.setDrawableTint(iU);
        wf1Var.setTextColor(iU);
        od3.m(wf1Var, xd3.w(context));
        return wf1Var;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, oi oiVar) {
        Drawable drawableE;
        super.e(mz2Var, oiVar);
        Context contextP = mz2Var.P();
        wf1 wf1Var = (wf1) mz2Var.a;
        wf1Var.setText(f53.f(oiVar.a().b()) ? contextP.getString(dc2.Lb) : oiVar.a().e());
        wf1Var.setPaddingRelative(wf1Var.getPaddingEnd() * Math.min(10, oiVar.b() + 1), wf1Var.getPaddingTop(), wf1Var.getPaddingEnd(), wf1Var.getPaddingBottom());
        boolean zC = oiVar.c();
        boolean z = this.m;
        if (zC) {
            drawableE = z ? new yn0().g(s20.b(contextP, ib2.d)).c(s20.d(contextP, kb2.s)).a() : new ColorDrawable(s20.b(contextP, ib2.d));
        } else {
            drawableE = s20.e(contextP, z ? mb2.c : mb2.d);
        }
        sn3.K(wf1Var, drawableE);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        wf1 wf1VarS = s(context, 16);
        wf1VarS.setCompoundDrawablesRelative(i33.a(context, mb2.q0), null, null, null);
        ce3.q(wf1VarS);
        ce3.o(wf1VarS);
        od3.d(wf1VarS);
        return new mz2(wf1VarS);
    }

    public void v(boolean z) {
        this.m = z;
    }
}
