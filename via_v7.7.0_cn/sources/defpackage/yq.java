package defpackage;

import android.content.Context;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yq extends sb {
    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, xq xqVar) {
        super.e(mz2Var, xqVar);
        if (xqVar.b() == 22) {
            mz2Var.a.setVisibility(8);
            return;
        }
        mz2Var.a.setVisibility(0);
        wf1 wf1Var = (wf1) mz2Var.a;
        wf1Var.setText(xqVar.c());
        wf1Var.setCompoundDrawables(null, xqVar.a(), null, null);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        wf1 wf1Var = new wf1(context);
        wq.v(wf1Var, -1);
        float fD = s20.d(context, kb2.z);
        wf1Var.d(fD, fD);
        wf1Var.setDrawableTint(e00.a(context, fb2.j));
        return new mz2(wf1Var);
    }
}
