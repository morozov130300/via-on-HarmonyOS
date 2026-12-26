package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hc3 extends fz2 {
    @Override // defpackage.fz2
    public void s(mz2 mz2Var, Object obj, int i) {
        x((TextView) mz2Var.a, obj, i);
    }

    public abstract void x(TextView textView, Object obj, int i);

    @Override // defpackage.fz2
    /* JADX INFO: renamed from: y */
    public TextView v(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        TextView textView = new TextView(context);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        int iF = sn3.f(context, 16.0f);
        textView.setPadding(iF, iF, iF, iF);
        textView.setBackgroundResource(mb2.d);
        textView.setGravity(16);
        textView.setTextColor(e00.a(context, fb2.m));
        textView.setTextSize(0, s20.d(context, kb2.o));
        ce3.q(textView);
        ce3.o(textView);
        od3.d(textView);
        return textView;
    }
}
