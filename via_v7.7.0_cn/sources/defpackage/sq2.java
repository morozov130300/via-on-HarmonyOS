package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class sq2 extends sb {
    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, rq2 rq2Var) {
        super.e(mz2Var, rq2Var);
        mz2Var.Y(kc3.n, rq2Var.a());
        mz2Var.Z(kc3.o, false);
        sn3.K(mz2Var.a, s20.e(mz2Var.P(), mb2.d));
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        kc3 kc3Var = new kc3(context);
        kc3Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new mz2(kc3Var);
    }
}
