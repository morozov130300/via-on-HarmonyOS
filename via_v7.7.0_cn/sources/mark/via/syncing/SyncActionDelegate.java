package mark.via.syncing;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import defpackage.j1;
import defpackage.k1;
import defpackage.l1;
import defpackage.mz2;
import defpackage.pf0;
import defpackage.qf0;
import defpackage.ql1;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
final class SyncActionDelegate extends l1 implements qf0 {
    public ObjectAnimator o;
    public mz2 p;
    public boolean q;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.setRotation(0.0f);
            this.a.setEnabled(true);
            SyncActionDelegate.this.o = null;
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void m(mz2 mz2Var) {
        this.p = mz2Var;
        if (mz2Var.a.isEnabled()) {
            return;
        }
        D(mz2Var.Q(k1.m));
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void n(mz2 mz2Var) {
        if (this.p == mz2Var) {
            this.p = null;
        }
        C(mz2Var.Q(k1.m));
    }

    public final void C(View view) {
        ObjectAnimator objectAnimator = this.o;
        if (objectAnimator != null && objectAnimator.getTarget() == view) {
            this.o.cancel();
            this.o = null;
        }
        view.setRotation(0.0f);
    }

    public final void D(View view) {
        if (this.q) {
            ObjectAnimator objectAnimator = this.o;
            if (objectAnimator != null) {
                if (objectAnimator.getTarget() == view && this.o.getRepeatCount() == -1) {
                    return;
                } else {
                    this.o.cancel();
                }
            }
            view.setEnabled(false);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION, 0.0f, 360.0f);
            this.o = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1000L);
            this.o.setInterpolator(new LinearInterpolator());
            this.o.setRepeatCount(-1);
            this.o.start();
        }
    }

    @Override // defpackage.qf0
    public /* synthetic */ void c(ql1 ql1Var) {
        pf0.f(this, ql1Var);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void d(ql1 ql1Var) {
        pf0.e(this, ql1Var);
    }

    @Override // defpackage.qf0
    public void f(ql1 ql1Var) {
        this.q = false;
        mz2 mz2Var = this.p;
        if (mz2Var != null) {
            C(mz2Var.Q(k1.m));
        }
    }

    @Override // defpackage.qf0
    public /* synthetic */ void i(ql1 ql1Var) {
        pf0.b(this, ql1Var);
    }

    @Override // defpackage.qf0
    public void j(ql1 ql1Var) {
        this.q = true;
        mz2 mz2Var = this.p;
        if (mz2Var == null || mz2Var.a.isEnabled()) {
            return;
        }
        D(this.p.Q(k1.m));
    }

    @Override // defpackage.qf0
    public /* synthetic */ void k(ql1 ql1Var) {
        pf0.a(this, ql1Var);
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, j1 j1Var) {
        super.e(mz2Var, j1Var);
        View viewQ = mz2Var.Q(k1.m);
        if (j1Var.f()) {
            if (viewQ.isAttachedToWindow()) {
                D(viewQ);
                return;
            }
            return;
        }
        ObjectAnimator objectAnimator = this.o;
        if (objectAnimator == null || objectAnimator.getTarget() != viewQ) {
            return;
        }
        if (!j1Var.l()) {
            C(viewQ);
            viewQ.setEnabled(false);
            return;
        }
        viewQ.setEnabled(false);
        if (this.o.getRepeatCount() != -1) {
            return;
        }
        this.o.cancel();
        float rotation = viewQ.getRotation() % 360.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewQ, (Property<View, Float>) View.ROTATION, rotation, 360.0f);
        this.o = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration((long) ((360.0f - rotation) * 1.5f));
        this.o.setInterpolator(new DecelerateInterpolator());
        this.o.addListener(new a(viewQ));
        this.o.start();
    }
}
