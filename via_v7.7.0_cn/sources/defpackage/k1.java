package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class k1 extends RelativeLayout {
    public static final int c = sn3.j();
    public static final int e = sn3.j();
    public static final int m = sn3.j();

    public k1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }

    public final void a() {
        Context context = getContext();
        int iF = sn3.f(context, 20.0f);
        int iF2 = sn3.f(context, 16.0f);
        sn3.K(this, s20.e(context, mb2.d));
        setPaddingRelative(iF2, iF, iF2 / 5, iF);
        int i = c;
        TextView textViewB = kc3.b(context, i);
        textViewB.setLines(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(20);
        int i2 = m;
        layoutParams.addRule(16, i2);
        addView(textViewB, layoutParams);
        int i3 = e;
        TextView textViewA = kc3.a(context, i3);
        od3.d(textViewA);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(20);
        layoutParams2.addRule(16, i2);
        layoutParams2.addRule(3, i);
        layoutParams2.topMargin = sn3.f(context, 0.0f);
        addView(textViewA, layoutParams2);
        ImageView imageView = new ImageView(context);
        imageView.setId(i2);
        float f = getResources().getDisplayMetrics().density;
        int i4 = (int) (8.0f * f);
        imageView.setPadding(i4, i4, i4, i4);
        imageView.setBackgroundResource(mb2.c);
        imageView.setMaxHeight(sn3.f(context, 48.0f));
        imageView.setColorFilter(xd3.m(context), PorterDuff.Mode.SRC_IN);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) (f * 48.0f), -2);
        layoutParams3.addRule(21);
        layoutParams3.addRule(6, i);
        layoutParams3.addRule(8, i3);
        layoutParams3.setMarginStart(sn3.f(context, 12.0f));
        addView(imageView, layoutParams3);
    }

    public k1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public k1(Context context) {
        this(context, null);
    }
}
