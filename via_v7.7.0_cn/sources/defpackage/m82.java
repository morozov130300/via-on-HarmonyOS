package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class m82 extends hi1 {
    @Override // defpackage.hi1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, l82 l82Var) {
        ((TextView) mz2Var.a).setText(l82Var.a());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        TextView textView = new TextView(context);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        int iF = sn3.f(context, 16.0f);
        textView.setPaddingRelative(iF, sn3.f(context, 12.0f), iF, sn3.f(context, 4.0f));
        textView.setTextColor(xd3.m(context));
        textView.setTextSize(0, s20.d(context, kb2.p));
        od3.d(textView);
        textView.setTypeface(textView.getTypeface(), 1);
        ce3.o(textView);
        return new mz2(textView);
    }
}
