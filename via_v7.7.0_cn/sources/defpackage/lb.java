package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class lb extends Fragment {
    public View o0;
    public int p0 = 8388693;
    public int q0 = -2;
    public int r0 = -2;

    public static /* synthetic */ void Q2(lb lbVar, int i) {
        lbVar.getClass();
        lbVar.o0.setLayoutParams(new FrameLayout.LayoutParams(lbVar.q0, lbVar.r0, i));
        lbVar.W2();
        nm3.c(lbVar.o0).a(1.0f).d(120L).f();
    }

    public static /* synthetic */ void R2(lb lbVar) {
        View view;
        if (lbVar.d1() && (view = lbVar.o0) != null && view.isAttachedToWindow()) {
            lbVar.U2();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        nm3.Z(this.o0, S2());
        this.o0.post(new Runnable() { // from class: jb
            @Override // java.lang.Runnable
            public final void run() {
                lb.R2(this.c);
            }
        });
    }

    public CharSequence S2() {
        return U0(dc2.Z);
    }

    public abstract View T2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    public void U2() {
        sn3.G(this.o0);
    }

    public void V2(final int i) {
        if (this.p0 == i || this.o0 == null) {
            return;
        }
        this.p0 = i;
        if (t0() != null) {
            t0().putInt("gravity", i);
        }
        nm3.c(this.o0).a(0.0f).d(120L).i(new Runnable() { // from class: kb
            @Override // java.lang.Runnable
            public final void run() {
                lb.Q2(this.c, i);
            }
        }).f();
    }

    public final void W2() {
        boolean z = (this.p0 & 80) == 80;
        int iE = xd3.e(F());
        boolean z2 = t0() != null && t0().getBoolean("homepage");
        xd3.s(this.o0, e00.a(F(), fb2.d), (z2 || z) ? iE : 0, (z2 || !z) ? iE : 0);
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        Bundle bundleT0 = t0();
        if (bundleT0 == null || bundleT0.isEmpty()) {
            return;
        }
        this.p0 = bundleT0.getInt("gravity", this.p0);
        this.q0 = bundleT0.getInt("width", this.q0);
        this.r0 = bundleT0.getInt("height", this.r0);
    }

    @Override // androidx.fragment.app.Fragment
    public Animation u1(int i, boolean z, int i2) {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public Animator v1(int i, boolean z, int i2) {
        ObjectAnimator objectAnimatorOfFloat;
        if (X0() == null) {
            return null;
        }
        boolean z2 = (this.p0 & 80) == 80;
        ObjectAnimator objectAnimatorOfFloat2 = z ? ObjectAnimator.ofFloat(X0(), "alpha", 0.0f, 1.0f) : ObjectAnimator.ofFloat(X0(), "alpha", 1.0f, 0.0f);
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(X0(), "translationY", z2 ? 120.0f : -120.0f, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(X0(), "translationY", 0.0f, z2 ? 120.0f : -120.0f);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat);
        animatorSet.setDuration(160L);
        animatorSet.setInterpolator(AnimationUtils.loadInterpolator(F(), z ? xb2.a : xb2.b));
        return animatorSet;
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(F());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        View viewT2 = T2(layoutInflater, viewGroup, bundle);
        this.o0 = viewT2;
        frameLayout.addView(viewT2, new FrameLayout.LayoutParams(this.q0, this.r0, this.p0));
        W2();
        return frameLayout;
    }
}
