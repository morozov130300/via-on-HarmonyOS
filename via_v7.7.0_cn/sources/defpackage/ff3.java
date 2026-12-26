package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ff3 extends hi1 {
    public static final int c = sn3.j();
    public static final int e = sn3.j();
    public static final int m = sn3.j();
    public static final int n = sn3.j();
    public static final int o = sn3.j();
    public static final int p = sn3.j();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends LinearLayout {
        public a(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends LinearLayout {
        public b(Context context) {
            super(context);
        }

        @Override // android.view.View
        public void onSizeChanged(int i, int i2, int i3, int i4) {
            super.onSizeChanged(i, i2, i3, i4);
            ff3.this.u(this, i);
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, ve3 ve3Var) {
        v(mz2Var, ve3Var.a());
        mz2Var.Q(p).setVisibility(ve3Var.c() ? 0 : 8);
        w((ku) mz2Var.Q(e), ve3Var.b());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void g(mz2 mz2Var, ve3 ve3Var, List list) {
        if (list.isEmpty()) {
            e(mz2Var, ve3Var);
            return;
        }
        int iIntValue = 0;
        for (Object obj : list) {
            if (obj instanceof Integer) {
                iIntValue |= ((Integer) obj).intValue();
            }
        }
        if (iIntValue == 0) {
            return;
        }
        if ((iIntValue & 1) == 1) {
            v(mz2Var, ve3Var.a());
        }
        if ((iIntValue & 2) == 2) {
            ((LinearLayout) mz2Var.Q(p)).setVisibility(ve3Var.c() ? 0 : 8);
        }
        if ((iIntValue & 4) == 4) {
            w((ku) mz2Var.Q(e), ve3Var.b());
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        a aVar = new a(context);
        aVar.setOrientation(1);
        aVar.setDescendantFocusability(393216);
        aVar.setImportantForAccessibility(4);
        aVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(v20.d(s20.b(context, ib2.e), xd3.e(context), sn3.f(context, 2.0f)));
        aVar.addView(linearLayout, -1, sn3.f(context, 300.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setId(c);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, -1, -2);
        View kuVar = new ku(context);
        kuVar.setId(e);
        linearLayout2.addView(kuVar, -1, s20.d(context, kb2.O));
        b bVar = new b(context);
        bVar.setId(p);
        bVar.setVisibility(8);
        int iD = s20.d(context, kb2.F);
        linearLayout2.addView(bVar, -1, iD);
        du duVar = new du(context);
        Drawable drawableF = e00.f(i33.a(context, mb2.s2).mutate(), xd3.o(context));
        int iD2 = s20.d(context, kb2.f);
        drawableF.setBounds(0, 0, iD2, iD2);
        duVar.getIconView().setImageDrawable(drawableF);
        duVar.getTextView().setEllipsize(TextUtils.TruncateAt.END);
        duVar.getTextView().setHorizontalFadingEdgeEnabled(false);
        duVar.getTextView().setText(dc2.Hg);
        duVar.getTextView().setTextColor(xd3.u(context));
        bVar.addView(duVar, 0, -1);
        bVar.addView(new Space(context), 0, -1);
        ImageView imageView = new ImageView(context);
        int i = (iD - iD2) / 2;
        imageView.setPadding(0, i, 0, i);
        ce3.n(imageView);
        imageView.setImageDrawable(i33.a(context, mb2.l));
        bVar.addView(imageView, new LinearLayout.LayoutParams(0, -1, 1.0f));
        View view = new View(context);
        view.setId(o);
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setId(m);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, -1, -2);
        fu fuVar = new fu(context);
        fuVar.setId(n);
        linearLayout3.addView(fuVar, -1, s20.d(context, kb2.b));
        linearLayout.setScaleX(0.8f);
        linearLayout.setScaleY(0.8f);
        return new mz2(aVar);
    }

    public final void t(View view, int i) {
        view.setBackground(new v20(411074688, (i == 2 || i == 3) ? xd3.e(view.getContext()) : 0, i == 1 ? xd3.e(view.getContext()) : 0));
    }

    public final void u(final LinearLayout linearLayout, int i) {
        int i2;
        if (i <= 0) {
            return;
        }
        int iE = sn3.E(linearLayout.getContext(), i);
        if (iE < 420) {
            i2 = iE / 7;
        } else {
            i2 = iE > 900 ? 72 : 60;
        }
        int i3 = iE / i2;
        if (linearLayout.getChildCount() < 1) {
            return;
        }
        View childAt = linearLayout.getChildAt(0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
        layoutParams.weight = Math.max(3, ((i3 - 1) / 2) - 1);
        childAt.setLayoutParams(layoutParams);
        View childAt2 = linearLayout.getChildAt(1);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) childAt.getLayoutParams();
        layoutParams2.weight = Math.max((i3 - layoutParams.weight) - 1.0f, 1.0f);
        childAt2.setLayoutParams(layoutParams2);
        linearLayout.post(new Runnable() { // from class: ef3
            @Override // java.lang.Runnable
            public final void run() {
                linearLayout.requestLayout();
            }
        });
    }

    public final void v(mz2 mz2Var, int i) {
        LinearLayout linearLayout = (LinearLayout) mz2Var.Q(c);
        ku kuVar = (ku) mz2Var.Q(e);
        LinearLayout linearLayout2 = (LinearLayout) mz2Var.Q(m);
        fu fuVar = (fu) mz2Var.Q(n);
        View viewQ = mz2Var.Q(o);
        LinearLayout linearLayout3 = (LinearLayout) mz2Var.Q(p);
        linearLayout.removeAllViews();
        linearLayout2.removeAllViews();
        fuVar.h();
        if (i == 0) {
            linearLayout.addView(kuVar);
            linearLayout2.addView(fuVar);
        } else if (i == 1) {
            fuVar.c(kuVar);
            linearLayout.addView(fuVar);
            linearLayout.addView(linearLayout3);
        } else if (i == 2) {
            linearLayout2.addView(linearLayout3);
            fuVar.c(kuVar);
            linearLayout2.addView(fuVar);
        } else if (i == 3) {
            linearLayout2.addView(kuVar);
            linearLayout2.addView(fuVar);
        }
        x(kuVar, i);
        t(viewQ, i);
    }

    public final void w(ku kuVar, int i) {
        if (i == 0) {
            kuVar.setTitle(kuVar.getContext().getString(dc2.Hg));
        } else if (i == 1) {
            kuVar.setTitle("https://example.com/");
        } else {
            kuVar.setTitle("example.com");
        }
    }

    public final void x(View view, int i) {
        if (i == 0) {
            view.setBackgroundColor(0);
            int iF = sn3.f(view.getContext(), 12.0f);
            view.setPadding(iF, 0, iF, 0);
            return;
        }
        Context context = view.getContext();
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new yn0().g(sg1.j().e() ? 587202559 : 268435456).c(xd3.e(context)).a()});
        int iF2 = sn3.f(context, 4.0f);
        if (i == 3) {
            int i2 = iF2 * 4;
            view.setPadding(i2, 0, i2, 0);
            layerDrawable.setLayerInset(0, i2, iF2, i2, iF2);
        } else {
            view.setPadding(0, 0, 0, 0);
            layerDrawable.setLayerInset(0, iF2, iF2, iF2, iF2);
        }
        sn3.K(view, layerDrawable);
    }
}
