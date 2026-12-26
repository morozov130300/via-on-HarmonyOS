package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ku extends LinearLayout {
    public ImageView c;
    public ImageView e;
    public ImageView m;
    public TextView n;
    public View.OnClickListener o;
    public View.OnLongClickListener p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public Runnable v;
    public WeakReference w;
    public static final int x = ub2.A2;
    public static final int y = ub2.z2;
    public static final int z = ub2.y2;
    public static final int A = ub2.B2;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            if (ku.this.o != null) {
                ku.this.o.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return ku.this.p != null && ku.this.p.onLongClick(view);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ku.this.c.setScaleX(1.0f);
            ku.this.c.setScaleY(1.0f);
        }
    }

    public ku(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.v = null;
        this.w = null;
        k();
    }

    public static /* synthetic */ void d(ku kuVar, ValueAnimator valueAnimator) {
        kuVar.getClass();
        float f = Float.parseFloat(valueAnimator.getAnimatedValue().toString());
        kuVar.c.setScaleX(f);
        kuVar.c.setScaleY(f);
    }

    public final ImageView h(int i, int i2, int i3, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        Context context = getContext();
        ImageView imageView = new ImageView(context);
        imageView.setId(i);
        imageView.setContentDescription(context.getString(i3));
        imageView.setLayoutParams(new LinearLayout.LayoutParams(s20.d(context, kb2.N), -1));
        sn3.P(imageView, s20.d(context, kb2.M), 0);
        imageView.setBackgroundResource(mb2.e);
        imageView.setImageDrawable(i33.a(context, i2));
        imageView.setOnClickListener(onClickListener);
        imageView.setOnLongClickListener(onLongClickListener);
        ce3.n(imageView);
        return imageView;
    }

    public final TextView i(View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        Context context = getContext();
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        textView.setId(A);
        textView.setBackgroundResource(mb2.a);
        textView.setGravity(16);
        textView.setTextColor(e00.a(context, fb2.m));
        textView.setTextSize(0, xd3.x(context));
        textView.setText(dc2.r6);
        textView.setOnClickListener(onClickListener);
        textView.setOnLongClickListener(onLongClickListener);
        ce3.o(textView);
        ce3.q(textView);
        return textView;
    }

    public final void j() {
        WeakReference weakReference = this.w;
        if (weakReference == null) {
            return;
        }
        ValueAnimator valueAnimator = (ValueAnimator) weakReference.get();
        if (valueAnimator == null) {
            this.w = null;
        } else {
            valueAnimator.cancel();
            this.w = null;
        }
    }

    public final void k() {
        setOrientation(0);
        a aVar = new a();
        b bVar = new b();
        this.c = h(x, mb2.O1, dc2.ld, aVar, bVar);
        ImageView imageViewH = h(y, mb2.F1, dc2.Bb, aVar, bVar);
        this.e = imageViewH;
        imageViewH.setVisibility(8);
        this.m = h(z, mb2.C1, dc2.K9, aVar, bVar);
        this.n = i(aVar, bVar);
        addView(this.c);
        addView(this.n);
        addView(this.e);
        addView(this.m);
    }

    public boolean l() {
        return this.r;
    }

    public boolean m() {
        return this.u;
    }

    public boolean n() {
        return this.s;
    }

    public final void o() {
        j();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.15f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ju
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ku.d(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.setInterpolator(xd3.c());
        valueAnimatorOfFloat.setDuration(1200L);
        valueAnimatorOfFloat.start();
        this.w = new WeakReference(valueAnimatorOfFloat);
    }

    public void p(int i, int i2) {
        sn3.O(i, (ImageView) findViewById(y), (ImageView) findViewById(z), (ImageView) findViewById(x));
        this.n.setTextColor(i2);
    }

    public void q(boolean z2, boolean z3) {
        if (z2 == this.r && z3 == this.s) {
            return;
        }
        this.r = z2;
        this.s = z3;
        if (z2) {
            this.m.setImageDrawable(i33.a(getContext(), mb2.F));
            this.m.setContentDescription(getContext().getString(dc2.K9));
            return;
        }
        ImageView imageView = this.m;
        if (z3) {
            imageView.setImageDrawable(i33.a(getContext(), mb2.K1));
            this.m.setContentDescription(getContext().getString(dc2.ac));
        } else {
            imageView.setImageDrawable(i33.a(getContext(), mb2.C1));
            this.m.setContentDescription(getContext().getString(dc2.K9));
        }
    }

    public void r(boolean z2, boolean z3) {
        nm3.c(this.e).b();
        if (!z3) {
            this.e.setVisibility(z2 ? 8 : 0);
            return;
        }
        ImageView imageView = this.e;
        if (z2) {
            nm3.c(imageView).g(this.e.getWidth()).a(0.0f).d(150L).e(xd3.c()).i(new Runnable() { // from class: gu
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.e.setVisibility(8);
                }
            }).f();
        } else {
            nm3.c(imageView).g(0.0f).a(1.0f).d(150L).e(xd3.c()).j(new Runnable() { // from class: hu
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.e.setVisibility(0);
                }
            }).f();
        }
    }

    public void s(boolean z2, boolean z3) {
        if (this.q == z2 && (!z2 || this.t == z3)) {
            this.t = z3;
            return;
        }
        this.t = z3;
        this.q = !z2;
        setSecureCnnection(z2);
    }

    public void setIncognitoModeEnabled(boolean z2) {
        if (z2 == this.t) {
            return;
        }
        this.t = z2;
        boolean z3 = this.q;
        this.q = !z3;
        setSecureCnnection(z3);
    }

    public void setOnItemClickListener(View.OnClickListener onClickListener) {
        this.o = onClickListener;
    }

    public void setOnItemLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.p = onLongClickListener;
    }

    public void setSecureCnnection(boolean z2) {
        if (this.u || this.q != z2) {
            this.u = false;
            this.q = z2;
            this.c.setContentDescription(getContext().getString(dc2.ld));
            if (this.t && this.q) {
                this.c.setImageDrawable(i33.a(getContext(), mb2.F0));
            } else {
                boolean z3 = this.q;
                ImageView imageView = this.c;
                if (z3) {
                    imageView.setImageDrawable(i33.a(getContext(), mb2.L0));
                } else {
                    imageView.setImageDrawable(i33.a(getContext(), mb2.O1));
                }
            }
            if (this.v != null) {
                j();
                this.c.removeCallbacks(this.v);
                this.v = null;
            }
        }
    }

    public void setTitle(String str) {
        if (this.n.getText() == null || this.n.getText().equals(str)) {
            return;
        }
        this.n.setText(str);
    }

    public void t(boolean z2) {
        if (z2 || this.u) {
            this.u = z2;
            if (!z2) {
                boolean z3 = this.q;
                this.q = !z3;
                setSecureCnnection(z3);
                return;
            }
            this.c.setContentDescription(getContext().getString(dc2.bd));
            this.c.setImageDrawable(i33.a(getContext(), mb2.B1));
            Runnable runnable = this.v;
            if (runnable != null) {
                this.c.removeCallbacks(runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: iu
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.t(false);
                }
            };
            this.v = runnable2;
            this.c.postDelayed(runnable2, 3000L);
            o();
        }
    }

    public ku(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ku(Context context) {
        this(context, null);
    }
}
