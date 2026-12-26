package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cm3 extends f5 implements wy0.c {
    public final wy0 w;

    public cm3(Context context) {
        super(context);
        this.w = new wy0.b(this).e(TypedValue.applyDimension(1, 4.0f, context.getResources().getDisplayMetrics())).a();
    }

    @Override // wy0.c
    public int a() {
        return super.computeVerticalScrollRange();
    }

    @Override // android.view.View
    public boolean awakenScrollBars() {
        return this.w.c();
    }

    @Override // wy0.c
    public void b(MotionEvent motionEvent) {
        l(motionEvent);
    }

    @Override // wy0.c
    public int c() {
        return super.computeVerticalScrollExtent();
    }

    @Override // wy0.c
    public int d() {
        return super.computeVerticalScrollOffset();
    }

    @Override // android.webkit.WebView
    public void destroy() {
        lk0.e(this);
        super.destroy();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.w.e(canvas);
    }

    @Override // wy0.c
    public wy0 getFastScrollDelegate() {
        return this.w;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.w.j();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.w.l(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // defpackage.f5, android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.w.n(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        wy0 wy0Var = this.w;
        if (wy0Var != null) {
            wy0Var.p(view, i);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.w.q(i);
    }

    public boolean r() {
        return this.w.h();
    }

    @Override // wy0.c
    public View getFastScrollableView() {
        return this;
    }
}
