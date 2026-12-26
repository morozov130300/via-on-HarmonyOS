package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class dv2 extends bv2 {
    public static final int p = sn3.j();
    public Drawable o;

    public dv2(nt1 nt1Var) {
        super(nt1Var);
    }

    public abstract String A(Object obj);

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void o(mz2 mz2Var) {
        cz0.g(mz2Var.Q(p));
    }

    @Override // defpackage.fz2
    public View v(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        linearLayout.setPaddingRelative(0, 0, sn3.f(context, 16.0f), 0);
        linearLayout.setBackgroundResource(mb2.d);
        wf1 wf1VarY = b13.y(context, context.getResources().getDimensionPixelSize(kb2.f));
        wf1VarY.setId(p);
        linearLayout.addView(wf1VarY, new LinearLayout.LayoutParams(0, -2, 1.0f));
        x(linearLayout, new LinearLayout.LayoutParams(-2, sn3.f(context, 16.0f)));
        return linearLayout;
    }

    @Override // defpackage.bv2
    public void y(mz2 mz2Var, Object obj) {
        Context contextP = mz2Var.P();
        if (this.o == null) {
            this.o = e00.f(i33.b(contextP, mb2.s2), e00.a(contextP, fb2.j));
        }
        wf1 wf1Var = (wf1) mz2Var.Q(p);
        wf1Var.setText(z(obj));
        cz0.e(wf1Var, A(obj), this.o);
    }

    public abstract String z(Object obj);
}
