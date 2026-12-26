package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RadioButton;
import android.widget.RadioGroup;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class y11 extends RadioGroup {
    public y11(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(0);
    }

    public final RadioButton a(ds1 ds1Var) {
        RadioButton radioButton = new RadioButton(getContext());
        radioButton.setId(ds1Var.a);
        radioButton.setText(ds1Var.b);
        radioButton.setTextSize(0, s20.d(getContext(), kb2.q));
        radioButton.setSingleLine(true);
        radioButton.setMaxLines(1);
        radioButton.setTextColor(xd3.j(getContext(), xd3.u(getContext())));
        radioButton.setButtonDrawable((Drawable) null);
        int iF = sn3.f(getContext(), 8.0f);
        radioButton.setPadding(iF, 0, iF, 0);
        radioButton.setMinWidth(sn3.f(getContext(), 48.0f));
        radioButton.setMinHeight(sn3.f(getContext(), 28.0f));
        radioButton.setGravity(17);
        RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-2, -2);
        int iF2 = sn3.f(getContext(), 4.0f);
        layoutParams.setMargins(iF2, iF2, iF2, iF2);
        radioButton.setLayoutParams(layoutParams);
        sn3.K(radioButton, xd3.i(getContext()));
        od3.d(radioButton);
        return radioButton;
    }

    public void setFilters(ds1... ds1VarArr) {
        removeAllViews();
        for (ds1 ds1Var : ds1VarArr) {
            addView(a(ds1Var));
        }
    }

    public y11(Context context) {
        this(context, null);
    }
}
