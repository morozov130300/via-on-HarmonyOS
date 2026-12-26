package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class lc3 extends sb {
    public lc3() {
    }

    public static Drawable s(TextView textView, jc3 jc3Var) {
        if (jc3Var.c() == 0) {
            return null;
        }
        Drawable drawableMutate = i33.a(textView.getContext(), jc3Var.c()).mutate();
        bo0.b(drawableMutate, textView.getCurrentTextColor());
        return drawableMutate;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public long a(jc3 jc3Var) {
        return jc3Var.d();
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, jc3 jc3Var) {
        super.e(mz2Var, jc3Var);
        TextView textView = (TextView) mz2Var.Q(kc3.n);
        kc3 kc3Var = (kc3) mz2Var.a;
        kc3Var.c(jc3Var.a(), jc3Var.e());
        ImageView iconView = kc3Var.getIconView();
        iconView.setImageDrawable(s(textView, jc3Var));
        iconView.setVisibility(jc3Var.c() == 0 ? 8 : 0);
        sn3.K(mz2Var.a, jc3Var.g() ? new ColorDrawable(s20.b(mz2Var.P(), ib2.d)) : s20.e(mz2Var.P(), mb2.d));
        kc3Var.setAlpha(jc3Var.f() ? 0.5f : 1.0f);
        mz2Var.a.setEnabled(!jc3Var.f());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        kc3 kc3Var = new kc3(context);
        kc3Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new mz2(kc3Var);
    }

    public lc3(gz1 gz1Var) {
        super(gz1Var);
    }
}
