package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ny0 extends FrameLayout {
    public static final int[] M = {3, 5, 80, 83, 85};
    public int A;
    public int B;
    public double C;
    public float D;
    public float E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public final Runnable J;
    public final Runnable K;
    public final Runnable L;
    public final r82 c;
    public final b e;
    public final int[] m;
    public final ImageView[] n;
    public final a o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final c t;
    public final Paint u;
    public final ValueAnimator v;
    public final ValueAnimator w;
    public float x;
    public float y;
    public int z;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(int i, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class b extends ImageView {
        public final ve c;
        public final Paint e;
        public final LayerDrawable m;

        public b(Context context) {
            super(context);
            Paint paint = new Paint(1);
            this.e = paint;
            if (TextUtils.isEmpty(h33.i().j())) {
                this.m = null;
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(fb2.p, typedValue, true);
                paint.setStrokeWidth(typedValue.getFloat());
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setColor(-1);
            } else {
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{i33.a(context, mb2.P0), i33.a(context, mb2.F)});
                this.m = layerDrawable;
                setImageDrawable(layerDrawable);
                setColorFilter(-1);
                c();
            }
            final GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(ny0.this.s);
            setBackground(gradientDrawable);
            animate().setInterpolator(new PathInterpolator(0.2f, 0.7f, 0.2f, 1.0f));
            setElevation(ny0.this.z(3));
            setClipToOutline(true);
            ve veVar = Build.VERSION.SDK_INT >= 31 ? new ve(this, new Consumer() { // from class: oy0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    super/*android.widget.ImageView*/.draw((Canvas) obj);
                }
            }) : null;
            this.c = veVar;
            if (veVar != null) {
                veVar.g(new Consumer() { // from class: py0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        gradientDrawable.setAlpha(((Boolean) obj).booleanValue() ? 180 : 255);
                    }
                });
            }
        }

        public void c() {
            if (this.m != null) {
                int iRound = Math.round(ny0.this.x * 255.0f);
                this.m.getDrawable(0).setAlpha(255 - iRound);
                this.m.getDrawable(1).setAlpha(iRound);
            }
            invalidate();
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            ve veVar = this.c;
            if (veVar != null) {
                veVar.f(canvas);
            } else {
                super.draw(canvas);
            }
        }

        @Override // android.widget.ImageView, android.view.View
        public void onDraw(Canvas canvas) {
            if (this.m != null) {
                super.onDraw(canvas);
                return;
            }
            int iSave = canvas.save();
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            float width = (getWidth() - (getPaddingLeft() * 2)) / 96.0f;
            canvas.scale(width, width);
            float f = 1.0f - ny0.this.x;
            float f2 = ny0.this.x * 27.77f;
            float f3 = f * (-32.73f);
            float f4 = f3 - f2;
            float f5 = 32.73f * f;
            float f6 = 30.55f * f;
            this.e.setAlpha(255);
            float f7 = -f6;
            canvas.drawLine(f4, f7 - f2, f5 + f2, f7 + f2, this.e);
            canvas.drawLine(f4, f6 + f2, (21.82f * f) + f2, f6 - f2, this.e);
            this.e.setAlpha(Math.round(f * 255.0f));
            canvas.drawLine(f3, 0.0f, f5, 0.0f, this.e);
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class c extends xe {
        public final Paint e;
        public final Path m;
        public final Path n;
        public final Rect o;
        public float p;
        public float q;

        public c(Context context) {
            super(context);
            Paint paint = new Paint();
            this.e = paint;
            this.m = new Path();
            this.n = new Path();
            this.o = new Rect();
            setVisibility(4);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(ny0.this.z(48));
            setBackgroundColor(ny0.this.s);
            ve blurBackdrop = getBlurBackdrop();
            if (blurBackdrop != null) {
                blurBackdrop.i(false);
                blurBackdrop.g(new Consumer() { // from class: qy0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.a.getBackground().setAlpha(((Boolean) obj).booleanValue() ? 180 : 255);
                    }
                });
            }
        }

        public void c(int i, int i2) {
            this.o.setEmpty();
            for (ImageView imageView : ny0.this.n) {
                this.o.union(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
            }
            Rect rect = this.o;
            layout(rect.left, rect.top, rect.right, rect.bottom);
            Rect rect2 = this.o;
            this.p = i - rect2.left;
            this.q = i2 - rect2.top;
            this.m.rewind();
            this.m.addArc(this.p - ny0.this.z, this.q - ny0.this.z, this.p + ny0.this.z, this.q + ny0.this.z, ny0.this.B, (float) (ny0.this.C * ((double) (ny0.this.n.length - 1))));
            this.e.getFillPath(this.m, this.n);
            invalidate();
        }

        @Override // defpackage.xe, android.view.View
        public void draw(Canvas canvas) {
            Canvas canvas2;
            if (ny0.this.x > 0.0f) {
                int iSave = canvas.save();
                canvas.clipPath(this.n);
                if (ny0.this.x < 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(ny0.this.x * 255.0f));
                } else {
                    canvas2 = canvas;
                }
                super.draw(canvas2);
                canvas2.restoreToCount(iSave);
            } else {
                canvas2 = canvas;
            }
            if (ny0.this.I >= 0) {
                double radians = Math.toRadians(((double) ny0.this.B) + (((double) ny0.this.y) * ny0.this.C));
                canvas2.drawCircle(this.p + (ny0.this.z * ((float) Math.cos(radians))), this.q + (ny0.this.z * ((float) Math.sin(radians))), ny0.this.z(20), ny0.this.u);
            }
        }
    }

    public ny0(Context context, r82 r82Var, View.OnClickListener onClickListener, final a aVar) {
        super(context);
        int[] iArr = new int[5];
        this.m = iArr;
        this.n = new ImageView[iArr.length];
        this.u = new Paint(1);
        this.v = new ValueAnimator();
        this.w = new ValueAnimator();
        this.I = -1;
        this.J = new Runnable() { // from class: gy0
            @Override // java.lang.Runnable
            public final void run() {
                this.c.s();
            }
        };
        this.K = new Runnable() { // from class: hy0
            @Override // java.lang.Runnable
            public final void run() {
                this.c.H();
            }
        };
        this.L = new Runnable() { // from class: iy0
            @Override // java.lang.Runnable
            public final void run() {
                this.c.w();
            }
        };
        this.c = r82Var;
        this.o = aVar;
        this.s = getResources().getColor(ib2.a);
        this.p = ViewConfiguration.get(context).getScaledTouchSlop();
        this.q = z(24);
        this.r = z(60);
        this.A = r82Var.O();
        c cVar = onClickListener == null ? null : new c(context);
        this.t = cVar;
        if (cVar != null) {
            addView(cVar);
        }
        int iA = onClickListener == null ? e00.a(context, fb2.j) : -1;
        for (final int i = 0; i < this.n.length; i++) {
            ImageView imageView = new ImageView(context);
            r(imageView);
            imageView.setColorFilter(iA);
            this.n[i] = imageView;
            if (onClickListener == null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: jy0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ny0 ny0Var = this.a;
                        ny0.a aVar2 = aVar;
                        int i2 = i;
                        aVar2.a(i2, ny0Var.m[i2]);
                    }
                });
            } else {
                imageView.setVisibility(4);
                imageView.setImportantForAccessibility(2);
            }
        }
        if (onClickListener == null) {
            this.e = null;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setStroke(z(1), s20.b(context, ib2.e));
            gradientDrawable.setCornerRadius(z(24));
            setBackground(gradientDrawable);
            return;
        }
        this.u.setColor(xd3.m(context));
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        this.v.setInterpolator(decelerateInterpolator);
        this.v.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ky0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ny0.f(this.a, valueAnimator);
            }
        });
        this.w.setDuration(75L);
        this.w.setInterpolator(decelerateInterpolator);
        this.w.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ly0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ny0.g(this.a, valueAnimator);
            }
        });
        b bVar = new b(context);
        this.e = bVar;
        r(bVar);
        bVar.setId(ub2.F);
        bVar.setContentDescription(context.getString(dc2.Q5));
        bVar.setOnClickListener(onClickListener);
        bVar.setOnTouchListener(new View.OnTouchListener() { // from class: my0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.a.I(view, motionEvent);
            }
        });
    }

    public static /* synthetic */ void f(ny0 ny0Var, ValueAnimator valueAnimator) {
        ny0Var.getClass();
        ny0Var.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void g(ny0 ny0Var, ValueAnimator valueAnimator) {
        ny0Var.getClass();
        ny0Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ny0Var.t.invalidate();
    }

    private void setProgress(float f) {
        ve blurBackdrop;
        float f2 = this.x;
        if (f2 == f) {
            return;
        }
        if ((f2 == 0.0f || f == 0.0f) && (blurBackdrop = this.t.getBlurBackdrop()) != null) {
            blurBackdrop.i(f > 0.0f);
        }
        this.x = f;
        this.e.c();
        J();
        if (this.H) {
            invalidate();
        }
    }

    public final void A(boolean z) {
        this.F = false;
        removeCallbacks(this.J);
        removeCallbacks(this.K);
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.G = false;
        if (this.H) {
            this.H = false;
            float f = this.x;
            if (f > 0.0f && f < 1.0f) {
                invalidate();
            }
            this.w.cancel();
            if (z) {
                this.y = this.I;
                if (this.v.isStarted() || this.x > 0.0f) {
                    this.v.cancel();
                    this.v.setFloatValues(this.x, 0.0f);
                    this.v.setDuration(80L);
                    this.v.start();
                }
                J();
                if (this.I >= 0) {
                    postDelayed(this.L, 135L);
                }
            }
        }
    }

    public final int B(float f, float f2) {
        int i = this.I;
        int i2 = this.q;
        float f3 = i < 0 ? i2 : i2 * 0.75f;
        if ((f * f) + (f2 * f2) < f3 * f3) {
            return -1;
        }
        double degrees = Math.toDegrees(Math.atan2(f2, f)) - ((double) this.B);
        double d = this.C;
        double d2 = ((degrees + (d / 2.0d)) + 720.0d) % 360.0d;
        int i3 = this.I;
        if (i3 >= 0) {
            double dAbs = Math.abs(d2 - ((((double) i3) + 0.5d) * d));
            double dMin = Math.min(dAbs, 360.0d - dAbs);
            double d3 = this.C;
            if (dMin < 0.7d * d3) {
                return this.I;
            }
            d = d3;
        }
        int i4 = (int) (d2 / d);
        if (i4 < this.n.length) {
            return i4;
        }
        return -1;
    }

    public final void C() {
        int i = this.A;
        boolean z = (i & 80) != 0;
        int i2 = i & 7;
        boolean z2 = z && i2 != 0;
        int iZ = z(z2 ? 136 : 96);
        int height = getHeight();
        int iZ2 = (z ? height - this.r : height / 2) - z(24);
        int width = getWidth();
        int iMin = Math.min(iZ, Math.min(iZ2, (i2 == 0 ? width / 2 : width - this.r) - z(24)));
        this.z = iMin;
        this.z = Math.max(0, iMin);
        int iX = x(this.A);
        int iY = y(this.A);
        D(this.e, iX, iY);
        this.C = (z2 ? 90.0d : 180.0d) / ((double) (this.n.length - 1));
        this.B = z ? i2 == 3 ? 270 : 180 : i2 == 3 ? -90 : 90;
        for (int i3 = 0; i3 < this.n.length; i3++) {
            double radians = Math.toRadians(((double) this.B) + (((double) i3) * this.C));
            D(this.n[i3], ((int) Math.round(((double) this.z) * Math.cos(radians))) + iX, ((int) Math.round(((double) this.z) * Math.sin(radians))) + iY);
        }
        this.t.c(iX, iY);
    }

    public final void D(View view, int i, int i2) {
        int measuredWidth = i - (view.getMeasuredWidth() / 2);
        int measuredHeight = i2 - (view.getMeasuredHeight() / 2);
        view.layout(measuredWidth, measuredHeight, view.getMeasuredWidth() + measuredWidth, view.getMeasuredHeight() + measuredHeight);
    }

    public void E(boolean z) {
        if (!z || this.F) {
            v();
        }
    }

    public final void F(int i) {
        if (this.I == i) {
            return;
        }
        this.w.cancel();
        if (i >= 0) {
            if (this.I < 0 || this.x <= 0.0f) {
                this.y = i;
            } else {
                this.w.setFloatValues(this.y, i);
                this.w.start();
            }
            performHapticFeedback(4);
        }
        this.I = i;
        float f = this.x;
        if (f == 1.0f) {
            this.t.invalidate();
        } else if (f > 0.0f) {
            J();
        }
    }

    public final void G() {
        float x = this.e.getX();
        float y = this.e.getY();
        float width = (this.e.getWidth() / 2) + x;
        float height = (this.e.getHeight() / 2) + y;
        int i = this.A;
        float f = Float.MAX_VALUE;
        for (int i2 : M) {
            float fX = width - x(i2);
            float fY = height - y(i2);
            float f2 = (fX * fX) + (fY * fY);
            if (f2 < f) {
                i = i2;
                f = f2;
            }
        }
        if (i != this.A) {
            this.A = i;
            this.c.h2(i);
            C();
            this.e.setX(x);
            this.e.setY(y);
        }
        this.e.animate().translationX(0.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(Math.round(Math.min(1.0f, ((float) Math.sqrt(f)) / z(280)) * 160.0f) + 180).start();
    }

    public final void H() {
        this.v.setFloatValues(this.x, 1.0f);
        this.v.setDuration(110L);
        this.v.start();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x00af  */
    public final boolean I(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            w();
            this.F = true;
            this.D = motionEvent.getRawX();
            this.E = motionEvent.getRawY();
            getParent().requestDisallowInterceptTouchEvent(true);
            postDelayed(this.J, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (!this.F) {
            return true;
        }
        if (actionMasked == 5 || actionMasked == 3) {
            v();
            return true;
        }
        float rawX = motionEvent.getRawX() - this.D;
        float rawY = motionEvent.getRawY() - this.E;
        if (this.G) {
            float width = (this.e.getWidth() * 0.14999998f) / 2.0f;
            b bVar = this.e;
            bVar.setTranslationX(Math.max(width - bVar.getLeft(), Math.min((getWidth() - this.e.getRight()) - width, rawX)));
            b bVar2 = this.e;
            bVar2.setTranslationY(Math.max(width - bVar2.getTop(), Math.min((getHeight() - this.e.getBottom()) - width, rawY)));
        } else {
            boolean z = this.H;
            if (z) {
                if (!z) {
                    this.H = true;
                    removeCallbacks(this.J);
                    u();
                    postDelayed(this.K, 180L);
                }
                F(B(motionEvent.getX() - (this.e.getWidth() / 2.0f), motionEvent.getY() - (this.e.getHeight() / 2.0f)));
            } else {
                float f = (rawX * rawX) + (rawY * rawY);
                int i = this.p;
                if (f > i * i) {
                    if (!z) {
                        this.H = true;
                        removeCallbacks(this.J);
                        u();
                        postDelayed(this.K, 180L);
                    }
                    F(B(motionEvent.getX() - (this.e.getWidth() / 2.0f), motionEvent.getY() - (this.e.getHeight() / 2.0f)));
                }
            }
        }
        if (actionMasked == 1) {
            boolean z2 = this.G;
            boolean z3 = (z2 || this.H) ? false : true;
            int i2 = this.I;
            if (z2) {
                G();
            }
            A(true);
            if (z3) {
                view.performClick();
            } else if (i2 >= 0) {
                this.o.a(i2, this.m[i2]);
            }
        }
        return true;
    }

    public final void J() {
        int i = 0;
        boolean z = this.I >= 0 && !this.H;
        int i2 = 0;
        while (true) {
            ImageView[] imageViewArr = this.n;
            int i3 = 4;
            if (i2 >= imageViewArr.length) {
                break;
            }
            boolean z2 = i2 == this.I;
            ImageView imageView = imageViewArr[i2];
            if (this.x > 0.0f || (z && z2)) {
                i3 = 0;
            }
            imageView.setVisibility(i3);
            this.n[i2].setAlpha(z2 ? 1.0f : this.x);
            i2++;
        }
        c cVar = this.t;
        if (this.x <= 0.0f && !z) {
            i = 4;
        }
        cVar.setVisibility(i);
        this.t.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int saveCount = canvas.getSaveCount();
        if (this.H) {
            float f = this.x;
            if (f > 0.0f && f < 1.0f) {
                canvas.save();
                float f2 = (this.x * 0.04f) + 0.96f;
                canvas.scale(f2, f2, this.e.getLeft() + (this.e.getWidth() / 2.0f), this.e.getTop() + (this.e.getHeight() / 2.0f));
            }
        }
        super.dispatchDraw(canvas);
        canvas.restoreToCount(saveCount);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        v();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.e != null) {
            if (z) {
                v();
            }
            C();
            return;
        }
        int i5 = 0;
        while (true) {
            ImageView[] imageViewArr = this.n;
            if (i5 >= imageViewArr.length) {
                return;
            }
            ImageView imageView = imageViewArr[i5];
            int width = (getWidth() * i5) / this.n.length;
            i5++;
            imageView.layout(width, 0, (getWidth() * i5) / this.n.length, getHeight());
        }
    }

    public final void r(ImageView imageView) {
        int iZ = z(13);
        imageView.setPadding(iZ, iZ, iZ, iZ);
        addView(imageView, z(48), z(48));
    }

    public final void s() {
        this.G = true;
        performHapticFeedback(0);
        this.e.animate().cancel();
        this.D -= this.e.getTranslationX();
        this.E -= this.e.getTranslationY();
        this.e.animate().scaleX(1.15f).scaleY(1.15f).setDuration(120L).start();
    }

    public final void t(int i, int i2) {
        ImageView imageView = this.n[i];
        if (this.m[i] != i2 || imageView.getDrawable() == null) {
            Drawable drawableA = a12.a(getContext(), i2);
            if (drawableA == null) {
                drawableA = a12.a(getContext(), 0);
                i2 = 0;
            }
            this.m[i] = i2;
            imageView.setImageDrawable(drawableA);
            imageView.setContentDescription(a12.b(getContext(), i2));
        }
    }

    public void u() {
        t(0, this.c.q0());
        t(1, this.c.b2());
        t(2, this.c.n1());
        t(3, this.c.r2());
        t(4, this.c.Y0());
    }

    public final void v() {
        if (this.e == null) {
            return;
        }
        if (this.F) {
            A(false);
        }
        this.e.animate().cancel();
        this.e.setTranslationX(0.0f);
        this.e.setTranslationY(0.0f);
        this.e.setScaleX(1.0f);
        this.e.setScaleY(1.0f);
        this.v.cancel();
        w();
        setProgress(0.0f);
    }

    public final void w() {
        if (this.I < 0) {
            return;
        }
        removeCallbacks(this.L);
        this.I = -1;
        J();
    }

    public final int x(int i) {
        int i2 = i & 7;
        if (i2 == 0) {
            return getWidth() / 2;
        }
        return i2 == 3 ? this.r : getWidth() - this.r;
    }

    public final int y(int i) {
        return (i & 80) != 0 ? getHeight() - this.r : getHeight() / 2;
    }

    public final int z(int i) {
        return sn3.f(getContext(), i);
    }
}
