package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class gc3 extends hc3 {
    public final int m;

    public gc3() {
        this(8);
    }

    @Override // defpackage.hc3, defpackage.fz2
    /* JADX INFO: renamed from: y */
    public TextView v(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        TextView textView = new TextView(context);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        z(textView);
        int i = (int) (this.m * context.getResources().getDisplayMetrics().density);
        textView.setPaddingRelative(i, textView.getPaddingTop(), i, textView.getPaddingBottom());
        textView.setGravity(17);
        ce3.q(textView);
        od3.d(textView);
        return textView;
    }

    public void z(TextView textView) {
        Context context = textView.getContext();
        textView.setBackground(xd3.i(context));
        od3.m(textView, xd3.z(context));
        textView.setTextColor(xd3.j(context, xd3.u(context)));
        textView.setMaxWidth(sn3.f(context, 96.0f));
    }

    public gc3(int i) {
        this.m = i;
    }
}
