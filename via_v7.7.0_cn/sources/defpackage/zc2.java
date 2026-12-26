package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zc2 extends LinearLayout {
    public ImageView c;
    public ImageView e;
    public ImageView m;
    public boolean n;
    public a o;
    public ObjectAnimator p;
    public int q;
    public float r;
    public float s;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(int i);
    }

    public zc2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e();
    }

    public static /* synthetic */ void a(zc2 zc2Var, View view) {
        a aVar = zc2Var.o;
        if (aVar != null) {
            aVar.a(zc2Var.n ? 2 : 1);
        }
    }

    public static /* synthetic */ void b(zc2 zc2Var, View view) {
        a aVar = zc2Var.o;
        if (aVar != null) {
            aVar.a(4);
        }
    }

    public static /* synthetic */ void c(zc2 zc2Var, View view) {
        a aVar = zc2Var.o;
        if (aVar != null) {
            aVar.a(3);
        }
    }

    public final ImageView d(int i) {
        ImageView imageView = new ImageView(getContext());
        int iF = sn3.f(getContext(), 7.0f);
        sn3.P(imageView, iF, iF);
        imageView.setImageDrawable(i33.a(getContext(), i));
        ce3.n(imageView);
        return imageView;
    }

    public final void e() {
        this.q = sn3.f(getContext(), 4.0f) + s20.d(getContext(), kb2.F) + Math.max(s20.d(getContext(), kb2.O), s20.d(getContext(), kb2.b));
        setOrientation(0);
        float fD = s20.d(getContext(), kb2.s);
        sn3.K(this, new yn0().g(e00.a(getContext(), fb2.c)).d(0.0f, fD, fD, 0.0f).a());
        int iF = sn3.f(getContext(), 36.0f);
        ImageView imageViewD = d(mb2.A1);
        this.c = imageViewD;
        imageViewD.setContentDescription(getContext().getString(dc2.Wa));
        this.e = d(mb2.r1);
        ImageView imageViewD2 = d(mb2.F);
        this.m = imageViewD2;
        imageViewD2.setContentDescription(getContext().getString(dc2.Rd));
        this.c.setOnClickListener(new View.OnClickListener() { // from class: wc2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zc2.b(this.a, view);
            }
        });
        this.e.setOnClickListener(new View.OnClickListener() { // from class: xc2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zc2.a(this.a, view);
            }
        });
        this.m.setOnClickListener(new View.OnClickListener() { // from class: yc2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zc2.c(this.a, view);
            }
        });
        addView(this.c, iF, iF);
        addView(this.e, iF, iF);
        addView(this.m, iF, iF);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.r = motionEvent.getRawX();
            this.s = motionEvent.getRawY();
        } else if (action == 2 && Math.abs(motionEvent.getRawX() - this.r) < Math.abs(motionEvent.getRawY() - this.s)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
        } else {
            if (action != 2) {
                return true;
            }
            setTranslationY(Math.max(this.q, Math.min(getTranslationY() + (rawY - this.s), (viewGroup.getHeight() - getHeight()) - this.q)));
            this.r = rawX;
            this.s = rawY;
        }
        return true;
    }

    public void setCallback(a aVar) {
        this.o = aVar;
    }

    public void setPlaying(boolean z) {
        if (this.n == z) {
            return;
        }
        this.n = z;
        ObjectAnimator objectAnimator = this.p;
        if (z) {
            if (objectAnimator == null) {
                ImageView imageView = this.c;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", imageView.getRotation(), this.c.getRotation() + 360.0f);
                this.p = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(3000L);
                this.p.setRepeatCount(-1);
                this.p.setInterpolator(new LinearInterpolator());
                this.p.start();
            }
        } else if (objectAnimator != null) {
            if (objectAnimator.isStarted()) {
                this.p.cancel();
            }
            this.p = null;
        }
        ImageView imageView2 = this.e;
        imageView2.setImageDrawable(i33.a(imageView2.getContext(), z ? mb2.o1 : mb2.r1));
        this.e.setContentDescription(getContext().getString(z ? dc2.D3 : dc2.E3));
        int i = z ? 8 : 0;
        if (this.m.getVisibility() != i) {
            this.m.setVisibility(i);
        }
    }

    public zc2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public zc2(Context context) {
        this(context, null);
    }
}
