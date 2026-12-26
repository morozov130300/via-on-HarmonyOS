package defpackage;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class kc3 extends LinearLayout {
    public static final int n = sn3.j();
    public static final int o = sn3.j();
    public final TextView c;
    public final TextView e;
    public final ImageView m;

    public kc3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int iF = sn3.f(context, 20.0f);
        int iF2 = sn3.f(context, 16.0f);
        setPadding(iF2, iF, iF2, iF);
        sn3.K(this, s20.e(context, mb2.d));
        setGravity(16);
        ImageView imageView = new ImageView(context);
        this.m = imageView;
        imageView.setId(R.id.icon);
        imageView.setVisibility(8);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(kb2.f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.setMarginEnd(sn3.f(context, 12.0f));
        addView(imageView, layoutParams);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textViewB = b(context, n);
        this.c = textViewB;
        linearLayout.addView(textViewB, -1, -2);
        TextView textViewA = a(context, o);
        this.e = textViewA;
        od3.d(textViewA);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = sn3.f(context, 0.0f);
        linearLayout.addView(textViewA, layoutParams2);
        addView(linearLayout, -1, -2);
    }

    public static TextView a(Context context, int i) {
        TextView textView = new TextView(context);
        textView.setId(i);
        textView.setTextColor(e00.a(context, fb2.n));
        textView.setMaxLines(3);
        textView.setTextSize(0, s20.d(context, kb2.p));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        ce3.o(textView);
        return textView;
    }

    public static TextView b(Context context, int i) {
        TextView textView = new TextView(context);
        textView.setId(i);
        textView.setTextColor(e00.a(context, fb2.m));
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(0, s20.d(context, kb2.o));
        ce3.o(textView);
        od3.d(textView);
        return textView;
    }

    public void c(String str, String str2) {
        this.c.setText(str);
        this.e.setText(str2);
        this.e.setVisibility(TextUtils.isEmpty(str2) ? 8 : 0);
    }

    public ImageView getIconView() {
        return this.m;
    }

    public kc3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public kc3(Context context) {
        this(context, null);
    }
}
