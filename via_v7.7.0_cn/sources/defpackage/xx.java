package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xx extends RelativeLayout {
    public static final int c = sn3.j();
    public static final int e = sn3.j();
    public static final int m = sn3.j();

    public xx(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(false);
    }

    public final void a(boolean z) {
        Context context = getContext();
        int iF = sn3.f(context, 20.0f);
        int iF2 = sn3.f(context, 16.0f);
        setPadding(iF2, iF, iF2, iF);
        sn3.K(this, s20.e(context, mb2.d));
        int i = z ? 20 : 21;
        int i2 = z ? 16 : 17;
        int i3 = c;
        TextView textViewB = kc3.b(context, i3);
        textViewB.setLines(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(i);
        int i4 = m;
        layoutParams.addRule(i2, i4);
        addView(textViewB, layoutParams);
        View viewA = kc3.a(context, e);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(i);
        layoutParams2.addRule(i2, i4);
        layoutParams2.addRule(3, i3);
        layoutParams2.topMargin = sn3.f(context, 0.0f);
        addView(viewA, layoutParams2);
        CheckBox checkBox = new CheckBox(context);
        checkBox.setId(i4);
        checkBox.setClickable(false);
        checkBox.setFocusable(false);
        checkBox.setButtonDrawable(xd3.d(context));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, sn3.f(context, 20.0f));
        layoutParams3.addRule(15);
        layoutParams3.addRule(z ? 21 : 20);
        layoutParams3.setMarginStart(sn3.f(context, z ? 18.0f : 0.0f));
        layoutParams3.setMarginEnd(sn3.f(context, z ? 0.0f : 18.0f));
        addView(checkBox, layoutParams3);
    }

    public xx(Context context, boolean z) {
        super(context);
        a(z);
    }

    public xx(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public xx(Context context) {
        this(context, (AttributeSet) null);
    }
}
