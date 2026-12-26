package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class dt1 extends zy2 {
    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Context context = layoutInflater.getContext();
        int iF = sn3.f(context, 16.0f);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPaddingRelative(0, 0, 0, iF);
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout, -1, -2);
        TextView textView = new TextView(context, null, 0, fc2.n);
        sn3.P(textView, iF, iF);
        textView.setText(dc2.K1);
        linearLayout.addView(textView, -1, -2);
        Button buttonZ2 = Z2(context, ub2.p, dc2.h1, "https://app.viayoo.com");
        Button buttonZ3 = Z2(context, ub2.c0, dc2.V5, "https://us.app.viayoo.com");
        boolean zF = gx.f();
        linearLayout.addView(zF ? buttonZ3 : buttonZ2);
        if (!zF) {
            buttonZ2 = buttonZ3;
        }
        linearLayout.addView(buttonZ2);
        return scrollView;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.h8);
    }

    public final Button Z2(final Context context, int i, int i2, final String str) {
        Button button = new Button(context, null, 0, fc2.i);
        button.setId(i);
        button.setFocusable(true);
        button.setText(i2);
        button.setOnClickListener(new View.OnClickListener() { // from class: ct1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                uu.P(context, str);
            }
        });
        return button;
    }
}
