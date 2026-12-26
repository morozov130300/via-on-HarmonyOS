package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ez2 extends hi1 {
    @Override // defpackage.hi1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, dz2 dz2Var) {
        TextView textView = (TextView) mz2Var.a;
        textView.setText(dz2Var.a());
        int iF = sn3.f(textView.getContext(), 16.0f);
        int i = TextUtils.isEmpty(dz2Var.a()) ? 0 : iF;
        textView.setPadding(iF, i, iF, i);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        TextView textView = new TextView(context);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setTextColor(e00.a(context, fb2.n));
        od3.m(textView, s20.d(context, kb2.o));
        textView.setGravity(17);
        od3.d(textView);
        return new mz2(textView);
    }
}
