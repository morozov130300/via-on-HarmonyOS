package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wl3 extends sb {
    public static final int m = sn3.j();
    public static final int n = sn3.j();

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, vl3 vl3Var) {
        super.e(mz2Var, vl3Var);
        mz2Var.Y(m, vl3Var.b());
        mz2Var.Y(n, vl3Var.a());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        linearLayout.setGravity(16);
        linearLayout.setBackgroundResource(mb2.d);
        int iF = sn3.f(context, 12.0f);
        int iF2 = sn3.f(context, 16.0f);
        linearLayout.setPadding(iF2, iF, iF2, iF);
        TextView textView = new TextView(context);
        textView.setId(m);
        od3.m(textView, xd3.z(context));
        textView.setTextColor(xd3.u(context));
        textView.setTypeface(Typeface.MONOSPACE);
        linearLayout.addView(textView, -2, -2);
        TextView textView2 = new TextView(context);
        textView2.setId(n);
        textView2.setPaddingRelative(iF2, 0, 0, 0);
        textView2.setGravity(8388613);
        od3.m(textView2, xd3.w(context));
        textView2.setTextColor(xd3.v(context));
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        return new mz2(linearLayout);
    }
}
