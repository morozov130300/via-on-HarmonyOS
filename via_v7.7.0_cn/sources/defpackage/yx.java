package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yx extends sb {
    public final boolean m;

    public yx(boolean z) {
        this.m = z;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public long a(wx wxVar) {
        return wxVar.d();
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, wx wxVar) {
        super.e(mz2Var, wxVar);
        mz2Var.Y(xx.c, wxVar.a());
        int i = xx.e;
        mz2Var.Y(i, wxVar.e());
        mz2Var.Z(i, !TextUtils.isEmpty(wxVar.e()));
        mz2Var.U(xx.m, wxVar.j());
        mz2Var.a.setAlpha(wxVar.f() ? 0.5f : 1.0f);
        mz2Var.a.setEnabled(!wxVar.f());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        xx xxVar = new xx(context, this.m);
        xxVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new mz2(xxVar);
    }

    public yx() {
        this(false);
    }
}
