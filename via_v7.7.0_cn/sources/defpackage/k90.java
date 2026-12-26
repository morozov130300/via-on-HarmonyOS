package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class k90 extends sb {
    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, j90 j90Var) {
        super.e(mz2Var, j90Var);
        wf1 wf1Var = (wf1) mz2Var.a;
        wf1Var.setText(j90Var.b());
        wf1Var.setCompoundDrawablesRelative(j90Var.a(), null, null, null);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        wf1 wf1VarS = si.s(context, 18);
        wf1VarS.setBackgroundResource(mb2.c);
        wf1VarS.setMaxLines(1);
        wf1VarS.setEllipsize(TextUtils.TruncateAt.END);
        return new mz2(wf1VarS);
    }
}
