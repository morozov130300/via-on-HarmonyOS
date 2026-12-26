package defpackage;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class b11 extends zy2 {
    public String r0 = null;
    public ProgressBar s0;
    public TextView t0;
    public ScrollView u0;
    public pe3 v0;

    public static /* synthetic */ void Y2(b11 b11Var, m22 m22Var) {
        b11Var.s0.setVisibility(8);
        b11Var.u0.setVisibility(0);
        if (!f53.f((String) m22Var.a)) {
            b11Var.v0.setTitle((CharSequence) m22Var.a);
        }
        Object obj = m22Var.b;
        TextView textView = b11Var.t0;
        if (obj != null) {
            textView.setText((CharSequence) obj);
            return;
        }
        textView.setText("Cannot read file at: " + b11Var.r0);
    }

    public static /* synthetic */ m22 Z2(b11 b11Var) {
        String str = b11Var.r0;
        File file = (str == null || str.isEmpty()) ? null : new File(b11Var.r0);
        return m22.a(file != null ? file.getName() : null, t11.M(file));
    }

    public static Bundle b3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("file_path", str);
        return bundle;
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        view.postDelayed(new Runnable() { // from class: y01
            @Override // java.lang.Runnable
            public final void run() {
                this.c.c3();
            }
        }, 200L);
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        yy0 yy0Var = new yy0(F());
        this.u0 = yy0Var;
        yy0Var.setFillViewport(true);
        ce3.g(this.u0);
        ce3.i(this.u0);
        this.t0 = new TextView(F());
        int iF = sn3.f(F(), 16.0f);
        sn3.P(this.t0, iF, iF);
        this.t0.setTextIsSelectable(true);
        this.t0.setTypeface(Typeface.MONOSPACE);
        od3.m(this.t0, xd3.z(F()));
        od3.l(this.t0);
        ce3.p(this.t0, false);
        this.u0.addView(this.t0, -1, -2);
        ProgressBar progressBar = new ProgressBar(F());
        this.s0 = progressBar;
        progressBar.setIndeterminate(false);
        FrameLayout frameLayout = new FrameLayout(F());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this.s0, new FrameLayout.LayoutParams(-2, -2, 17));
        frameLayout.addView(this.u0, -2, -2);
        return frameLayout;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.Xf);
        this.v0 = pe3Var;
    }

    public final void c3() {
        if (l1()) {
            this.s0.setVisibility(0);
            this.u0.setVisibility(8);
            ((c03) nz2.k(new Callable() { // from class: z01
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return b11.Z2(this.c);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: a11
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    b11.Y2(this.c, (m22) obj);
                }
            }, new qx2());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        if (t0() != null) {
            this.r0 = t0().getString("file_path");
        }
    }
}
