package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class xu2 extends bv2 {
    public static final int o = sn3.j();
    public static final int p = sn3.j();
    public static final int q = sn3.j();

    public xu2(nt1 nt1Var) {
        super(nt1Var);
    }

    public static TextView z(Context context, int i, int i2, int i3) {
        TextView textView = new TextView(context);
        textView.setId(i);
        textView.setTextColor(e00.a(context, i2));
        textView.setTextSize(0, s20.d(context, i3));
        ce3.q(textView);
        ce3.o(textView);
        od3.d(textView);
        return textView;
    }

    @Override // defpackage.fz2
    public View v(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        ViewGroup relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        int iF = sn3.f(context, 16.0f);
        int iF2 = sn3.f(context, 10.0f);
        relativeLayout.setPadding(iF, iF2, iF, iF2);
        relativeLayout.setBackgroundResource(mb2.d);
        View imageView = new ImageView(context);
        int i = o;
        imageView.setId(i);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(sn3.f(context, 20.0f), 0);
        int i2 = p;
        layoutParams.addRule(6, i2);
        int i3 = q;
        layoutParams.addRule(8, i3);
        relativeLayout.addView(imageView, layoutParams);
        View viewZ = z(context, i2, fb2.m, kb2.o);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(17, i);
        layoutParams2.addRule(16, bv2.n);
        layoutParams2.setMarginStart(iF);
        relativeLayout.addView(viewZ, layoutParams2);
        View viewZ2 = z(context, i3, fb2.n, kb2.p);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(18, i2);
        layoutParams3.addRule(19, i2);
        layoutParams3.addRule(3, i2);
        layoutParams3.topMargin = sn3.f(context, 2.0f);
        relativeLayout.addView(viewZ2, layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, sn3.f(context, 16.0f));
        layoutParams4.addRule(21);
        layoutParams4.addRule(15);
        x(relativeLayout, layoutParams4);
        return relativeLayout;
    }
}
