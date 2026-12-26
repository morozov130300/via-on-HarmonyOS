package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class e03 extends sb {
    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, jc3 jc3Var) {
        super.e(mz2Var, jc3Var);
        ((TextView) mz2Var.a).setText(jc3Var.a());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        TextView textView = new TextView(context);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setBackgroundResource(mb2.d);
        float f = context.getResources().getDisplayMetrics().density;
        int i = (int) (16.0f * f);
        int i2 = (int) (f * 12.0f);
        textView.setPadding(i, i2, i, i2);
        textView.setTextColor(xd3.m(context));
        od3.m(textView, xd3.w(context));
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        ce3.o(textView);
        od3.d(textView);
        return new mz2(textView);
    }
}
