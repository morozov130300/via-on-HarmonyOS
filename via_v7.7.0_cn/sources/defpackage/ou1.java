package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ou1 extends ag2 {
    public st1 v0;
    public final r82 u0 = sg1.j();
    public View w0 = null;

    public static List g3(Context context) {
        ex2 ex2Var = new ex2(context, ou1.class, dc2.Qc, dc2.B8);
        ex2Var.b(1, dc2.A8, new String[0]);
        ex2Var.b(2, dc2.L5, new String[0]);
        return ex2Var.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h3(View view, int i, u73 u73Var) {
        if (u73Var.d() == 2) {
            u73Var.k(!u73Var.j());
            if (u73Var.j() && !this.u0.f2().t() && Build.VERSION.SDK_INT < 29) {
                ab2.p(F(), dc2.qb, mb2.r2);
            }
            this.u0.N(u73Var.j());
            this.v0.m(i);
            xh3.e().o(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i3(View view, int i, jc3 jc3Var) {
        if (jc3Var.d() == 1) {
            j3();
        }
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jc3(1, U0(dc2.A8)));
        arrayList.add(new u73(2, U0(dc2.L5), U0(dc2.M5), this.u0.L2()));
        st1 st1Var = new st1(arrayList);
        this.v0 = st1Var;
        st1Var.L(jc3.class, new lc3(new gz1() { // from class: mu1
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.i3(view2, i, (jc3) obj);
            }
        }));
        this.v0.L(u73.class, new w73(new gz1() { // from class: nu1
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.h3(view2, i, (u73) obj);
            }
        }));
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(null);
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.B8);
    }

    public final View f3() {
        View view = this.w0;
        if (view == null) {
            LinearLayout linearLayout = new LinearLayout(F());
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            linearLayout.setOrientation(1);
            FrameLayout frameLayout = new FrameLayout(F());
            int iF = sn3.f(F(), 22.0f);
            int iF2 = sn3.f(F(), 16.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(iF, iF2, iF, iF2);
            TextView textView = new TextView(F());
            sn3.P(textView, 0, sn3.f(F(), 32.0f));
            textView.setText(m6.a());
            textView.setGravity(17);
            textView.setTextSize(0, xd3.w(F()));
            textView.setTextColor(e00.a(F(), fb2.m));
            SeekBar seekBar = new SeekBar(new ContextThemeWrapper(f0(), fc2.j));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.setMargins(iF2, 0, iF2, iF2);
            sn3.P(seekBar, iF2, 0);
            seekBar.setMax(154);
            ce3.h(seekBar);
            seekBar.setMinimumHeight(sn3.f(F(), 2.0f));
            seekBar.setOnSeekBarChangeListener(new a(frameLayout));
            frameLayout.addView(textView, -1, -2);
            linearLayout.addView(frameLayout, layoutParams);
            linearLayout.addView(seekBar, layoutParams2);
            seekBar.setProgress(this.u0.g2());
            this.w0 = linearLayout;
        } else {
            ((ViewGroup) view.getParent()).removeView(this.w0);
        }
        return this.w0;
    }

    public final void j3() {
        com.tuyafeng.support.dialog.a.m(F()).B(f3()).m0();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ FrameLayout a;

        public a(FrameLayout frameLayout) {
            this.a = frameLayout;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            this.a.setForeground(new yn0().c(s20.d(ou1.this.F(), kb2.s)).g(Color.argb(i, 0, 0, 0)).a());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            ou1.this.u0.T0(seekBar.getProgress());
            xh3.e().o(true);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
