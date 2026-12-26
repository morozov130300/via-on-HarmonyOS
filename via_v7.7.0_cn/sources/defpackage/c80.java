package defpackage;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class c80 extends pb {
    public TextView o0;
    public TextView p0;
    public TextView q0;

    public static Bundle U2(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("code", i);
        return bundle;
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        V2(t0() == null ? 0 : t0().getInt("code"));
    }

    public final void T2() {
        f0().finish();
        System.exit(0);
    }

    public final void V2(int i) {
        TextView textView = this.o0;
        if (i == 1) {
            textView.setText(dc2.i8);
            this.p0.setText(dc2.Y6);
            this.p0.setOnClickListener(new View.OnClickListener() { // from class: z70
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m6.e(this.a.f0(), "com.google.android.webview");
                }
            });
        } else {
            textView.setText(dc2.I2);
            this.p0.setText(dc2.J2);
            this.p0.setOnClickListener(new View.OnClickListener() { // from class: a80
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m6.i(this.a.F());
                }
            });
        }
        this.q0.setOnClickListener(new View.OnClickListener() { // from class: b80
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.T2();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.o0 = new TextView(F());
        int iF = sn3.f(F(), 32.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        layoutParams.addRule(14);
        layoutParams.setMargins(iF, sn3.f(F(), 12.0f), iF, sn3.f(F(), 24.0f));
        this.o0.setId(ub2.u);
        this.o0.setMaxWidth(sn3.f(F(), 300.0f));
        this.o0.setMinWidth(sn3.f(F(), 120.0f));
        this.o0.setTextSize(0, xd3.x(F()));
        this.o0.setTextColor(e00.a(F(), fb2.m));
        this.o0.setGravity(17);
        TextView textView = new TextView(F());
        int iF2 = sn3.f(F(), 16.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(2, this.o0.getId());
        layoutParams2.addRule(18, this.o0.getId());
        layoutParams2.addRule(19, this.o0.getId());
        layoutParams2.setMargins(iF2, 0, iF2, 0);
        textView.setTextSize(0, xd3.y(F()));
        textView.setTextColor(e00.a(F(), fb2.m));
        textView.setText(dc2.Y8);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        this.p0 = new TextView(F());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(3, this.o0.getId());
        layoutParams3.addRule(18, this.o0.getId());
        layoutParams3.addRule(19, this.o0.getId());
        this.p0.setId(ub2.v);
        this.p0.setBackground(new yn0().c(s20.d(F(), kb2.s)).g(xd3.m(F())).h(xd3.n(F())).a());
        int iF3 = sn3.f(F(), 12.0f);
        sn3.P(this.p0, iF3, iF3);
        this.p0.setTextSize(0, xd3.x(F()));
        this.p0.setTextColor(e00.a(F(), fb2.k));
        this.p0.setGravity(17);
        this.q0 = new TextView(F());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(3, this.p0.getId());
        layoutParams4.addRule(18, this.o0.getId());
        layoutParams4.addRule(19, this.o0.getId());
        layoutParams4.topMargin = sn3.f(F(), 8.0f);
        this.q0.setBackgroundResource(mb2.c);
        int iF4 = sn3.f(F(), 12.0f);
        sn3.P(this.q0, iF4, iF4);
        this.q0.setTextSize(0, xd3.x(F()));
        this.q0.setTextColor(e00.a(F(), fb2.m));
        this.q0.setText(dc2.H2);
        this.q0.setGravity(17);
        RelativeLayout relativeLayout = new RelativeLayout(F());
        relativeLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        relativeLayout.addView(textView, layoutParams2);
        relativeLayout.addView(this.o0, layoutParams);
        relativeLayout.addView(this.p0, layoutParams3);
        relativeLayout.addView(this.q0, layoutParams4);
        od3.f(relativeLayout);
        return relativeLayout;
    }
}
