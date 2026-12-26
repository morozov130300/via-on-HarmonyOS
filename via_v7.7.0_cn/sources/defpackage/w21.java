package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class w21 extends ze {
    public static final int m = ub2.S;
    public static final int n = ub2.R;
    public static final int o = ub2.T;
    public static final int p = ub2.U;
    public static final int q = ub2.Q;
    public boolean e;

    public w21(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c();
    }

    public final void b(int i, int i2, int i3) {
        Context context = getContext();
        int iD = s20.d(context, kb2.d);
        int iD2 = s20.d(context, kb2.c);
        ImageView imageView = new ImageView(context);
        imageView.setId(i);
        imageView.setBackground(s20.e(context, mb2.c));
        sn3.P(imageView, iD2, iD2);
        imageView.setClickable(true);
        imageView.setFocusable(true);
        imageView.setContentDescription(context.getString(i2));
        imageView.setImageDrawable(i33.a(context, i3));
        imageView.setColorFilter(e00.a(context, fb2.j));
        addView(imageView, iD, iD);
    }

    public final void c() {
        Context context = getContext();
        sn3.P(this, sn3.f(context, 16.0f), 0);
        setGravity(16);
        rr2 rr2Var = new rr2(context);
        rr2Var.setBackground(s20.e(context, mb2.g));
        sn3.P(rr2Var, sn3.f(context, 4.0f), sn3.f(context, 8.0f));
        EditText editText = rr2Var.getEditText();
        editText.setHint(dc2.B5);
        if (Build.VERSION.SDK_INT >= 26) {
            editText.setImportantForAutofill(2);
        }
        editText.setInputType(1);
        editText.setSelectAllOnFocus(true);
        editText.setTextColor(e00.a(context, fb2.m));
        editText.setHintTextColor(e00.a(context, fb2.n));
        editText.setTextSize(0, xd3.w(context));
        editText.setId(m);
        TextView textView = new TextView(context);
        textView.setId(n);
        int iF = sn3.f(context, 4.0f);
        sn3.P(textView, iF, iF);
        textView.setTextSize(0, xd3.z(context));
        textView.setTextColor(e00.a(context, fb2.n));
        textView.setGravity(16);
        addView(rr2Var, new LinearLayout.LayoutParams(0, -2, 1.0f));
        addView(textView, -2, -1);
        b(p, dc2.D5, mb2.t1);
        b(o, dc2.C5, mb2.e1);
        b(q, dc2.U0, mb2.F);
    }

    public void d() {
        boolean zHasWindowFocus = hasWindowFocus();
        this.e = !zHasWindowFocus;
        if (zHasWindowFocus) {
            m6.j(findViewById(m));
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.e) {
            post(new t21(this));
        }
    }

    public w21(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public w21(Context context) {
        this(context, null);
    }
}
