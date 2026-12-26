package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gs1 {
    public final Context a;
    public final Dialog b;
    public final LinearLayout c;
    public final int d;
    public final int e;
    public final int f;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public final /* synthetic */ View.OnClickListener c;

        public a(View.OnClickListener onClickListener) {
            this.c = onClickListener;
        }

        @Override // defpackage.xc0
        public void a(View view) {
            this.c.onClick(view);
            gs1.this.b.dismiss();
        }
    }

    public gs1(Context context) {
        this.a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        int iD = s20.d(context, kb2.s);
        linearLayout.setPadding(iD, 0, iD, 0);
        Dialog dialog = new Dialog(context, fc2.f);
        this.b = dialog;
        dialog.setCanceledOnTouchOutside(true);
        gf.b(dialog.getWindow());
        dialog.setContentView(linearLayout);
        View viewFindViewById = ((Activity) context).findViewById(R.id.content);
        if (viewFindViewById == null) {
            this.d = sn3.u(context);
            this.e = sn3.v(context);
            this.f = sn3.q(context);
        } else {
            this.d = viewFindViewById.getHeight();
            this.e = viewFindViewById.getWidth();
            int[] iArr = new int[2];
            viewFindViewById.getLocationOnScreen(iArr);
            this.f = iArr[1];
        }
    }

    public static gs1 c(Context context) {
        return new gs1(context);
    }

    public gs1 b(ds1 ds1Var, View.OnClickListener onClickListener) {
        TextView textView = new TextView(this.a);
        textView.setId(ds1Var.a);
        gd3.b(textView, fc2.n);
        textView.setText(ds1Var.b);
        if (ds1Var.d) {
            textView.setTextColor(xd3.f(this.a));
        }
        if (ds1Var.c != 0) {
            textView.setCompoundDrawablesRelative(xd3.p(this.a, ds1Var.c, ds1Var.d ? textView.getCurrentTextColor() : xd3.o(this.a)), null, null, null);
            textView.setCompoundDrawablePadding(sn3.f(this.a, 4.0f));
        }
        textView.setGravity(17);
        textView.setBackgroundResource(mb2.d);
        int iF = sn3.f(this.a, 16.0f);
        textView.setPadding(iF, 0, iF, 0);
        textView.setOnClickListener(new a(onClickListener));
        od3.d(textView);
        this.c.addView(textView, -2, sn3.f(this.a, 48.0f));
        return this;
    }

    public void d(View view) {
        int height;
        int i;
        int i2;
        WindowManager windowManager;
        int i3;
        if (this.b.isShowing()) {
            return;
        }
        Window window = this.b.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int iMax = Math.max(iArr[0], sn3.f(this.a, 6.0f));
            if (so1.b(this.a)) {
                iMax = this.e;
            }
            int i4 = iArr[1];
            int i5 = this.d;
            boolean z = i4 > (i5 >> 1);
            if (z) {
                height = i5 - i4;
                i = 80;
            } else {
                height = i4 + view.getHeight();
                i = 48;
            }
            int i6 = this.f;
            if (i6 > 0) {
                height = z ? height + i6 : height - i6;
            }
            if (t93.a && (i2 = Build.VERSION.SDK_INT) >= 30 && (windowManager = (WindowManager) this.a.getSystemService(WindowManager.class)) != null) {
                WindowInsets windowInsets = windowManager.getCurrentWindowMetrics().getWindowInsets();
                boolean zIsVisible = windowInsets.isVisible(WindowInsets.Type.statusBars());
                Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
                if (zIsVisible) {
                    i3 = z ? insetsIgnoringVisibility.bottom : insetsIgnoringVisibility.top;
                } else if (i2 >= 35) {
                    if (!z) {
                        i3 = insetsIgnoringVisibility.top;
                    }
                } else if (i2 >= 30 && z) {
                    i3 = insetsIgnoringVisibility.bottom;
                }
                height -= i3;
            }
            attributes.gravity = i | 3;
            attributes.x = iMax;
            attributes.y = height;
            attributes.height = -2;
            attributes.width = -2;
            attributes.flags &= -3;
            window.setAttributes(attributes);
        }
        this.b.show();
    }
}
