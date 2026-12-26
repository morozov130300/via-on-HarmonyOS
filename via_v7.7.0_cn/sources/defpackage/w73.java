package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class w73 extends sb {
    public w73() {
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public long a(u73 u73Var) {
        return u73Var.d();
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, u73 u73Var) {
        super.e(mz2Var, u73Var);
        TextView textView = (TextView) mz2Var.Q(v73.c);
        textView.setText(u73Var.a());
        Drawable drawableS = lc3.s(textView, u73Var);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableS, (Drawable) null, (Drawable) null, (Drawable) null);
        textView.setCompoundDrawablePadding(drawableS == null ? 0 : sn3.f(textView.getContext(), 12.0f));
        int i = v73.e;
        mz2Var.Y(i, u73Var.e());
        mz2Var.Z(i, !TextUtils.isEmpty(u73Var.e()));
        int i2 = v73.m;
        mz2Var.U(i2, u73Var.j());
        textView.setAlpha(u73Var.f() ? 0.5f : 1.0f);
        mz2Var.Q(i).setAlpha(u73Var.f() ? 0.5f : 1.0f);
        mz2Var.Q(i2).setAlpha(u73Var.f() ? 0.5f : 1.0f);
        mz2Var.a.setEnabled(!u73Var.f());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        v73 v73Var = new v73(context);
        v73Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new mz2(v73Var);
    }

    public w73(gz1 gz1Var) {
        super(gz1Var);
    }
}
