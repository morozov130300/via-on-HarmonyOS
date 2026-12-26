package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import mark.via.common.widget.PdfViewer;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class k52 extends zy2 {
    public pe3 r0;
    public PdfViewer s0;
    public r73 t0;
    public TextView u0;
    public int v0;
    public float w0;
    public float x0;
    public boolean y0;
    public final Runnable z0 = new Runnable() { // from class: i52
        @Override // java.lang.Runnable
        public final void run() {
            this.c.d3();
        }
    };

    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    public static /* synthetic */ boolean Z2(k52 k52Var, View view, MotionEvent motionEvent) {
        boolean z;
        k52Var.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    k52Var.f3();
                    if (k52Var.s0.h0()) {
                        k52Var.y0 = true;
                        k52Var.t0.setGestureEnabled(false);
                        if (view.getParent() != null) {
                            view.getParent().requestDisallowInterceptTouchEvent(true);
                            return false;
                        }
                    } else if (motionEvent.getPointerCount() > 1) {
                        k52Var.y0 = true;
                        k52Var.t0.setGestureEnabled(false);
                        if (view.getParent() != null) {
                            view.getParent().requestDisallowInterceptTouchEvent(true);
                            return false;
                        }
                    } else {
                        float x = motionEvent.getX() - k52Var.w0;
                        float y = motionEvent.getY() - k52Var.x0;
                        if (k52Var.y0) {
                            if (Math.abs(x) > Math.abs(y)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            k52Var.t0.setGestureEnabled(z);
                            if (view.getParent() != null) {
                                view.getParent().requestDisallowInterceptTouchEvent(!z);
                                return false;
                            }
                        } else if (Math.abs(x) >= k52Var.v0 || Math.abs(y) >= k52Var.v0) {
                            k52Var.y0 = true;
                            if (Math.abs(x) > Math.abs(y)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            k52Var.t0.setGestureEnabled(z);
                            if (view.getParent() != null) {
                                view.getParent().requestDisallowInterceptTouchEvent(!z);
                                return false;
                            }
                        }
                    }
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        k52Var.y0 = true;
                        k52Var.t0.setGestureEnabled(false);
                        if (view.getParent() != null) {
                            view.getParent().requestDisallowInterceptTouchEvent(true);
                            return false;
                        }
                    }
                }
            }
            k52Var.y0 = false;
            k52Var.t0.setGestureEnabled(true);
            k52Var.e3();
            return false;
        }
        k52Var.w0 = motionEvent.getX();
        k52Var.x0 = motionEvent.getY();
        k52Var.y0 = false;
        k52Var.t0.setGestureEnabled(false);
        if (k52Var.s0.h0() && view.getParent() != null) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
        }
        return false;
    }

    public static /* synthetic */ void a3(k52 k52Var) {
        TextView textView = k52Var.u0;
        if (textView == null || textView.getAlpha() != 0.0f) {
            return;
        }
        k52Var.u0.setVisibility(4);
    }

    public static /* synthetic */ void c3(k52 k52Var, int i, int i2) {
        TextView textView = k52Var.u0;
        if (textView != null) {
            textView.setText((i + 1) + " / " + i2);
        }
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void A1() {
        PdfViewer pdfViewer = this.s0;
        if (pdfViewer != null) {
            pdfViewer.setOnTouchListener(null);
            this.s0.setOnPageChangedListener(new PdfViewer.e() { // from class: h52
                @Override // mark.via.common.widget.PdfViewer.e
                public final void a(int i, int i2) {
                    k52.Y2(i, i2);
                }
            });
        }
        TextView textView = this.u0;
        if (textView != null) {
            textView.removeCallbacks(this.z0);
        }
        this.t0.setGestureEnabled(true);
        super.A1();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0 = (r73) view.findViewById(sn3.a);
        this.v0 = ViewConfiguration.get(F()).getScaledTouchSlop();
        this.s0.setOnPageChangedListener(new PdfViewer.e() { // from class: f52
            @Override // mark.via.common.widget.PdfViewer.e
            public final void a(int i, int i2) {
                k52.c3(this.a, i, i2);
            }
        });
        this.s0.setOnTouchListener(new View.OnTouchListener() { // from class: g52
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return k52.Z2(this.a, view2, motionEvent);
            }
        });
        String string = t0() == null ? null : t0().getString("pdfPath");
        String string2 = t0() != null ? t0().getString("pdfName") : null;
        if (string == null) {
            return;
        }
        Uri uri = Uri.parse(string);
        if (string2 == null) {
            string2 = q01.k(F(), uri);
        }
        this.r0.setTitle(string2);
        this.s0.r0(uri);
    }

    @Override // defpackage.zy2
    public boolean S2() {
        return true;
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(F());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        PdfViewer pdfViewer = new PdfViewer(F());
        this.s0 = pdfViewer;
        pdfViewer.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ce3.j(this.s0, -2134061876);
        if (sg1.j().e() && Build.VERSION.SDK_INT >= 23) {
            this.s0.setForeground(new ColorDrawable(Integer.MIN_VALUE));
        }
        this.u0 = new TextView(F());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388659;
        int iF = sn3.f(F(), 12.0f);
        layoutParams.leftMargin = iF;
        layoutParams.topMargin = iF;
        this.u0.setLayoutParams(layoutParams);
        this.u0.setTextSize(2, 12.0f);
        this.u0.setTextColor(e00.a(F(), fb2.n));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(e00.a(F(), fb2.b));
        gradientDrawable.setCornerRadius(s20.d(F(), kb2.s));
        this.u0.setBackground(gradientDrawable);
        int iF2 = sn3.f(F(), 8.0f);
        int iF3 = sn3.f(F(), 4.0f);
        this.u0.setPadding(iF2, iF3, iF2, iF3);
        this.u0.setAlpha(0.0f);
        this.u0.setVisibility(4);
        frameLayout.addView(this.s0);
        frameLayout.addView(this.u0);
        return frameLayout;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        this.r0 = pe3Var;
        qe3.a(pe3Var, dc2.Ja);
    }

    public final void d3() {
        TextView textView = this.u0;
        if (textView == null) {
            return;
        }
        textView.animate().cancel();
        this.u0.animate().alpha(0.0f).setDuration(220L).withEndAction(new Runnable() { // from class: j52
            @Override // java.lang.Runnable
            public final void run() {
                k52.a3(this.c);
            }
        }).start();
    }

    public final void e3() {
        TextView textView = this.u0;
        if (textView == null) {
            return;
        }
        textView.removeCallbacks(this.z0);
        this.u0.postDelayed(this.z0, 2000L);
    }

    public final void f3() {
        TextView textView = this.u0;
        if (textView == null) {
            return;
        }
        textView.removeCallbacks(this.z0);
        if (this.u0.getVisibility() != 0 || this.u0.getAlpha() < 0.99f) {
            this.u0.animate().cancel();
            if (this.u0.getVisibility() != 0) {
                this.u0.setVisibility(0);
            }
            this.u0.animate().alpha(1.0f).setDuration(120L).start();
        }
    }

    public static /* synthetic */ void Y2(int i, int i2) {
    }
}
