package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class f21 extends sb {
    public final Map m;

    public f21(Map map) {
        this.m = map;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, c21 c21Var) {
        int iIndexOf;
        super.e(mz2Var, c21Var);
        Context contextP = mz2Var.P();
        int i = v73.c;
        ((TextView) mz2Var.Q(i)).setEllipsize(TextUtils.TruncateAt.MIDDLE);
        String strF = c21Var.f();
        if ((strF == null || strF.isEmpty()) && (iIndexOf = (strF = c21Var.g()).indexOf("://")) >= 0) {
            strF = strF.substring(iIndexOf + 3);
        }
        mz2Var.Y(i, strF);
        Long l = (Long) this.m.get(c21Var.c());
        mz2Var.Y(v73.e, contextP.getString(dc2.x5, contextP.getResources().getQuantityString(bc2.b, c21Var.e(), Integer.valueOf(c21Var.e())), (l == null || l.longValue() == 0) ? contextP.getString(dc2.e6) : contextP.getString(dc2.Bf, le3.a(contextP, l.longValue()))));
        mz2Var.U(v73.m, c21Var.h());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        v73 v73Var = new v73(context);
        v73Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new mz2(v73Var);
    }
}
