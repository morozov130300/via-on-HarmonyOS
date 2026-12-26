package defpackage;

import android.content.Context;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class b13 extends fz2 {
    public final boolean m;

    public b13(boolean z) {
        this.m = z;
    }

    public static wf1 y(Context context, int i) {
        wf1 wf1Var = new wf1(context);
        int iF = sn3.f(context, 16.0f);
        int iF2 = sn3.f(context, 12.0f);
        wf1Var.setPadding(iF, iF2, iF, iF2);
        wf1Var.setGravity(16);
        wf1Var.setTextColor(e00.a(context, fb2.m));
        wf1Var.setTextSize(0, s20.d(context, kb2.o));
        wf1Var.setDrawableTint(0);
        wf1Var.setCompoundDrawablePadding(iF);
        float f = i;
        wf1Var.d(f, f);
        ce3.q(wf1Var);
        ce3.o(wf1Var);
        return wf1Var;
    }

    @Override // defpackage.fz2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public wf1 v(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        wf1 wf1VarY = y(context, z(context));
        if (this.m) {
            od3.d(wf1VarY);
        }
        wf1VarY.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        wf1VarY.setBackgroundResource(mb2.d);
        return wf1VarY;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void o(mz2 mz2Var) {
        cz0.g(mz2Var.a);
    }

    @Override // defpackage.fz2
    public void s(mz2 mz2Var, Object obj, int i) {
        x((wf1) mz2Var.a, obj);
    }

    public abstract void x(wf1 wf1Var, Object obj);

    public int z(Context context) {
        return sn3.f(context, 20.0f);
    }
}
