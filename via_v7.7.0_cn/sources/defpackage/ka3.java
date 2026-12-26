package defpackage;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ka3 {
    public final FrameLayout a;
    public final LinearLayout b;
    public final TextView c;
    public final FrameLayout d;
    public final Runnable e = new Runnable() { // from class: ia3
        @Override // java.lang.Runnable
        public final void run() {
            this.c.i();
        }
    };
    public AnimatorSet f;
    public AnimatorSet g;
    public AnimatorSet h;
    public AnimatorSet i;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ka3.this.d.getChildAt(1).setVisibility(4);
            this.a.performHapticFeedback(3);
        }
    }

    public ka3(View view) {
        Context context = view.getContext();
        this.a = (FrameLayout) view.getRootView().findViewById(R.id.content);
        ze zeVarH = q61.h(context);
        this.b = zeVarH;
        zeVarH.setGravity(16);
        zeVarH.setLayoutDirection(0);
        zeVarH.setPadding(g(20), g(14), g(20), g(14));
        zeVarH.setImportantForAccessibility(4);
        TextView textViewK = k(context);
        this.c = textViewK;
        textViewK.setTextDirection(3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        frameLayout.setLayoutDirection(so1.b(context) ? 1 : 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.rightMargin = g(12);
        zeVarH.addView(frameLayout, layoutParams);
        zeVarH.addView(textViewK, new LinearLayout.LayoutParams(-2, -2));
    }

    public final void c(int i, d5 d5Var) {
        LinearLayout linearLayout;
        Context context = this.b.getContext();
        if (i < this.d.getChildCount()) {
            linearLayout = (LinearLayout) this.d.getChildAt(i);
        } else {
            linearLayout = new LinearLayout(context);
            linearLayout.setBaselineAligned(false);
            linearLayout.setGravity(16);
            linearLayout.addView(new ImageView(context), new LinearLayout.LayoutParams(g(20), g(20)));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams.setMarginStart(g(8));
            linearLayout.addView(k(context), layoutParams);
            this.d.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2, 16));
        }
        if (Integer.valueOf(d5Var.getId()).equals(linearLayout.getTag())) {
            return;
        }
        linearLayout.setTag(Integer.valueOf(d5Var.getId()));
        cz0.d(linearLayout.getChildAt(0), d5Var.getUrl(), d5Var.t(), e00.f(i33.b(context, mb2.s2), e00.a(context, fb2.o)));
        String strG = uu.G(d5Var.getTitle(), d5Var.getUrl());
        if (TextUtils.isEmpty(strG)) {
            strG = d5Var.getUrl();
        }
        TextView textView = (TextView) linearLayout.getChildAt(1);
        if (TextUtils.isEmpty(strG)) {
            strG = context.getString(dc2.rf);
        }
        textView.setText(strG);
    }

    public final void d() {
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.h.cancel();
            this.h = null;
        }
        AnimatorSet animatorSet2 = this.f;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
            this.f.cancel();
            this.f = null;
        }
    }

    public final void e() {
        AnimatorSet animatorSet = this.i;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.i = null;
            this.d.getChildAt(0).setAlpha(1.0f);
            this.d.getChildAt(1).setAlpha(1.0f);
            this.d.getChildAt(1).setVisibility(4);
        }
    }

    public void f() {
        this.b.removeCallbacks(this.e);
        d();
        AnimatorSet animatorSet = this.g;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g = null;
        }
        e();
        this.a.removeView(this.b);
        for (int i = 0; i < this.d.getChildCount(); i++) {
            LinearLayout linearLayout = (LinearLayout) this.d.getChildAt(i);
            linearLayout.setTag(null);
            cz0.g(linearLayout.getChildAt(0));
        }
    }

    public final int g(int i) {
        return sn3.f(this.b.getContext(), i);
    }

    public void h(View view, List list, int i) {
        if (j()) {
            if (list.size() < 2 || i < 0 || i >= list.size()) {
                f();
                return;
            }
            if (this.i != null && Integer.valueOf(((d5) list.get(i)).getId()).equals(this.d.getChildAt(1).getTag())) {
                this.b.removeCallbacks(this.e);
                this.b.postDelayed(this.e, 500L);
                return;
            }
            e();
            View childAt = this.d.getChildAt(0);
            if (!Integer.valueOf(((d5) list.get(i)).getId()).equals(childAt.getTag()) || childAt.getTranslationX() == 0.0f) {
                l(view, list, i, 0, 0.0f);
            } else {
                d();
                this.c.setText((i + 1) + "/" + list.size());
                float width = (-Math.signum(childAt.getTranslationX())) * ((float) (this.d.getWidth() + g(24)));
                AnimatorSet animatorSet = new AnimatorSet();
                this.f = animatorSet;
                animatorSet.playTogether(ObjectAnimator.ofFloat(childAt, "translationX", 0.0f), ObjectAnimator.ofFloat(childAt, "alpha", 1.0f), ObjectAnimator.ofFloat(this.d.getChildAt(1), "translationX", width), ObjectAnimator.ofFloat(this.d.getChildAt(1), "alpha", 0.0f));
                this.f.setDuration(120L);
                this.f.setInterpolator(new DecelerateInterpolator());
                this.f.addListener(new a(view));
                this.f.start();
            }
            this.b.removeCallbacks(this.e);
            this.b.postDelayed(this.e, 500L);
        }
    }

    public final void i() {
        AnimatorSet animatorSet = this.g;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h = r61.d(this.b, new Runnable() { // from class: ja3
            @Override // java.lang.Runnable
            public final void run() {
                this.c.f();
            }
        });
    }

    public boolean j() {
        return this.b.getParent() != null;
    }

    public final TextView k(Context context) {
        TextView textView = new TextView(context);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        od3.m(textView, xd3.w(context));
        textView.setTypeface(od3.i());
        textView.setTextColor(e00.a(context, fb2.o));
        return textView;
    }

    public boolean l(View view, List list, int i, int i2, float f) {
        float f2;
        this.b.removeCallbacks(this.e);
        if (this.f != null || this.h != null) {
            d();
            AnimatorSet animatorSet = this.g;
            if (animatorSet == null || !animatorSet.isRunning()) {
                this.b.setAlpha(1.0f);
                this.b.setTranslationY(0.0f);
            }
        }
        if (list.size() < 2 || i < 0 || i >= list.size()) {
            f();
            return false;
        }
        int i3 = i + i2;
        int size = (list.size() + i3) % list.size();
        boolean z = i2 != 0 && Math.abs(f) > 1.0f;
        StringBuilder sb = new StringBuilder();
        sb.append(z ? size + 1 : i + 1);
        sb.append("/");
        sb.append(list.size());
        String string = sb.toString();
        boolean z2 = z && !(j() && string.contentEquals(this.c.getText()));
        if (!string.contentEquals(this.c.getText())) {
            this.c.setText(string);
        }
        boolean z3 = j() && Integer.valueOf(((d5) list.get(i)).getId()).equals(this.d.getChildAt(0).getTag());
        float translationX = z3 ? this.d.getChildAt(0).getTranslationX() : 0.0f;
        if (!z3 && this.i != null) {
            e();
            this.d.getChildAt(0).setTranslationX(0.0f);
        }
        c(0, (d5) list.get(i));
        c(1, (d5) list.get(size));
        Rect rect = new Rect();
        this.a.getWindowVisibleDisplayFrame(rect);
        int iMin = Math.min(g(300), Math.min(this.a.getWidth(), rect.width()) - g(96));
        if (this.b.isLayoutRequested() || this.b.getWidth() != iMin) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            LinearLayout linearLayout = this.b;
            linearLayout.layout(linearLayout.getLeft(), this.b.getTop(), this.b.getLeft() + iMin, this.b.getTop() + this.b.getMeasuredHeight());
        }
        int measuredHeight = this.b.getMeasuredHeight();
        float fSignum = Math.signum(f) * (so1.b(view.getContext()) ? -1 : 1);
        float fMin = (i2 == 0 || (!z && translationX * fSignum < 0.0f)) ? 0.0f : Math.min(1.0f, Math.max(0.0f, (Math.abs(f) - 0.15f) / 0.85f));
        boolean z4 = z2 | (translationX != 0.0f && fMin == 0.0f);
        View childAt = this.d.getChildAt(0);
        View childAt2 = this.d.getChildAt(1);
        boolean z5 = i3 < 0 || i3 >= list.size();
        if (!z5 || !z) {
            f2 = 0.0f;
            e();
            int width = this.d.getWidth() + g(24);
            childAt.setTranslationX(fSignum * fMin * (z5 ? g(24) : width));
            childAt.setAlpha(z5 ? 1.0f : 1.0f - fMin);
            childAt2.setAlpha(fMin);
            childAt2.setTranslationX(fSignum * (fMin - 1.0f) * width);
            childAt2.setVisibility((z5 || fMin == 0.0f) ? 4 : 0);
        } else if (z4 || this.i == null) {
            e();
            if (!j()) {
                childAt.setTranslationX(g(24) * fSignum);
                childAt.setAlpha(1.0f);
            }
            childAt2.setVisibility(0);
            childAt2.setAlpha(0.0f);
            childAt2.setTranslationX((-fSignum) * g(24));
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(ObjectAnimator.ofFloat(childAt, "translationX", fSignum * g(40)), ObjectAnimator.ofFloat(childAt, "alpha", 0.0f));
            f2 = 0.0f;
            animatorSet2.setDuration(90L);
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f), ObjectAnimator.ofFloat(childAt2, "alpha", 1.0f));
            animatorSet3.setDuration(150L);
            AnimatorSet animatorSet4 = new AnimatorSet();
            this.i = animatorSet4;
            animatorSet4.playSequentially(animatorSet2, animatorSet3);
            this.i.setInterpolator(new DecelerateInterpolator());
            this.i.start();
        } else {
            f2 = 0.0f;
        }
        eq3 eq3VarY = nm3.y(this.a);
        int i4 = eq3VarY == null ? 0 : eq3VarY.f(eq3.m.c()).d;
        int iMax = Math.max(0, (this.a.getHeight() - (i4 > 0 ? i4 + g(32) : g(120))) - measuredHeight);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        if (j()) {
            if (layoutParams.width == iMin && layoutParams.topMargin == iMax) {
                return z4;
            }
            layoutParams.width = iMin;
            layoutParams.topMargin = iMax;
            this.b.setLayoutParams(layoutParams);
            return z4;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iMin, -2, 49);
        layoutParams2.topMargin = iMax;
        this.a.addView(this.b, layoutParams2);
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(f2);
        this.g = r61.c(this.b);
        return z4;
    }
}
