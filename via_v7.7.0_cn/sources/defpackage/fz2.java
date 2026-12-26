package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class fz2 extends sb {
    @Override // defpackage.hi1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, Object obj) {
        super.e(mz2Var, obj);
        s(mz2Var, obj, mz2Var.m());
    }

    public abstract void s(mz2 mz2Var, Object obj, int i);

    public void t(mz2 mz2Var, Object obj, int i, List list) {
        s(mz2Var, obj, i);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(mz2 mz2Var, Object obj, List list) {
        super.e(mz2Var, obj);
        if (list.isEmpty()) {
            s(mz2Var, obj, mz2Var.m());
        } else {
            t(mz2Var, obj, mz2Var.m(), list);
        }
    }

    public abstract View v(ViewGroup viewGroup);

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        return new mz2(v(viewGroup));
    }
}
