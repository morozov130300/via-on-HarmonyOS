package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class r61 extends Handler {
    public static volatile r61 b;
    public q61 a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public final /* synthetic */ View c;

        public a(View view) {
            this.c = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Runnable {
        public final /* synthetic */ ViewGroup c;
        public final /* synthetic */ View e;

        public b(ViewGroup viewGroup, View view) {
            this.c = viewGroup;
            this.e = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.removeView(this.e);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends AnimatorListenerAdapter {
        public final /* synthetic */ Runnable a;

        public c(Runnable runnable) {
            this.a = runnable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.a.run();
        }
    }

    public r61() {
        super(Looper.getMainLooper());
    }

    public static AnimatorSet c(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", 20.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.setDuration(180L);
        animatorSet.setInterpolator(AnimationUtils.loadInterpolator(view.getContext(), xb2.a));
        animatorSet.start();
        return animatorSet;
    }

    public static AnimatorSet d(View view, Runnable runnable) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", 20.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.setDuration(180L);
        animatorSet.setInterpolator(AnimationUtils.loadInterpolator(view.getContext(), xb2.b));
        animatorSet.addListener(new c(runnable));
        animatorSet.start();
        return animatorSet;
    }

    public static r61 e() {
        if (b == null) {
            synchronized (r61.class) {
                try {
                    if (b == null) {
                        b = new r61();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public void a(q61 q61Var) {
        removeMessages(1);
        removeMessages(16);
        f(false);
        if (q61Var == null || q61Var.o() || q61Var.p()) {
            return;
        }
        this.a = q61Var;
        sendMessage(obtainMessage(1));
    }

    public final void b() {
        q61 q61Var = this.a;
        if (q61Var == null || q61Var.o() || this.a.p()) {
            return;
        }
        ViewGroup viewGroupM = this.a.m();
        View viewN = this.a.n();
        try {
            viewGroupM.addView(viewN);
            c(viewN);
            viewN.postDelayed(new a(viewN), 30L);
        } catch (Exception e) {
            he3.b(e);
        }
        sendMessageDelayed(obtainMessage(16), this.a.l());
    }

    public void f(boolean z) {
        q61 q61Var = this.a;
        if (q61Var == null || q61Var.o()) {
            return;
        }
        ViewGroup viewGroupM = this.a.m();
        View viewN = this.a.n();
        if (this.a.p() && z) {
            d(viewN, new b(viewGroupM, viewN));
        } else {
            viewGroupM.removeView(viewN);
        }
        this.a.g();
        this.a = null;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            b();
        } else if (i != 16) {
            super.handleMessage(message);
        } else {
            f(true);
        }
    }
}
