package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rq1 extends ze {
    public final TextView e;
    public final ImageView m;
    public final TextView n;

    public rq1(final Context context, View.OnClickListener onClickListener) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setId(ub2.Y1);
        int iF = sn3.f(context, 16.0f);
        int iF2 = sn3.f(context, 4.0f);
        textView.setPadding(iF, iF2, iF, iF2);
        textView.setGravity(17);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(0, xd3.z(context));
        int iV = xd3.v(context);
        textView.setTextColor(iV);
        textView.setHintTextColor(iV);
        textView.setHint(dc2.R7);
        textView.setOnLongClickListener(new View.OnLongClickListener() { // from class: qq1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return rq1.b(this.a, context, view);
            }
        });
        addView(textView, -1, -2);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, -1, getResources().getDimensionPixelSize(kb2.d));
        ImageView imageView = new ImageView(context);
        this.m = imageView;
        imageView.setId(ub2.C0);
        imageView.setImageDrawable(i33.a(imageView.getContext(), mb2.t1));
        ce3.n(imageView);
        int iF3 = sn3.f(context, 12.0f);
        imageView.setPadding(iF3, iF3, iF3, iF3);
        imageView.setContentDescription(context.getString(dc2.S7));
        imageView.setBackgroundResource(mb2.d);
        imageView.setOnClickListener(onClickListener);
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(0, -1, 1.0f));
        c(linearLayout, ub2.a2, dc2.Q7, onClickListener);
        c(linearLayout, ub2.p2, dc2.T7, onClickListener);
        TextView textViewC = c(linearLayout, ub2.m2, dc2.Ja, onClickListener);
        this.n = textViewC;
        textViewC.setTextColor(xd3.j(context, xd3.u(context)));
        c(linearLayout, ub2.n2, dc2.Rb, onClickListener);
        c(linearLayout, ub2.T1, dc2.U0, onClickListener);
        d(null);
    }

    public static /* synthetic */ boolean b(rq1 rq1Var, Context context, View view) {
        String string = rq1Var.e.getText().toString();
        if (string.isEmpty()) {
            return true;
        }
        ab2.b(context, string, dc2.D2);
        return true;
    }

    public final TextView c(LinearLayout linearLayout, int i, int i2, View.OnClickListener onClickListener) {
        TextView textView = new TextView(getContext());
        textView.setId(i);
        textView.setText(i2);
        textView.setGravity(17);
        textView.setTextColor(xd3.u(getContext()));
        textView.setBackgroundResource(mb2.d);
        textView.setOnClickListener(onClickListener);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -1, 1.0f));
        return textView;
    }

    public void d(String str) {
        this.e.setText(str);
        this.n.setEnabled(!TextUtils.isEmpty(str));
        TextView textView = this.n;
        textView.setAlpha(textView.isEnabled() ? 1.0f : 0.5f);
    }
}
