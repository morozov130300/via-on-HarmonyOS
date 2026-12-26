package defpackage;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class nq extends FrameLayout {
    public RelativeLayout c;
    public kf e;
    public ProgressBar m;
    public View n;
    public FrameLayout o;
    public LinearLayout p;
    public LinearLayout q;
    public ImageView r;
    public u33 s;
    public hf3 t;
    public kk u;

    public nq(Context context) {
        super(context);
        this.u = new kk();
        e();
    }

    public boolean c() {
        return this.u.c();
    }

    public boolean d() {
        if (this.n.getVisibility() == 8) {
            return false;
        }
        this.e.setDescendantFocusability(262144);
        nm3.c(this.n).a(0.0f).d(getResources().getInteger(wb2.b)).i(new Runnable() { // from class: mq
            @Override // java.lang.Runnable
            public final void run() {
                this.c.n.setVisibility(8);
            }
        }).f();
        return true;
    }

    public final void e() {
        int i = ub2.x2;
        int i2 = ub2.E1;
        int i3 = ub2.d0;
        int i4 = ub2.W;
        int i5 = ub2.C2;
        this.c = new RelativeLayout(getContext());
        this.e = new kf(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(3, i);
        layoutParams.addRule(2, i2);
        layoutParams.alignWithParent = true;
        this.e.setId(i3);
        this.m = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, sn3.f(getContext(), 3.0f));
        layoutParams2.addRule(3, i);
        layoutParams2.alignWithParent = true;
        this.m.setBackgroundColor(0);
        this.m.setProgress(0);
        this.m.setMax(100);
        this.m.setIndeterminate(false);
        this.m.setVisibility(8);
        this.m.setProgressDrawable(xd3.C(getContext()));
        this.n = new View(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.addRule(3, i);
        layoutParams3.addRule(2, i2);
        layoutParams3.alignWithParent = true;
        this.n.setId(i5);
        this.n.setBackgroundColor(-16777216);
        this.n.setContentDescription(getContext().getString(dc2.l6));
        this.n.setAlpha(0.0f);
        this.n.setVisibility(8);
        this.o = new FrameLayout(getContext());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams4.addRule(3, i);
        layoutParams4.addRule(2, i2);
        this.o.setId(i4);
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.p = linearLayout;
        linearLayout.setId(i);
        this.p.setOrientation(1);
        this.q = new LinearLayout(getContext());
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(12);
        this.q.setId(i2);
        this.q.setBackgroundColor(e00.a(getContext(), fb2.c));
        this.q.setOrientation(1);
        this.r = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(s20.d(getContext(), kb2.w), s20.d(getContext(), kb2.u));
        layoutParams6.addRule(15);
        layoutParams6.setMarginStart(s20.d(getContext(), kb2.v));
        int iF = sn3.f(getContext(), 20.0f);
        sn3.P(this.r, iF, iF);
        this.r.setContentDescription(getContext().getString(dc2.Rc));
        this.r.setBackgroundResource(mb2.u2);
        this.r.setVisibility(4);
        sn3.O(-1, this.r);
        this.r.setElevation(sn3.f(getContext(), 12.0f));
        this.c.addView(this.e, layoutParams);
        this.c.addView(this.m, layoutParams2);
        this.c.addView(this.n, layoutParams3);
        this.c.addView(this.o, layoutParams4);
        this.c.addView(this.p, -1, -2);
        this.c.addView(this.q, layoutParams5);
        this.c.addView(this.r, layoutParams6);
        if (Build.VERSION.SDK_INT >= 31) {
            hf3 hf3Var = new hf3(getContext());
            this.t = hf3Var;
            addView(hf3Var);
        }
        addView(this.c, -1, -1);
        this.s = new u33(this.m);
    }

    public void f(int i, boolean z) {
        Window windowS;
        this.u.f(i);
        if (z || this.t == null || (windowS = sn3.s(getContext())) == null) {
            return;
        }
        if (i == 0 && (i = sg1.j().Y()) == -1) {
            i = xd3.b(getContext());
        }
        if (Color.alpha(i) < 255) {
            i = yz.c(i, xd3.b(getContext()));
        }
        this.t.setBackgroundColor(i);
        windowS.setBackgroundDrawable(new ColorDrawable(i));
    }

    public boolean g() {
        if (this.n.getVisibility() == 0) {
            return false;
        }
        this.e.setDescendantFocusability(393216);
        this.e.clearFocus();
        nm3.c(this.n).a(0.12f).d(getResources().getInteger(wb2.b)).j(new Runnable() { // from class: lq
            @Override // java.lang.Runnable
            public final void run() {
                this.c.n.setVisibility(0);
            }
        }).f();
        return true;
    }

    public void h() {
        hf3 hf3Var = this.t;
        if (hf3Var != null) {
            if (this.u != hf3Var.getDrawable()) {
                f(this.u.b(), false);
                this.t.setImageDrawable(this.u);
                this.t.c();
                he3.a("set view background", new Object[0]);
                return;
            }
            return;
        }
        Window windowS = sn3.s(getContext());
        if (windowS == null || this.u == windowS.getDecorView().getBackground()) {
            return;
        }
        kk kkVarA = this.u.a(xd3.b(getContext()));
        this.u = kkVarA;
        windowS.setBackgroundDrawable(kkVarA);
        he3.a("set window background", new Object[0]);
    }

    public void setNightModeEnabled(boolean z) {
        this.m.setProgressDrawable(xd3.C(getContext()));
    }

    public void setProgress(int i) {
        this.s.f(i);
    }

    public void setWindowBackgroundImage(Drawable drawable) {
        this.u.e(drawable);
        hf3 hf3Var = this.t;
        if (hf3Var != null) {
            hf3Var.c();
        }
    }

    public void setWindowFilterColor(int i) {
        this.u.g(i);
    }
}
