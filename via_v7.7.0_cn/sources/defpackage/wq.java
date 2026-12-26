package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wq extends sb {
    public static void v(TextView textView, int i) {
        Context context = textView.getContext();
        textView.setLayoutParams(new ViewGroup.LayoutParams(i, -2));
        textView.setBackground(s20.e(context, mb2.c));
        int iF = sn3.f(context, 5.0f);
        int iF2 = sn3.f(context, 15.0f);
        textView.setPadding(iF, iF2, iF, iF2);
        textView.setCompoundDrawablePadding(sn3.f(context, 2.0f));
        od3.m(textView, xd3.A(context));
        textView.setGravity(17);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        od3.d(textView);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public long a(oq oqVar) {
        return oqVar.c();
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, oq oqVar) {
        super.e(mz2Var, oqVar);
        if (oqVar.c() == 22) {
            mz2Var.a.setVisibility(8);
            return;
        }
        mz2Var.a.setVisibility(0);
        Context context = mz2Var.a.getContext();
        TextView textView = (TextView) mz2Var.a;
        textView.setText(oqVar.d());
        textView.setContentDescription(oqVar.a());
        bo0.b(oqVar.b(), xd3.o(context));
        textView.setTextColor(xd3.u(context));
        int iD = s20.d(context, kb2.z);
        oqVar.b().setBounds(0, 0, iD, iD);
        textView.setCompoundDrawables(null, oqVar.b(), null, null);
        textView.setEnabled(oqVar.e());
        textView.setAlpha(oqVar.e() ? 1.0f : 0.35f);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        int measuredWidth = viewGroup.getMeasuredWidth() / 5;
        if (measuredWidth <= 0) {
            measuredWidth = sn3.f(context, 64.0f);
        }
        TextView textView = new TextView(context);
        v(textView, measuredWidth);
        return new mz2(textView);
    }
}
