package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class s5 extends hi1 {
    public static final int m = sn3.j();
    public static final int n = sn3.j();
    public static final int o = sn3.j();
    public c c;
    public d e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            if (s5.this.c != null) {
                s5.this.c.a(view);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return s5.this.e != null && s5.this.e.a(view);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        void a(View view);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface d {
        boolean a(View view);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class e extends TextView {
        public final ValueAnimator c;
        public final Matrix e;
        public LinearGradient m;

        public e(Context context) {
            super(context);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.c = valueAnimatorOfFloat;
            this.e = new Matrix();
            valueAnimatorOfFloat.setDuration(850L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: t5
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.a.invalidate();
                }
            });
        }

        public void c() {
            int currentTextColor = getCurrentTextColor();
            this.m = new LinearGradient(0.0f, 0.0f, getTextSize() * 3.0f, 0.0f, currentTextColor | (-16777216), currentTextColor & 16777215, Shader.TileMode.CLAMP);
            this.c.start();
        }

        @Override // android.view.View
        public void onDetachedFromWindow() {
            this.c.cancel();
            super.onDetachedFromWindow();
        }

        @Override // android.widget.TextView, android.view.View
        public void onDraw(Canvas canvas) {
            if (!this.c.isRunning()) {
                super.onDraw(canvas);
                return;
            }
            float textSize = getTextSize() * 3.0f;
            float lineLeft = getLayout().getLineCount() == 1 ? getLayout().getLineLeft(0) : 0.0f;
            this.e.setTranslate((lineLeft - textSize) + ((((getLayout().getLineCount() == 1 ? getLayout().getLineRight(0) : getWidth()) - lineLeft) + textSize) * this.c.getAnimatedFraction()), 0.0f);
            this.m.setLocalMatrix(this.e);
            getPaint().setShader(this.m);
            super.onDraw(canvas);
            getPaint().setShader(null);
        }
    }

    public static /* synthetic */ void p(e eVar, q5 q5Var, View view) {
        eVar.c.cancel();
        boolean zE = q5Var.e();
        eVar.setText(q5Var.d());
        if (zE) {
            eVar.c();
        }
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void e(mz2 mz2Var, final q5 q5Var) {
        int i = m;
        mz2Var.Y(i, q5Var.c());
        final e eVar = (e) mz2Var.Q(n);
        eVar.c.cancel();
        eVar.setText(q5Var.d());
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: r5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s5.p(eVar, q5Var, view);
            }
        };
        mz2Var.Q(i).setOnClickListener(onClickListener);
        eVar.setOnClickListener(onClickListener);
        int i2 = o;
        mz2Var.X(i2, q5Var.b());
        mz2Var.V(i2, q5Var.a());
        mz2Var.Q(i2).setOnClickListener(new a());
        mz2Var.Q(i2).setOnLongClickListener(new b());
    }

    @Override // defpackage.hi1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public mz2 h(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        int iF = sn3.f(context, 24.0f);
        linearLayout.setPadding(0, iF, 0, iF);
        ImageView imageView = new ImageView(context);
        imageView.setId(o);
        int iF2 = sn3.f(context, 60.0f);
        linearLayout.addView(imageView, iF2, iF2);
        TextView textView = new TextView(context);
        textView.setId(m);
        textView.setGravity(17);
        od3.l(textView);
        od3.m(textView, xd3.x(context));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        od3.d(textView);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = sn3.f(context, 12.0f);
        linearLayout.addView(textView, layoutParams);
        e eVar = new e(context);
        eVar.setId(n);
        eVar.setGravity(17);
        od3.m(eVar, xd3.w(context));
        eVar.setTextColor(xd3.u(context));
        eVar.setTypeface(Typeface.create("sans-serif-condensed", 0));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = sn3.f(context, 2.0f);
        linearLayout.addView(eVar, layoutParams2);
        return new mz2(linearLayout);
    }

    public void u(c cVar) {
        this.c = cVar;
    }

    public void v(d dVar) {
        this.e = dVar;
    }
}
