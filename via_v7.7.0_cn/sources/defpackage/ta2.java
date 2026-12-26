package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ta2 extends ob {
    public ImageView E0;
    public Bitmap F0;
    public final x1 G0 = q52.d(this, dc2.xa, new Runnable() { // from class: na2
        @Override // java.lang.Runnable
        public final void run() {
            this.c.q3();
        }
    });

    public static /* synthetic */ Boolean i3(ta2 ta2Var) {
        OutputStream outputStreamL;
        ta2Var.getClass();
        Uri uriC = q01.c(ta2Var.F(), Environment.DIRECTORY_DOWNLOADS, "qrcode-" + new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis())) + ".png", "image/png");
        if (uriC == null || (outputStreamL = q01.l(ta2Var.F(), uriC)) == null) {
            return null;
        }
        boolean z = false;
        try {
            try {
                if (ta2Var.F0.compress(Bitmap.CompressFormat.PNG, 100, outputStreamL)) {
                    un0.g(ta2Var.F(), uriC);
                    z = true;
                }
            } catch (Exception e) {
                he3.j(e);
            }
            return Boolean.valueOf(z);
        } finally {
            df1.a(outputStreamL);
        }
    }

    public static /* synthetic */ void j3(ta2 ta2Var, Bitmap bitmap) {
        ta2Var.F0 = bitmap;
        ta2Var.E0.setImageBitmap(bitmap);
    }

    public static /* synthetic */ Bitmap k3(String str) {
        int i = 512;
        while (i < str.length()) {
            i *= 2;
        }
        return rr3.a(str, i);
    }

    public static /* synthetic */ void m3(ta2 ta2Var, Boolean bool) {
        ta2Var.getClass();
        if (!bool.booleanValue()) {
            ab2.p(ta2Var.F(), dc2.x9, mb2.r2);
        } else {
            ab2.p(ta2Var.F(), dc2.Wb, mb2.J1);
            ta2Var.T2();
        }
    }

    public static ta2 o3(String str) {
        return p3(str, 0);
    }

    public static ta2 p3(String str, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putInt("caption", i);
        ta2 ta2Var = new ta2();
        ta2Var.D2(bundle);
        return ta2Var;
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        if (W2() == null || W2().getWindow() == null) {
            return;
        }
        W2().getWindow().setLayout(n3(), -2);
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        final String string = w2().getString("url");
        if (string == null || string.isEmpty()) {
            T2();
        } else {
            ((as1) pr1.i(new Callable() { // from class: pa2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ta2.k3(string);
                }
            }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: qa2
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    ta2.j3(this.c, (Bitmap) obj);
                }
            }, new qx2());
        }
    }

    public final int n3() {
        return (int) Math.min(sn3.l(F()) * 0.72f, sn3.f(F(), 420.0f));
    }

    public final void q3() {
        if (this.F0 == null) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 || i < 23 || s20.g(F(), "android.permission.WRITE_EXTERNAL_STORAGE")) {
            ((c03) nz2.k(new Callable() { // from class: ra2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ta2.i3(this.c);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: sa2
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    ta2.m3(this.c, (Boolean) obj);
                }
            }, new c73());
            return;
        }
        try {
            this.G0.a("android.permission.WRITE_EXTERNAL_STORAGE");
        } catch (Exception e) {
            he3.j(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iF = sn3.f(F(), 6.0f);
        this.E0 = new w20(F(), sn3.f(F(), 16.0f));
        int i = w2().getInt("caption");
        TextView textView = new TextView(F());
        sn3.P(textView, 0, sn3.f(F(), 14.0f));
        textView.setGravity(17);
        if (i != 0) {
            textView.setTextIsSelectable(true);
            textView.setText(i);
            textView.setTextColor(xd3.u(F()));
            int i2 = iF * 2;
            textView.setPadding(i2, iF, i2, textView.getPaddingBottom());
        } else {
            textView.setBackground(s20.e(F(), mb2.d));
            textView.setText(dc2.Ub);
            textView.setTextColor(xd3.m(F()));
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setOnClickListener(new View.OnClickListener() { // from class: oa2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.q3();
                }
            });
        }
        textView.setTextSize(0, xd3.w(F()));
        od3.d(textView);
        LinearLayout linearLayout = new LinearLayout(F());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, n3() - (iF * 2));
        layoutParams.setMargins(iF, iF, iF, iF);
        linearLayout.addView(this.E0, layoutParams);
        linearLayout.addView(textView, -1, -2);
        if (i == 0) {
            return linearLayout;
        }
        ScrollView scrollView = new ScrollView(F());
        scrollView.addView(linearLayout);
        return scrollView;
    }
}
