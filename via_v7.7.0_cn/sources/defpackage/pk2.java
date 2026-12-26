package defpackage;

import android.R;
import android.content.ActivityNotFoundException;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Insets;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.tuyafeng.scanner.BarcodeView;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class pk2 extends pb {
    public FrameLayout p0;
    public ae0 q0;
    public ImageView r0;
    public ImageView s0;
    public TextView t0;
    public String u0;
    public final s73 o0 = new a(this);
    public boolean v0 = false;
    public boolean w0 = true;
    public boolean x0 = true;
    public boolean y0 = false;
    public final za z0 = new b();
    public final x1 A0 = t2(new p73(), new o1() { // from class: ek2
        @Override // defpackage.o1
        public final void a(Object obj) {
            pk2.a3(this.a, (Uri) obj);
        }
    });
    public final x1 B0 = t2(new v1(), new o1() { // from class: gk2
        @Override // defpackage.o1
        public final void a(Object obj) {
            pk2.Q2(this.a, (Boolean) obj);
        }
    });
    public int C0 = 0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends s73 {
        public a(Fragment fragment) {
            super(fragment);
        }

        @Override // defpackage.s73
        public void n() {
            j(false);
            pk2.this.f0().onBackPressed();
        }

        @Override // defpackage.s73
        public boolean o() {
            return true;
        }
    }

    public static /* synthetic */ void Q2(pk2 pk2Var, Boolean bool) {
        pk2Var.getClass();
        if (!bool.booleanValue()) {
            q52.f(pk2Var.F(), dc2.Q0);
            return;
        }
        pk2Var.t0.setVisibility(8);
        pk2Var.y0 = true;
        he3.a("resume bar after granting permission", new Object[0]);
        pk2Var.i3();
        ce3.l(pk2Var.r0, pk2Var.x0);
    }

    public static /* synthetic */ WindowInsets R2(pk2 pk2Var, View view, WindowInsets windowInsets) {
        pk2Var.getClass();
        Configuration configuration = view.getResources().getConfiguration();
        if (configuration.orientation == 2) {
            pk2Var.k3(configuration, windowInsets);
        }
        return windowInsets;
    }

    public static /* synthetic */ String S2(Bitmap bitmap) throws Throwable {
        String strD = rr3.d(bitmap);
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return strD;
    }

    public static /* synthetic */ void T2(pk2 pk2Var, View view) {
        pk2Var.getClass();
        try {
            pk2Var.A0.a(null);
        } catch (ActivityNotFoundException e) {
            he3.j(e);
        }
    }

    public static /* synthetic */ void U2(pk2 pk2Var, String str) {
        pk2Var.getClass();
        if (str == null || str.isEmpty()) {
            ab2.p(pk2Var.F(), dc2.Oa, mb2.r2);
        } else {
            pk2Var.u0 = str;
            pk2Var.g3();
        }
    }

    public static /* synthetic */ void V2(pk2 pk2Var, View view, View view2) {
        if (s20.g(pk2Var.F(), "android.permission.CAMERA")) {
            view.setVisibility(8);
        } else {
            pk2Var.B0.a("android.permission.CAMERA");
        }
    }

    public static /* synthetic */ void W2(pk2 pk2Var) {
        t93.u(pk2Var.F(), -16777216);
        t93.t(pk2Var.F(), -16777216);
    }

    public static /* synthetic */ boolean Z2(pk2 pk2Var, View view, int i, KeyEvent keyEvent) {
        pk2Var.getClass();
        if (keyEvent.getAction() == 0) {
            return pk2Var.q0.onKeyDown(i, keyEvent);
        }
        return false;
    }

    public static /* synthetic */ void a3(final pk2 pk2Var, final Uri uri) {
        pk2Var.getClass();
        if (uri == null) {
            return;
        }
        ((as1) pr1.i(new Callable() { // from class: nk2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return BitmapFactory.decodeStream(this.c.F().getContentResolver().openInputStream(uri));
            }
        }).k(new n71() { // from class: ok2
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return pk2.S2((Bitmap) obj);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(pk2Var.Y0()))).a(new l20() { // from class: fk2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                pk2.U2(this.c, (String) obj);
            }
        }, new qx2());
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        super.J1();
        if (this.y0) {
            int i = this.C0;
            if ((i & 2) != 0) {
                this.C0 = i | 4;
                he3.a("pause barcode from lifecycle", new Object[0]);
                h3();
            }
        }
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        if (this.y0) {
            int i = this.C0;
            if ((i & 4) == 0 || (i & 1) == 0) {
                return;
            }
            this.C0 = i & (-5);
            he3.a("resume barcode from lifecycle", new Object[0]);
            i3();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(final View view, Bundle bundle) {
        super.S1(view, bundle);
        if (x93.h(F())) {
            f0().g().h(Y0(), this.o0);
        }
        view.post(new Runnable() { // from class: hk2
            @Override // java.lang.Runnable
            public final void run() {
                pk2.W2(this.c);
            }
        });
        this.w0 = ej0.g(F());
        this.x0 = ej0.h(F());
        this.t0.setVisibility(8);
        this.t0.setOnClickListener(new View.OnClickListener() { // from class: ik2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                pk2.V2(this.a, view, view2);
            }
        });
        this.q0.getBarcodeView().setDecoderFactory(new df0(2052));
        this.q0.b(this.z0);
        this.r0.setOnClickListener(new View.OnClickListener() { // from class: jk2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.j3();
            }
        });
        this.s0.setOnClickListener(new View.OnClickListener() { // from class: kk2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                pk2.T2(this.a, view2);
            }
        });
        sn3.B(this.s0, -1);
        k3(O0().getConfiguration(), null);
        if (Build.VERSION.SDK_INT >= 30) {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: lk2
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return pk2.R2(this.a, view2, windowInsets);
                }
            });
        }
        t93.e(this.p0);
        view.requestFocus();
        view.setOnKeyListener(new View.OnKeyListener() { // from class: mk2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return pk2.Z2(this.a, view2, i, keyEvent);
            }
        });
        if (!this.w0) {
            ce3.l(this.r0, false);
            this.t0.setVisibility(0);
            this.t0.setEnabled(false);
            this.t0.setText(dc2.D8);
            return;
        }
        if (s20.g(F(), "android.permission.CAMERA")) {
            this.y0 = true;
            ce3.l(this.r0, this.x0);
            he3.a("resume barcode with permission", new Object[0]);
            i3();
            return;
        }
        ce3.l(this.r0, false);
        if (gx.d()) {
            this.t0.setVisibility(0);
        } else {
            this.B0.a("android.permission.CAMERA");
        }
    }

    public final ImageView f3(int i, int i2) {
        ImageView imageView = new ImageView(F());
        int iF = sn3.f(F(), 10.0f);
        sn3.P(imageView, iF, iF);
        imageView.setBackgroundResource(mb2.b);
        ce3.m(imageView, -1);
        imageView.setImageDrawable(i33.a(F(), i));
        imageView.setContentDescription(U0(i2));
        return imageView;
    }

    public final void g3() {
        String str = this.u0;
        if (str == null || str.isEmpty()) {
            return;
        }
        this.q0.performHapticFeedback(3, 2);
        Bundle bundle = new Bundle();
        bundle.putString("qrcode", this.u0);
        I0().y1("qrcode", bundle);
        f0().onBackPressed();
    }

    public final void h3() {
        ae0 ae0Var;
        if (!this.w0 || (ae0Var = this.q0) == null) {
            return;
        }
        if ((this.C0 & 1) == 0) {
            ae0Var.e();
            this.C0 |= 1;
            he3.a("pause barcode", new Object[0]);
        }
        this.C0 &= -3;
    }

    public final void i3() {
        ae0 ae0Var;
        if (!this.w0 || (ae0Var = this.q0) == null) {
            return;
        }
        if ((this.C0 & 2) == 0) {
            ae0Var.f();
            this.C0 |= 2;
            he3.a("resume barcode", new Object[0]);
        }
        this.C0 &= -2;
    }

    public final void j3() {
        boolean z = this.v0;
        this.v0 = !z;
        ae0 ae0Var = this.q0;
        if (z) {
            ae0Var.g();
        } else {
            ae0Var.h();
        }
        this.r0.setSelected(this.v0);
        sn3.O(this.v0 ? xd3.m(F()) : s20.b(F(), R.color.white), this.r0);
    }

    public final void k3(Configuration configuration, WindowInsets windowInsets) {
        int iAbs;
        int iF = sn3.f(F(), configuration.screenWidthDp);
        int iF2 = sn3.f(F(), configuration.screenHeightDp);
        boolean z = configuration.orientation == 2;
        int iMin = Math.min((int) (((double) Math.min(iF2, iF)) * (z ? 0.6d : 0.75d)), sn3.f(F(), 320.0f));
        BarcodeView barcodeView = this.q0.getBarcodeView();
        v23 framingRectSize = barcodeView.getFramingRectSize();
        if (framingRectSize == null || framingRectSize.c != iMin) {
            barcodeView.setFramingRectSize(new v23(iMin, iMin));
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.r0.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s0.getLayoutParams();
        int iF3 = sn3.f(F(), 48.0f);
        if (z) {
            int iF4 = sn3.f(F(), 32.0f);
            int i = (iMin / 2) - (iF3 / 2);
            if (Build.VERSION.SDK_INT < 30 || windowInsets == null || t93.k(this.r0)) {
                iAbs = 0;
            } else {
                Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
                iF4 += insets.right;
                iAbs = Math.abs(insets.top - insets.bottom) >> 1;
            }
            if (layoutParams.gravity == 8388629 && layoutParams.rightMargin == iF4 && layoutParams.bottomMargin == i + iAbs && layoutParams2.topMargin == i - iAbs) {
                return;
            }
            layoutParams.gravity = 8388629;
            layoutParams2.gravity = 8388629;
            layoutParams.setMargins(0, 0, iF4, i + iAbs);
            layoutParams2.setMargins(0, i - iAbs, iF4, 0);
        } else {
            int iF5 = sn3.f(F(), 32.0f);
            int i2 = (iMin / 2) - (iF3 / 2);
            layoutParams.setMargins(0, 0, i2, iF5);
            layoutParams.gravity = 81;
            layoutParams2.setMargins(i2, 0, 0, iF5);
            layoutParams2.gravity = 81;
        }
        this.r0.setLayoutParams(layoutParams);
        this.s0.setLayoutParams(layoutParams2);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        View viewX0 = X0();
        if (viewX0 != null) {
            k3(configuration, Build.VERSION.SDK_INT >= 30 ? viewX0.getRootWindowInsets() : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(F());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.p0 = new FrameLayout(F());
        ae0 ae0Var = new ae0(F());
        this.q0 = ae0Var;
        BarcodeView barcodeView = ae0Var.getBarcodeView();
        if (barcodeView != null) {
            barcodeView.setPreviewScalingStrategy(new ax());
            barcodeView.setUseTextureView(false);
        }
        pe3 pe3Var = new pe3(F());
        qe3.a(pe3Var, dc2.ac);
        pe3Var.setBackgroundColor(0);
        pe3Var.setContentColor(-1);
        pe3Var.setDividerColor(0);
        this.t0 = new TextView(F());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = s20.d(F(), kb2.K);
        sn3.P(this.t0, sn3.f(F(), 16.0f), 0);
        this.t0.setTextSize(0, xd3.x(F()));
        this.t0.setTextColor(s20.b(F(), ib2.n));
        this.t0.setGravity(17);
        this.t0.setVisibility(8);
        this.t0.setText(dc2.b6);
        int iF = sn3.f(F(), 48.0f);
        this.r0 = f3(mb2.h2, dc2.Wd);
        this.s0 = f3(mb2.D0, dc2.bc);
        this.p0.addView(pe3Var, -1, -2);
        this.p0.addView(this.t0, layoutParams);
        this.p0.addView(this.r0, iF, iF);
        this.p0.addView(this.s0, iF, iF);
        frameLayout.addView(this.q0, -1, -1);
        frameLayout.addView(this.p0, -1, -1);
        return sn3.W(this, frameLayout, true);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements za {
        public b() {
        }

        @Override // defpackage.za
        public void b(cb cbVar) {
            if (cbVar.a() == null || cbVar.a().equals(pk2.this.u0)) {
                return;
            }
            pk2.this.u0 = cbVar.a();
            pk2.this.q0.setStatusText(cbVar.a());
            pk2.this.g3();
        }

        @Override // defpackage.za
        public void a(List list) {
        }
    }
}
