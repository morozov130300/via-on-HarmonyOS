package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pc3 extends RelativeLayout {
    public static final int c = sn3.j();
    public static final int e = sn3.j();
    public static final int m = sn3.j();
    public static final int n = sn3.j();

    public pc3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }

    public final void a() {
        Context context = getContext();
        int iF = sn3.f(context, 20.0f);
        int iF2 = sn3.f(context, 16.0f);
        setPadding(iF2, iF, iF2, iF);
        sn3.K(this, s20.e(context, mb2.d));
        TextView textView = new TextView(context);
        int i = c;
        textView.setId(i);
        textView.setTextColor(e00.a(context, fb2.m));
        textView.setMaxLines(1);
        textView.setLines(1);
        textView.setTextSize(0, xd3.w(context));
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        ce3.o(textView);
        od3.d(textView);
        TextView textView2 = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(20);
        layoutParams.addRule(3, i);
        layoutParams.topMargin = sn3.f(context, 2.0f);
        int i2 = m;
        textView2.setId(i2);
        textView2.setMinWidth(sn3.f(context, 32.0f));
        textView2.setTextColor(e00.a(context, fb2.n));
        textView2.setTextSize(0, xd3.w(context));
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        od3.d(textView2);
        SeekBar seekBar = new SeekBar(new ContextThemeWrapper(context, fc2.j));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(21);
        layoutParams2.addRule(17, i2);
        layoutParams2.addRule(6, i2);
        layoutParams2.topMargin = (xd3.z(context) / 2) - sn3.f(context, 3.0f);
        seekBar.setId(e);
        ce3.h(seekBar);
        TextView textView3 = new TextView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(3, i2);
        layoutParams3.topMargin = sn3.f(context, 12.0f);
        textView3.setId(n);
        int iF3 = sn3.f(context, 16.0f);
        sn3.P(textView3, iF3, iF3);
        textView3.setBackground(new v20(813727872, s20.d(context, kb2.t)));
        textView3.setMinHeight(sn3.f(context, 36.0f));
        textView3.setTextColor(xd3.u(context));
        textView3.setMaxLines(3);
        textView3.setTextSize(0, xd3.x(context));
        textView3.setEllipsize(truncateAt);
        ce3.o(textView3);
        od3.d(textView3);
        addView(textView, -1, -2);
        addView(textView2, layoutParams);
        addView(seekBar, layoutParams2);
        addView(textView3, layoutParams3);
        setDescendantFocusability(262144);
    }

    public pc3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public pc3(Context context) {
        this(context, null);
    }
}
