package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ct2 extends RelativeLayout {
    public static final int c = sn3.j();
    public static final int e = sn3.j();
    public static final int m = sn3.j();
    public static final int n = sn3.j();

    public ct2(Context context, AttributeSet attributeSet, int i) {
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
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(20);
        int i = m;
        layoutParams.addRule(16, i);
        int i2 = c;
        textView.setId(i2);
        textView.setTextColor(e00.a(context, fb2.m));
        textView.setMaxLines(1);
        textView.setLines(1);
        textView.setTextSize(0, s20.d(context, kb2.o));
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        ce3.o(textView);
        od3.d(textView);
        TextView textView2 = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(20);
        layoutParams2.addRule(16, i);
        layoutParams2.addRule(3, i2);
        layoutParams2.topMargin = sn3.f(context, 0.0f);
        textView2.setId(e);
        textView2.setTextColor(e00.a(context, fb2.n));
        textView2.setMaxLines(3);
        textView2.setTextSize(0, s20.d(context, kb2.p));
        textView2.setEllipsize(truncateAt);
        ce3.o(textView2);
        od3.d(textView2);
        ImageView imageView = new ImageView(context);
        int iF3 = sn3.f(context, 16.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(sn3.f(context, 48.0f), -2);
        int i3 = n;
        layoutParams3.addRule(16, i3);
        layoutParams3.addRule(15);
        layoutParams3.setMargins(iF3, 0, iF3, 0);
        imageView.setId(i);
        sn3.P(imageView, sn3.f(context, 13.0f), 0);
        imageView.setImageDrawable(i33.a(context, mb2.V));
        ce3.n(imageView);
        CheckBox checkBox = new CheckBox(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, sn3.f(context, 20.0f));
        layoutParams4.addRule(21);
        layoutParams4.addRule(15);
        checkBox.setId(i3);
        checkBox.setClickable(false);
        checkBox.setFocusable(false);
        checkBox.setButtonDrawable(xd3.d(checkBox.getContext()));
        addView(textView, layoutParams);
        addView(textView2, layoutParams2);
        addView(imageView, layoutParams3);
        addView(checkBox, layoutParams4);
    }

    public ct2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ct2(Context context) {
        this(context, null);
    }
}
