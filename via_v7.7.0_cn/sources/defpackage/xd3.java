package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class xd3 {
    public static int A(Context context) {
        return l(context, kb2.q, 16);
    }

    public static Drawable B(Context context) {
        return new yn0().g(m(context)).c(sn3.f(context, 6.0f)).f(sn3.f(context, 12.0f), sn3.f(context, 12.0f)).a();
    }

    public static Drawable C(Context context) {
        int iF = sn3.f(context, 2.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-10894619, -5863456});
        gradientDrawable2.setCornerRadius(iF);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ClipDrawable(gradientDrawable2, 3, 1)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        return layerDrawable;
    }

    public static /* synthetic */ void a(v20 v20Var, int i, int i2, Boolean bool) {
        if (!bool.booleanValue()) {
            i = i2;
        }
        v20Var.c(i);
    }

    public static int b(Context context) {
        return e00.a(context, fb2.c);
    }

    public static Interpolator c() {
        return d52.a(0.2f, 0.2f, 0.8f, 0.8f);
    }

    public static Drawable d(Context context) {
        return s20.e(context, e00.b(context, fb2.e));
    }

    public static int e(Context context) {
        return s20.d(context, kb2.s);
    }

    public static int f(Context context) {
        return e00.a(context, fb2.f);
    }

    public static Drawable g(Context context) {
        return new v20(e00.a(context, fb2.g), s20.d(context, kb2.s));
    }

    public static int h() {
        return sg1.j().e() ? 216 : 204;
    }

    public static Drawable i(Context context) {
        int iM = m(context);
        float dimension = context.getResources().getDimension(kb2.s);
        int iF = sn3.f(context, 1.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setStroke(iF, 813727872);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(dimension);
        gradientDrawable2.setStroke(iF, iM);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        gradientDrawable3.setCornerRadius(dimension);
        gradientDrawable3.setColor(813727872);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(0);
        gradientDrawable4.setCornerRadius(dimension);
        gradientDrawable4.setStroke(iF * 3, 1619034240);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842919, -16842913, -16842912, -16842908}, gradientDrawable);
        stateListDrawable.addState(new int[]{-16842919, R.attr.state_checked, -16842908}, gradientDrawable2);
        stateListDrawable.addState(new int[]{-16842919, R.attr.state_selected, -16842908}, gradientDrawable2);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable3);
        stateListDrawable.addState(new int[]{R.attr.state_focused}, gradientDrawable4);
        return stateListDrawable;
    }

    public static ColorStateList j(Context context, int i) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_enabled, R.attr.state_selected}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[0]}, new int[]{m(context), m(context), i});
    }

    public static int k(Context context, int i, int i2) {
        return context == null ? i2 : e00.a(context, i);
    }

    public static int l(Context context, int i, int i2) {
        return context == null ? i2 : s20.d(context, i);
    }

    public static int m(Context context) {
        return e00.a(context, fb2.h);
    }

    public static int n(Context context) {
        return e00.a(context, fb2.i);
    }

    public static int o(Context context) {
        return k(context, fb2.j, -12303292);
    }

    public static Drawable p(Context context, int i, int i2) {
        Drawable drawableMutate = i33.a(context, i).mutate();
        bo0.b(drawableMutate, i2);
        int iD = s20.d(context, kb2.h);
        drawableMutate.setBounds(0, 0, iD, iD);
        return drawableMutate;
    }

    public static int q(Context context) {
        return e00.a(context, fb2.k);
    }

    public static Drawable r(Context context) {
        int iB = s20.b(context, ib2.l);
        int iM = m(context);
        int iF = sn3.f(context, 5.0f);
        int iF2 = sn3.f(context, 2.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f = iF;
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setColor(iB);
        gradientDrawable.setSize(0, iF2);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(f);
        gradientDrawable2.setColor(iM);
        gradientDrawable2.setSize(0, iF2);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ClipDrawable(gradientDrawable2, 3, 1)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        return layerDrawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void s(View view, final int i, int i2, int i3) {
        final v20 v20Var = new v20(i, i2, i3);
        view.setBackground(v20Var);
        ve blurBackdrop = view instanceof af ? ((af) view).getBlurBackdrop() : null;
        if (blurBackdrop != null) {
            int iA = e00.a(view.getContext(), fb2.g);
            final int iF = yz.f(iA, ((Color.alpha(iA) * h()) + 127) / 255);
            blurBackdrop.g(new Consumer() { // from class: wd3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    xd3.a(v20Var, iF, i, (Boolean) obj);
                }
            });
        }
    }

    public static int t(Context context) {
        return k(context, fb2.l, -7829368);
    }

    public static int u(Context context) {
        return k(context, fb2.m, -16777216);
    }

    public static int v(Context context) {
        return k(context, fb2.n, -12303292);
    }

    public static int w(Context context) {
        return l(context, kb2.o, 32);
    }

    public static int x(Context context) {
        return l(context, kb2.m, 48);
    }

    public static int y(Context context) {
        return l(context, kb2.n, 64);
    }

    public static int z(Context context) {
        return l(context, kb2.p, 24);
    }
}
