package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ProgressBar;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class u33 {
    public final ProgressBar a;
    public final int b;
    public final int c;
    public ValueAnimator d;
    public int e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ float b;
        public final /* synthetic */ int c;

        public a(int i, float f, int i2) {
            this.a = i;
            this.b = f;
            this.c = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            u33.this.a.setProgress((int) (this.a + (Math.min(this.b * fFloatValue, 1.0f) * (this.c - this.a)) + (fFloatValue * Math.abs(u33.this.c - this.c))));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            u33.this.a.setProgress((int) (((double) this.a) + (Math.pow(((Float) valueAnimator.getAnimatedValue()).floatValue(), 2.0d) * ((double) Math.abs(u33.this.c - this.a)))));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public c(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i = this.a;
            u33.this.a.setProgress((int) (i + (fFloatValue * (this.b - i))));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int a;

        public d(int i) {
            this.a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            u33.this.a.setProgress((int) (this.a + ((u33.this.b - this.a) * fFloatValue)));
            u33.this.a.setAlpha(1.0f - fFloatValue);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u33.this.a.setVisibility(8);
            u33.this.a.setProgress(0);
            u33.this.e = 0;
        }
    }

    public u33(ProgressBar progressBar) {
        if (progressBar == null) {
            di2.a("progressBar can not be null");
            throw null;
        }
        progressBar.setVisibility(8);
        this.a = progressBar;
        this.e = 0;
        int max = progressBar.getMax() * 10;
        this.b = max;
        progressBar.setMax(max);
        this.c = (max / 10) * 8;
    }

    public final void e(int i, int i2, boolean z) {
        if (i >= this.b || i2 == 0 || Math.abs(i - i2) >= this.b / 8) {
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.d.cancel();
                this.a.setAlpha(1.0f);
            }
            this.d = ValueAnimator.ofFloat(0.0f, 1.0f);
            long jAbs = Math.abs(i2 - i);
            int i3 = this.c;
            if (i >= i3) {
                int i4 = this.b;
                ValueAnimator valueAnimator2 = this.d;
                if (i < i4) {
                    valueAnimator2.addUpdateListener(new c(i2, i));
                } else {
                    jAbs /= 2;
                    valueAnimator2.addUpdateListener(new d(i2));
                    this.d.addListener(new e());
                }
            } else if (z || i2 < i) {
                long jAbs2 = ((long) (Math.abs(i3 - i) * 30)) + jAbs;
                this.d.addUpdateListener(new a(i2, jAbs2 / jAbs, i));
                jAbs = jAbs2;
            } else {
                jAbs = Math.abs(i3 - i2) * 30;
                this.d.addUpdateListener(new b(i2));
            }
            this.d.setInterpolator(new DecelerateInterpolator());
            this.d.setDuration(jAbs);
            this.d.start();
        }
    }

    public void f(int i) {
        g(i, false);
    }

    public void g(int i, boolean z) {
        int i2 = i * 10;
        int i3 = this.e;
        if (i3 == 0 && i2 < this.b) {
            this.a.setAlpha(1.0f);
            this.a.setVisibility(0);
            i3 = 1;
            this.e = 1;
        }
        if (i3 != 0) {
            e(i2, this.a.getProgress(), z);
        }
    }
}
