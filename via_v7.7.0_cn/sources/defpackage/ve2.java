package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ve2 extends hi1 {
    public static final int[] n = {0, -462365, -4133433, -11908531, -15592942};
    public a c = null;
    public int e = -1;
    public boolean m;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(int i);
    }

    public static /* synthetic */ void p(ve2 ve2Var, View view) {
        ve2Var.getClass();
        Object tag = view.getTag();
        if (tag instanceof Integer) {
            int iIntValue = ((Integer) tag).intValue();
            a aVar = ve2Var.c;
            if (aVar != null) {
                aVar.a(iIntValue);
            }
            ve2Var.v((LinearLayout) view.getParent(), y6.c(n, iIntValue));
        }
    }

    public final Drawable q(Context context, int i, boolean z) {
        if (i != 0 && this.m) {
            i = sn3.C(i, -16777216, 0.3f);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float fE = xd3.e(context);
        gradientDrawable.setCornerRadii(new float[]{fE, fE, fE, fE, fE, fE, fE, fE});
        gradientDrawable.setColor(i);
        gradientDrawable.setStroke(sn3.f(context, 2.0f), z ? xd3.m(context) : s20.b(context, ib2.e));
        return gradientDrawable;
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, te2 te2Var) {
        LinearLayout linearLayout = (LinearLayout) mz2Var.a;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ue2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ve2.p(this.a, view);
            }
        };
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            linearLayout.getChildAt(i).setOnClickListener(onClickListener);
        }
        v(linearLayout, y6.c(n, te2Var.a()));
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 16));
        int iF = sn3.f(context, 8.0f);
        int iF2 = sn3.f(context, 12.0f);
        linearLayout.setPadding(iF, iF2, iF, iF2);
        int iF3 = sn3.f(context, 42.0f);
        for (int i : n) {
            View view = new View(context);
            view.setTag(Integer.valueOf(i));
            view.setBackground(q(context, i, false));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, iF3, 1.0f);
            layoutParams.setMargins(iF, 0, iF, 0);
            linearLayout.addView(view, layoutParams);
        }
        return new mz2(linearLayout);
    }

    public void t(boolean z) {
        this.m = z;
    }

    public void u(a aVar) {
        this.c = aVar;
    }

    public final void v(LinearLayout linearLayout, int i) {
        View childAt;
        View childAt2;
        if (this.e == i) {
            return;
        }
        Context context = linearLayout.getContext();
        int i2 = this.e;
        this.e = i;
        if (i2 >= 0 && i2 < n.length && (childAt2 = linearLayout.getChildAt(i2)) != null) {
            sn3.K(childAt2, q(context, ((Integer) childAt2.getTag()).intValue(), false));
        }
        int i3 = this.e;
        if (i3 < 0 || i3 >= n.length || (childAt = linearLayout.getChildAt(i3)) == null) {
            return;
        }
        sn3.K(childAt, q(context, ((Integer) childAt.getTag()).intValue(), true));
    }
}
