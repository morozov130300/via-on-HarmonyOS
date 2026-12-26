package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class db0 extends sb {
    public int m = -1;

    public static TextView s(Context context, int i, int i2) {
        TextView textView = new TextView(context);
        textView.setId(i);
        textView.setMaxLines(i2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(s20.c(context, e00.b(context, fb2.q)));
        textView.setTextSize(0, xd3.A(context));
        textView.setGravity(17);
        int iF = sn3.f(context, 4.0f);
        textView.setPadding(iF, sn3.f(context, 2.0f), iF, 0);
        return textView;
    }

    private void u(st1 st1Var, int i) {
        if (i < 0 || i >= st1Var.g()) {
            return;
        }
        st1Var.m(i);
    }

    public int t() {
        return this.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, cb0 cb0Var) {
        super.e(mz2Var, cb0Var);
        ?? r0 = mz2Var.m() == this.m ? 1 : 0;
        Context context = mz2Var.a.getContext();
        ImageView imageView = (ImageView) mz2Var.Q(ub2.o0);
        imageView.setVisibility(cb0Var.a() == null ? 8 : 0);
        imageView.setImageDrawable(cb0Var.a());
        imageView.setColorFilter(r0 != 0 ? xd3.m(context) : xd3.o(context));
        TextView textView = (TextView) mz2Var.Q(ub2.w2);
        textView.setText(cb0Var.d());
        TextView textView2 = (TextView) mz2Var.Q(ub2.t2);
        textView2.setText(cb0Var.c());
        textView2.setVisibility(cb0Var.c() == null ? 8 : 0);
        textView.setSelected(r0);
        od3.e(textView, r0);
        textView2.setSelected(r0);
        od3.e(textView2, r0);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setBackgroundResource(mb2.c);
        ImageView imageView = new ImageView(context);
        imageView.setId(ub2.o0);
        imageView.setImportantForAccessibility(2);
        int iF = sn3.f(context, 24.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iF, iF);
        layoutParams.topMargin = sn3.f(context, 12.0f);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(s(context, ub2.w2, 2), -1, -2);
        linearLayout.addView(s(context, ub2.t2, 1), -1, -2);
        return new mz2(linearLayout);
    }

    public void x(st1 st1Var, int i) {
        int i2 = this.m;
        if (i2 == i) {
            return;
        }
        this.m = i;
        u(st1Var, i2);
        u(st1Var, this.m);
    }
}
