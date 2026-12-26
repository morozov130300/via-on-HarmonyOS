package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class m02 extends sb {
    public m02(gz1 gz1Var) {
        super(gz1Var);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, l02 l02Var) {
        super.e(mz2Var, l02Var);
        mz2Var.W(ub2.o0, l02Var.a());
        mz2Var.Y(ub2.w2, l02Var.c());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new RecyclerView.p(-1, -2));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setBackgroundResource(mb2.c);
        int iF = sn3.f(context, 4.0f);
        linearLayout.setPadding(0, sn3.f(context, 12.0f), 0, iF);
        ImageView imageView = new ImageView(context);
        imageView.setId(ub2.o0);
        imageView.setImportantForAccessibility(2);
        int iF2 = sn3.f(context, 32.0f);
        linearLayout.addView(imageView, iF2, iF2);
        TextView textView = new TextView(context, null, 0, fc2.n);
        textView.setId(ub2.w2);
        textView.setTextSize(11.0f);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        textView.setTextDirection(5);
        sn3.P(textView, iF, 0);
        od3.d(textView);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = sn3.f(context, 8.0f);
        linearLayout.addView(textView, layoutParams);
        return new mz2(linearLayout);
    }
}
